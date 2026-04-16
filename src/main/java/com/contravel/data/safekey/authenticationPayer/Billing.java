package com.contravel.data.safekey.authenticationPayer;

public class Billing {
	private Address address;
	
	public Address getAddress() {
		if(address == null) {
			address = new Address();
		}
			return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	@Override
	public String toString() {
		return "Billing [address=" + address + "]";
	}

	public class Address{
		private String country;
		private String street;
		private String street2;
		private String postcodeZip;
		private String stateProvinceCode;
		private String city;
		public String getCountry() {
			return country;
		}
		public void setCountry(String country) {
			this.country = country;
		}
		public String getStreet() {
			return street;
		}
		public void setStreet(String street) {
			this.street = street;
		}
		public String getStreet2() {
			return street2;
		}
		public void setStreet2(String street2) {
			this.street2 = street2;
		}
		public String getPostCodeZip() {
			return postcodeZip;
		}
		public void setPostCodeZip(String postCodeZip) {
			this.postcodeZip = postCodeZip;
		}
		public String getStateProvinceCode() {
			return stateProvinceCode;
		}
		public void setStateProvinceCode(String stateProvinceCode) {
			this.stateProvinceCode = stateProvinceCode;
		}
		public String getCity() {
			return city;
		}
		public void setCity(String city) {
			this.city = city;
		}
		@Override
		public String toString() {
			return "address [country=" + country + ", street=" + street + ", street2=" + street2 + ", postCodeZip="
					+ postcodeZip + ", stateProvinceCode=" + stateProvinceCode + ", city=" + city + "]";
		}
		
	}
}
