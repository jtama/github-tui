package io.github.jtama.model;

import io.quarkus.runtime.annotations.RegisterForReflection;
import java.util.List;

@RegisterForReflection
public record GitHubIssueSearchResult(
    List<GitHubIssue> items
) {}
