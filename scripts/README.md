# Benchmark

Benchmarks the Quarkus application by sending POST requests to the `/v1/echo-person` endpoint using [Hyperfoil](https://hyperfoil.io/) via [JBang](https://www.jbang.dev/), while profiling the JVM with async-profiler (or JFR/perf stat).

## Prerequisites

- Java 21+
- [JBang](https://www.jbang.dev/download/) installed
- The Quarkus application built: `mvn package -DskipTests` from the project root

## Quick start

```bash
cd scripts/
bash benchmark.sh
```

This runs a 40-second load test with 10 connections on 2 threads, pinned to CPUs 0 and 1, profiling with async-profiler.

## Options

| Flag | Description | Default |
|------|-------------|---------|
| `-d` | Duration of the load test phase (seconds) | 40 |
| `-c` | Number of HTTP connections | 10 |
| `-e` | Event to profile (async-profiler) | `cpu` |
| `-f` | Output format (`html`, `jfr`, `collapsed`) | `html` |
| `-j` | Use JFR profiling instead of async-profiler | off |
| `-g` | Run async-profiler with `--total` flag | off |
| `-p` | Report N processors to the JVM via `-XX:ActiveProcessorCount` | 2 |
| `-a` | CPU affinity list to pin the JVM (Linux only, uses `taskset`) | `0,1` |

## Examples

Run a 60-second benchmark with 50 connections:

```bash
bash benchmark.sh -d 60 -c 50
```

Profile allocations instead of CPU:

```bash
bash benchmark.sh -e alloc
```

Use JFR profiling:

```bash
bash benchmark.sh -j
```

Pin to CPUs 2, 3, 4 and report 3 processors:

```bash
bash benchmark.sh -a 2,3,4 -p 3
```

Use `perf stat` instead of async-profiler:

```bash
PERF_STAT=true bash benchmark.sh
```

## How it works

1. Installs `ap-loader` via JBang (for async-profiler support)
2. Starts the Quarkus application with the configured JVM args and CPU affinity
3. Runs `jbang run@hyperfoil` with the `person-benchmark.hf.yaml` Hyperfoil benchmark definition
4. The Hyperfoil benchmark has two phases:
   - **warmup**: all-out POST requests for `DURATION*2/5` seconds (warms up the JVM)
   - **loadTest**: all-out POST requests for `DURATION` seconds (the measured phase)
5. After the warmup sleep, starts the profiler (async-profiler, JFR, or perf stat)
6. Collects CPU/memory stats via `pidstat` (Linux) or `ps` (macOS)
7. Waits for profiling and load test to complete, then kills the Quarkus process

Profiler output files are written to the `scripts/` directory with a timestamp prefix.

## Hyperfoil benchmark definition

The load test is defined in `person-benchmark.hf.yaml`. It sends POST requests to `http://localhost:8080/v1/echo-person` with a constant JSON body:

```json
{"firstName": "Mario", "familyName": "Rossi", "age": 30, "street": "Via Roma 1"}
```

The benchmark parameters are configurable via Hyperfoil's `!param` directive and are passed automatically by `benchmark.sh`. You can also run the Hyperfoil benchmark standalone:

```bash
jbang run@hyperfoil -PCONNECTIONS=50 -PLOAD_DURATION=60s person-benchmark.hf.yaml
```
