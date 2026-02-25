///usr/bin/env jbang "$0" "$@" ; exit $?
//DEPS dev.tamboui:tamboui-toolkit:0.1.0
//DEPS dev.tamboui:tamboui-jline3-backend:0.1.0

package io.github.jtama;

import dev.tamboui.toolkit.app.ToolkitApp;
import dev.tamboui.toolkit.app.ToolkitRunner;
import dev.tamboui.toolkit.element.Element;
import dev.tamboui.tui.TuiConfig;

import static dev.tamboui.toolkit.Toolkit.column;
import static dev.tamboui.toolkit.Toolkit.list;
import static dev.tamboui.toolkit.Toolkit.panel;
import static dev.tamboui.toolkit.Toolkit.row;
import static dev.tamboui.toolkit.Toolkit.text;

public class test {

    static Element render() {
        return row(
                // Left Sidebar
                column(
                        panel("Status",
                                text("Project: it-tools\nBranch: main")
                        ).length(5),
                        panel("Files",
                                list("src/main/java/Main.java", "pom.xml", "README.md")
                        ).fill(),
                        panel("Branches",
                                list("main", "feature/ui", "fix/bug")
                        ).length(10),
                        panel("Commits",
                                list("Initial commit", "Add UI")
                        ).length(10)
                ).percent(30), // Sidebar width 30%

                // Main Content Area
                panel("Main View",
                        text("Select a file to view its content or diff here.")
                ).fill()
        );
    }

    static void main() throws Exception {
        try (ToolkitRunner r = ToolkitRunner.create(TuiConfig.defaults())) {
            r.run(test::render);
        }
    }

}