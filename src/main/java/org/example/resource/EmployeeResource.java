package org.example.resource;
import org.example.model.Employee;
import org.example.service.EmployeeService;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;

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
    public Employee getEmpById(@PathParam("id") String id) {
        return service.getEmpById(id);
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Employee> getAllEmployee() {
        return service.getAllEmployee();
    }

    @Path("/{id}")
    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Employee updateEmployee(@PathParam("id") String id,Employee employee)
    {
        return service.updateEmployee(id ,employee);
    }

    @Path("/{id}")
    @DELETE
    public Response deleteEmployee(@PathParam("id") String  id )
    {
        service.deleteEmployee(id);
        return Response.ok("Employee Deleted Successfully").build();
    }
    @GET
    @Path("/search")
    public List<Employee> searchEmployee(@QueryParam("name") String name)
    {
        return service.searchEmployee(name);
    }
    @GET
    @Path("/pagination")
    public List<Employee> getEmployeesByPagination(
            @QueryParam("page") int page,
            @QueryParam("size") int size)
    {
        return service.getEmployeesByPagination(page,size);
    }
    @GET
    @Path("/sort")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Employee> sortEmployees(
            @QueryParam("field") String field,
            @QueryParam("order") String order) {

        return service.sortEmployees(field, order);
    }

    @GET
    @Path("/filter")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Employee> filterEmployeeByDepartment(@QueryParam("department") String dept)
    {
        return service.filterEmployeeByDepartment(dept);
    }

    @GET
    @Path("/salary")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Employee> searchBySalary(@QueryParam("min") int min ,@QueryParam("max") int max)
    {
        return service.searchBySalary(min,max);
    }
}