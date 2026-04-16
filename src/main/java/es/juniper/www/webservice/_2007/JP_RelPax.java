/**
 * JP_RelPax.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_RelPax  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_PaxSeat[] paxSeats;

    private int idPax;  // attribute

    public JP_RelPax() {
    }

    public JP_RelPax(
    		int idPax,
           es.juniper.www.webservice._2007.JP_PaxSeat[] paxSeats
           ) {
           this.paxSeats = paxSeats;
           this.idPax = idPax;
    }


    /**
     * Gets the paxSeats value for this JP_RelPax.
     * 
     * @return paxSeats
     */
    public es.juniper.www.webservice._2007.JP_PaxSeat[] getPaxSeats() {
        return paxSeats;
    }


    /**
     * Sets the paxSeats value for this JP_RelPax.
     * 
     * @param paxSeats
     */
    public void setPaxSeats(es.juniper.www.webservice._2007.JP_PaxSeat[] paxSeats) {
        this.paxSeats = paxSeats;
    }


    /**
     * Gets the idPax value for this JP_RelPax.
     * 
     * @return idPax
     */
    public int getIdPax() {
        return idPax;
    }


    /**
     * Sets the idPax value for this JP_RelPax.
     * 
     * @param idPax
     */
    public void setIdPax(int idPax) {
        this.idPax = idPax;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_RelPax)) return false;
        JP_RelPax other = (JP_RelPax) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.paxSeats==null && other.getPaxSeats()==null) || 
             (this.paxSeats!=null &&
              java.util.Arrays.equals(this.paxSeats, other.getPaxSeats()))) &&
            this.idPax == other.getIdPax();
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
        if (getPaxSeats() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getPaxSeats());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getPaxSeats(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        _hashCode += getIdPax();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_RelPax.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RelPax"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("idPax");
        attrField.setXmlName(new javax.xml.namespace.QName("", "IdPax"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("paxSeats");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PaxSeats"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PaxSeat"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PaxSeat"));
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
