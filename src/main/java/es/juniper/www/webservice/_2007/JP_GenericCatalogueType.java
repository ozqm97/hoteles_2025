/**
 * JP_GenericCatalogueType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_GenericCatalogueType implements java.io.Serializable {
    private java.lang.String _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected JP_GenericCatalogueType(java.lang.String value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final java.lang.String _CURRENCY = "CURRENCY";
    public static final java.lang.String _CURRENCYCONVERTER = "CURRENCYCONVERTER";
    public static final java.lang.String _FAMILYDISCOUNTS = "FAMILYDISCOUNTS";
    public static final java.lang.String _DOCTYPE = "DOCTYPE";
    public static final java.lang.String _CHANNEL = "CHANNEL";
    public static final java.lang.String _LANGUAGES = "LANGUAGES";
    public static final java.lang.String _AGENCIES = "AGENCIES";
    public static final java.lang.String _COUNTRIES = "COUNTRIES";
    public static final java.lang.String _MESSAGES = "MESSAGES";
    public static final java.lang.String _OBSERVATIONS = "OBSERVATIONS";
    public static final java.lang.String _SEARCHZONES = "SEARCHZONES";
    public static final java.lang.String _CLIENTMODULES = "CLIENTMODULES";
    public static final java.lang.String _SBQUOTATIONS = "SBQUOTATIONS";
    public static final java.lang.String _SALESCONTRACTTYPE = "SALESCONTRACTTYPE";
    public static final JP_GenericCatalogueType CURRENCY = new JP_GenericCatalogueType(_CURRENCY);
    public static final JP_GenericCatalogueType CURRENCYCONVERTER = new JP_GenericCatalogueType(_CURRENCYCONVERTER);
    public static final JP_GenericCatalogueType FAMILYDISCOUNTS = new JP_GenericCatalogueType(_FAMILYDISCOUNTS);
    public static final JP_GenericCatalogueType DOCTYPE = new JP_GenericCatalogueType(_DOCTYPE);
    public static final JP_GenericCatalogueType CHANNEL = new JP_GenericCatalogueType(_CHANNEL);
    public static final JP_GenericCatalogueType LANGUAGES = new JP_GenericCatalogueType(_LANGUAGES);
    public static final JP_GenericCatalogueType AGENCIES = new JP_GenericCatalogueType(_AGENCIES);
    public static final JP_GenericCatalogueType COUNTRIES = new JP_GenericCatalogueType(_COUNTRIES);
    public static final JP_GenericCatalogueType MESSAGES = new JP_GenericCatalogueType(_MESSAGES);
    public static final JP_GenericCatalogueType OBSERVATIONS = new JP_GenericCatalogueType(_OBSERVATIONS);
    public static final JP_GenericCatalogueType SEARCHZONES = new JP_GenericCatalogueType(_SEARCHZONES);
    public static final JP_GenericCatalogueType CLIENTMODULES = new JP_GenericCatalogueType(_CLIENTMODULES);
    public static final JP_GenericCatalogueType SBQUOTATIONS = new JP_GenericCatalogueType(_SBQUOTATIONS);
    public static final JP_GenericCatalogueType SALESCONTRACTTYPE = new JP_GenericCatalogueType(_SALESCONTRACTTYPE);
    public java.lang.String getValue() { return _value_;}
    public static JP_GenericCatalogueType fromValue(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        JP_GenericCatalogueType enumeration = (JP_GenericCatalogueType)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static JP_GenericCatalogueType fromString(java.lang.String value)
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
        new org.apache.axis.description.TypeDesc(JP_GenericCatalogueType.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_GenericCatalogueType"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
