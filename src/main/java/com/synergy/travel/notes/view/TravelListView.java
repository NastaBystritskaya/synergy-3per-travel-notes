package com.synergy.travel.notes.view;

import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeLeaveEvent;
import com.vaadin.flow.router.HasBeforeLeaveObserver;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.router.RouteTakenEvent;
import com.synergy.travel.notes.entity.Travel;
import com.synergy.travel.notes.repository.TravelRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.List;

@Route(value = "list", layout = com.synergy.travel.notes.layout.MainLayout.class)
public class TravelListView extends VerticalLayout implements HasBeforeLeaveObserver {

    private final TravelRepository travelRepository;
    private final Grid<Travel> grid = new Grid<>(Travel.class);

    public TravelListView(TravelRepository travelRepository) {
        this.travelRepository = travelRepository;

        // Configure Grid columns
        grid.setColumns("title", "userName", "latitude", "longitude", "cost", "imageUrl");
        grid.getColumnByKey("title").setHeader("Title");
        grid.getColumnByKey("userName").setHeader("User");
        grid.getColumnByKey("latitude").setHeader("Lat");
        grid.getColumnByKey("longitude").setHeader("Lon");
        grid.getColumnByKey("cost").setHeader("Cost");
        grid.getColumnByKey("imageUrl").setHeader("Image URL");

        // Load travels from repository
        List<Travel> travels = travelRepository.findAll();
        grid.setItems(travels);

        add(grid);
        setSizeFull();
        setMargin(true);
    }

    @Override
    public void beforeLeave(BeforeLeaveEvent beforeLeaveEvent) {
        // Optional cleanup
    }
}
