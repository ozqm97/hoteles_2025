/**
 * JP_CruiseDuration.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_CruiseDuration implements java.io.Serializable {
    private java.lang.String _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected JP_CruiseDuration(java.lang.String value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final java.lang.String _all = "all";
    public static final java.lang.String _LessThan7Days = "LessThan7Days";
    public static final java.lang.String _Between7And8Days = "Between7And8Days";
    public static final java.lang.String _Between9And12Days = "Between9And12Days";
    public static final java.lang.String _MoreThan12Days = "MoreThan12Days";
    public static final JP_CruiseDuration all = new JP_CruiseDuration(_all);
    public static final JP_CruiseDuration LessThan7Days = new JP_CruiseDuration(_LessThan7Days);
    public static final JP_CruiseDuration Between7And8Days = new JP_CruiseDuration(_Between7And8Days);
    public static final JP_CruiseDuration Between9And12Days = new JP_CruiseDuration(_Between9And12Days);
    public static final JP_CruiseDuration MoreThan12Days = new JP_CruiseDuration(_MoreThan12Days);
    public java.lang.String getValue() { return _value_;}
    public static JP_CruiseDuration fromValue(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        JP_CruiseDuration enumeration = (JP_CruiseDuration)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static JP_CruiseDuration fromString(java.lang.String value)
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
        new org.apache.axis.description.TypeDesc(JP_CruiseDuration.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseDuration"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
