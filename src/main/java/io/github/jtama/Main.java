package io.github.jtama;

import dev.tamboui.toolkit.app.ToolkitApp;
import dev.tamboui.toolkit.element.Element;
import io.github.jtama.UserProfile.UserProfileController;
import io.github.jtama.UserProfile.UserProfileView;
import io.github.jtama.service.GitHubService;
import io.quarkus.picocli.runtime.annotations.TopCommand;
import io.quarkus.runtime.Quarkus;
import jakarta.inject.Inject;
import picocli.CommandLine.Command;

import static dev.tamboui.toolkit.Toolkit.column;
import static dev.tamboui.toolkit.Toolkit.list;
import static dev.tamboui.toolkit.Toolkit.panel;
import static dev.tamboui.toolkit.Toolkit.row;
import static dev.tamboui.toolkit.Toolkit.text;

@TopCommand
@Command(name = "it-tools", mixinStandardHelpOptions = true, description = "A TUI for GitHub")
public class Main extends ToolkitApp implements Runnable {

    @Inject
    GitHubService gitHubService;

    @Inject
    private UserProfileController controller;
    private UserProfileView view;


    @Override
    public void run() {
        this.view = new UserProfileView(this.controller);

        try {
            // Start the TamboUI application loop
            super.run();
        } catch (Exception e) {
            System.err.println("Error fetching GitHub profile: " + e.getMessage());
            Quarkus.asyncExit(1);
        }
    }

    @Override
    protected Element render() {
        return view.render();
    }

    @Override
    protected void onStop() {
        Quarkus.asyncExit();
    }
}
