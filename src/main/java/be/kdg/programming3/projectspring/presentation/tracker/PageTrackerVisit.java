package be.kdg.programming3.projectspring.presentation.tracker;

import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Component
@Scope(value = ConfigurableBeanFactory.SCOPE_SINGLETON, proxyMode = ScopedProxyMode.TARGET_CLASS)
public class PageTrackerVisit  {

    private List<String> pageHistory = new ArrayList<>();
    //adding the pages to the list

    public void addPageVisit(String pageName) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm:ss");
        String timestamp = LocalDateTime.now().format(formatter);
        pageHistory.add(pageName + " - " + timestamp);
    }

    //getting the list
    public List<String> getPageHistory() {
        return pageHistory;
    }

}
