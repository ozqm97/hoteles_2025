/**
 * JP_WarningDetails.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_WarningDetails  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_WarningDate[] dates;

    private java.lang.String[] destinationZones;

    private java.lang.String[] hotelCodes;

    private es.juniper.www.webservice._2007.JP_WarningDistribution[] distributions;

    public JP_WarningDetails() {
    }

    public JP_WarningDetails(
           es.juniper.www.webservice._2007.JP_WarningDate[] dates,
           java.lang.String[] destinationZones,
           java.lang.String[] hotelCodes,
           es.juniper.www.webservice._2007.JP_WarningDistribution[] distributions) {
           this.dates = dates;
           this.destinationZones = destinationZones;
           this.hotelCodes = hotelCodes;
           this.distributions = distributions;
    }


    /**
     * Gets the dates value for this JP_WarningDetails.
     * 
     * @return dates
     */
    public es.juniper.www.webservice._2007.JP_WarningDate[] getDates() {
        return dates;
    }


    /**
     * Sets the dates value for this JP_WarningDetails.
     * 
     * @param dates
     */
    public void setDates(es.juniper.www.webservice._2007.JP_WarningDate[] dates) {
        this.dates = dates;
    }


    /**
     * Gets the destinationZones value for this JP_WarningDetails.
     * 
     * @return destinationZones
     */
    public java.lang.String[] getDestinationZones() {
        return destinationZones;
    }


    /**
     * Sets the destinationZones value for this JP_WarningDetails.
     * 
     * @param destinationZones
     */
    public void setDestinationZones(java.lang.String[] destinationZones) {
        this.destinationZones = destinationZones;
    }


    /**
     * Gets the hotelCodes value for this JP_WarningDetails.
     * 
     * @return hotelCodes
     */
    public java.lang.String[] getHotelCodes() {
        return hotelCodes;
    }


    /**
     * Sets the hotelCodes value for this JP_WarningDetails.
     * 
     * @param hotelCodes
     */
    public void setHotelCodes(java.lang.String[] hotelCodes) {
        this.hotelCodes = hotelCodes;
    }


    /**
     * Gets the distributions value for this JP_WarningDetails.
     * 
     * @return distributions
     */
    public es.juniper.www.webservice._2007.JP_WarningDistribution[] getDistributions() {
        return distributions;
    }


    /**
     * Sets the distributions value for this JP_WarningDetails.
     * 
     * @param distributions
     */
    public void setDistributions(es.juniper.www.webservice._2007.JP_WarningDistribution[] distributions) {
        this.distributions = distributions;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_WarningDetails)) return false;
        JP_WarningDetails other = (JP_WarningDetails) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.dates==null && other.getDates()==null) || 
             (this.dates!=null &&
              java.util.Arrays.equals(this.dates, other.getDates()))) &&
            ((this.destinationZones==null && other.getDestinationZones()==null) || 
             (this.destinationZones!=null &&
              java.util.Arrays.equals(this.destinationZones, other.getDestinationZones()))) &&
            ((this.hotelCodes==null && other.getHotelCodes()==null) || 
             (this.hotelCodes!=null &&
              java.util.Arrays.equals(this.hotelCodes, other.getHotelCodes()))) &&
            ((this.distributions==null && other.getDistributions()==null) || 
             (this.distributions!=null &&
              java.util.Arrays.equals(this.distributions, other.getDistributions())));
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
        if (getDates() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getDates());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getDates(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getDestinationZones() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getDestinationZones());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getDestinationZones(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getHotelCodes() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getHotelCodes());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getHotelCodes(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getDistributions() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getDistributions());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getDistributions(), i);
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
        new org.apache.axis.description.TypeDesc(JP_WarningDetails.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_WarningDetails"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("dates");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Dates"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_WarningDate"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Date"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("destinationZones");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "DestinationZones"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "DestinationZone"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelCodes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelCodes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelCode"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("distributions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Distributions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_WarningDistribution"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Distribution"));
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
