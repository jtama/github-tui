package io.github.jtama.client;

import io.github.jtama.model.GitHubIssueSearchResult;
import io.github.jtama.model.GitHubRepo;
import io.github.jtama.model.GitHubUser;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.HeaderParam;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import java.util.List;

@Path("/")
@RegisterRestClient(configKey = "github-api")
public interface GitHubClient {

    @GET
    @Path("/user")
    GitHubUser getUser(@HeaderParam("Authorization") String token);

    @GET
    @Path("/user/repos")
    List<GitHubRepo> getUserRepos(
            @HeaderParam("Authorization") String token,
            @QueryParam("sort") String sort,
            @QueryParam("per_page") int perPage
    );

    @GET
    @Path("/search/issues")
    GitHubIssueSearchResult searchIssues(
            @HeaderParam("Authorization") String token,
            @QueryParam("q") String query,
            @QueryParam("per_page") int perPage
    );
}
