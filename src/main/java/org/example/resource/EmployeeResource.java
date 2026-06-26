package org.example.resource;
import org.example.model.Employee;
import org.example.service.EmployeeService;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

@Path("/employee")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EmployeeResource {

    private final EmployeeService service = new EmployeeService();

    @POST
    public String addEmployee(Employee employee) {
        return service.addEmployee(employee);
    }

    @Path("/{id}")
    @GET
    public Employee getEmpById(@PathParam("id") String id)
    {
return  service.getEmpById(id);
    }
}