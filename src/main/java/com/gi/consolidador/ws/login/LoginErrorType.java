/**
 * LoginErrorType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.gi.consolidador.ws.login;

public class LoginErrorType implements java.io.Serializable {
    private java.lang.String _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected LoginErrorType(java.lang.String value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final java.lang.String _INVALID_LOGIN = "INVALID_LOGIN";
    public static final java.lang.String _DEACTIVATED_AGENCY = "DEACTIVATED_AGENCY";
    public static final java.lang.String _DEACTIVATED_USER = "DEACTIVATED_USER";
    public static final LoginErrorType INVALID_LOGIN = new LoginErrorType(_INVALID_LOGIN);
    public static final LoginErrorType DEACTIVATED_AGENCY = new LoginErrorType(_DEACTIVATED_AGENCY);
    public static final LoginErrorType DEACTIVATED_USER = new LoginErrorType(_DEACTIVATED_USER);
    public java.lang.String getValue() { return _value_;}
    public static LoginErrorType fromValue(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        LoginErrorType enumeration = (LoginErrorType)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static LoginErrorType fromString(java.lang.String value)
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
        new org.apache.axis.description.TypeDesc(LoginErrorType.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://login.ws.consolidador.gi.com", "LoginErrorType"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
