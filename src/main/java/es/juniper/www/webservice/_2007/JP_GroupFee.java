/**
 * JP_GroupFee.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_GroupFee  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_RelPaxDist[] paxes;

    private es.juniper.www.webservice._2007.JP_Price price;

    public JP_GroupFee() {
    }

    public JP_GroupFee(
           es.juniper.www.webservice._2007.JP_RelPaxDist[] paxes,
           es.juniper.www.webservice._2007.JP_Price price) {
           this.paxes = paxes;
           this.price = price;
    }


    /**
     * Gets the paxes value for this JP_GroupFee.
     * 
     * @return paxes
     */
    public es.juniper.www.webservice._2007.JP_RelPaxDist[] getPaxes() {
        return paxes;
    }


    /**
     * Sets the paxes value for this JP_GroupFee.
     * 
     * @param paxes
     */
    public void setPaxes(es.juniper.www.webservice._2007.JP_RelPaxDist[] paxes) {
        this.paxes = paxes;
    }


    /**
     * Gets the price value for this JP_GroupFee.
     * 
     * @return price
     */
    public es.juniper.www.webservice._2007.JP_Price getPrice() {
        return price;
    }


    /**
     * Sets the price value for this JP_GroupFee.
     * 
     * @param price
     */
    public void setPrice(es.juniper.www.webservice._2007.JP_Price price) {
        this.price = price;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_GroupFee)) return false;
        JP_GroupFee other = (JP_GroupFee) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.paxes==null && other.getPaxes()==null) || 
             (this.paxes!=null &&
              java.util.Arrays.equals(this.paxes, other.getPaxes()))) &&
            ((this.price==null && other.getPrice()==null) || 
             (this.price!=null &&
              this.price.equals(other.getPrice())));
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
        if (getPaxes() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getPaxes());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getPaxes(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getPrice() != null) {
            _hashCode += getPrice().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_GroupFee.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_GroupFee"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("paxes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Paxes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RelPaxDist"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RelPaxDist"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("price");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Price"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Price"));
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
