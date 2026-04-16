/**
 * BookingTraveler.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class BookingTraveler  extends org.tempuri.Person  implements java.io.Serializable {
    private org.tempuri.NewAccount account;

    private org.tempuri.Billing billing;

    private java.lang.String email;

    private org.tempuri.TravelerSession session;

    private java.lang.String specialRequest;

    private org.tempuri.Telephone[] telephones;

    private int id;  // attribute

    public BookingTraveler() {
    }

    public BookingTraveler(
           int age,
           java.lang.String gender,
           java.lang.String lastName,
           java.lang.String name,
           org.tempuri.DateParts birthday,
           int id,
           org.tempuri.NewAccount account,
           org.tempuri.Billing billing,
           java.lang.String email,
           org.tempuri.TravelerSession session,
           java.lang.String specialRequest,
           org.tempuri.Telephone[] telephones) {
        super(
        	
            age,
            gender,
            lastName,
            name,
            birthday);
        this.id = id;
        this.account = account;
        this.billing = billing;
        this.email = email;
        this.session = session;
        this.specialRequest = specialRequest;
        this.telephones = telephones;
    }


    /**
     * Gets the account value for this BookingTraveler.
     * 
     * @return account
     */
    public org.tempuri.NewAccount getAccount() {
        return account;
    }


    /**
     * Sets the account value for this BookingTraveler.
     * 
     * @param account
     */
    public void setAccount(org.tempuri.NewAccount account) {
        this.account = account;
    }


    /**
     * Gets the billing value for this BookingTraveler.
     * 
     * @return billing
     */
    public org.tempuri.Billing getBilling() {
        return billing;
    }


    /**
     * Sets the billing value for this BookingTraveler.
     * 
     * @param billing
     */
    public void setBilling(org.tempuri.Billing billing) {
        this.billing = billing;
    }


    /**
     * Gets the email value for this BookingTraveler.
     * 
     * @return email
     */
    public java.lang.String getEmail() {
        return email;
    }


    /**
     * Sets the email value for this BookingTraveler.
     * 
     * @param email
     */
    public void setEmail(java.lang.String email) {
        this.email = email;
    }


    /**
     * Gets the session value for this BookingTraveler.
     * 
     * @return session
     */
    public org.tempuri.TravelerSession getSession() {
        return session;
    }


    /**
     * Sets the session value for this BookingTraveler.
     * 
     * @param session
     */
    public void setSession(org.tempuri.TravelerSession session) {
        this.session = session;
    }


    /**
     * Gets the specialRequest value for this BookingTraveler.
     * 
     * @return specialRequest
     */
    public java.lang.String getSpecialRequest() {
        return specialRequest;
    }


    /**
     * Sets the specialRequest value for this BookingTraveler.
     * 
     * @param specialRequest
     */
    public void setSpecialRequest(java.lang.String specialRequest) {
        this.specialRequest = specialRequest;
    }


    /**
     * Gets the telephones value for this BookingTraveler.
     * 
     * @return telephones
     */
    public org.tempuri.Telephone[] getTelephones() {
        return telephones;
    }


    /**
     * Sets the telephones value for this BookingTraveler.
     * 
     * @param telephones
     */
    public void setTelephones(org.tempuri.Telephone[] telephones) {
        this.telephones = telephones;
    }


    /**
     * Gets the id value for this BookingTraveler.
     * 
     * @return id
     */
    public int getId() {
        return id;
    }


    /**
     * Sets the id value for this BookingTraveler.
     * 
     * @param id
     */
    public void setId(int id) {
        this.id = id;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof BookingTraveler)) return false;
        BookingTraveler other = (BookingTraveler) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.account==null && other.getAccount()==null) || 
             (this.account!=null &&
              this.account.equals(other.getAccount()))) &&
            ((this.billing==null && other.getBilling()==null) || 
             (this.billing!=null &&
              this.billing.equals(other.getBilling()))) &&
            ((this.email==null && other.getEmail()==null) || 
             (this.email!=null &&
              this.email.equals(other.getEmail()))) &&
            ((this.session==null && other.getSession()==null) || 
             (this.session!=null &&
              this.session.equals(other.getSession()))) &&
            ((this.specialRequest==null && other.getSpecialRequest()==null) || 
             (this.specialRequest!=null &&
              this.specialRequest.equals(other.getSpecialRequest()))) &&
            ((this.telephones==null && other.getTelephones()==null) || 
             (this.telephones!=null &&
              java.util.Arrays.equals(this.telephones, other.getTelephones()))) &&
            this.id == other.getId();
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = super.hashCode();
        if (getAccount() != null) {
            _hashCode += getAccount().hashCode();
        }
        if (getBilling() != null) {
            _hashCode += getBilling().hashCode();
        }
        if (getEmail() != null) {
            _hashCode += getEmail().hashCode();
        }
        if (getSession() != null) {
            _hashCode += getSession().hashCode();
        }
        if (getSpecialRequest() != null) {
            _hashCode += getSpecialRequest().hashCode();
        }
        if (getTelephones() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getTelephones());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getTelephones(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        _hashCode += getId();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(BookingTraveler.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "BookingTraveler"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("id");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Id"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("account");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Account"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "NewAccount"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("billing");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Billing"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Billing"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("email");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Email"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("session");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Session"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "TravelerSession"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("specialRequest");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "SpecialRequest"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("telephones");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Telephones"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Telephone"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Telephone"));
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
