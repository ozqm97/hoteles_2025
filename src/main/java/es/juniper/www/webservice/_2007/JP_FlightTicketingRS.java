/**
 * JP_FlightTicketingRS.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_FlightTicketingRS  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_Warnings warnings;

    private es.juniper.www.webservice._2007.JP_ErrorType[] errors;

    private es.juniper.www.webservice._2007.JP_FlightTicketInfo[][] reservations;

    public JP_FlightTicketingRS() {
    }

    public JP_FlightTicketingRS(
           es.juniper.www.webservice._2007.JP_Warnings warnings,
           es.juniper.www.webservice._2007.JP_ErrorType[] errors,
           es.juniper.www.webservice._2007.JP_FlightTicketInfo[][] reservations) {
           this.warnings = warnings;
           this.errors = errors;
           this.reservations = reservations;
    }


    /**
     * Gets the warnings value for this JP_FlightTicketingRS.
     * 
     * @return warnings
     */
    public es.juniper.www.webservice._2007.JP_Warnings getWarnings() {
        return warnings;
    }


    /**
     * Sets the warnings value for this JP_FlightTicketingRS.
     * 
     * @param warnings
     */
    public void setWarnings(es.juniper.www.webservice._2007.JP_Warnings warnings) {
        this.warnings = warnings;
    }


    /**
     * Gets the errors value for this JP_FlightTicketingRS.
     * 
     * @return errors
     */
    public es.juniper.www.webservice._2007.JP_ErrorType[] getErrors() {
        return errors;
    }


    /**
     * Sets the errors value for this JP_FlightTicketingRS.
     * 
     * @param errors
     */
    public void setErrors(es.juniper.www.webservice._2007.JP_ErrorType[] errors) {
        this.errors = errors;
    }


    /**
     * Gets the reservations value for this JP_FlightTicketingRS.
     * 
     * @return reservations
     */
    public es.juniper.www.webservice._2007.JP_FlightTicketInfo[][] getReservations() {
        return reservations;
    }


    /**
     * Sets the reservations value for this JP_FlightTicketingRS.
     * 
     * @param reservations
     */
    public void setReservations(es.juniper.www.webservice._2007.JP_FlightTicketInfo[][] reservations) {
        this.reservations = reservations;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_FlightTicketingRS)) return false;
        JP_FlightTicketingRS other = (JP_FlightTicketingRS) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.warnings==null && other.getWarnings()==null) || 
             (this.warnings!=null &&
              this.warnings.equals(other.getWarnings()))) &&
            ((this.errors==null && other.getErrors()==null) || 
             (this.errors!=null &&
              java.util.Arrays.equals(this.errors, other.getErrors()))) &&
            ((this.reservations==null && other.getReservations()==null) || 
             (this.reservations!=null &&
              java.util.Arrays.equals(this.reservations, other.getReservations())));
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
        if (getWarnings() != null) {
            _hashCode += getWarnings().hashCode();
        }
        if (getErrors() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getErrors());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getErrors(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getReservations() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getReservations());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getReservations(), i);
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
        new org.apache.axis.description.TypeDesc(JP_FlightTicketingRS.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightTicketingRS"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("warnings");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Warnings"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Warnings"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("errors");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Errors"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ErrorType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Error"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("reservations");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Reservations"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_FlightTicketInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Reservation"));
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
