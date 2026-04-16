/**
 * JP_ContractType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_ContractType implements java.io.Serializable {
    private java.lang.String _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected JP_ContractType(java.lang.String value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final java.lang.String _Expedia = "Expedia";
    public static final java.lang.String _FIT = "FIT";
    public static final java.lang.String _Guarantee = "Guarantee";
    public static final java.lang.String _Promo = "Promo";
    public static final java.lang.String _Rack = "Rack";
    public static final java.lang.String _BAR = "BAR";
    public static final java.lang.String _Deposit = "Deposit";
    public static final java.lang.String _Unknown = "Unknown";
    public static final JP_ContractType Expedia = new JP_ContractType(_Expedia);
    public static final JP_ContractType FIT = new JP_ContractType(_FIT);
    public static final JP_ContractType Guarantee = new JP_ContractType(_Guarantee);
    public static final JP_ContractType Promo = new JP_ContractType(_Promo);
    public static final JP_ContractType Rack = new JP_ContractType(_Rack);
    public static final JP_ContractType BAR = new JP_ContractType(_BAR);
    public static final JP_ContractType Deposit = new JP_ContractType(_Deposit);
    public static final JP_ContractType Unknown = new JP_ContractType(_Unknown);
    public java.lang.String getValue() { return _value_;}
    public static JP_ContractType fromValue(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        JP_ContractType enumeration = (JP_ContractType)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static JP_ContractType fromString(java.lang.String value)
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
        new org.apache.axis.description.TypeDesc(JP_ContractType.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ContractType"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
