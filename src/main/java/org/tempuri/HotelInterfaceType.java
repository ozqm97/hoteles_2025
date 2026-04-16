/**
 * HotelInterfaceType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class HotelInterfaceType implements java.io.Serializable {
    private java.lang.String _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected HotelInterfaceType(java.lang.String value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final java.lang.String _value1 = "C";
    public static final java.lang.String _value2 = "E";
    public static final java.lang.String _value3 = "J";
    public static final java.lang.String _value4 = "K";
    public static final java.lang.String _value5 = "L";
    public static final java.lang.String _value6 = "P";
    public static final java.lang.String _value7 = "Q";
    public static final java.lang.String _value8 = "S";
    public static final java.lang.String _value9 = "T";
    public static final java.lang.String _value10 = "U";
    public static final java.lang.String _value11 = "V";
    public static final java.lang.String _value12 = "W";
    public static final java.lang.String _value13 = "X";
    public static final java.lang.String _value14 = "Y";
    public static final java.lang.String _value15 = "Z";
    public static final java.lang.String _value16 = "";
    public static final java.lang.String _value17 = "-";
    public static final HotelInterfaceType value1 = new HotelInterfaceType(_value1);
    public static final HotelInterfaceType value2 = new HotelInterfaceType(_value2);
    public static final HotelInterfaceType value3 = new HotelInterfaceType(_value3);
    public static final HotelInterfaceType value4 = new HotelInterfaceType(_value4);
    public static final HotelInterfaceType value5 = new HotelInterfaceType(_value5);
    public static final HotelInterfaceType value6 = new HotelInterfaceType(_value6);
    public static final HotelInterfaceType value7 = new HotelInterfaceType(_value7);
    public static final HotelInterfaceType value8 = new HotelInterfaceType(_value8);
    public static final HotelInterfaceType value9 = new HotelInterfaceType(_value9);
    public static final HotelInterfaceType value10 = new HotelInterfaceType(_value10);
    public static final HotelInterfaceType value11 = new HotelInterfaceType(_value11);
    public static final HotelInterfaceType value12 = new HotelInterfaceType(_value12);
    public static final HotelInterfaceType value13 = new HotelInterfaceType(_value13);
    public static final HotelInterfaceType value14 = new HotelInterfaceType(_value14);
    public static final HotelInterfaceType value15 = new HotelInterfaceType(_value15);
    public static final HotelInterfaceType value16 = new HotelInterfaceType(_value16);
    public static final HotelInterfaceType value17 = new HotelInterfaceType(_value17);
    public java.lang.String getValue() { return _value_;}
    public static HotelInterfaceType fromValue(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        HotelInterfaceType enumeration = (HotelInterfaceType)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static HotelInterfaceType fromString(java.lang.String value)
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
        new org.apache.axis.description.TypeDesc(HotelInterfaceType.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "HotelInterfaceType"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
