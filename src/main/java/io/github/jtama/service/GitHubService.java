package io.github.jtama.service;

import io.github.jtama.client.GitHubClient;
import io.github.jtama.model.GitHubIssue;
import io.github.jtama.model.GitHubRepo;
import io.github.jtama.model.GitHubUser;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class GitHubService {

    @Inject
    @RestClient
    GitHubClient gitHubClient;

    @ConfigProperty(name = "github.token")
    Optional<String> githubToken;

    private String getToken() {
        return githubToken.orElseThrow(() ->
                new IllegalStateException("GITHUB_TOKEN is not set. Please set the 'github.token' property or GITHUB_TOKEN environment variable."));
    }

    public GitHubUser getCurrentUser() {
        return gitHubClient.getUser("Bearer " + getToken());
    }

    public List<GitHubRepo> getUserRepos() {
        return gitHubClient.getUserRepos("Bearer " + getToken(), "updated", 20);
    }

    public List<GitHubIssue> getOpenPullRequests(String login) {
        String query = "author:" + login + " type:pr state:open";
        return gitHubClient.searchIssues("Bearer " + getToken(), query, 20).items();
    }

    public List<GitHubIssue> getOpenIssues(String login) {
        String query = "author:" + login + " type:issue state:open";
        return gitHubClient.searchIssues("Bearer " + getToken(), query, 20).items();
    }
}
