package com.MedicalStoreManagementSite.Controller;

import com.MedicalStoreManagementSite.Model.Medicine;
import com.MedicalStoreManagementSite.Model.User;
import com.MedicalStoreManagementSite.Repository.MedicineRepository;
import com.MedicalStoreManagementSite.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Optional;

@Controller
public class MedicineController {

    @Autowired
    private MedicineRepository medicineRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/medlist")
    public String listMedicines(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "") String search,
            Model model) {

        User user = userRepository.findByEmail(userDetails.getUsername()).orElse(null);
        Pageable pageable = PageRequest.of(page, 3, Sort.by("addedTime").descending()); // 3 per page
        Page<Medicine> medicines;

        if (search != null && !search.isEmpty()) {
            medicines = medicineRepository.searchByNameAndUser(search, user, pageable);
        } else {
            medicines = medicineRepository.findByUser(user, pageable);
        }

        model.addAttribute("medicines", medicines);
        model.addAttribute("search", search);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", medicines.getTotalPages());

        return "medlist";
    }

    @PostMapping("/addmed")
    public String addMedicine(@AuthenticationPrincipal UserDetails userDetails,
                              @RequestParam String name,
                              @RequestParam int stock,
                              Model model) {

        User user = userRepository.findByEmail(userDetails.getUsername()).orElse(null);

        long count = medicineRepository.countByUser(user);
        if (count >= 5) {
            model.addAttribute("error", "You can only add up to 5 medicines.");
            return "redirect:/medlist";
        }

        Medicine medicine = new Medicine();
        medicine.setName(name);
        medicine.setStock(stock);
        medicine.setAddedTime(LocalDateTime.now());
        medicine.setUser(user);

        medicineRepository.save(medicine);
        return "redirect:/medlist";
    }

    @PostMapping("/editmed/{id}")
    public String editMedicine(@PathVariable Long id,
                               @RequestParam String name,
                               @RequestParam int stock,
                               @AuthenticationPrincipal UserDetails userDetails) {

        Optional<Medicine> medOpt = medicineRepository.findById(id);
        if (medOpt.isPresent()) {
            Medicine medicine = medOpt.get();
            if (medicine.getUser().getEmail().equals(userDetails.getUsername())) {
                medicine.setName(name);
                medicine.setStock(stock);
                medicineRepository.save(medicine);
            }
        }
        return "redirect:/medlist";
    }

    @PostMapping("/deletemed/{id}")
    public String deleteMedicine(@PathVariable Long id,
                                 @AuthenticationPrincipal UserDetails userDetails) {

        Optional<Medicine> medOpt = medicineRepository.findById(id);
        if (medOpt.isPresent()) {
            Medicine medicine = medOpt.get();
            if (medicine.getUser().getEmail().equals(userDetails.getUsername())) {
                medicineRepository.delete(medicine);
            }
        }
        return "redirect:/medlist";
    }
}
