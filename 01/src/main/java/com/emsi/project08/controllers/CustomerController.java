package com.emsi.project08.controllers;

import com.emsi.project08.entities.Customer;
import com.emsi.project08.enums.CustomerState;
import com.emsi.project08.services.CustomerService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@AllArgsConstructor
public class CustomerController {
    private CustomerService customerService;

    @RequestMapping("/createCustomer")
    public String createCustomer(){
        return "CreateCustomer";
    }
    @PostMapping("/saveCustomer")
    public String saveCustomer(@ModelAttribute("customer") Customer customer){
        customer.setCustomerState(CustomerState.ACTIVE);
        customerService.saveCustomer(customer);
        return "redirect:/customersList";
    }
    @RequestMapping("/customersList")
    public String customersList(ModelMap modelMap){
        List<Customer> customers = customerService.getAllCustomers();
        modelMap.addAttribute("customers", customers);
        return "CustomersList";
    }
    @RequestMapping("/deleteCustomer")
    public String deleteCustomer(@RequestParam("id")  Long id, ModelMap modelMap){
        customerService.deleteCustomer(id);
        List<Customer> customers = customerService.getAllCustomers();
        modelMap.addAttribute("customers", customers);
        return "CustomersList";
    }
    @RequestMapping("/editCustomer")
    public String editCustomer(@RequestParam("id")  Long id, ModelMap modelMap){
        Customer customer = customerService.getCustomer(id);
        modelMap.addAttribute("customer", customer);
        return "EditCustomer";
    }
    @RequestMapping("/updateCustomer")
    public String updateCustomer(@ModelAttribute("customer") Customer customer){
        customerService.updateCustomer(customer);
        return "CreateCustomer";
    }
}
