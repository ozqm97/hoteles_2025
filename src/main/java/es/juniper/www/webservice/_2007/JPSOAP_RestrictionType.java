/**
 * JPSOAP_RestrictionType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_RestrictionType implements java.io.Serializable {
    private java.lang.String _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected JPSOAP_RestrictionType(java.lang.String value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final java.lang.String _Basic = "Basic";
    public static final java.lang.String _MinimuStay = "MinimuStay";
    public static final java.lang.String _CheckinDates = "CheckinDates";
    public static final java.lang.String _CheckoutDates = "CheckoutDates";
    public static final JPSOAP_RestrictionType Basic = new JPSOAP_RestrictionType(_Basic);
    public static final JPSOAP_RestrictionType MinimuStay = new JPSOAP_RestrictionType(_MinimuStay);
    public static final JPSOAP_RestrictionType CheckinDates = new JPSOAP_RestrictionType(_CheckinDates);
    public static final JPSOAP_RestrictionType CheckoutDates = new JPSOAP_RestrictionType(_CheckoutDates);
    public java.lang.String getValue() { return _value_;}
    public static JPSOAP_RestrictionType fromValue(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        JPSOAP_RestrictionType enumeration = (JPSOAP_RestrictionType)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static JPSOAP_RestrictionType fromString(java.lang.String value)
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
        new org.apache.axis.description.TypeDesc(JPSOAP_RestrictionType.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_RestrictionType"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
