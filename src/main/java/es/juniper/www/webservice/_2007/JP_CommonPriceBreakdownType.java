/**
 * JP_CommonPriceBreakdownType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_CommonPriceBreakdownType implements java.io.Serializable {
    private java.lang.String _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected JP_CommonPriceBreakdownType(java.lang.String value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final java.lang.String _A = "A";
    public static final java.lang.String _P = "P";
    public static final java.lang.String _V = "V";
    public static final java.lang.String _C = "C";
    public static final JP_CommonPriceBreakdownType A = new JP_CommonPriceBreakdownType(_A);
    public static final JP_CommonPriceBreakdownType P = new JP_CommonPriceBreakdownType(_P);
    public static final JP_CommonPriceBreakdownType V = new JP_CommonPriceBreakdownType(_V);
    public static final JP_CommonPriceBreakdownType C = new JP_CommonPriceBreakdownType(_C);
    public java.lang.String getValue() { return _value_;}
    public static JP_CommonPriceBreakdownType fromValue(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        JP_CommonPriceBreakdownType enumeration = (JP_CommonPriceBreakdownType)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static JP_CommonPriceBreakdownType fromString(java.lang.String value)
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
        new org.apache.axis.description.TypeDesc(JP_CommonPriceBreakdownType.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_CommonPriceBreakdown>Type"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
