/**
 * JP_CreditCardType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_CreditCardType implements java.io.Serializable {
    private java.lang.String _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected JP_CreditCardType(java.lang.String value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final java.lang.String _AX = "AX";
    public static final java.lang.String _CA = "CA";
    public static final java.lang.String _DC = "DC";
    public static final java.lang.String _DS = "DS";
    public static final java.lang.String _ER = "ER";
    public static final java.lang.String _IT = "IT";
    public static final java.lang.String _JC = "JC";
    public static final java.lang.String _MA = "MA";
    public static final java.lang.String _MC = "MC";
    public static final java.lang.String _NR = "NR";
    public static final java.lang.String _NT = "NT";
    public static final java.lang.String _VE = "VE";
    public static final java.lang.String _VI = "VI";
    public static final java.lang.String _OT = "OT";
    public static final JP_CreditCardType AX = new JP_CreditCardType(_AX);
    public static final JP_CreditCardType CA = new JP_CreditCardType(_CA);
    public static final JP_CreditCardType DC = new JP_CreditCardType(_DC);
    public static final JP_CreditCardType DS = new JP_CreditCardType(_DS);
    public static final JP_CreditCardType ER = new JP_CreditCardType(_ER);
    public static final JP_CreditCardType IT = new JP_CreditCardType(_IT);
    public static final JP_CreditCardType JC = new JP_CreditCardType(_JC);
    public static final JP_CreditCardType MA = new JP_CreditCardType(_MA);
    public static final JP_CreditCardType MC = new JP_CreditCardType(_MC);
    public static final JP_CreditCardType NR = new JP_CreditCardType(_NR);
    public static final JP_CreditCardType NT = new JP_CreditCardType(_NT);
    public static final JP_CreditCardType VE = new JP_CreditCardType(_VE);
    public static final JP_CreditCardType VI = new JP_CreditCardType(_VI);
    public static final JP_CreditCardType OT = new JP_CreditCardType(_OT);
    public java.lang.String getValue() { return _value_;}
    public static JP_CreditCardType fromValue(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        JP_CreditCardType enumeration = (JP_CreditCardType)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static JP_CreditCardType fromString(java.lang.String value)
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
        new org.apache.axis.description.TypeDesc(JP_CreditCardType.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CreditCardType"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
