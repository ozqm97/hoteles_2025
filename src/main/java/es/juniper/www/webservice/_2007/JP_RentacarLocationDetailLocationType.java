/**
 * JP_RentacarLocationDetailLocationType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_RentacarLocationDetailLocationType implements java.io.Serializable {
    private java.lang.String _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected JP_RentacarLocationDetailLocationType(java.lang.String value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final java.lang.String _A = "A";
    public static final java.lang.String _H = "H";
    public static final java.lang.String _P = "P";
    public static final java.lang.String _C = "C";
    public static final java.lang.String _S = "S";
    public static final java.lang.String _O = "O";
    public static final JP_RentacarLocationDetailLocationType A = new JP_RentacarLocationDetailLocationType(_A);
    public static final JP_RentacarLocationDetailLocationType H = new JP_RentacarLocationDetailLocationType(_H);
    public static final JP_RentacarLocationDetailLocationType P = new JP_RentacarLocationDetailLocationType(_P);
    public static final JP_RentacarLocationDetailLocationType C = new JP_RentacarLocationDetailLocationType(_C);
    public static final JP_RentacarLocationDetailLocationType S = new JP_RentacarLocationDetailLocationType(_S);
    public static final JP_RentacarLocationDetailLocationType O = new JP_RentacarLocationDetailLocationType(_O);
    public java.lang.String getValue() { return _value_;}
    public static JP_RentacarLocationDetailLocationType fromValue(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        JP_RentacarLocationDetailLocationType enumeration = (JP_RentacarLocationDetailLocationType)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static JP_RentacarLocationDetailLocationType fromString(java.lang.String value)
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
        new org.apache.axis.description.TypeDesc(JP_RentacarLocationDetailLocationType.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_RentacarLocationDetail>LocationType"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
