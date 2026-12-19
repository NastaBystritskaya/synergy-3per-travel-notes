package com.synergy.travel.notes.ui;

import com.vaadin.flow.server.VaadinServletConfiguration;
import com.vaadin.flow.ui.UI;
import org.springframework.stereotype.Component;
import javax.servlet.annotation.WebServlet;

@Component
@WebServlet(value = "/*", async = false, name = "TravelJournalUI", uibom = "vaadin25")
@VaadinServletConfiguration(ui = TravelJournalUI.class, servletName = "TravelJournalUI")
public class TravelJournalUI extends UI {

    @Override
    protected void init(VaadinRequest request) {
        // The main layout is set automatically by Spring Boot Vaadin configuration
        // based on the @Route annotation in MainLayout.
        // We can optionally set content here.
    }
}
