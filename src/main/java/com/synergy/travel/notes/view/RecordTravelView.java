package com.synergy.travel.notes.view;

import com.vaadin.flow.component.*;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.textfield.*;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeLeaveEvent;
import com.vaadin.flow.router.HasBeforeLeaveObserver;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.router.RouteTakenEvent;
import com.synergy.travel.notes.entity.Travel;
import com.synergy.travel.notes.repository.TravelRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import javax.annotation.security.PermitAll;
import java.time.LocalDate;

@Route(value = "record", layout = com.synergy.travel.notes.layout.MainLayout.class)
public class RecordTravelView extends VerticalLayout implements HasBeforeLeaveObserver {

    private final TravelRepository travelRepository;
    private final Binder<Travel> binder = new Binder<>(Travel.class);

    private TextField titleField = new TextField("Title");
    private TextArea descriptionField = new TextArea("Description");
    private DoubleField latitudeField = new DoubleField("Latitude");
    private DoubleField longitudeField = new DoubleField("Longitude");
    private TextField imageUrlField = new TextField("Image URL");
    private DoubleField costField = new DoubleField("Cost");
    private Button saveButton = new Button("Save Travel");

    public RecordTravelView(TravelRepository travelRepository) {
        this.travelRepository = travelRepository;

        // Initialize binder validation
        binder.bind(titleField, Travel::getTitle, Travel::setTitle);
        binder.bind(descriptionField, Travel::getDescription, Travel::setDescription);
        binder.bind(latitudeField, Travel::getLatitude, Travel::setLatitude);
        binder.bind(longitudeField, Travel::getLongitude, Travel::setLongitude);
        binder.bind(imageUrlField, Travel::getImageUrl, Travel::setImageUrl);
        binder.bind(costField, Travel::getCost, Travel::setCost);

        // Save button action
        saveButton.addClickListener(event -> {
            if (binder.validate().isPresent()) {
                Travel travel = new Travel();
                binder.save(travel);

                // Set the current user from security context
                Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
                String username = (principal instanceof UserDetails) ? ((UserDetails) principal).getUsername() : principal.toString();
                travel.setUserName(username);

                travelRepository.save(travel);
                // Clear form
                binder.readBean(new Travel());
                // Show notification
                Notification.show("Travel saved successfully!");
            } else {
                Notification.show("Please fix validation errors", 3000, Notification.Position.MIDDLE);
            }
        });

        // Layout
        FormLayout formLayout = new FormLayout(
                titleField,
                descriptionField,
                latitudeField,
                longitudeField,
                imageUrlField,
                costField,
                saveButton
        );
        formLayout.setSpacing(true);

        add(formLayout);
        setSizeFull();
        setMargin(true);
    }

    @Override
    public void beforeLeave(BeforeLeaveEvent beforeLeaveEvent) {
        // Optional cleanup before navigating away
    }
}
