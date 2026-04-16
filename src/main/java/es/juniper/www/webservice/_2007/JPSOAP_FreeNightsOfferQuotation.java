/**
 * JPSOAP_FreeNightsOfferQuotation.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_FreeNightsOfferQuotation implements java.io.Serializable {
    private java.lang.String _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected JPSOAP_FreeNightsOfferQuotation(java.lang.String value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final java.lang.String _Cheapest = "Cheapest";
    public static final java.lang.String _MostExpensive = "MostExpensive";
    public static final java.lang.String _FirstNights = "FirstNights";
    public static final java.lang.String _LastNights = "LastNights";
    public static final java.lang.String _CheapestPeriod = "CheapestPeriod";
    public static final java.lang.String _LastPeriodNights = "LastPeriodNights";
    public static final java.lang.String _Average = "Average";
    public static final JPSOAP_FreeNightsOfferQuotation Cheapest = new JPSOAP_FreeNightsOfferQuotation(_Cheapest);
    public static final JPSOAP_FreeNightsOfferQuotation MostExpensive = new JPSOAP_FreeNightsOfferQuotation(_MostExpensive);
    public static final JPSOAP_FreeNightsOfferQuotation FirstNights = new JPSOAP_FreeNightsOfferQuotation(_FirstNights);
    public static final JPSOAP_FreeNightsOfferQuotation LastNights = new JPSOAP_FreeNightsOfferQuotation(_LastNights);
    public static final JPSOAP_FreeNightsOfferQuotation CheapestPeriod = new JPSOAP_FreeNightsOfferQuotation(_CheapestPeriod);
    public static final JPSOAP_FreeNightsOfferQuotation LastPeriodNights = new JPSOAP_FreeNightsOfferQuotation(_LastPeriodNights);
    public static final JPSOAP_FreeNightsOfferQuotation Average = new JPSOAP_FreeNightsOfferQuotation(_Average);
    public java.lang.String getValue() { return _value_;}
    public static JPSOAP_FreeNightsOfferQuotation fromValue(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        JPSOAP_FreeNightsOfferQuotation enumeration = (JPSOAP_FreeNightsOfferQuotation)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static JPSOAP_FreeNightsOfferQuotation fromString(java.lang.String value)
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
        new org.apache.axis.description.TypeDesc(JPSOAP_FreeNightsOfferQuotation.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_FreeNightsOfferQuotation"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
