package com.contravel.data.app;

import java.util.ArrayList;
import java.util.List;

import com.contravel.data.ValueBean;

public class InputRoom {

	private Integer adults;
	private Integer children;
	//private List<Integer> ages;
	private List<ValueBean> ages;
	private Integer numRooms;
	
	private boolean marked;
	
	public Integer getAdults() {
		return adults;
	}
	public void setAdults(Integer adults) {
		this.adults = adults;
	}
	public Integer getChildren() {
		return children;
	}
	public void setChildren(Integer children) {
		this.children = children;
	}
	public List<ValueBean> getAges() {
		if(ages == null){
			ages = new ArrayList<ValueBean>();
		}
		return ages;
	}
	public void setAges(List<ValueBean> ages) {
		this.ages = ages;
	}
	
	
	public Integer getNumRooms() {
		return numRooms;
	}
	public void setNumRooms(Integer numRooms) {
		this.numRooms = numRooms;
	}

	public boolean isMarked() {
		return marked;
	}
	public void setMarked(boolean marked) {
		this.marked = marked;
	}
	@Override
	public String toString() {
		return "InputRoom [adults=" + adults + ", children=" + children
				+ ", ages=" + ages + "]";
	}
}
