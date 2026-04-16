/**
 * JPSOAP_ContractType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_ContractType implements java.io.Serializable {
    private java.lang.String _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected JPSOAP_ContractType(java.lang.String value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final java.lang.String _Expedia = "Expedia";
    public static final java.lang.String _FIT = "FIT";
    public static final java.lang.String _Guarantee = "Guarantee";
    public static final java.lang.String _Promo = "Promo";
    public static final java.lang.String _Rack = "Rack";
    public static final JPSOAP_ContractType Expedia = new JPSOAP_ContractType(_Expedia);
    public static final JPSOAP_ContractType FIT = new JPSOAP_ContractType(_FIT);
    public static final JPSOAP_ContractType Guarantee = new JPSOAP_ContractType(_Guarantee);
    public static final JPSOAP_ContractType Promo = new JPSOAP_ContractType(_Promo);
    public static final JPSOAP_ContractType Rack = new JPSOAP_ContractType(_Rack);
    public java.lang.String getValue() { return _value_;}
    public static JPSOAP_ContractType fromValue(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        JPSOAP_ContractType enumeration = (JPSOAP_ContractType)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static JPSOAP_ContractType fromString(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        return fromValue(value);
    }
    public boolean equals(java.lang.Object obj) {return (obj == this);}
    public int hashCode() { return toString().hashCode();}
    public java.lang.String toString() { return _value_;}
    public java.lang.Object readResolve() throws java.io.ObjectStreamException { return fromValue(_value_);}
    public static org.apache.axis.encoding.Serializer getSerializer(
           java.lang.String mechType, 
           java.lang.Class _javaType,  
           javax.xml.namespace.QName _xmlType) {
        return 
          new org.apache.axis.encoding.ser.EnumSerializer(
            _javaType, _xmlType);
    }
    public static org.apache.axis.encoding.Deserializer getDeserializer(
           java.lang.String mechType, 
           java.lang.Class _javaType,  
           javax.xml.namespace.QName _xmlType) {
        return 
          new org.apache.axis.encoding.ser.EnumDeserializer(
            _javaType, _xmlType);
    }
    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JPSOAP_ContractType.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_ContractType"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
