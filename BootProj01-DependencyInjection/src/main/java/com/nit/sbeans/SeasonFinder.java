package com.nit.sbeans;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component("sf")
public class SeasonFinder {
	@Autowired//field injection
	private LocalDate date;//field

//b.metod
	public String findSeansonName() {
		// get current month of the year
		int month = date.getMonthValue();
		// find the season name
		if (month >= 3 && month <= 6) {
			return "Summer Season";

		} else if (month >= 7 && month <= 10) {
			return "Rainy Season";
		} else {
			return "Winter Season";
		}
	}
}
