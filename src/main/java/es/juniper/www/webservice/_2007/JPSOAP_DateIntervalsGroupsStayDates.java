/**
 * JPSOAP_DateIntervalsGroupsStayDates.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_DateIntervalsGroupsStayDates  implements java.io.Serializable {
    private java.lang.String weekDays;  // attribute

    private es.juniper.www.webservice._2007.JPSOAP_DateIntervals[] JPSOAP_DateIntervalsGroups;  // attribute

    public JPSOAP_DateIntervalsGroupsStayDates() {
    }

    public JPSOAP_DateIntervalsGroupsStayDates(
           es.juniper.www.webservice._2007.JPSOAP_DateIntervals[] param1,
           java.lang.String weekDays) {
        this.JPSOAP_DateIntervalsGroups = param1;
        this.weekDays = weekDays;
    }


    /**
     * Gets the weekDays value for this JPSOAP_DateIntervalsGroupsStayDates.
     * 
     * @return weekDays
     */
    public java.lang.String getWeekDays() {
        return weekDays;
    }


    /**
     * Sets the weekDays value for this JPSOAP_DateIntervalsGroupsStayDates.
     * 
     * @param weekDays
     */
    public void setWeekDays(java.lang.String weekDays) {
        this.weekDays = weekDays;
    }


    /**
     * Gets the JPSOAP_DateIntervalsGroups value for this JPSOAP_DateIntervalsGroupsStayDates.
     * 
     * @return JPSOAP_DateIntervalsGroups
     */
    public es.juniper.www.webservice._2007.JPSOAP_DateIntervals[] getJPSOAP_DateIntervalsGroups() {
        return JPSOAP_DateIntervalsGroups;
    }


    /**
     * Sets the JPSOAP_DateIntervalsGroups value for this JPSOAP_DateIntervalsGroupsStayDates.
     * 
     * @param JPSOAP_DateIntervalsGroups
     */
    public void setJPSOAP_DateIntervalsGroups(es.juniper.www.webservice._2007.JPSOAP_DateIntervals[] JPSOAP_DateIntervalsGroups) {
        this.JPSOAP_DateIntervalsGroups = JPSOAP_DateIntervalsGroups;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JPSOAP_DateIntervalsGroupsStayDates)) return false;
        JPSOAP_DateIntervalsGroupsStayDates other = (JPSOAP_DateIntervalsGroupsStayDates) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.weekDays==null && other.getWeekDays()==null) || 
             (this.weekDays!=null &&
              this.weekDays.equals(other.getWeekDays()))) &&
            ((this.JPSOAP_DateIntervalsGroups==null && other.getJPSOAP_DateIntervalsGroups()==null) || 
             (this.JPSOAP_DateIntervalsGroups!=null &&
              java.util.Arrays.equals(this.JPSOAP_DateIntervalsGroups, other.getJPSOAP_DateIntervalsGroups())));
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
        if (getWeekDays() != null) {
            _hashCode += getWeekDays().hashCode();
        }
        if (getJPSOAP_DateIntervalsGroups() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getJPSOAP_DateIntervalsGroups());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getJPSOAP_DateIntervalsGroups(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JPSOAP_DateIntervalsGroupsStayDates.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_DateIntervalsGroupsStayDates"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("weekDays");
        attrField.setXmlName(new javax.xml.namespace.QName("", "WeekDays"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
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
