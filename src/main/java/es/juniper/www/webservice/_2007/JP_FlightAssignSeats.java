/**
 * JP_FlightAssignSeats.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_FlightAssignSeats  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_RelPaxDist[] JP_RelPaxesDist;  // attribute

    public JP_FlightAssignSeats() {
    }

    public JP_FlightAssignSeats(
           es.juniper.www.webservice._2007.JP_RelPaxDist[] param1) {
        this.JP_RelPaxesDist = param1;
    }


    /**
     * Gets the JP_RelPaxesDist value for this JP_FlightAssignSeats.
     * 
     * @return JP_RelPaxesDist
     */
    public es.juniper.www.webservice._2007.JP_RelPaxDist[] getJP_RelPaxesDist() {
        return JP_RelPaxesDist;
    }


    /**
     * Sets the JP_RelPaxesDist value for this JP_FlightAssignSeats.
     * 
     * @param JP_RelPaxesDist
     */
    public void setJP_RelPaxesDist(es.juniper.www.webservice._2007.JP_RelPaxDist[] JP_RelPaxesDist) {
        this.JP_RelPaxesDist = JP_RelPaxesDist;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_FlightAssignSeats)) return false;
        JP_FlightAssignSeats other = (JP_FlightAssignSeats) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.JP_RelPaxesDist==null && other.getJP_RelPaxesDist()==null) || 
             (this.JP_RelPaxesDist!=null &&
              java.util.Arrays.equals(this.JP_RelPaxesDist, other.getJP_RelPaxesDist())));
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
        if (getJP_RelPaxesDist() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getJP_RelPaxesDist());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getJP_RelPaxesDist(), i);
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
        new org.apache.axis.description.TypeDesc(JP_FlightAssignSeats.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightAssignSeats"));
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
