/**
 * JPSOAP_TaxTypes.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_TaxTypes implements java.io.Serializable {
    private java.lang.String _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected JPSOAP_TaxTypes(java.lang.String value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final java.lang.String _FixedPerPerson = "FixedPerPerson";
    public static final java.lang.String _FixedPerPersonPerNight = "FixedPerPersonPerNight";
    public static final java.lang.String _FixedPerRoom = "FixedPerRoom";
    public static final java.lang.String _FixedPerRoomPerNight = "FixedPerRoomPerNight";
    public static final java.lang.String _FixedPerBooking = "FixedPerBooking";
    public static final java.lang.String _FixedPerBookingPerNight = "FixedPerBookingPerNight";
    public static final java.lang.String _Percentage = "Percentage";
    public static final JPSOAP_TaxTypes FixedPerPerson = new JPSOAP_TaxTypes(_FixedPerPerson);
    public static final JPSOAP_TaxTypes FixedPerPersonPerNight = new JPSOAP_TaxTypes(_FixedPerPersonPerNight);
    public static final JPSOAP_TaxTypes FixedPerRoom = new JPSOAP_TaxTypes(_FixedPerRoom);
    public static final JPSOAP_TaxTypes FixedPerRoomPerNight = new JPSOAP_TaxTypes(_FixedPerRoomPerNight);
    public static final JPSOAP_TaxTypes FixedPerBooking = new JPSOAP_TaxTypes(_FixedPerBooking);
    public static final JPSOAP_TaxTypes FixedPerBookingPerNight = new JPSOAP_TaxTypes(_FixedPerBookingPerNight);
    public static final JPSOAP_TaxTypes Percentage = new JPSOAP_TaxTypes(_Percentage);
    public java.lang.String getValue() { return _value_;}
    public static JPSOAP_TaxTypes fromValue(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        JPSOAP_TaxTypes enumeration = (JPSOAP_TaxTypes)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static JPSOAP_TaxTypes fromString(java.lang.String value)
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
        new org.apache.axis.description.TypeDesc(JPSOAP_TaxTypes.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_TaxTypes"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
