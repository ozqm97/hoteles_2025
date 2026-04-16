/**
 * JPSOAP_DateIntervalsGroupsCheckInDates.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_DateIntervalsGroupsCheckInDates  extends es.juniper.www.webservice._2007.JPSOAP_DateIntervalsGroupsStayDates  implements java.io.Serializable {
    private boolean applyToCheckInAndOutToo;  // attribute

    public JPSOAP_DateIntervalsGroupsCheckInDates() {
    }

    public JPSOAP_DateIntervalsGroupsCheckInDates(
           es.juniper.www.webservice._2007.JPSOAP_DateIntervals[] param2,
           java.lang.String weekDays,
           boolean applyToCheckInAndOutToo) {
        super(
            param2,
            weekDays);
        this.applyToCheckInAndOutToo = applyToCheckInAndOutToo;
    }


    /**
     * Gets the applyToCheckInAndOutToo value for this JPSOAP_DateIntervalsGroupsCheckInDates.
     * 
     * @return applyToCheckInAndOutToo
     */
    public boolean isApplyToCheckInAndOutToo() {
        return applyToCheckInAndOutToo;
    }


    /**
     * Sets the applyToCheckInAndOutToo value for this JPSOAP_DateIntervalsGroupsCheckInDates.
     * 
     * @param applyToCheckInAndOutToo
     */
    public void setApplyToCheckInAndOutToo(boolean applyToCheckInAndOutToo) {
        this.applyToCheckInAndOutToo = applyToCheckInAndOutToo;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JPSOAP_DateIntervalsGroupsCheckInDates)) return false;
        JPSOAP_DateIntervalsGroupsCheckInDates other = (JPSOAP_DateIntervalsGroupsCheckInDates) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            this.applyToCheckInAndOutToo == other.isApplyToCheckInAndOutToo();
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
        _hashCode += (isApplyToCheckInAndOutToo() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JPSOAP_DateIntervalsGroupsCheckInDates.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_DateIntervalsGroupsCheckInDates"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("applyToCheckInAndOutToo");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ApplyToCheckInAndOutToo"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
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
