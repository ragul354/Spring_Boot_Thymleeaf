package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@org.springframework.stereotype.Controller
@RequestMapping("/doop")
public class Controller {
	@Autowired
	private Repository repo;
	
	public Controller(Repository repo) {
		this.repo=repo;
	}
	
	@PostMapping("/save")
	public String save(@ModelAttribute Data d) {
		if (d.getId()==null||d.getId().isEmpty()) {
			Long a = repo.findMaxId();
			Long b = (a==null)?1l:a+1;
			d.setId(String.format("%04d", b));
		}
		repo.save(d);
		return "redirect:/doop";
	}
	
	@GetMapping
	public String get(Model mod) {
		mod.addAttribute("create", new Data());
		mod.addAttribute("select", repo.findAll());
		return "doop";
	}
	
	@GetMapping("/edit/{id}")
	public String edit(@PathVariable String id, Model mod) {
		Data d = repo.findById(id).orElse(null);	
		mod.addAttribute("create", d);
		mod.addAttribute("select",repo.findAll());
		return "doop";
	}
	
	@GetMapping("/delete/{id}")
	public String delete(@PathVariable String id) {
		repo.deleteById(id);
		return "redirect:/doop";
	}
	
}
