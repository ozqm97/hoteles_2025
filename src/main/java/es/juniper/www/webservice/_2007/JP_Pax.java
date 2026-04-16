/**
 * JP_Pax.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_Pax  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_Document document;

    private es.juniper.www.webservice._2007.JP_PhoneNumber[] phoneNumbers;

    private java.lang.String cityOfBirth;

    private java.lang.String countryOfBirth;

    private es.juniper.www.webservice._2007.JP_BillingDataAFIP billingDataAFIP;

    private es.juniper.www.webservice._2007.JP_Card[] cards;

    private es.juniper.www.webservice._2007.JP_ResidentDiscount residentDiscount;

    private es.juniper.www.webservice._2007.JP_LargeFamilyDiscount largeFamilyDiscount;

    private java.lang.String ticketNumber;

    private byte[] imageData;

    private es.juniper.www.webservice._2007.JP_Attendant attendant;

    private java.lang.String title;

    private java.lang.String name;

    private java.lang.String surname;

    private java.lang.Integer age;

    private java.lang.String email;

    private java.util.Date bornDate;

    private java.lang.String address;

    private java.lang.String city;

    private java.lang.String country;

    private java.lang.String postalCode;

    private java.lang.String nationality;

    private int idPax;  // attribute

    private es.juniper.www.webservice._2007.JP_PaxGender gender;  // attribute

    public JP_Pax() {
    }

    public JP_Pax(
           es.juniper.www.webservice._2007.JP_Document document,
           es.juniper.www.webservice._2007.JP_PhoneNumber[] phoneNumbers,
           java.lang.String cityOfBirth,
           java.lang.String countryOfBirth,
           es.juniper.www.webservice._2007.JP_BillingDataAFIP billingDataAFIP,
           es.juniper.www.webservice._2007.JP_Card[] cards,
           es.juniper.www.webservice._2007.JP_ResidentDiscount residentDiscount,
           es.juniper.www.webservice._2007.JP_LargeFamilyDiscount largeFamilyDiscount,
           java.lang.String ticketNumber,
           byte[] imageData,
           es.juniper.www.webservice._2007.JP_Attendant attendant,
           java.lang.String title,
           java.lang.String name,
           java.lang.String surname,
           java.lang.Integer age,
           java.lang.String email,
           java.util.Date bornDate,
           java.lang.String address,
           java.lang.String city,
           java.lang.String country,
           java.lang.String postalCode,
           java.lang.String nationality,
           int idPax,
           es.juniper.www.webservice._2007.JP_PaxGender gender) {
           this.document = document;
           this.phoneNumbers = phoneNumbers;
           this.cityOfBirth = cityOfBirth;
           this.countryOfBirth = countryOfBirth;
           this.billingDataAFIP = billingDataAFIP;
           this.cards = cards;
           this.residentDiscount = residentDiscount;
           this.largeFamilyDiscount = largeFamilyDiscount;
           this.ticketNumber = ticketNumber;
           this.imageData = imageData;
           this.attendant = attendant;
           this.title = title;
           this.name = name;
           this.surname = surname;
           this.age = age;
           this.email = email;
           this.bornDate = bornDate;
           this.address = address;
           this.city = city;
           this.country = country;
           this.postalCode = postalCode;
           this.nationality = nationality;
           this.idPax = idPax;
           this.gender = gender;
    }


    /**
     * Gets the document value for this JP_Pax.
     * 
     * @return document
     */
    public es.juniper.www.webservice._2007.JP_Document getDocument() {
        return document;
    }


    /**
     * Sets the document value for this JP_Pax.
     * 
     * @param document
     */
    public void setDocument(es.juniper.www.webservice._2007.JP_Document document) {
        this.document = document;
    }


    /**
     * Gets the phoneNumbers value for this JP_Pax.
     * 
     * @return phoneNumbers
     */
    public es.juniper.www.webservice._2007.JP_PhoneNumber[] getPhoneNumbers() {
        return phoneNumbers;
    }


    /**
     * Sets the phoneNumbers value for this JP_Pax.
     * 
     * @param phoneNumbers
     */
    public void setPhoneNumbers(es.juniper.www.webservice._2007.JP_PhoneNumber[] phoneNumbers) {
        this.phoneNumbers = phoneNumbers;
    }


    /**
     * Gets the cityOfBirth value for this JP_Pax.
     * 
     * @return cityOfBirth
     */
    public java.lang.String getCityOfBirth() {
        return cityOfBirth;
    }


    /**
     * Sets the cityOfBirth value for this JP_Pax.
     * 
     * @param cityOfBirth
     */
    public void setCityOfBirth(java.lang.String cityOfBirth) {
        this.cityOfBirth = cityOfBirth;
    }


    /**
     * Gets the countryOfBirth value for this JP_Pax.
     * 
     * @return countryOfBirth
     */
    public java.lang.String getCountryOfBirth() {
        return countryOfBirth;
    }


    /**
     * Sets the countryOfBirth value for this JP_Pax.
     * 
     * @param countryOfBirth
     */
    public void setCountryOfBirth(java.lang.String countryOfBirth) {
        this.countryOfBirth = countryOfBirth;
    }


    /**
     * Gets the billingDataAFIP value for this JP_Pax.
     * 
     * @return billingDataAFIP
     */
    public es.juniper.www.webservice._2007.JP_BillingDataAFIP getBillingDataAFIP() {
        return billingDataAFIP;
    }


    /**
     * Sets the billingDataAFIP value for this JP_Pax.
     * 
     * @param billingDataAFIP
     */
    public void setBillingDataAFIP(es.juniper.www.webservice._2007.JP_BillingDataAFIP billingDataAFIP) {
        this.billingDataAFIP = billingDataAFIP;
    }


    /**
     * Gets the cards value for this JP_Pax.
     * 
     * @return cards
     */
    public es.juniper.www.webservice._2007.JP_Card[] getCards() {
        return cards;
    }


    /**
     * Sets the cards value for this JP_Pax.
     * 
     * @param cards
     */
    public void setCards(es.juniper.www.webservice._2007.JP_Card[] cards) {
        this.cards = cards;
    }


    /**
     * Gets the residentDiscount value for this JP_Pax.
     * 
     * @return residentDiscount
     */
    public es.juniper.www.webservice._2007.JP_ResidentDiscount getResidentDiscount() {
        return residentDiscount;
    }


    /**
     * Sets the residentDiscount value for this JP_Pax.
     * 
     * @param residentDiscount
     */
    public void setResidentDiscount(es.juniper.www.webservice._2007.JP_ResidentDiscount residentDiscount) {
        this.residentDiscount = residentDiscount;
    }


    /**
     * Gets the largeFamilyDiscount value for this JP_Pax.
     * 
     * @return largeFamilyDiscount
     */
    public es.juniper.www.webservice._2007.JP_LargeFamilyDiscount getLargeFamilyDiscount() {
        return largeFamilyDiscount;
    }


    /**
     * Sets the largeFamilyDiscount value for this JP_Pax.
     * 
     * @param largeFamilyDiscount
     */
    public void setLargeFamilyDiscount(es.juniper.www.webservice._2007.JP_LargeFamilyDiscount largeFamilyDiscount) {
        this.largeFamilyDiscount = largeFamilyDiscount;
    }


    /**
     * Gets the ticketNumber value for this JP_Pax.
     * 
     * @return ticketNumber
     */
    public java.lang.String getTicketNumber() {
        return ticketNumber;
    }


    /**
     * Sets the ticketNumber value for this JP_Pax.
     * 
     * @param ticketNumber
     */
    public void setTicketNumber(java.lang.String ticketNumber) {
        this.ticketNumber = ticketNumber;
    }


    /**
     * Gets the imageData value for this JP_Pax.
     * 
     * @return imageData
     */
    public byte[] getImageData() {
        return imageData;
    }


    /**
     * Sets the imageData value for this JP_Pax.
     * 
     * @param imageData
     */
    public void setImageData(byte[] imageData) {
        this.imageData = imageData;
    }


    /**
     * Gets the attendant value for this JP_Pax.
     * 
     * @return attendant
     */
    public es.juniper.www.webservice._2007.JP_Attendant getAttendant() {
        return attendant;
    }


    /**
     * Sets the attendant value for this JP_Pax.
     * 
     * @param attendant
     */
    public void setAttendant(es.juniper.www.webservice._2007.JP_Attendant attendant) {
        this.attendant = attendant;
    }


    /**
     * Gets the title value for this JP_Pax.
     * 
     * @return title
     */
    public java.lang.String getTitle() {
        return title;
    }


    /**
     * Sets the title value for this JP_Pax.
     * 
     * @param title
     */
    public void setTitle(java.lang.String title) {
        this.title = title;
    }


    /**
     * Gets the name value for this JP_Pax.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JP_Pax.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the surname value for this JP_Pax.
     * 
     * @return surname
     */
    public java.lang.String getSurname() {
        return surname;
    }


    /**
     * Sets the surname value for this JP_Pax.
     * 
     * @param surname
     */
    public void setSurname(java.lang.String surname) {
        this.surname = surname;
    }


    /**
     * Gets the age value for this JP_Pax.
     * 
     * @return age
     */
    public java.lang.Integer getAge() {
        return age;
    }


    /**
     * Sets the age value for this JP_Pax.
     * 
     * @param age
     */
    public void setAge(java.lang.Integer age) {
        this.age = age;
    }


    /**
     * Gets the email value for this JP_Pax.
     * 
     * @return email
     */
    public java.lang.String getEmail() {
        return email;
    }


    /**
     * Sets the email value for this JP_Pax.
     * 
     * @param email
     */
    public void setEmail(java.lang.String email) {
        this.email = email;
    }


    /**
     * Gets the bornDate value for this JP_Pax.
     * 
     * @return bornDate
     */
    public java.util.Date getBornDate() {
        return bornDate;
    }


    /**
     * Sets the bornDate value for this JP_Pax.
     * 
     * @param bornDate
     */
    public void setBornDate(java.util.Date bornDate) {
        this.bornDate = bornDate;
    }


    /**
     * Gets the address value for this JP_Pax.
     * 
     * @return address
     */
    public java.lang.String getAddress() {
        return address;
    }


    /**
     * Sets the address value for this JP_Pax.
     * 
     * @param address
     */
    public void setAddress(java.lang.String address) {
        this.address = address;
    }


    /**
     * Gets the city value for this JP_Pax.
     * 
     * @return city
     */
    public java.lang.String getCity() {
        return city;
    }


    /**
     * Sets the city value for this JP_Pax.
     * 
     * @param city
     */
    public void setCity(java.lang.String city) {
        this.city = city;
    }


    /**
     * Gets the country value for this JP_Pax.
     * 
     * @return country
     */
    public java.lang.String getCountry() {
        return country;
    }


    /**
     * Sets the country value for this JP_Pax.
     * 
     * @param country
     */
    public void setCountry(java.lang.String country) {
        this.country = country;
    }


    /**
     * Gets the postalCode value for this JP_Pax.
     * 
     * @return postalCode
     */
    public java.lang.String getPostalCode() {
        return postalCode;
    }


    /**
     * Sets the postalCode value for this JP_Pax.
     * 
     * @param postalCode
     */
    public void setPostalCode(java.lang.String postalCode) {
        this.postalCode = postalCode;
    }


    /**
     * Gets the nationality value for this JP_Pax.
     * 
     * @return nationality
     */
    public java.lang.String getNationality() {
        return nationality;
    }


    /**
     * Sets the nationality value for this JP_Pax.
     * 
     * @param nationality
     */
    public void setNationality(java.lang.String nationality) {
        this.nationality = nationality;
    }


    /**
     * Gets the idPax value for this JP_Pax.
     * 
     * @return idPax
     */
    public int getIdPax() {
        return idPax;
    }


    /**
     * Sets the idPax value for this JP_Pax.
     * 
     * @param idPax
     */
    public void setIdPax(int idPax) {
        this.idPax = idPax;
    }


    /**
     * Gets the gender value for this JP_Pax.
     * 
     * @return gender
     */
    public es.juniper.www.webservice._2007.JP_PaxGender getGender() {
        return gender;
    }


    /**
     * Sets the gender value for this JP_Pax.
     * 
     * @param gender
     */
    public void setGender(es.juniper.www.webservice._2007.JP_PaxGender gender) {
        this.gender = gender;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_Pax)) return false;
        JP_Pax other = (JP_Pax) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.document==null && other.getDocument()==null) || 
             (this.document!=null &&
              this.document.equals(other.getDocument()))) &&
            ((this.phoneNumbers==null && other.getPhoneNumbers()==null) || 
             (this.phoneNumbers!=null &&
              java.util.Arrays.equals(this.phoneNumbers, other.getPhoneNumbers()))) &&
            ((this.cityOfBirth==null && other.getCityOfBirth()==null) || 
             (this.cityOfBirth!=null &&
              this.cityOfBirth.equals(other.getCityOfBirth()))) &&
            ((this.countryOfBirth==null && other.getCountryOfBirth()==null) || 
             (this.countryOfBirth!=null &&
              this.countryOfBirth.equals(other.getCountryOfBirth()))) &&
            ((this.billingDataAFIP==null && other.getBillingDataAFIP()==null) || 
             (this.billingDataAFIP!=null &&
              this.billingDataAFIP.equals(other.getBillingDataAFIP()))) &&
            ((this.cards==null && other.getCards()==null) || 
             (this.cards!=null &&
              java.util.Arrays.equals(this.cards, other.getCards()))) &&
            ((this.residentDiscount==null && other.getResidentDiscount()==null) || 
             (this.residentDiscount!=null &&
              this.residentDiscount.equals(other.getResidentDiscount()))) &&
            ((this.largeFamilyDiscount==null && other.getLargeFamilyDiscount()==null) || 
             (this.largeFamilyDiscount!=null &&
              this.largeFamilyDiscount.equals(other.getLargeFamilyDiscount()))) &&
            ((this.ticketNumber==null && other.getTicketNumber()==null) || 
             (this.ticketNumber!=null &&
              this.ticketNumber.equals(other.getTicketNumber()))) &&
            ((this.imageData==null && other.getImageData()==null) || 
             (this.imageData!=null &&
              java.util.Arrays.equals(this.imageData, other.getImageData()))) &&
            ((this.attendant==null && other.getAttendant()==null) || 
             (this.attendant!=null &&
              this.attendant.equals(other.getAttendant()))) &&
            ((this.title==null && other.getTitle()==null) || 
             (this.title!=null &&
              this.title.equals(other.getTitle()))) &&
            ((this.name==null && other.getName()==null) || 
             (this.name!=null &&
              this.name.equals(other.getName()))) &&
            ((this.surname==null && other.getSurname()==null) || 
             (this.surname!=null &&
              this.surname.equals(other.getSurname()))) &&
            ((this.age==null && other.getAge()==null) || 
             (this.age!=null &&
              this.age.equals(other.getAge()))) &&
            ((this.email==null && other.getEmail()==null) || 
             (this.email!=null &&
              this.email.equals(other.getEmail()))) &&
            ((this.bornDate==null && other.getBornDate()==null) || 
             (this.bornDate!=null &&
              this.bornDate.equals(other.getBornDate()))) &&
            ((this.address==null && other.getAddress()==null) || 
             (this.address!=null &&
              this.address.equals(other.getAddress()))) &&
            ((this.city==null && other.getCity()==null) || 
             (this.city!=null &&
              this.city.equals(other.getCity()))) &&
            ((this.country==null && other.getCountry()==null) || 
             (this.country!=null &&
              this.country.equals(other.getCountry()))) &&
            ((this.postalCode==null && other.getPostalCode()==null) || 
             (this.postalCode!=null &&
              this.postalCode.equals(other.getPostalCode()))) &&
            ((this.nationality==null && other.getNationality()==null) || 
             (this.nationality!=null &&
              this.nationality.equals(other.getNationality()))) &&
            this.idPax == other.getIdPax() &&
            ((this.gender==null && other.getGender()==null) || 
             (this.gender!=null &&
              this.gender.equals(other.getGender())));
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = 1;
        if (getDocument() != null) {
            _hashCode += getDocument().hashCode();
        }
        if (getPhoneNumbers() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getPhoneNumbers());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getPhoneNumbers(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCityOfBirth() != null) {
            _hashCode += getCityOfBirth().hashCode();
        }
        if (getCountryOfBirth() != null) {
            _hashCode += getCountryOfBirth().hashCode();
        }
        if (getBillingDataAFIP() != null) {
            _hashCode += getBillingDataAFIP().hashCode();
        }
        if (getCards() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCards());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCards(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getResidentDiscount() != null) {
            _hashCode += getResidentDiscount().hashCode();
        }
        if (getLargeFamilyDiscount() != null) {
            _hashCode += getLargeFamilyDiscount().hashCode();
        }
        if (getTicketNumber() != null) {
            _hashCode += getTicketNumber().hashCode();
        }
        if (getImageData() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getImageData());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getImageData(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getAttendant() != null) {
            _hashCode += getAttendant().hashCode();
        }
        if (getTitle() != null) {
            _hashCode += getTitle().hashCode();
        }
        if (getName() != null) {
            _hashCode += getName().hashCode();
        }
        if (getSurname() != null) {
            _hashCode += getSurname().hashCode();
        }
        if (getAge() != null) {
            _hashCode += getAge().hashCode();
        }
        if (getEmail() != null) {
            _hashCode += getEmail().hashCode();
        }
        if (getBornDate() != null) {
            _hashCode += getBornDate().hashCode();
        }
        if (getAddress() != null) {
            _hashCode += getAddress().hashCode();
        }
        if (getCity() != null) {
            _hashCode += getCity().hashCode();
        }
        if (getCountry() != null) {
            _hashCode += getCountry().hashCode();
        }
        if (getPostalCode() != null) {
            _hashCode += getPostalCode().hashCode();
        }
        if (getNationality() != null) {
            _hashCode += getNationality().hashCode();
        }
        _hashCode += getIdPax();
        if (getGender() != null) {
            _hashCode += getGender().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_Pax.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Pax"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("idPax");
        attrField.setXmlName(new javax.xml.namespace.QName("", "IdPax"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("gender");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Gender"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_Pax>Gender"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("document");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Document"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Document"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("phoneNumbers");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PhoneNumbers"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PhoneNumber"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PhoneNumber"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cityOfBirth");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CityOfBirth"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("countryOfBirth");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CountryOfBirth"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("billingDataAFIP");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "BillingDataAFIP"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BillingDataAFIP"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cards");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Cards"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Card"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Card"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("residentDiscount");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ResidentDiscount"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ResidentDiscount"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("largeFamilyDiscount");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "LargeFamilyDiscount"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_LargeFamilyDiscount"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ticketNumber");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TicketNumber"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("imageData");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ImageData"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "base64Binary"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("attendant");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Attendant"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Attendant"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("title");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Title"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("name");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Name"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("surname");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Surname"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("age");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Age"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("email");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Email"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bornDate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "BornDate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("address");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Address"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("city");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "City"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("country");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Country"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("postalCode");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PostalCode"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("nationality");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Nationality"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
    }

    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

    /**
     * Get Custom Serializer
     */
    public static org.apache.axis.encoding.Serializer getSerializer(
           java.lang.String mechType, 
           java.lang.Class _javaType,  
           javax.xml.namespace.QName _xmlType) {
        return 
          new  org.apache.axis.encoding.ser.BeanSerializer(
            _javaType, _xmlType, typeDesc);
    }

    /**
     * Get Custom Deserializer
     */
    public static org.apache.axis.encoding.Deserializer getDeserializer(
           java.lang.String mechType, 
           java.lang.Class _javaType,  
           javax.xml.namespace.QName _xmlType) {
        return 
          new  org.apache.axis.encoding.ser.BeanDeserializer(
            _javaType, _xmlType, typeDesc);
    }

}
