package io.github.jtama.UserProfile;

import io.github.jtama.model.GitHubIssue;
import io.github.jtama.model.GitHubRepo;
import io.github.jtama.model.GitHubUser;
import io.github.jtama.service.GitHubService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;

@ApplicationScoped
public class UserProfileController {

    private GitHubService gitHubService;

    // ===================================================================
    // CONTROLLER
    // ===================================================================
    private GitHubUser currentUser;
    private List<GitHubRepo> repos;
    private List<GitHubIssue> openPRs;
    private List<GitHubIssue> openIssues;
    private boolean loading = true;

    @Inject
    public UserProfileController(GitHubService gitHubService) {
        this.gitHubService = gitHubService;
        this.currentUser = gitHubService.getCurrentUser();
        setCurrentUser(currentUser);
        setRepos(gitHubService.getUserRepos());
        setOpenPRs(gitHubService.getOpenPullRequests(currentUser.login()));
        setOpenIssues(gitHubService.getOpenIssues(currentUser.login()));
        loading = false;
    }

    public GitHubUser currentUser() {
        return currentUser;
    }

    public List<GitHubRepo> repos() {
        return repos;
    }

    public List<GitHubIssue> openPRs() {
        return openPRs;
    }

    public List<GitHubIssue> openIssues() {
        return openIssues;
    }

    public boolean isLoading() {
        return loading;
    }

    public void setCurrentUser(GitHubUser currentUser) {
        this.currentUser = currentUser;
    }

    public void setRepos(List<GitHubRepo> repos) {
        this.repos = repos;
    }

    public void setOpenPRs(List<GitHubIssue> openPRs) {
        this.openPRs = openPRs;
    }

    public void setOpenIssues(List<GitHubIssue> openIssues) {
        this.openIssues = openIssues;
    }

    public void setLoading(boolean loading) {
        this.loading = loading;
    }
}
