package com.contravel.data;

public class ValueBean implements Comparable<ValueBean> {
	private Integer value = 0;
	
	public ValueBean() {
	}
	
	public ValueBean(Integer value) {
		this.value = value;
	}

	public Integer getValue() {
		return value;
	}

	public void setValue(Integer value) {
		this.value = value;
	}

	@Override
	public String toString() {
		return value+"";
	}

	public int compareTo(ValueBean o) {
		
		return value.compareTo(o.getValue());
	}

}
