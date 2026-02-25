package io.github.jtama;

import com.github.tomakehurst.wiremock.WireMockServer;
import io.github.jtama.model.GitHubIssue;
import io.github.jtama.model.GitHubRepo;
import io.github.jtama.model.GitHubUser;
import io.github.jtama.service.GitHubService;
import io.quarkus.test.common.QuarkusTestResource;
import io.quarkus.test.common.QuarkusTestResourceLifecycleManager;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static com.github.tomakehurst.wiremock.client.WireMock.aResponse;
import static com.github.tomakehurst.wiremock.client.WireMock.equalTo;
import static com.github.tomakehurst.wiremock.client.WireMock.get;
import static com.github.tomakehurst.wiremock.client.WireMock.urlEqualTo;
import static com.github.tomakehurst.wiremock.client.WireMock.urlPathEqualTo;

@QuarkusTest
@QuarkusTestResource(GitHubServiceTest.GitHubApiMock.class)
public class GitHubServiceTest {

    @Inject
    GitHubService gitHubService;

    @Test
    void testGetCurrentUser() {
        GitHubUser user = gitHubService.getCurrentUser();
        Assertions.assertEquals("jtama", user.login());
        Assertions.assertEquals("Jean-Tamara", user.name());
        Assertions.assertEquals("Bio test", user.bio());
        Assertions.assertEquals(10, user.publicRepos());
    }

    @Test
    void testGetUserRepos() {
        List<GitHubRepo> repos = gitHubService.getUserRepos();
        Assertions.assertEquals(1, repos.size());
        Assertions.assertEquals("it-tools", repos.get(0).name());
    }

    @Test
    void testGetOpenPullRequests() {
        List<GitHubIssue> prs = gitHubService.getOpenPullRequests("jtama");
        Assertions.assertEquals(1, prs.size());
        Assertions.assertEquals(42, prs.get(0).number());
    }

    @Test
    void testGetOpenIssues() {
        List<GitHubIssue> issues = gitHubService.getOpenIssues("jtama");
        Assertions.assertEquals(1, issues.size());
        Assertions.assertEquals(13, issues.get(0).number());
    }

    public static class GitHubApiMock implements QuarkusTestResourceLifecycleManager {

        private WireMockServer wireMockServer;

        @Override
        public Map<String, String> start() {
            wireMockServer = new WireMockServer();
            wireMockServer.start();

            wireMockServer.stubFor(get(urlEqualTo("/user"))
                    .willReturn(aResponse()
                            .withHeader("Content-Type", "application/json")
                            .withBody("""
                                    {
                                      "login": "jtama",
                                      "name": "Jean-Tamara",
                                      "bio": "Bio test",
                                      "public_repos": 10,
                                      "followers": 5,
                                      "following": 2
                                    }
                                    """)));

            wireMockServer.stubFor(get(urlPathEqualTo("/user/repos"))
                    .willReturn(aResponse()
                            .withHeader("Content-Type", "application/json")
                            .withBody("""
                                    [
                                      {
                                        "name": "it-tools",
                                        "html_url": "https://github.com/jtama/it-tools",
                                        "description": "TUI for GitHub"
                                      }
                                    ]
                                    """)));

            wireMockServer.stubFor(get(urlPathEqualTo("/search/issues"))
                    .withQueryParam("q", equalTo("author:jtama type:pr state:open"))
                    .willReturn(aResponse()
                            .withHeader("Content-Type", "application/json")
                            .withBody("""
                                    {
                                      "items": [
                                        {
                                          "number": 42,
                                          "title": "Mock PR",
                                          "html_url": "https://github.com/jtama/it-tools/pull/42"
                                        }
                                      ]
                                    }
                                    """)));

            wireMockServer.stubFor(get(urlPathEqualTo("/search/issues"))
                    .withQueryParam("q", equalTo("author:jtama type:issue state:open"))
                    .willReturn(aResponse()
                            .withHeader("Content-Type", "application/json")
                            .withBody("""
                                    {
                                      "items": [
                                        {
                                          "number": 13,
                                          "title": "Mock Issue",
                                          "html_url": "https://github.com/jtama/it-tools/issues/13"
                                        }
                                      ]
                                    }
                                    """)));

            return Map.of(
                    "quarkus.rest-client.github-api.url", wireMockServer.baseUrl(),
                    "github.token", "test-token"
            );
        }

        @Override
        public void stop() {
            if (wireMockServer != null) {
                wireMockServer.stop();
            }
        }
    }
}
