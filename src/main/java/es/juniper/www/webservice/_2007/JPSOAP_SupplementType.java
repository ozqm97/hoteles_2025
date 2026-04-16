/**
 * JPSOAP_SupplementType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_SupplementType implements java.io.Serializable {
    private java.lang.String _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected JPSOAP_SupplementType(java.lang.String value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final java.lang.String _Basic = "Basic";
    public static final java.lang.String _ShortStay = "ShortStay";
    public static final java.lang.String _PickUpPoint = "PickUpPoint";
    public static final java.lang.String _MealPlan = "MealPlan";
    public static final java.lang.String _RoomPlan = "RoomPlan";
    public static final java.lang.String _IndividualUse = "IndividualUse";
    public static final JPSOAP_SupplementType Basic = new JPSOAP_SupplementType(_Basic);
    public static final JPSOAP_SupplementType ShortStay = new JPSOAP_SupplementType(_ShortStay);
    public static final JPSOAP_SupplementType PickUpPoint = new JPSOAP_SupplementType(_PickUpPoint);
    public static final JPSOAP_SupplementType MealPlan = new JPSOAP_SupplementType(_MealPlan);
    public static final JPSOAP_SupplementType RoomPlan = new JPSOAP_SupplementType(_RoomPlan);
    public static final JPSOAP_SupplementType IndividualUse = new JPSOAP_SupplementType(_IndividualUse);
    public java.lang.String getValue() { return _value_;}
    public static JPSOAP_SupplementType fromValue(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        JPSOAP_SupplementType enumeration = (JPSOAP_SupplementType)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static JPSOAP_SupplementType fromString(java.lang.String value)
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
        new org.apache.axis.description.TypeDesc(JPSOAP_SupplementType.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_SupplementType"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
