/**
 * JP_CruiseComponent.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_CruiseComponent  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_CruiseStation[] stations;

    private es.juniper.www.webservice._2007.JP_CruiseFlight[] flights;

    private es.juniper.www.webservice._2007.ComponentsType type;  // attribute

    private boolean mandatory;  // attribute

    public JP_CruiseComponent() {
    }

    public JP_CruiseComponent(
           es.juniper.www.webservice._2007.JP_CruiseStation[] stations,
           es.juniper.www.webservice._2007.JP_CruiseFlight[] flights,
           es.juniper.www.webservice._2007.ComponentsType type,
           boolean mandatory) {
           this.stations = stations;
           this.flights = flights;
           this.type = type;
           this.mandatory = mandatory;
    }


    /**
     * Gets the stations value for this JP_CruiseComponent.
     * 
     * @return stations
     */
    public es.juniper.www.webservice._2007.JP_CruiseStation[] getStations() {
        return stations;
    }


    /**
     * Sets the stations value for this JP_CruiseComponent.
     * 
     * @param stations
     */
    public void setStations(es.juniper.www.webservice._2007.JP_CruiseStation[] stations) {
        this.stations = stations;
    }


    /**
     * Gets the flights value for this JP_CruiseComponent.
     * 
     * @return flights
     */
    public es.juniper.www.webservice._2007.JP_CruiseFlight[] getFlights() {
        return flights;
    }


    /**
     * Sets the flights value for this JP_CruiseComponent.
     * 
     * @param flights
     */
    public void setFlights(es.juniper.www.webservice._2007.JP_CruiseFlight[] flights) {
        this.flights = flights;
    }


    /**
     * Gets the type value for this JP_CruiseComponent.
     * 
     * @return type
     */
    public es.juniper.www.webservice._2007.ComponentsType getType() {
        return type;
    }


    /**
     * Sets the type value for this JP_CruiseComponent.
     * 
     * @param type
     */
    public void setType(es.juniper.www.webservice._2007.ComponentsType type) {
        this.type = type;
    }


    /**
     * Gets the mandatory value for this JP_CruiseComponent.
     * 
     * @return mandatory
     */
    public boolean isMandatory() {
        return mandatory;
    }


    /**
     * Sets the mandatory value for this JP_CruiseComponent.
     * 
     * @param mandatory
     */
    public void setMandatory(boolean mandatory) {
        this.mandatory = mandatory;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_CruiseComponent)) return false;
        JP_CruiseComponent other = (JP_CruiseComponent) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.stations==null && other.getStations()==null) || 
             (this.stations!=null &&
              java.util.Arrays.equals(this.stations, other.getStations()))) &&
            ((this.flights==null && other.getFlights()==null) || 
             (this.flights!=null &&
              java.util.Arrays.equals(this.flights, other.getFlights()))) &&
            ((this.type==null && other.getType()==null) || 
             (this.type!=null &&
              this.type.equals(other.getType()))) &&
            this.mandatory == other.isMandatory();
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
        if (getStations() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getStations());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getStations(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getFlights() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getFlights());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getFlights(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getType() != null) {
            _hashCode += getType().hashCode();
        }
        _hashCode += (isMandatory() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_CruiseComponent.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseComponent"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("type");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Type"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ComponentsType"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("mandatory");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Mandatory"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("stations");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Stations"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseStation"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Station"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("flights");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Flights"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseFlight"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Flight"));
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
