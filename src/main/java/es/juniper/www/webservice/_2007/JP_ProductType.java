/**
 * JP_ProductType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_ProductType implements java.io.Serializable {
    private java.lang.String _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected JP_ProductType(java.lang.String value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final java.lang.String _TKT = "TKT";
    public static final java.lang.String _TRF = "TRF";
    public static final java.lang.String _VSD = "VSD";
    public static final java.lang.String _CAR = "CAR";
    public static final java.lang.String _HOT = "HOT";
    public static final java.lang.String _FLH = "FLH";
    public static final java.lang.String _PCK = "PCK";
    public static final java.lang.String _INS = "INS";
    public static final java.lang.String _CRU = "CRU";
    public static final JP_ProductType TKT = new JP_ProductType(_TKT);
    public static final JP_ProductType TRF = new JP_ProductType(_TRF);
    public static final JP_ProductType VSD = new JP_ProductType(_VSD);
    public static final JP_ProductType CAR = new JP_ProductType(_CAR);
    public static final JP_ProductType HOT = new JP_ProductType(_HOT);
    public static final JP_ProductType FLH = new JP_ProductType(_FLH);
    public static final JP_ProductType PCK = new JP_ProductType(_PCK);
    public static final JP_ProductType INS = new JP_ProductType(_INS);
    public static final JP_ProductType CRU = new JP_ProductType(_CRU);
    public java.lang.String getValue() { return _value_;}
    public static JP_ProductType fromValue(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        JP_ProductType enumeration = (JP_ProductType)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static JP_ProductType fromString(java.lang.String value)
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
        new org.apache.axis.description.TypeDesc(JP_ProductType.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ProductType"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
