package io.github.jtama.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public record GitHubRepo(
    String name,
    @JsonProperty("html_url") String htmlUrl,
    String description
) {}
