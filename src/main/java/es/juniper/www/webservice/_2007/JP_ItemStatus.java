/**
 * JP_ItemStatus.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_ItemStatus implements java.io.Serializable {
    private java.lang.String _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected JP_ItemStatus(java.lang.String value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final java.lang.String _OK = "OK";
    public static final java.lang.String _AV = "AV";
    public static final java.lang.String _RQ = "RQ";
    public static final java.lang.String _CA = "CA";
    public static final java.lang.String _SO = "SO";
    public static final java.lang.String _RP = "RP";
    public static final java.lang.String _UN = "UN";
    public static final JP_ItemStatus OK = new JP_ItemStatus(_OK);
    public static final JP_ItemStatus AV = new JP_ItemStatus(_AV);
    public static final JP_ItemStatus RQ = new JP_ItemStatus(_RQ);
    public static final JP_ItemStatus CA = new JP_ItemStatus(_CA);
    public static final JP_ItemStatus SO = new JP_ItemStatus(_SO);
    public static final JP_ItemStatus RP = new JP_ItemStatus(_RP);
    public static final JP_ItemStatus UN = new JP_ItemStatus(_UN);
    public java.lang.String getValue() { return _value_;}
    public static JP_ItemStatus fromValue(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        JP_ItemStatus enumeration = (JP_ItemStatus)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static JP_ItemStatus fromString(java.lang.String value)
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
        new org.apache.axis.description.TypeDesc(JP_ItemStatus.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ItemStatus"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
