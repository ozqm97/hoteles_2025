/**
 * JP_FinalCustomerStaticData.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_FinalCustomerStaticData  implements java.io.Serializable {
    private int code;

    private es.juniper.www.webservice._2007.JP_FinalCustomerRelatedAgency relatedAgency;

    private java.lang.String name;

    private java.lang.String surname;

    private es.juniper.www.webservice._2007.JP_FinalCustomerContactStaticData contactData;

    private es.juniper.www.webservice._2007.JP_FinalCustomerAddressStaticData addressData;

    private es.juniper.www.webservice._2007.JP_Document document;

    private es.juniper.www.webservice._2007.JP_Loyalty loyalty;

    private java.lang.String url;  // attribute

    private java.util.Calendar timeStamp;  // attribute

    private java.lang.String intCode;  // attribute

    public JP_FinalCustomerStaticData() {
    }

    public JP_FinalCustomerStaticData(
           int code,
           es.juniper.www.webservice._2007.JP_FinalCustomerRelatedAgency relatedAgency,
           java.lang.String name,
           java.lang.String surname,
           es.juniper.www.webservice._2007.JP_FinalCustomerContactStaticData contactData,
           es.juniper.www.webservice._2007.JP_FinalCustomerAddressStaticData addressData,
           es.juniper.www.webservice._2007.JP_Document document,
           es.juniper.www.webservice._2007.JP_Loyalty loyalty,
           java.lang.String url,
           java.util.Calendar timeStamp,
           java.lang.String intCode) {
           this.code = code;
           this.relatedAgency = relatedAgency;
           this.name = name;
           this.surname = surname;
           this.contactData = contactData;
           this.addressData = addressData;
           this.document = document;
           this.loyalty = loyalty;
           this.url = url;
           this.timeStamp = timeStamp;
           this.intCode = intCode;
    }


    /**
     * Gets the code value for this JP_FinalCustomerStaticData.
     * 
     * @return code
     */
    public int getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_FinalCustomerStaticData.
     * 
     * @param code
     */
    public void setCode(int code) {
        this.code = code;
    }


    /**
     * Gets the relatedAgency value for this JP_FinalCustomerStaticData.
     * 
     * @return relatedAgency
     */
    public es.juniper.www.webservice._2007.JP_FinalCustomerRelatedAgency getRelatedAgency() {
        return relatedAgency;
    }


    /**
     * Sets the relatedAgency value for this JP_FinalCustomerStaticData.
     * 
     * @param relatedAgency
     */
    public void setRelatedAgency(es.juniper.www.webservice._2007.JP_FinalCustomerRelatedAgency relatedAgency) {
        this.relatedAgency = relatedAgency;
    }


    /**
     * Gets the name value for this JP_FinalCustomerStaticData.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JP_FinalCustomerStaticData.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the surname value for this JP_FinalCustomerStaticData.
     * 
     * @return surname
     */
    public java.lang.String getSurname() {
        return surname;
    }


    /**
     * Sets the surname value for this JP_FinalCustomerStaticData.
     * 
     * @param surname
     */
    public void setSurname(java.lang.String surname) {
        this.surname = surname;
    }


    /**
     * Gets the contactData value for this JP_FinalCustomerStaticData.
     * 
     * @return contactData
     */
    public es.juniper.www.webservice._2007.JP_FinalCustomerContactStaticData getContactData() {
        return contactData;
    }


    /**
     * Sets the contactData value for this JP_FinalCustomerStaticData.
     * 
     * @param contactData
     */
    public void setContactData(es.juniper.www.webservice._2007.JP_FinalCustomerContactStaticData contactData) {
        this.contactData = contactData;
    }


    /**
     * Gets the addressData value for this JP_FinalCustomerStaticData.
     * 
     * @return addressData
     */
    public es.juniper.www.webservice._2007.JP_FinalCustomerAddressStaticData getAddressData() {
        return addressData;
    }


    /**
     * Sets the addressData value for this JP_FinalCustomerStaticData.
     * 
     * @param addressData
     */
    public void setAddressData(es.juniper.www.webservice._2007.JP_FinalCustomerAddressStaticData addressData) {
        this.addressData = addressData;
    }


    /**
     * Gets the document value for this JP_FinalCustomerStaticData.
     * 
     * @return document
     */
    public es.juniper.www.webservice._2007.JP_Document getDocument() {
        return document;
    }


    /**
     * Sets the document value for this JP_FinalCustomerStaticData.
     * 
     * @param document
     */
    public void setDocument(es.juniper.www.webservice._2007.JP_Document document) {
        this.document = document;
    }


    /**
     * Gets the loyalty value for this JP_FinalCustomerStaticData.
     * 
     * @return loyalty
     */
    public es.juniper.www.webservice._2007.JP_Loyalty getLoyalty() {
        return loyalty;
    }


    /**
     * Sets the loyalty value for this JP_FinalCustomerStaticData.
     * 
     * @param loyalty
     */
    public void setLoyalty(es.juniper.www.webservice._2007.JP_Loyalty loyalty) {
        this.loyalty = loyalty;
    }


    /**
     * Gets the url value for this JP_FinalCustomerStaticData.
     * 
     * @return url
     */
    public java.lang.String getUrl() {
        return url;
    }


    /**
     * Sets the url value for this JP_FinalCustomerStaticData.
     * 
     * @param url
     */
    public void setUrl(java.lang.String url) {
        this.url = url;
    }


    /**
     * Gets the timeStamp value for this JP_FinalCustomerStaticData.
     * 
     * @return timeStamp
     */
    public java.util.Calendar getTimeStamp() {
        return timeStamp;
    }


    /**
     * Sets the timeStamp value for this JP_FinalCustomerStaticData.
     * 
     * @param timeStamp
     */
    public void setTimeStamp(java.util.Calendar timeStamp) {
        this.timeStamp = timeStamp;
    }


    /**
     * Gets the intCode value for this JP_FinalCustomerStaticData.
     * 
     * @return intCode
     */
    public java.lang.String getIntCode() {
        return intCode;
    }


    /**
     * Sets the intCode value for this JP_FinalCustomerStaticData.
     * 
     * @param intCode
     */
    public void setIntCode(java.lang.String intCode) {
        this.intCode = intCode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_FinalCustomerStaticData)) return false;
        JP_FinalCustomerStaticData other = (JP_FinalCustomerStaticData) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.code == other.getCode() &&
            ((this.relatedAgency==null && other.getRelatedAgency()==null) || 
             (this.relatedAgency!=null &&
              this.relatedAgency.equals(other.getRelatedAgency()))) &&
            ((this.name==null && other.getName()==null) || 
             (this.name!=null &&
              this.name.equals(other.getName()))) &&
            ((this.surname==null && other.getSurname()==null) || 
             (this.surname!=null &&
              this.surname.equals(other.getSurname()))) &&
            ((this.contactData==null && other.getContactData()==null) || 
             (this.contactData!=null &&
              this.contactData.equals(other.getContactData()))) &&
            ((this.addressData==null && other.getAddressData()==null) || 
             (this.addressData!=null &&
              this.addressData.equals(other.getAddressData()))) &&
            ((this.document==null && other.getDocument()==null) || 
             (this.document!=null &&
              this.document.equals(other.getDocument()))) &&
            ((this.loyalty==null && other.getLoyalty()==null) || 
             (this.loyalty!=null &&
              this.loyalty.equals(other.getLoyalty()))) &&
            ((this.url==null && other.getUrl()==null) || 
             (this.url!=null &&
              this.url.equals(other.getUrl()))) &&
            ((this.timeStamp==null && other.getTimeStamp()==null) || 
             (this.timeStamp!=null &&
              this.timeStamp.equals(other.getTimeStamp()))) &&
            ((this.intCode==null && other.getIntCode()==null) || 
             (this.intCode!=null &&
              this.intCode.equals(other.getIntCode())));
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
        _hashCode += getCode();
        if (getRelatedAgency() != null) {
            _hashCode += getRelatedAgency().hashCode();
        }
        if (getName() != null) {
            _hashCode += getName().hashCode();
        }
        if (getSurname() != null) {
            _hashCode += getSurname().hashCode();
        }
        if (getContactData() != null) {
            _hashCode += getContactData().hashCode();
        }
        if (getAddressData() != null) {
            _hashCode += getAddressData().hashCode();
        }
        if (getDocument() != null) {
            _hashCode += getDocument().hashCode();
        }
        if (getLoyalty() != null) {
            _hashCode += getLoyalty().hashCode();
        }
        if (getUrl() != null) {
            _hashCode += getUrl().hashCode();
        }
        if (getTimeStamp() != null) {
            _hashCode += getTimeStamp().hashCode();
        }
        if (getIntCode() != null) {
            _hashCode += getIntCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_FinalCustomerStaticData.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FinalCustomerStaticData"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("url");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Url"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("timeStamp");
        attrField.setXmlName(new javax.xml.namespace.QName("", "TimeStamp"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("intCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "IntCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("code");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Code"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("relatedAgency");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RelatedAgency"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FinalCustomerRelatedAgency"));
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
        elemField.setFieldName("contactData");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ContactData"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FinalCustomerContactStaticData"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addressData");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AddressData"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FinalCustomerAddressStaticData"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("document");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Document"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Document"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("loyalty");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Loyalty"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Loyalty"));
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
