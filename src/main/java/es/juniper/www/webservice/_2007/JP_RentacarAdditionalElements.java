/**
 * JP_RentacarAdditionalElements.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_RentacarAdditionalElements  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_CarSupplement[] carSupplements;

    private es.juniper.www.webservice._2007.JP_CarFee[] carFees;

    public JP_RentacarAdditionalElements() {
    }

    public JP_RentacarAdditionalElements(
           es.juniper.www.webservice._2007.JP_CarSupplement[] carSupplements,
           es.juniper.www.webservice._2007.JP_CarFee[] carFees) {
           this.carSupplements = carSupplements;
           this.carFees = carFees;
    }


    /**
     * Gets the carSupplements value for this JP_RentacarAdditionalElements.
     * 
     * @return carSupplements
     */
    public es.juniper.www.webservice._2007.JP_CarSupplement[] getCarSupplements() {
        return carSupplements;
    }


    /**
     * Sets the carSupplements value for this JP_RentacarAdditionalElements.
     * 
     * @param carSupplements
     */
    public void setCarSupplements(es.juniper.www.webservice._2007.JP_CarSupplement[] carSupplements) {
        this.carSupplements = carSupplements;
    }


    /**
     * Gets the carFees value for this JP_RentacarAdditionalElements.
     * 
     * @return carFees
     */
    public es.juniper.www.webservice._2007.JP_CarFee[] getCarFees() {
        return carFees;
    }


    /**
     * Sets the carFees value for this JP_RentacarAdditionalElements.
     * 
     * @param carFees
     */
    public void setCarFees(es.juniper.www.webservice._2007.JP_CarFee[] carFees) {
        this.carFees = carFees;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_RentacarAdditionalElements)) return false;
        JP_RentacarAdditionalElements other = (JP_RentacarAdditionalElements) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.carSupplements==null && other.getCarSupplements()==null) || 
             (this.carSupplements!=null &&
              java.util.Arrays.equals(this.carSupplements, other.getCarSupplements()))) &&
            ((this.carFees==null && other.getCarFees()==null) || 
             (this.carFees!=null &&
              java.util.Arrays.equals(this.carFees, other.getCarFees())));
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
        if (getCarSupplements() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCarSupplements());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCarSupplements(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCarFees() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCarFees());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCarFees(), i);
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
        new org.apache.axis.description.TypeDesc(JP_RentacarAdditionalElements.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarAdditionalElements"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("carSupplements");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CarSupplements"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CarSupplement"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CarSupplement"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("carFees");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CarFees"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CarFee"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CarFee"));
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
