package com.contravel.globalizer.hotelbeds.hotels;

import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "image" })
public class Images {
	
	@XmlElement(required = true)
	protected List<Image> image;

	public List<Image> getImage() {
		if(image == null) {
			image = new ArrayList<Image>();
		}
		return image;
	}

	public void setImage(List<Image> image) {
		this.image = image;
	}

	@Override
	public String toString() {
		return "Images [image=" + image + "]";
	}
	
}
