/**
 * JP_ResStatus.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_ResStatus implements java.io.Serializable {
    private java.lang.String _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected JP_ResStatus(java.lang.String value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final java.lang.String _INI = "INI";
    public static final java.lang.String _PRE = "PRE";
    public static final java.lang.String _PDI = "PDI";
    public static final java.lang.String _CON = "CON";
    public static final java.lang.String _TAR = "TAR";
    public static final java.lang.String _ETA = "ETA";
    public static final java.lang.String _PAG = "PAG";
    public static final java.lang.String _CAC = "CAC";
    public static final java.lang.String _CAN = "CAN";
    public static final java.lang.String _QUO = "QUO";
    public static final JP_ResStatus INI = new JP_ResStatus(_INI);
    public static final JP_ResStatus PRE = new JP_ResStatus(_PRE);
    public static final JP_ResStatus PDI = new JP_ResStatus(_PDI);
    public static final JP_ResStatus CON = new JP_ResStatus(_CON);
    public static final JP_ResStatus TAR = new JP_ResStatus(_TAR);
    public static final JP_ResStatus ETA = new JP_ResStatus(_ETA);
    public static final JP_ResStatus PAG = new JP_ResStatus(_PAG);
    public static final JP_ResStatus CAC = new JP_ResStatus(_CAC);
    public static final JP_ResStatus CAN = new JP_ResStatus(_CAN);
    public static final JP_ResStatus QUO = new JP_ResStatus(_QUO);
    public java.lang.String getValue() { return _value_;}
    public static JP_ResStatus fromValue(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        JP_ResStatus enumeration = (JP_ResStatus)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static JP_ResStatus fromString(java.lang.String value)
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
        new org.apache.axis.description.TypeDesc(JP_ResStatus.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ResStatus"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
