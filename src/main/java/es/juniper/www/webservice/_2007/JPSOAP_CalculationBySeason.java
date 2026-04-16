/**
 * JPSOAP_CalculationBySeason.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_CalculationBySeason implements java.io.Serializable {
    private java.lang.String _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected JPSOAP_CalculationBySeason(java.lang.String value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final java.lang.String _PerNight = "PerNight";
    public static final java.lang.String _PeriodWithMoreNightsApplyFirstNightPriceIfCoincidence = "PeriodWithMoreNightsApplyFirstNightPriceIfCoincidence";
    public static final java.lang.String _PeriodWithMoreNightsApplyMostExpensivePriceIfCoincidence = "PeriodWithMoreNightsApplyMostExpensivePriceIfCoincidence";
    public static final java.lang.String _PeriodWithMoreNightsApplyCheapestPriceIfCoincidence = "PeriodWithMoreNightsApplyCheapestPriceIfCoincidence";
    public static final java.lang.String _FirstNightPrice = "FirstNightPrice";
    public static final JPSOAP_CalculationBySeason PerNight = new JPSOAP_CalculationBySeason(_PerNight);
    public static final JPSOAP_CalculationBySeason PeriodWithMoreNightsApplyFirstNightPriceIfCoincidence = new JPSOAP_CalculationBySeason(_PeriodWithMoreNightsApplyFirstNightPriceIfCoincidence);
    public static final JPSOAP_CalculationBySeason PeriodWithMoreNightsApplyMostExpensivePriceIfCoincidence = new JPSOAP_CalculationBySeason(_PeriodWithMoreNightsApplyMostExpensivePriceIfCoincidence);
    public static final JPSOAP_CalculationBySeason PeriodWithMoreNightsApplyCheapestPriceIfCoincidence = new JPSOAP_CalculationBySeason(_PeriodWithMoreNightsApplyCheapestPriceIfCoincidence);
    public static final JPSOAP_CalculationBySeason FirstNightPrice = new JPSOAP_CalculationBySeason(_FirstNightPrice);
    public java.lang.String getValue() { return _value_;}
    public static JPSOAP_CalculationBySeason fromValue(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        JPSOAP_CalculationBySeason enumeration = (JPSOAP_CalculationBySeason)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static JPSOAP_CalculationBySeason fromString(java.lang.String value)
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
        new org.apache.axis.description.TypeDesc(JPSOAP_CalculationBySeason.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_CalculationBySeason"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
