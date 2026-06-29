package org.example.repository;

import org.apache.solr.client.solrj.SolrClient;
import org.apache.solr.client.solrj.SolrQuery;
import org.apache.solr.client.solrj.SolrServerException;
import org.apache.solr.client.solrj.response.QueryResponse;
import org.apache.solr.common.SolrDocument;
import org.apache.solr.common.SolrDocumentList;
import org.apache.solr.common.SolrInputDocument;
import org.example.model.Employee;
import org.example.solr.SolrClientProvider;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class EmployeeRepository {

    private final SolrClient client = SolrClientProvider.getClient();

    public String addEmployee(Employee emp) {
        try {
            SolrInputDocument doc = new SolrInputDocument();

            doc.addField("id", emp.getId());
            doc.addField("name", emp.getName());
            doc.addField("department", emp.getDepartment());
            doc.addField("salary", emp.getSalary());
            client.add(doc);
            client.commit();
            return "Employee added to Solr";
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    public Employee getEmpById(String id) {
        try {
            SolrQuery query = new SolrQuery();
            query.setQuery("id:" + id);
            QueryResponse response = client.query(query);
            if (response.getResults().isEmpty()) {
                return null;
            }
            SolrDocument doc = response.getResults().get(0);
            Employee emp = new Employee();
            emp.setId((String) doc.getFieldValue("id"));
            List<?> names = (List<?>) doc.getFieldValue("name");
            if (names != null && !names.isEmpty()) {
                emp.setName((String) names.get(0));
            }
            List<?> departments = (List<?>) doc.getFieldValue("department");
            if (departments != null && !departments.isEmpty()) {
                emp.setDepartment((String) departments.get(0));
            }
            List<?> salaries = (List<?>) doc.getFieldValue("salary");
            if (salaries != null && !salaries.isEmpty()) {
                emp.setSalary(((Number) salaries.get(0)).intValue());
            }
            return emp;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }


   public List<Employee>  getAllEmployee()
   {
       try {
           SolrQuery query = new SolrQuery();
           query.setQuery("*:*");
           QueryResponse response = client.query(query);
           SolrDocumentList documents = response.getResults();
           List<Employee> employees = new ArrayList<>();
           for (SolrDocument document : documents) {
               Employee employee = new Employee();
               employee.setId((String) document.getFieldValue("id"));
               List<?> names = (List<?>) document.getFieldValue("name");
               employee.setName((String) names.get(0));
               List<?> department = (List<?>)document.getFieldValue("department");
               employee.setDepartment((String) department.get(0));
               List<?> salary = (List<?>) document.getFieldValue("salary");
               Long sal = (Long) salary.get(0);
               employee.setSalary(sal.intValue());
               employees.add(employee);

           }
           return  employees;
       } catch (SolrServerException | IOException e) {
           throw new RuntimeException(e);
       }
   }
    public Employee updateEmployee( String id ,Employee emp )
    {
        try {
            SolrInputDocument doc = new SolrInputDocument();
        doc.addField("id", emp.getId());
        doc.addField("name", emp.getName());
        doc.addField("department", emp.getDepartment());
        doc.addField("salary", emp.getSalary());
            client.add(doc);
            client.commit();
        }
        catch (SolrServerException | IOException e) {
            throw new RuntimeException(e);
        }

        return  emp;
    }

    public void deleteEmployee(String  id)
    {
        try {

            client.deleteById(id);
            client.commit();

        } catch (SolrServerException | IOException e) {
            throw new RuntimeException(e);
        }
    }
     public List<Employee> searchEmployee( String name)
     {
         try {
             SolrQuery query = new SolrQuery();
             query.setQuery("name:" +name + "*");
             QueryResponse response = client.query(query);
             SolrDocumentList documents = response.getResults();
             List<Employee> employees = new ArrayList<>();
             for (SolrDocument document : documents) {
                 Employee employee = new Employee();
                 employee.setId((String) document.getFieldValue("id"));
                 List<?> names = (List<?>) document.getFieldValue("name");
                 employee.setName((String) names.get(0));
                 List<?> department = (List<?>)document.getFieldValue("department");
                 employee.setDepartment((String) department.get(0));
                 List<?> salary = (List<?>) document.getFieldValue("salary");
                 Long sal = (Long) salary.get(0);
                 employee.setSalary(sal.intValue());
                 employees.add(employee);

             }
             return  employees;
         } catch (SolrServerException | IOException e) {
             throw new RuntimeException(e);
         }
     }
     public List<Employee> getEmployeesByPagination( int page, int size)
     {
         try {
             int start = (page - 1) * size;
             SolrQuery query = new SolrQuery();
             query.setQuery("*:*");
             query.setStart(start);
             query.setRows(size);
             QueryResponse response = client.query(query);
             SolrDocumentList documents = response.getResults();
             List<Employee> employees = new ArrayList<>();
             for (SolrDocument document : documents) {
                 Employee employee = new Employee();
                 employee.setId((String) document.getFieldValue("id"));
                 List<?> names = (List<?>) document.getFieldValue("name");
                 employee.setName((String) names.get(0));
                 List<?> department = (List<?>) document.getFieldValue("department");
                 employee.setDepartment((String) department.get(0));
                 List<?> salary = (List<?>) document.getFieldValue("salary");
                 Long sal = (Long) salary.get(0);
                 employee.setSalary(sal.intValue());
                 employees.add(employee);

             }
             return employees;
         } catch (SolrServerException | IOException e) {
             throw new RuntimeException(e);
         }
     }
     public List<Employee> sortEmployees( String field ,String order )
     {
         try {
             SolrQuery query = new SolrQuery();
             query.setQuery("*:*");
             if (order.equalsIgnoreCase("asc")) {
                 query.setSort(field, SolrQuery.ORDER.asc);
             } else if (order.equalsIgnoreCase("desc")) {
                 query.setSort(field, SolrQuery.ORDER.desc);
             } else {
                 throw new IllegalArgumentException("Order must be 'asc' or 'desc'");
             }
             QueryResponse response = client.query(query);
             SolrDocumentList documents = response.getResults();
             List<Employee> employees = new ArrayList<>();
             for (SolrDocument document : documents) {
                 Employee employee = new Employee();
                 employee.setId((String) document.getFieldValue("id"));
                 List<?> names = (List<?>) document.getFieldValue("name");
                 employee.setName((String) names.get(0));
                 List<?> department = (List<?>) document.getFieldValue("department");
                 employee.setDepartment((String) department.get(0));
                 List<?> salary = (List<?>) document.getFieldValue("salary");
                 Long sal = (Long) salary.get(0);
                 employee.setSalary(sal.intValue());
                 employees.add(employee);
             }
             return employees;
         }catch (SolrServerException | IOException e) {
             throw new RuntimeException(e);
         }


     }
    public List<Employee> filterEmployeeByDepartment(String dept)
    { try {
        SolrQuery query = new SolrQuery();
        query.setQuery("*:*");
        query.addFilterQuery("department:" + dept);
        QueryResponse response = client.query(query);
        SolrDocumentList documents = response.getResults();
        List<Employee> employees = new ArrayList<>();
        for (SolrDocument document : documents) {
            Employee employee = new Employee();
            employee.setId((String) document.getFieldValue("id"));
            List<?> names = (List<?>) document.getFieldValue("name");
            employee.setName((String) names.get(0));
            List<?> department = (List<?>) document.getFieldValue("department");
            employee.setDepartment((String) department.get(0));
            List<?> salary = (List<?>) document.getFieldValue("salary");
            Long sal = (Long) salary.get(0);
            employee.setSalary(sal.intValue());
            employees.add(employee);
        }
        return employees;
    }catch (SolrServerException | IOException e) {
        throw new RuntimeException(e);
    }

    }
    public List<Employee> searchBySalary( int min, int max)
    {
        try {
        SolrQuery query = new SolrQuery();
        query.setQuery("salary:["+min+" TO "+max+"]");
        QueryResponse response = client.query(query);
        SolrDocumentList documents = response.getResults();
        List<Employee> employees = new ArrayList<>();
        for (SolrDocument document : documents) {
            Employee employee = new Employee();
            employee.setId((String) document.getFieldValue("id"));
            List<?> names = (List<?>) document.getFieldValue("name");
            employee.setName((String) names.get(0));
            List<?> department = (List<?>) document.getFieldValue("department");
            employee.setDepartment((String) department.get(0));
            List<?> salary = (List<?>) document.getFieldValue("salary");
            Long sal = (Long) salary.get(0);
            employee.setSalary(sal.intValue());
            employees.add(employee);
        }
        return employees;
    }catch (SolrServerException | IOException e) {
        throw new RuntimeException(e);
    }
    }

}

