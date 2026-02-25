package io.github.jtama.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public record GitHubIssue(
    int number,
    String title,
    @JsonProperty("html_url") String htmlUrl
) {}
