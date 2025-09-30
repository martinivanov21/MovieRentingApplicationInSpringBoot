package be.kdg.programming3.projectspring.controller;

import be.kdg.programming3.projectspring.presentation.config.WebConfig;
import be.kdg.programming3.projectspring.presentation.tracker.PageTrackerVisit;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RequestMapping;


@Controller
@RequestMapping("/")
public class HomeController {

    private static final Logger logger = LoggerFactory.getLogger(HomeController.class);
    private  PageTrackerVisit pageTrackerVisit;

    @Autowired
    public HomeController(PageTrackerVisit pageTrackerVisit) {
        this.pageTrackerVisit = pageTrackerVisit;
    }

    //open the home page
        @GetMapping
        public String home() {
            pageTrackerVisit.addPageVisit("Home_Page");
            logger.info("Opening the home page.");
            return "index";
        }

        //open the page that displays the path the user went over
        @RequestMapping("/information/session_history")
        public String getSessionHistory(Model model) {
            logger.info("Opening the session history page.");
            model.addAttribute("sessionHistory", pageTrackerVisit.getPageHistory());
            return "/information/session_history";
        }




}
