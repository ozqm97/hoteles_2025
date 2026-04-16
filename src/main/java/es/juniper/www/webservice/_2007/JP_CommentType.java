/**
 * JP_CommentType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_CommentType implements java.io.Serializable {
    private java.lang.String _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected JP_CommentType(java.lang.String value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final java.lang.String _HOT = "HOT";
    public static final java.lang.String _SUP = "SUP";
    public static final java.lang.String _CHKAV = "CHKAV";
    public static final java.lang.String _RES = "RES";
    public static final java.lang.String _INT = "INT";
    public static final java.lang.String _ESP = "ESP";
    public static final java.lang.String _ELE = "ELE";
    public static final java.lang.String _TRF = "TRF";
    public static final java.lang.String _TKT = "TKT";
    public static final java.lang.String _PAG = "PAG";
    public static final java.lang.String _OTHER = "OTHER";
    public static final JP_CommentType HOT = new JP_CommentType(_HOT);
    public static final JP_CommentType SUP = new JP_CommentType(_SUP);
    public static final JP_CommentType CHKAV = new JP_CommentType(_CHKAV);
    public static final JP_CommentType RES = new JP_CommentType(_RES);
    public static final JP_CommentType INT = new JP_CommentType(_INT);
    public static final JP_CommentType ESP = new JP_CommentType(_ESP);
    public static final JP_CommentType ELE = new JP_CommentType(_ELE);
    public static final JP_CommentType TRF = new JP_CommentType(_TRF);
    public static final JP_CommentType TKT = new JP_CommentType(_TKT);
    public static final JP_CommentType PAG = new JP_CommentType(_PAG);
    public static final JP_CommentType OTHER = new JP_CommentType(_OTHER);
    public java.lang.String getValue() { return _value_;}
    public static JP_CommentType fromValue(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        JP_CommentType enumeration = (JP_CommentType)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static JP_CommentType fromString(java.lang.String value)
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
        new org.apache.axis.description.TypeDesc(JP_CommentType.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CommentType"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
