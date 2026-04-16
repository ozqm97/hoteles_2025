/**
 * JPSOAP_OfferType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_OfferType implements java.io.Serializable {
    private java.lang.String _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected JPSOAP_OfferType(java.lang.String value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final java.lang.String _Basic = "Basic";
    public static final java.lang.String _EarlyBooking = "EarlyBooking";
    public static final java.lang.String _InvalidateMinimuStay = "InvalidateMinimuStay";
    public static final java.lang.String _LowerPrices = "LowerPrices";
    public static final java.lang.String _FreeNights = "FreeNights";
    public static final java.lang.String _FreePaxes = "FreePaxes";
    public static final java.lang.String _BoardUpgrade = "BoardUpgrade";
    public static final java.lang.String _RoomTypeUpgrade = "RoomTypeUpgrade";
    public static final JPSOAP_OfferType Basic = new JPSOAP_OfferType(_Basic);
    public static final JPSOAP_OfferType EarlyBooking = new JPSOAP_OfferType(_EarlyBooking);
    public static final JPSOAP_OfferType InvalidateMinimuStay = new JPSOAP_OfferType(_InvalidateMinimuStay);
    public static final JPSOAP_OfferType LowerPrices = new JPSOAP_OfferType(_LowerPrices);
    public static final JPSOAP_OfferType FreeNights = new JPSOAP_OfferType(_FreeNights);
    public static final JPSOAP_OfferType FreePaxes = new JPSOAP_OfferType(_FreePaxes);
    public static final JPSOAP_OfferType BoardUpgrade = new JPSOAP_OfferType(_BoardUpgrade);
    public static final JPSOAP_OfferType RoomTypeUpgrade = new JPSOAP_OfferType(_RoomTypeUpgrade);
    public java.lang.String getValue() { return _value_;}
    public static JPSOAP_OfferType fromValue(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        JPSOAP_OfferType enumeration = (JPSOAP_OfferType)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static JPSOAP_OfferType fromString(java.lang.String value)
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
        new org.apache.axis.description.TypeDesc(JPSOAP_OfferType.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_OfferType"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
