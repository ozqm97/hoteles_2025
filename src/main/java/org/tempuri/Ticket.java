/**
 * Ticket.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class Ticket  implements java.io.Serializable {
    private float comission;

    private java.util.Calendar issueDate;

    private java.lang.String number;

    private java.lang.String secuence;

    private org.tempuri.TicketStatus status;

    private float tax;

    private org.tempuri.TaxList taxes;

    public Ticket() {
    }

    public Ticket(
           float comission,
           java.util.Calendar issueDate,
           java.lang.String number,
           java.lang.String secuence,
           org.tempuri.TicketStatus status,
           float tax,
           org.tempuri.TaxList taxes) {
           this.comission = comission;
           this.issueDate = issueDate;
           this.number = number;
           this.secuence = secuence;
           this.status = status;
           this.tax = tax;
           this.taxes = taxes;
    }


    /**
     * Gets the comission value for this Ticket.
     * 
     * @return comission
     */
    public float getComission() {
        return comission;
    }


    /**
     * Sets the comission value for this Ticket.
     * 
     * @param comission
     */
    public void setComission(float comission) {
        this.comission = comission;
    }


    /**
     * Gets the issueDate value for this Ticket.
     * 
     * @return issueDate
     */
    public java.util.Calendar getIssueDate() {
        return issueDate;
    }


    /**
     * Sets the issueDate value for this Ticket.
     * 
     * @param issueDate
     */
    public void setIssueDate(java.util.Calendar issueDate) {
        this.issueDate = issueDate;
    }


    /**
     * Gets the number value for this Ticket.
     * 
     * @return number
     */
    public java.lang.String getNumber() {
        return number;
    }


    /**
     * Sets the number value for this Ticket.
     * 
     * @param number
     */
    public void setNumber(java.lang.String number) {
        this.number = number;
    }


    /**
     * Gets the secuence value for this Ticket.
     * 
     * @return secuence
     */
    public java.lang.String getSecuence() {
        return secuence;
    }


    /**
     * Sets the secuence value for this Ticket.
     * 
     * @param secuence
     */
    public void setSecuence(java.lang.String secuence) {
        this.secuence = secuence;
    }


    /**
     * Gets the status value for this Ticket.
     * 
     * @return status
     */
    public org.tempuri.TicketStatus getStatus() {
        return status;
    }


    /**
     * Sets the status value for this Ticket.
     * 
     * @param status
     */
    public void setStatus(org.tempuri.TicketStatus status) {
        this.status = status;
    }


    /**
     * Gets the tax value for this Ticket.
     * 
     * @return tax
     */
    public float getTax() {
        return tax;
    }


    /**
     * Sets the tax value for this Ticket.
     * 
     * @param tax
     */
    public void setTax(float tax) {
        this.tax = tax;
    }


    /**
     * Gets the taxes value for this Ticket.
     * 
     * @return taxes
     */
    public org.tempuri.TaxList getTaxes() {
        return taxes;
    }


    /**
     * Sets the taxes value for this Ticket.
     * 
     * @param taxes
     */
    public void setTaxes(org.tempuri.TaxList taxes) {
        this.taxes = taxes;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Ticket)) return false;
        Ticket other = (Ticket) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.comission == other.getComission() &&
            ((this.issueDate==null && other.getIssueDate()==null) || 
             (this.issueDate!=null &&
              this.issueDate.equals(other.getIssueDate()))) &&
            ((this.number==null && other.getNumber()==null) || 
             (this.number!=null &&
              this.number.equals(other.getNumber()))) &&
            ((this.secuence==null && other.getSecuence()==null) || 
             (this.secuence!=null &&
              this.secuence.equals(other.getSecuence()))) &&
            ((this.status==null && other.getStatus()==null) || 
             (this.status!=null &&
              this.status.equals(other.getStatus()))) &&
            this.tax == other.getTax() &&
            ((this.taxes==null && other.getTaxes()==null) || 
             (this.taxes!=null &&
              this.taxes.equals(other.getTaxes())));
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
        _hashCode += new Float(getComission()).hashCode();
        if (getIssueDate() != null) {
            _hashCode += getIssueDate().hashCode();
        }
        if (getNumber() != null) {
            _hashCode += getNumber().hashCode();
        }
        if (getSecuence() != null) {
            _hashCode += getSecuence().hashCode();
        }
        if (getStatus() != null) {
            _hashCode += getStatus().hashCode();
        }
        _hashCode += new Float(getTax()).hashCode();
        if (getTaxes() != null) {
            _hashCode += getTaxes().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Ticket.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Ticket"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("comission");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Comission"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("issueDate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "IssueDate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("number");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Number"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("secuence");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Secuence"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("status");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Status"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "TicketStatus"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("tax");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Tax"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("taxes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Taxes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "TaxList"));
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
