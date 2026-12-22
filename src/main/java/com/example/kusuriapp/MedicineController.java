package com.example.kusuriapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class MedicineController {

    @Autowired
    private MedicineRepository medicineRepository;

    @GetMapping("/")
    public String List(Model model, @RequestParam(value = "keyword", required = false) String keyword) {
        if (keyword != null && ! keyword.equals("")) {
            model.addAttribute("medicines", medicineRepository.findByNameContaining(keyword));
        } else {
            model.addAttribute("medicines", medicineRepository.findAll());
        }
        return "list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("medicine", new Medicine());
        return "form";
    }

    @GetMapping("/search")
    public String search(@RequestParam(value = "keyword",required = false)String keyword,Model model) {
        List<Medicine> medicines;
        if (keyword == null || keyword.isEmpty()) {
            medicines = medicineRepository.findAll();
        } else {
            medicines = medicineRepository.findByNameContaining(keyword);
        }
        model.addAttribute("medicines",medicines);
        return "list";
    }

    @PostMapping("/create")
    public String createMedicine(@ModelAttribute Medicine medicine) {
        medicineRepository.save(medicine);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Medicine medicine = medicineRepository.findById(id).orElseThrow();
        model.addAttribute("medicine", medicine);
        return "form";
    }

    @PostMapping("/update/{id}")
    public String updateMedicine(@PathVariable Long id, @RequestParam(value ="taken",required = false) boolean taken, @ModelAttribute Medicine medicine) {
        Model model, RedirectAttributes;
        medicineRepository.save(medicine);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        medicineRepository.deleteById(id);
        return "redirect:/";
    }
}