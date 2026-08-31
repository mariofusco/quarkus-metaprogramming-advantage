package org.quarkus.metaprogramming;

import io.smallrye.common.annotation.NonBlocking;
import jakarta.enterprise.context.RequestScoped;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.Collections;
import java.util.List;

@Path("/persons")
@RequestScoped
public class PersonResource {

    private static final Person DEFAULT_PERSON = new Person("John", "Doe", 30, 1.75);
    private static final List<Person> DEFAULT_PERSONS = Collections.nCopies(20, DEFAULT_PERSON);

    private static final ExtendedPerson EXTENDED_DEFAULT_PERSON =
            new ExtendedPerson("John", "Doe", 30,
                    new Address("Gotham", "123 Main St"),
                    new Car("Toyota", "Camry"));
    private static final List<ExtendedPerson> EXTENDED_DEFAULT_PERSONS = Collections.nCopies(20, EXTENDED_DEFAULT_PERSON);

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @NonBlocking
    @Path("/echo")
    public List<ExtendedPerson> echo(ExtendedPerson person) {
        return Collections.nCopies(20, person);
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @NonBlocking
    @Path("/get")
    public Person get() {
        return DEFAULT_PERSON;
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @NonBlocking
    @Path("/get-all")
    public List<Person> getAll() {
        return DEFAULT_PERSONS;
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @NonBlocking
    @Path("/get-extended")
    public ExtendedPerson getExtended() {
        return EXTENDED_DEFAULT_PERSON;
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @NonBlocking
    @Path("/get-all-extended")
    public List<ExtendedPerson> getAllExtended() {
        return EXTENDED_DEFAULT_PERSONS;
    }
}
