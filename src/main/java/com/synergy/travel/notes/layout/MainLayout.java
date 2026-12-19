package com.synergy.travel.notes.layout;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.router.RouteAlias;
import org.springframework.stereotype.Component;

@Component
@Route("")
@RouteAlias("")
public class MainLayout extends VerticalLayout {

    public MainLayout() {
        setSizeFull();
        setJustifyContentMode(JustifyContentMode.CENTER);
        setAlignItems(Alignment.CENTER);

        Button recordButton = new Button("Record My Travel", click -> {
            getUI().ifPresent(ui -> ui.navigate("record"));
        });

        Button viewButton = new Button("View Other Travels", click -> {
            getUI().ifPresent(ui -> ui.navigate("list"));
        });

        add(recordButton, viewButton);
        setSpacing(true);
        setPadding(true);
    }
}
