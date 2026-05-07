package com.jdc.beans.di;

import java.util.Set;

public class SetHolder {
	
	private Set<Integer> numbers;
	
	public void setNumbers(Set<Integer> numbers) {
		this.numbers = numbers;
	}
	
	public Set<Integer> getNumbers() {
		return numbers;
	}
}
