package io.github.jtama.UserProfile;

import dev.tamboui.toolkit.element.Element;
import io.github.jtama.model.GitHubRepo;
import io.github.jtama.model.GitHubUser;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import static dev.tamboui.toolkit.Toolkit.column;
import static dev.tamboui.toolkit.Toolkit.list;
import static dev.tamboui.toolkit.Toolkit.panel;
import static dev.tamboui.toolkit.Toolkit.row;
import static dev.tamboui.toolkit.Toolkit.text;

// ===================================================================
// VIEW
// ===================================================================
public class UserProfileView {
    private final AtomicInteger focused = new AtomicInteger(0);
    private final UserProfileController ctrl;

    public UserProfileView(UserProfileController ctrl) {
        this.ctrl = ctrl;
    }

    public Element render() {
        if (ctrl.isLoading() || ctrl.currentUser() == null) {
            return text("Fetching data...").centered();
        }
        return renderProfile();
    }

    private Element renderProfile() {
        GitHubUser user = ctrl.currentUser();
        var profileDetails = column(
                row(text("Name: ").gray(), text(user.name() != null ? user.name() : "N/A").bold(), text(" (@" + user.login() + ")").cyan()),
                row(text("Bio:  ").gray(), text(user.bio() != null ? user.bio() : "No bio provided").italic()),
                text(""),
                row(text("Location: ").gray(), text(user.location() != null ? user.location() : "N/A")),
                row(text("Company:  ").gray(), text(user.company() != null ? user.company() : "N/A")),
                text(""),
                text("Stats:").bold().blue(),
                row(text("- Public Repos: ").gray(), text(String.valueOf(user.publicRepos())).yellow()),
                row(text("- Followers:    ").gray(), text(String.valueOf(user.followers())).yellow()),
                row(text("- Following:    ").gray(), text(String.valueOf(user.following())).yellow())
        );

        List<String> repoNames = ctrl.repos() != null ? ctrl.repos().stream().map(GitHubRepo::name).collect(Collectors.toList()) : List.of("Loading...");
        List<String> prNames = ctrl.openPRs() != null ? ctrl.openPRs().stream().map(pr -> "#" + pr.number() + " " + pr.title()).collect(Collectors.toList()) : List.of("Loading...");
        List<String> issueNames = ctrl.openIssues() != null ? ctrl.openIssues().stream().map(issue -> "#" + issue.number() + " " + issue.title()).collect(Collectors.toList()) : List.of("Loading...");
        var repoList = list(repoNames).scrollbar().id("repoNames").focusable();
        var prList = list(prNames).scrollbar().id("prNames").focusable();
        var issuesList = list(issueNames).scrollbar().id("issueNames").focusable();
        var rightColumn = column(
                panel("Repositories", repoList).percent(33),
                panel("Open Pull Requests", prList).percent(33),
                panel("Open Issues", issuesList).percent(33)
        );

        return row(
                profileDetails.fill(),
                rightColumn.percent(30)
        );
    }
}
