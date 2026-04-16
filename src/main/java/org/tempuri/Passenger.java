/**
 * Passenger.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class Passenger  extends org.tempuri.Person  implements java.io.Serializable {
    private org.tempuri.FrecuentTravelerProgram frequentFlyerProgram;

    private org.tempuri.NaturalPerson naturalPerson;

    private org.tempuri.Ticket ticket;

    private java.lang.String id;  // attribute

    private java.lang.String specialServices;  // attribute

    private org.tempuri.PassengerType type;  // attribute

    public Passenger() {
    }

    public Passenger(
           int age,
           java.lang.String gender,
           java.lang.String lastName,
           java.lang.String name,
           org.tempuri.DateParts birthday,
           java.lang.String id,
           java.lang.String specialServices,
           org.tempuri.PassengerType type,
           org.tempuri.FrecuentTravelerProgram frequentFlyerProgram,
           org.tempuri.NaturalPerson naturalPerson,
           org.tempuri.Ticket ticket) {
        super(
            age,
            gender,
            lastName,
            name,
            birthday);
        this.id = id;
        this.specialServices = specialServices;
        this.type = type;
        this.frequentFlyerProgram = frequentFlyerProgram;
        this.naturalPerson = naturalPerson;
        this.ticket = ticket;
    }


    /**
     * Gets the frequentFlyerProgram value for this Passenger.
     * 
     * @return frequentFlyerProgram
     */
    public org.tempuri.FrecuentTravelerProgram getFrequentFlyerProgram() {
        return frequentFlyerProgram;
    }


    /**
     * Sets the frequentFlyerProgram value for this Passenger.
     * 
     * @param frequentFlyerProgram
     */
    public void setFrequentFlyerProgram(org.tempuri.FrecuentTravelerProgram frequentFlyerProgram) {
        this.frequentFlyerProgram = frequentFlyerProgram;
    }


    /**
     * Gets the naturalPerson value for this Passenger.
     * 
     * @return naturalPerson
     */
    public org.tempuri.NaturalPerson getNaturalPerson() {
        return naturalPerson;
    }


    /**
     * Sets the naturalPerson value for this Passenger.
     * 
     * @param naturalPerson
     */
    public void setNaturalPerson(org.tempuri.NaturalPerson naturalPerson) {
        this.naturalPerson = naturalPerson;
    }


    /**
     * Gets the ticket value for this Passenger.
     * 
     * @return ticket
     */
    public org.tempuri.Ticket getTicket() {
        return ticket;
    }


    /**
     * Sets the ticket value for this Passenger.
     * 
     * @param ticket
     */
    public void setTicket(org.tempuri.Ticket ticket) {
        this.ticket = ticket;
    }


    /**
     * Gets the id value for this Passenger.
     * 
     * @return id
     */
    public java.lang.String getId() {
        return id;
    }


    /**
     * Sets the id value for this Passenger.
     * 
     * @param id
     */
    public void setId(java.lang.String id) {
        this.id = id;
    }


    /**
     * Gets the specialServices value for this Passenger.
     * 
     * @return specialServices
     */
    public java.lang.String getSpecialServices() {
        return specialServices;
    }


    /**
     * Sets the specialServices value for this Passenger.
     * 
     * @param specialServices
     */
    public void setSpecialServices(java.lang.String specialServices) {
        this.specialServices = specialServices;
    }


    /**
     * Gets the type value for this Passenger.
     * 
     * @return type
     */
    public org.tempuri.PassengerType getType() {
        return type;
    }


    /**
     * Sets the type value for this Passenger.
     * 
     * @param type
     */
    public void setType(org.tempuri.PassengerType type) {
        this.type = type;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Passenger)) return false;
        Passenger other = (Passenger) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.frequentFlyerProgram==null && other.getFrequentFlyerProgram()==null) || 
             (this.frequentFlyerProgram!=null &&
              this.frequentFlyerProgram.equals(other.getFrequentFlyerProgram()))) &&
            ((this.naturalPerson==null && other.getNaturalPerson()==null) || 
             (this.naturalPerson!=null &&
              this.naturalPerson.equals(other.getNaturalPerson()))) &&
            ((this.ticket==null && other.getTicket()==null) || 
             (this.ticket!=null &&
              this.ticket.equals(other.getTicket()))) &&
            ((this.id==null && other.getId()==null) || 
             (this.id!=null &&
              this.id.equals(other.getId()))) &&
            ((this.specialServices==null && other.getSpecialServices()==null) || 
             (this.specialServices!=null &&
              this.specialServices.equals(other.getSpecialServices()))) &&
            ((this.type==null && other.getType()==null) || 
             (this.type!=null &&
              this.type.equals(other.getType())));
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
        if (getFrequentFlyerProgram() != null) {
            _hashCode += getFrequentFlyerProgram().hashCode();
        }
        if (getNaturalPerson() != null) {
            _hashCode += getNaturalPerson().hashCode();
        }
        if (getTicket() != null) {
            _hashCode += getTicket().hashCode();
        }
        if (getId() != null) {
            _hashCode += getId().hashCode();
        }
        if (getSpecialServices() != null) {
            _hashCode += getSpecialServices().hashCode();
        }
        if (getType() != null) {
            _hashCode += getType().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Passenger.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Passenger"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("id");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Id"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("specialServices");
        attrField.setXmlName(new javax.xml.namespace.QName("", "SpecialServices"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("type");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Type"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "PassengerType"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("frequentFlyerProgram");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "FrequentFlyerProgram"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "FrecuentTravelerProgram"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("naturalPerson");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "NaturalPerson"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "NaturalPerson"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ticket");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Ticket"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Ticket"));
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
