package org.springframework.samples.petclinic.food;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class FoodController {

	@GetMapping("/food")
	public String getFoodPage() {
		return "food/foodList";
	}

}
