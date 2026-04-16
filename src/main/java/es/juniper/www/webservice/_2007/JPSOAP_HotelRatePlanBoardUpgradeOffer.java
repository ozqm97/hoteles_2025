/**
 * JPSOAP_HotelRatePlanBoardUpgradeOffer.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_HotelRatePlanBoardUpgradeOffer  implements java.io.Serializable {
    private int boardCodePay;  // attribute

    private int boardCodeGet;  // attribute

    public JPSOAP_HotelRatePlanBoardUpgradeOffer() {
    }

    public JPSOAP_HotelRatePlanBoardUpgradeOffer(
           int boardCodePay,
           int boardCodeGet) {
           this.boardCodePay = boardCodePay;
           this.boardCodeGet = boardCodeGet;
    }


    /**
     * Gets the boardCodePay value for this JPSOAP_HotelRatePlanBoardUpgradeOffer.
     * 
     * @return boardCodePay
     */
    public int getBoardCodePay() {
        return boardCodePay;
    }


    /**
     * Sets the boardCodePay value for this JPSOAP_HotelRatePlanBoardUpgradeOffer.
     * 
     * @param boardCodePay
     */
    public void setBoardCodePay(int boardCodePay) {
        this.boardCodePay = boardCodePay;
    }


    /**
     * Gets the boardCodeGet value for this JPSOAP_HotelRatePlanBoardUpgradeOffer.
     * 
     * @return boardCodeGet
     */
    public int getBoardCodeGet() {
        return boardCodeGet;
    }


    /**
     * Sets the boardCodeGet value for this JPSOAP_HotelRatePlanBoardUpgradeOffer.
     * 
     * @param boardCodeGet
     */
    public void setBoardCodeGet(int boardCodeGet) {
        this.boardCodeGet = boardCodeGet;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JPSOAP_HotelRatePlanBoardUpgradeOffer)) return false;
        JPSOAP_HotelRatePlanBoardUpgradeOffer other = (JPSOAP_HotelRatePlanBoardUpgradeOffer) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.boardCodePay == other.getBoardCodePay() &&
            this.boardCodeGet == other.getBoardCodeGet();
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
        _hashCode += getBoardCodePay();
        _hashCode += getBoardCodeGet();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JPSOAP_HotelRatePlanBoardUpgradeOffer.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelRatePlanBoardUpgradeOffer"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("boardCodePay");
        attrField.setXmlName(new javax.xml.namespace.QName("", "BoardCodePay"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("boardCodeGet");
        attrField.setXmlName(new javax.xml.namespace.QName("", "BoardCodeGet"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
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
