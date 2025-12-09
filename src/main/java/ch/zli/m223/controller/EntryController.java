package ch.zli.m223.controller;

import ch.zli.m223.dto.EntryDTO;
import ch.zli.m223.service.EntryService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/entries")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EntryController {

    @Inject
    EntryService entryService;

    @GET
    public List<EntryDTO> getAllEntries() {
        return entryService.findAll();
    }

    @GET
    @Path("/{id}")
    public Response getEntry(@PathParam("id") Long id) {
        EntryDTO entry = entryService.findById(id);
        if (entry == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(entry).build();
    }

    @POST
    public Response createEntry(EntryDTO entry) {
        try {
            EntryDTO created = entryService.createEntry(entry);
            return Response.status(Response.Status.CREATED).entity(created).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST).entity(e.getMessage()).build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response updateEntry(@PathParam("id") Long id, EntryDTO updated) {
        try {
            EntryDTO entry = entryService.updateEntry(id, updated);
            return Response.ok(entry).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST).entity(e.getMessage()).build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response deleteEntry(@PathParam("id") Long id) {
        boolean deleted = entryService.deleteEntry(id);
        if (!deleted) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.noContent().build();
    }
}
