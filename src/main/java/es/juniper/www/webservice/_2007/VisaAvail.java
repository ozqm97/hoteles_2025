/**
 * VisaAvail.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class VisaAvail  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_VisaAvailabilityRQ visaAvailRQ;

    public VisaAvail() {
    }

    public VisaAvail(
           es.juniper.www.webservice._2007.JP_VisaAvailabilityRQ visaAvailRQ) {
           this.visaAvailRQ = visaAvailRQ;
    }


    /**
     * Gets the visaAvailRQ value for this VisaAvail.
     * 
     * @return visaAvailRQ
     */
    public es.juniper.www.webservice._2007.JP_VisaAvailabilityRQ getVisaAvailRQ() {
        return visaAvailRQ;
    }


    /**
     * Sets the visaAvailRQ value for this VisaAvail.
     * 
     * @param visaAvailRQ
     */
    public void setVisaAvailRQ(es.juniper.www.webservice._2007.JP_VisaAvailabilityRQ visaAvailRQ) {
        this.visaAvailRQ = visaAvailRQ;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof VisaAvail)) return false;
        VisaAvail other = (VisaAvail) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.visaAvailRQ==null && other.getVisaAvailRQ()==null) || 
             (this.visaAvailRQ!=null &&
              this.visaAvailRQ.equals(other.getVisaAvailRQ())));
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
        if (getVisaAvailRQ() != null) {
            _hashCode += getVisaAvailRQ().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(VisaAvail.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">VisaAvail"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("visaAvailRQ");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "VisaAvailRQ"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaAvailabilityRQ"));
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
