package be.kdg.programming3.projectspring.controller;


import be.kdg.programming3.projectspring.domain.Customer;
import be.kdg.programming3.projectspring.domain.RentalStore;
import be.kdg.programming3.projectspring.presentation.config.WebConfig;
import be.kdg.programming3.projectspring.presentation.tracker.PageTrackerVisit;
import be.kdg.programming3.projectspring.presentation.viewmodels.CustomerViewModel;
import be.kdg.programming3.projectspring.service.CustomerService;
import be.kdg.programming3.projectspring.service.RentalStoreService;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Controller
public class CustomerController {

    private static final Logger logger = LoggerFactory.getLogger(CustomerController.class);
    private final CustomerService customerService;
    private final RentalStoreService rentalStoreService;
    private  PageTrackerVisit pageTrackerVisit;


    @Autowired
    public CustomerController(CustomerService customerService, RentalStoreService rentalStoreService, PageTrackerVisit pageTrackerVisit) {
        this.customerService = customerService;
        this.rentalStoreService = rentalStoreService;
        this.pageTrackerVisit = pageTrackerVisit;
    }


    // getting the information about the customers in a table
    @RequestMapping("/information/customers")
    public String openCustomersPage(Model model) {
        pageTrackerVisit.addPageVisit("Customers_Page");
        List<Customer> customerList = customerService.getAllCustomers();
        logger.info("Showing the page for all customers.");
        model.addAttribute("customerList", customerList);
        return "information/customers";
    }

    // opening the page where new customers can be added.
    @GetMapping("/addnew/addcustomer")
    public String openAddCustomerPage(Model model) {
        logger.info("Opening the page where new customers can be added.");
        pageTrackerVisit.addPageVisit("Add_new_Customers_Page");

        model.addAttribute("customer",new CustomerViewModel());
        model.addAttribute("stores",rentalStoreService.getAllRentalStores());
        return "addnew/addcustomer";
    }

    //the post mapping of the customer page where new Customers are added
    @PostMapping("/addcustomer")
    public String addCustomer(@ModelAttribute @Valid CustomerViewModel customerViewModel, Model model, BindingResult errors) {
        RentalStore selectedRentalStore = rentalStoreService.getRentalStore(customerViewModel.getStoreId());

        if (selectedRentalStore == null) {
            throw new IllegalArgumentException("Invalid store id");
        }

       Customer addCustomer  = new Customer(customerViewModel.getFirstName(),customerViewModel.getLastName(),customerViewModel.getDateOfBirth(),customerViewModel.getEmail());
        if (errors.hasErrors()) {
            errors.getAllErrors().forEach(error -> logger.error(error.getDefaultMessage()));
            model.addAttribute("errors", errors.getAllErrors());
            return "redirect:/error/error";
        }
       addCustomer.setCustomerOfStore(selectedRentalStore);
       logger.info("Adding customer with first name: " + customerViewModel.getFirstName() + " and last name: " + customerViewModel.getLastName() + " to the DB.");

       customerService.createCustomer(addCustomer);
        return "redirect:/information/customers";
    }

    //opening the page that shows all the customers that rent more than 2 movies and are born after year 2000
    @GetMapping("rentSomething/rentsMovie")
    public String filterCustomersBornAfter2k(Model model) {
        pageTrackerVisit.addPageVisit("Filter_Customers_Born_After_2000_Page");
        logger.info("Showing customer that rent movie and are born after 2000.");

        List<Customer> customersAfter2000 = customerService.getCustomersBornAfter();

        //adding all the customers to the list
        model.addAttribute("customerList", customersAfter2000);

        return "rentSomething/rentsMovie";
    }

    // the post mapping of deleting customer
    @PostMapping("/information/deleteCustomer/{id}")
    public String deleteCustomer(@PathVariable int id, Model model) {
        try{
            customerService.deleteCustomer(id);
            logger.info("Deleting customer with id [{}]",id);
            model.addAttribute("success","Customer deleted successfully");
        }catch (Exception e){
            logger.error("There was an error! [{}]",e.getMessage());
            model.addAttribute("error",e.getMessage());
            return "error/errorDelete";
        }
        return "redirect:/information/customers";
    }

    //opening the page where more information about customers can be seen
    @GetMapping("/customerMoreInformation/{customerId}")
    public String openMoreInformationAboutCustomer(@PathVariable int customerId,Model model) {
        Customer customer = customerService.getCustomer(customerId);
        logger.info("Opening the page for customer with id [{}] and name [{}].", customerId, customer.getFirstName() + " " + customer.getLastName());

        model.addAttribute("customer", customer);
        model.addAttribute("rentedMovies",customer.getRentedMovies());
        return "information/customerMoreInformation";
    }

    //the JSON downloader
    @GetMapping("/export/customers")
    public ResponseEntity<byte[]> exportCustomersToJson(){
        try{
            logger.info("Exporting the customers to json");
            List<Customer> customerList = customerService.getAllCustomers();
            GsonBuilder gsonBuilder = new GsonBuilder();
            Gson gson = gsonBuilder.setPrettyPrinting().excludeFieldsWithoutExposeAnnotation().create();
            String json = gson.toJson(customerList);

            return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=customers.json").contentType(MediaType.APPLICATION_JSON).body(json.getBytes(StandardCharsets.UTF_8));
        } catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(("Error: " + e.getMessage()).getBytes());

        }
    }



}
