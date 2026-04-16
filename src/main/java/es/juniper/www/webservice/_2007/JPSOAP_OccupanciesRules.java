/**
 * JPSOAP_OccupanciesRules.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_OccupanciesRules  implements java.io.Serializable {
    private int minPaxes;  // attribute

    private int maxPaxes;  // attribute

    private boolean infants;  // attribute

    private es.juniper.www.webservice._2007.JPSOAP_Occupancy[] JPSOAP_Occupancies;  // attribute

    public JPSOAP_OccupanciesRules() {
    }

    public JPSOAP_OccupanciesRules(
           es.juniper.www.webservice._2007.JPSOAP_Occupancy[] param1,
           int minPaxes,
           int maxPaxes,
           boolean infants) {
        this.JPSOAP_Occupancies = param1;
        this.minPaxes = minPaxes;
        this.maxPaxes = maxPaxes;
        this.infants = infants;
    }


    /**
     * Gets the minPaxes value for this JPSOAP_OccupanciesRules.
     * 
     * @return minPaxes
     */
    public int getMinPaxes() {
        return minPaxes;
    }


    /**
     * Sets the minPaxes value for this JPSOAP_OccupanciesRules.
     * 
     * @param minPaxes
     */
    public void setMinPaxes(int minPaxes) {
        this.minPaxes = minPaxes;
    }


    /**
     * Gets the maxPaxes value for this JPSOAP_OccupanciesRules.
     * 
     * @return maxPaxes
     */
    public int getMaxPaxes() {
        return maxPaxes;
    }


    /**
     * Sets the maxPaxes value for this JPSOAP_OccupanciesRules.
     * 
     * @param maxPaxes
     */
    public void setMaxPaxes(int maxPaxes) {
        this.maxPaxes = maxPaxes;
    }


    /**
     * Gets the infants value for this JPSOAP_OccupanciesRules.
     * 
     * @return infants
     */
    public boolean isInfants() {
        return infants;
    }


    /**
     * Sets the infants value for this JPSOAP_OccupanciesRules.
     * 
     * @param infants
     */
    public void setInfants(boolean infants) {
        this.infants = infants;
    }


    /**
     * Gets the JPSOAP_Occupancies value for this JPSOAP_OccupanciesRules.
     * 
     * @return JPSOAP_Occupancies
     */
    public es.juniper.www.webservice._2007.JPSOAP_Occupancy[] getJPSOAP_Occupancies() {
        return JPSOAP_Occupancies;
    }


    /**
     * Sets the JPSOAP_Occupancies value for this JPSOAP_OccupanciesRules.
     * 
     * @param JPSOAP_Occupancies
     */
    public void setJPSOAP_Occupancies(es.juniper.www.webservice._2007.JPSOAP_Occupancy[] JPSOAP_Occupancies) {
        this.JPSOAP_Occupancies = JPSOAP_Occupancies;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JPSOAP_OccupanciesRules)) return false;
        JPSOAP_OccupanciesRules other = (JPSOAP_OccupanciesRules) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            this.minPaxes == other.getMinPaxes() &&
            this.maxPaxes == other.getMaxPaxes() &&
            this.infants == other.isInfants() &&
            ((this.JPSOAP_Occupancies==null && other.getJPSOAP_Occupancies()==null) || 
             (this.JPSOAP_Occupancies!=null &&
              java.util.Arrays.equals(this.JPSOAP_Occupancies, other.getJPSOAP_Occupancies())));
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
        _hashCode += getMinPaxes();
        _hashCode += getMaxPaxes();
        _hashCode += (isInfants() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        if (getJPSOAP_Occupancies() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getJPSOAP_Occupancies());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getJPSOAP_Occupancies(), i);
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
        new org.apache.axis.description.TypeDesc(JPSOAP_OccupanciesRules.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_OccupanciesRules"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("minPaxes");
        attrField.setXmlName(new javax.xml.namespace.QName("", "MinPaxes"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("maxPaxes");
        attrField.setXmlName(new javax.xml.namespace.QName("", "MaxPaxes"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("infants");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Infants"));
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
