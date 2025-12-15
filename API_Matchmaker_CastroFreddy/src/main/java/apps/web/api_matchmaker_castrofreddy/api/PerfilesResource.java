package apps.web.api_matchmaker_castrofreddy.api;

import apps.web.api_matchmaker_castrofreddy.dtos.ProfileDTO;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import java.util.GregorianCalendar;
import java.util.logging.Logger;

@Path("perfiles")
public class PerfilesResource {

    private static final Logger logger = Logger.getLogger(PerfilesResource.class.getName());

    public PerfilesResource() {
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public ProfileDTO getJson() {
        return new ProfileDTO(
                "Alexander",
                "Gaskarth",
                "William",
                new GregorianCalendar(1987, 12, 14),
                "https://res.cloudinary.com/dyrin57yl/image/upload/v1764622866/alex_lzse31.jpg",
                "alex.gw@mail.com",
                "Male",
                "GB",
                "(513)472-0970",
                "(513)472-0980",
                "3153 Westheimer Rd",
                37
        );
    }

    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    public void putJson(ProfileDTO content) {
        logger.info("PUT recibido: " + content.toString());
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public void addProfile(ProfileDTO content) {
        logger.info("POST recibido: " + content.toString());
    }
}
