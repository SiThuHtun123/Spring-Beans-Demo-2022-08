package com.jdc.beans.di;

import java.time.DayOfWeek;
import java.util.List;

public class ListHolder {
	
	private List<DayOfWeek> weekEnds;

	public ListHolder(List<DayOfWeek> weekEnds) {
		super();
		this.weekEnds = weekEnds;
	}
	
	public List<DayOfWeek> getWeekEnds() {
		return weekEnds;
	}

}
