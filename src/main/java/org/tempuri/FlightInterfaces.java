/**
 * FlightInterfaces.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class FlightInterfaces implements java.io.Serializable {
    private java.lang.String _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected FlightInterfaces(java.lang.String value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final java.lang.String _None = "None";
    public static final java.lang.String _Interjet = "Interjet";
    public static final java.lang.String _Volaris = "Volaris";
    public static final java.lang.String _MagniCharters = "MagniCharters";
    public static final java.lang.String _Sabre = "Sabre";
    public static final java.lang.String _Voxel = "Voxel";
    public static final java.lang.String _Viva = "Viva";
    public static final java.lang.String _Worldspan = "Worldspan";
    public static final java.lang.String _Gol = "Gol";
    public static final java.lang.String _Bestday = "Bestday";
    public static final java.lang.String _Mayair = "Mayair";
    public static final java.lang.String _Tar = "Tar";
    public static final java.lang.String _BDCharters = "BDCharters";
    public static final java.lang.String _Aeromexico = "Aeromexico";
    public static final java.lang.String _VivaColombia = "VivaColombia";
    public static final FlightInterfaces None = new FlightInterfaces(_None);
    public static final FlightInterfaces Interjet = new FlightInterfaces(_Interjet);
    public static final FlightInterfaces Volaris = new FlightInterfaces(_Volaris);
    public static final FlightInterfaces MagniCharters = new FlightInterfaces(_MagniCharters);
    public static final FlightInterfaces Sabre = new FlightInterfaces(_Sabre);
    public static final FlightInterfaces Voxel = new FlightInterfaces(_Voxel);
    public static final FlightInterfaces Viva = new FlightInterfaces(_Viva);
    public static final FlightInterfaces Worldspan = new FlightInterfaces(_Worldspan);
    public static final FlightInterfaces Gol = new FlightInterfaces(_Gol);
    public static final FlightInterfaces Bestday = new FlightInterfaces(_Bestday);
    public static final FlightInterfaces Mayair = new FlightInterfaces(_Mayair);
    public static final FlightInterfaces Tar = new FlightInterfaces(_Tar);
    public static final FlightInterfaces BDCharters = new FlightInterfaces(_BDCharters);
    public static final FlightInterfaces Aeromexico = new FlightInterfaces(_Aeromexico);
    public static final FlightInterfaces VivaColombia = new FlightInterfaces(_VivaColombia);
    public java.lang.String getValue() { return _value_;}
    public static FlightInterfaces fromValue(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        FlightInterfaces enumeration = (FlightInterfaces)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static FlightInterfaces fromString(java.lang.String value)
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
        new org.apache.axis.description.TypeDesc(FlightInterfaces.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "FlightInterfaces"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
