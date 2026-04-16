/**
 * JP_AgencyData.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_AgencyData  implements java.io.Serializable {
    private boolean referencedAgency;

    private int agencyCode;

    private java.lang.String agencyName;

    private java.lang.String agencyHandledBy;

    private java.lang.String agencyEmail;

    private java.lang.String agencyCommercialPhone;

    private java.lang.String agencyReference;

    private java.lang.String agencyFile;

    private java.lang.String securityKey;

    public JP_AgencyData() {
    }

    public JP_AgencyData(
           boolean referencedAgency,
           int agencyCode,
           java.lang.String agencyName,
           java.lang.String agencyHandledBy,
           java.lang.String agencyEmail,
           java.lang.String agencyCommercialPhone,
           java.lang.String agencyReference,
           java.lang.String agencyFile,
           java.lang.String securityKey) {
           this.referencedAgency = referencedAgency;
           this.agencyCode = agencyCode;
           this.agencyName = agencyName;
           this.agencyHandledBy = agencyHandledBy;
           this.agencyEmail = agencyEmail;
           this.agencyCommercialPhone = agencyCommercialPhone;
           this.agencyReference = agencyReference;
           this.agencyFile = agencyFile;
           this.securityKey = securityKey;
    }


    /**
     * Gets the referencedAgency value for this JP_AgencyData.
     * 
     * @return referencedAgency
     */
    public boolean isReferencedAgency() {
        return referencedAgency;
    }


    /**
     * Sets the referencedAgency value for this JP_AgencyData.
     * 
     * @param referencedAgency
     */
    public void setReferencedAgency(boolean referencedAgency) {
        this.referencedAgency = referencedAgency;
    }


    /**
     * Gets the agencyCode value for this JP_AgencyData.
     * 
     * @return agencyCode
     */
    public int getAgencyCode() {
        return agencyCode;
    }


    /**
     * Sets the agencyCode value for this JP_AgencyData.
     * 
     * @param agencyCode
     */
    public void setAgencyCode(int agencyCode) {
        this.agencyCode = agencyCode;
    }


    /**
     * Gets the agencyName value for this JP_AgencyData.
     * 
     * @return agencyName
     */
    public java.lang.String getAgencyName() {
        return agencyName;
    }


    /**
     * Sets the agencyName value for this JP_AgencyData.
     * 
     * @param agencyName
     */
    public void setAgencyName(java.lang.String agencyName) {
        this.agencyName = agencyName;
    }


    /**
     * Gets the agencyHandledBy value for this JP_AgencyData.
     * 
     * @return agencyHandledBy
     */
    public java.lang.String getAgencyHandledBy() {
        return agencyHandledBy;
    }


    /**
     * Sets the agencyHandledBy value for this JP_AgencyData.
     * 
     * @param agencyHandledBy
     */
    public void setAgencyHandledBy(java.lang.String agencyHandledBy) {
        this.agencyHandledBy = agencyHandledBy;
    }


    /**
     * Gets the agencyEmail value for this JP_AgencyData.
     * 
     * @return agencyEmail
     */
    public java.lang.String getAgencyEmail() {
        return agencyEmail;
    }


    /**
     * Sets the agencyEmail value for this JP_AgencyData.
     * 
     * @param agencyEmail
     */
    public void setAgencyEmail(java.lang.String agencyEmail) {
        this.agencyEmail = agencyEmail;
    }


    /**
     * Gets the agencyCommercialPhone value for this JP_AgencyData.
     * 
     * @return agencyCommercialPhone
     */
    public java.lang.String getAgencyCommercialPhone() {
        return agencyCommercialPhone;
    }


    /**
     * Sets the agencyCommercialPhone value for this JP_AgencyData.
     * 
     * @param agencyCommercialPhone
     */
    public void setAgencyCommercialPhone(java.lang.String agencyCommercialPhone) {
        this.agencyCommercialPhone = agencyCommercialPhone;
    }


    /**
     * Gets the agencyReference value for this JP_AgencyData.
     * 
     * @return agencyReference
     */
    public java.lang.String getAgencyReference() {
        return agencyReference;
    }


    /**
     * Sets the agencyReference value for this JP_AgencyData.
     * 
     * @param agencyReference
     */
    public void setAgencyReference(java.lang.String agencyReference) {
        this.agencyReference = agencyReference;
    }


    /**
     * Gets the agencyFile value for this JP_AgencyData.
     * 
     * @return agencyFile
     */
    public java.lang.String getAgencyFile() {
        return agencyFile;
    }


    /**
     * Sets the agencyFile value for this JP_AgencyData.
     * 
     * @param agencyFile
     */
    public void setAgencyFile(java.lang.String agencyFile) {
        this.agencyFile = agencyFile;
    }


    /**
     * Gets the securityKey value for this JP_AgencyData.
     * 
     * @return securityKey
     */
    public java.lang.String getSecurityKey() {
        return securityKey;
    }


    /**
     * Sets the securityKey value for this JP_AgencyData.
     * 
     * @param securityKey
     */
    public void setSecurityKey(java.lang.String securityKey) {
        this.securityKey = securityKey;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_AgencyData)) return false;
        JP_AgencyData other = (JP_AgencyData) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.referencedAgency == other.isReferencedAgency() &&
            this.agencyCode == other.getAgencyCode() &&
            ((this.agencyName==null && other.getAgencyName()==null) || 
             (this.agencyName!=null &&
              this.agencyName.equals(other.getAgencyName()))) &&
            ((this.agencyHandledBy==null && other.getAgencyHandledBy()==null) || 
             (this.agencyHandledBy!=null &&
              this.agencyHandledBy.equals(other.getAgencyHandledBy()))) &&
            ((this.agencyEmail==null && other.getAgencyEmail()==null) || 
             (this.agencyEmail!=null &&
              this.agencyEmail.equals(other.getAgencyEmail()))) &&
            ((this.agencyCommercialPhone==null && other.getAgencyCommercialPhone()==null) || 
             (this.agencyCommercialPhone!=null &&
              this.agencyCommercialPhone.equals(other.getAgencyCommercialPhone()))) &&
            ((this.agencyReference==null && other.getAgencyReference()==null) || 
             (this.agencyReference!=null &&
              this.agencyReference.equals(other.getAgencyReference()))) &&
            ((this.agencyFile==null && other.getAgencyFile()==null) || 
             (this.agencyFile!=null &&
              this.agencyFile.equals(other.getAgencyFile()))) &&
            ((this.securityKey==null && other.getSecurityKey()==null) || 
             (this.securityKey!=null &&
              this.securityKey.equals(other.getSecurityKey())));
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
        _hashCode += (isReferencedAgency() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += getAgencyCode();
        if (getAgencyName() != null) {
            _hashCode += getAgencyName().hashCode();
        }
        if (getAgencyHandledBy() != null) {
            _hashCode += getAgencyHandledBy().hashCode();
        }
        if (getAgencyEmail() != null) {
            _hashCode += getAgencyEmail().hashCode();
        }
        if (getAgencyCommercialPhone() != null) {
            _hashCode += getAgencyCommercialPhone().hashCode();
        }
        if (getAgencyReference() != null) {
            _hashCode += getAgencyReference().hashCode();
        }
        if (getAgencyFile() != null) {
            _hashCode += getAgencyFile().hashCode();
        }
        if (getSecurityKey() != null) {
            _hashCode += getSecurityKey().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_AgencyData.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AgencyData"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("referencedAgency");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ReferencedAgency"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("agencyCode");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AgencyCode"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("agencyName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AgencyName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("agencyHandledBy");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AgencyHandledBy"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("agencyEmail");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AgencyEmail"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("agencyCommercialPhone");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AgencyCommercialPhone"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("agencyReference");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AgencyReference"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("agencyFile");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AgencyFile"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("securityKey");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SecurityKey"));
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
