package org.example.repository;

import org.apache.solr.client.solrj.SolrClient;
import org.apache.solr.client.solrj.SolrQuery;
import org.apache.solr.client.solrj.response.QueryResponse;
import org.apache.solr.common.SolrDocument;
import org.apache.solr.common.SolrInputDocument;
import org.example.model.Employee;
import org.example.solr.SolrClientProvider;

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

    public String updateEmployee(Employee emp) {
        try {
            SolrInputDocument doc = new SolrInputDocument();
            doc.addField("id", emp.getId());
            doc.addField("name", emp.getName());
            doc.addField("department", emp.getDepartment());
            doc.addField("salary", emp.getSalary());
            client.add(doc);
            client.commit();
            return "Employee Update Successfully ";
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}