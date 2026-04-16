/**
 * JP_CabinType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_CabinType implements java.io.Serializable {
    private java.lang.String _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected JP_CabinType(java.lang.String value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final java.lang.String _Undefined = "Undefined";
    public static final java.lang.String _Business = "Business";
    public static final java.lang.String _First = "First";
    public static final java.lang.String _Economy = "Economy";
    public static final java.lang.String _Premium = "Premium";
    public static final java.lang.String _PremiumBusiness = "PremiumBusiness";
    public static final java.lang.String _PremiumFirst = "PremiumFirst";
    public static final java.lang.String _PremiumEconomy = "PremiumEconomy";
    public static final JP_CabinType Undefined = new JP_CabinType(_Undefined);
    public static final JP_CabinType Business = new JP_CabinType(_Business);
    public static final JP_CabinType First = new JP_CabinType(_First);
    public static final JP_CabinType Economy = new JP_CabinType(_Economy);
    public static final JP_CabinType Premium = new JP_CabinType(_Premium);
    public static final JP_CabinType PremiumBusiness = new JP_CabinType(_PremiumBusiness);
    public static final JP_CabinType PremiumFirst = new JP_CabinType(_PremiumFirst);
    public static final JP_CabinType PremiumEconomy = new JP_CabinType(_PremiumEconomy);
    public java.lang.String getValue() { return _value_;}
    public static JP_CabinType fromValue(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        JP_CabinType enumeration = (JP_CabinType)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static JP_CabinType fromString(java.lang.String value)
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
        new org.apache.axis.description.TypeDesc(JP_CabinType.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CabinType"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
