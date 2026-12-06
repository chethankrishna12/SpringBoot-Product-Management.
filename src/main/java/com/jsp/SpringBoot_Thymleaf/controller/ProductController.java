package com.jsp.SpringBoot_Thymleaf.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.jsp.SpringBoot_Thymleaf.entity.Product;
import com.jsp.SpringBoot_Thymleaf.service.ProductService;

@Controller
public class ProductController {

	@Autowired
	ProductService productservice;

	@GetMapping("/reg")
	public String reg(Model model) {
		Product product = new Product();
		model.addAttribute("p", product);
		return "reg.html";
	}

	@PostMapping("/save")
	public String save(@Valid @ModelAttribute("p") Product product, BindingResult result) {

		if (result.hasErrors()) {
			return "reg.html";
		}

		productservice.save(product);
		return "redirect:/find";
	}

	@GetMapping("/find")
	public String findAll(@RequestParam(required = false) String name, @RequestParam(required = false) String category,
			Model model) {

		List<Product> products;

		if (name != null && !name.isBlank()) {
			products = productservice.searchByName(name);
		} else if (category != null && !category.isBlank()) {
			products = productservice.findByCategory(category);
		} else {
			products = productservice.findAll();
		}

		model.addAttribute("prod", products);

		return "display.html";
	}

	@GetMapping("/edit/{id}")
	public String edit(@PathVariable int id, Model m) {
		Product product = productservice.findById(id);
		m.addAttribute("p", product);
		return "edit.html";
	}

	@PostMapping("/update")
	public String update(@Valid @ModelAttribute("p") Product product, BindingResult result) {

		if (result.hasErrors()) {
			return "edit.html";
		}

		productservice.save(product);
		return "redirect:/find";
	}

	@GetMapping("/delete/{id}")
	public String delete(@PathVariable int id) {
		productservice.deleteById(id);
		return "redirect:/find";
	}

}
