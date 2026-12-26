package com.example.demo;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;

@Controller
public class StaffController {
    //    ArrayList<Staff> allStaff = new ArrayList<>();

//    List<Staff> allStaff = Arrays.asList(
//            new Staff("Eslam",15000.0,"Route"),
//            new Staff("Alla",1000.0,"Cairo"),
//            new Staff("Shady",10000.0,"Menouf")
//    );

//    Staff Staff =   new Staff("Eslam",15000.0,"Route");

    ArrayList<Staff> allStaff = new ArrayList<>();


    @GetMapping("/")
    public String addNewStaff(Model model){

        Staff staff = new Staff();
        model.addAttribute("Staff",staff);

        return "addnewstaff";//view create user
    }


    @GetMapping("/getallstaff")
    public String getAllStaff(Model model){

//        allStaff.add(new Staff("Eslam",15000.0,"Route"));
//        allStaff.add(new Staff("Alla",1000.0,"Cairo"));
//        allStaff.add(new Staff("Shady",10000.0,"Menouf"));

        model.addAttribute("allStaff",allStaff);
        return "getallstaff";//view name in templates folder
    }


    @PostMapping("/dataSubmitForm")
    public String dataSubmitForm(@Valid @ModelAttribute("Staff") Staff staff, BindingResult result){

        if(result.hasErrors()){
            return "addnewstaff";//return redirect back to user create view
        }
        allStaff.add(staff);
        return "redirect:/getallstaff";//post user in array list from form
    }

}
