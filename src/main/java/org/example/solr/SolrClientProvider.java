package org.example.solr;

import org.apache.solr.client.solrj.SolrClient;
import org.apache.solr.client.solrj.impl.HttpSolrClient;

public class SolrClientProvider {

    private static final String SOLR_URL =
            "http://localhost:8983/solr/employee";

    private static SolrClient client;

    public static SolrClient getClient() {
        if (client == null) {
            client = new HttpSolrClient.Builder(SOLR_URL).build();
        }
        return client;
    }
}