/**
 * Notifications.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class Notifications implements java.io.Serializable {
    private java.lang.String _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected Notifications(java.lang.String value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final java.lang.String _N = "N";
    public static final java.lang.String _A = "A";
    public static final java.lang.String _B = "B";
    public static final java.lang.String _C = "C";
    public static final java.lang.String _D = "D";
    public static final java.lang.String _E = "E";
    public static final java.lang.String _F = "F";
    public static final java.lang.String _G = "G";
    public static final java.lang.String _H = "H";
    public static final java.lang.String _I = "I";
    public static final java.lang.String _J = "J";
    public static final java.lang.String _K = "K";
    public static final java.lang.String _L = "L";
    public static final java.lang.String _M = "M";
    public static final java.lang.String _O = "O";
    public static final java.lang.String _P = "P";
    public static final java.lang.String _Q = "Q";
    public static final java.lang.String _R = "R";
    public static final java.lang.String _S = "S";
    public static final java.lang.String _T = "T";
    public static final java.lang.String _U = "U";
    public static final java.lang.String _V = "V";
    public static final java.lang.String _W = "W";
    public static final java.lang.String _X = "X";
    public static final java.lang.String _Y = "Y";
    public static final java.lang.String _Z = "Z";
    public static final Notifications N = new Notifications(_N);
    public static final Notifications A = new Notifications(_A);
    public static final Notifications B = new Notifications(_B);
    public static final Notifications C = new Notifications(_C);
    public static final Notifications D = new Notifications(_D);
    public static final Notifications E = new Notifications(_E);
    public static final Notifications F = new Notifications(_F);
    public static final Notifications G = new Notifications(_G);
    public static final Notifications H = new Notifications(_H);
    public static final Notifications I = new Notifications(_I);
    public static final Notifications J = new Notifications(_J);
    public static final Notifications K = new Notifications(_K);
    public static final Notifications L = new Notifications(_L);
    public static final Notifications M = new Notifications(_M);
    public static final Notifications O = new Notifications(_O);
    public static final Notifications P = new Notifications(_P);
    public static final Notifications Q = new Notifications(_Q);
    public static final Notifications R = new Notifications(_R);
    public static final Notifications S = new Notifications(_S);
    public static final Notifications T = new Notifications(_T);
    public static final Notifications U = new Notifications(_U);
    public static final Notifications V = new Notifications(_V);
    public static final Notifications W = new Notifications(_W);
    public static final Notifications X = new Notifications(_X);
    public static final Notifications Y = new Notifications(_Y);
    public static final Notifications Z = new Notifications(_Z);
    public java.lang.String getValue() { return _value_;}
    public static Notifications fromValue(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        Notifications enumeration = (Notifications)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static Notifications fromString(java.lang.String value)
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
        new org.apache.axis.description.TypeDesc(Notifications.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Notifications"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
