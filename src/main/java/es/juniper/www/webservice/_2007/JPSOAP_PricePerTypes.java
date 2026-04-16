/**
 * JPSOAP_PricePerTypes.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_PricePerTypes implements java.io.Serializable {
    private java.lang.String _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected JPSOAP_PricePerTypes(java.lang.String value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final java.lang.String _NightPax = "NightPax";
    public static final java.lang.String _NightRoom = "NightRoom";
    public static final java.lang.String _NightPaxRoom = "NightPaxRoom";
    public static final java.lang.String _NightBooking = "NightBooking";
    public static final java.lang.String _StayPax = "StayPax";
    public static final java.lang.String _StayRoom = "StayRoom";
    public static final java.lang.String _StayPaxRoom = "StayPaxRoom";
    public static final java.lang.String _StayBooking = "StayBooking";
    public static final JPSOAP_PricePerTypes NightPax = new JPSOAP_PricePerTypes(_NightPax);
    public static final JPSOAP_PricePerTypes NightRoom = new JPSOAP_PricePerTypes(_NightRoom);
    public static final JPSOAP_PricePerTypes NightPaxRoom = new JPSOAP_PricePerTypes(_NightPaxRoom);
    public static final JPSOAP_PricePerTypes NightBooking = new JPSOAP_PricePerTypes(_NightBooking);
    public static final JPSOAP_PricePerTypes StayPax = new JPSOAP_PricePerTypes(_StayPax);
    public static final JPSOAP_PricePerTypes StayRoom = new JPSOAP_PricePerTypes(_StayRoom);
    public static final JPSOAP_PricePerTypes StayPaxRoom = new JPSOAP_PricePerTypes(_StayPaxRoom);
    public static final JPSOAP_PricePerTypes StayBooking = new JPSOAP_PricePerTypes(_StayBooking);
    public java.lang.String getValue() { return _value_;}
    public static JPSOAP_PricePerTypes fromValue(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        JPSOAP_PricePerTypes enumeration = (JPSOAP_PricePerTypes)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static JPSOAP_PricePerTypes fromString(java.lang.String value)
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
        new org.apache.axis.description.TypeDesc(JPSOAP_PricePerTypes.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_PricePerTypes"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
