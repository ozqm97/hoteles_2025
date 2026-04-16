/**
 * JP_AdditionalPolicyPassengerType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_AdditionalPolicyPassengerType implements java.io.Serializable {
    private java.lang.String _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected JP_AdditionalPolicyPassengerType(java.lang.String value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final java.lang.String _Adult = "Adult";
    public static final java.lang.String _Child = "Child";
    public static final java.lang.String _Infant = "Infant";
    public static final JP_AdditionalPolicyPassengerType Adult = new JP_AdditionalPolicyPassengerType(_Adult);
    public static final JP_AdditionalPolicyPassengerType Child = new JP_AdditionalPolicyPassengerType(_Child);
    public static final JP_AdditionalPolicyPassengerType Infant = new JP_AdditionalPolicyPassengerType(_Infant);
    public java.lang.String getValue() { return _value_;}
    public static JP_AdditionalPolicyPassengerType fromValue(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        JP_AdditionalPolicyPassengerType enumeration = (JP_AdditionalPolicyPassengerType)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static JP_AdditionalPolicyPassengerType fromString(java.lang.String value)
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
        new org.apache.axis.description.TypeDesc(JP_AdditionalPolicyPassengerType.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_AdditionalPolicy>PassengerType"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
