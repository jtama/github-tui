package io.github.jtama.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public record GitHubUser(
    String login,
    String name,
    String bio,
    String company,
    String location,
    @JsonProperty("public_repos") int publicRepos,
    int followers,
    int following
) {}
