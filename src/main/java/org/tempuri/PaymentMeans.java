/**
 * PaymentMeans.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class PaymentMeans implements java.io.Serializable {
    private java.lang.String _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected PaymentMeans(java.lang.String value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final java.lang.String _None = "None";
    public static final java.lang.String _CreditCard = "CreditCard";
    public static final java.lang.String _Certificate = "Certificate";
    public static final java.lang.String _Electronic = "Electronic";
    public static final java.lang.String _ElectronicPayu = "ElectronicPayu";
    public static final java.lang.String _Arrival = "Arrival";
    public static final java.lang.String _Store = "Store";
    public static final java.lang.String _Cash = "Cash";
    public static final java.lang.String _Credit = "Credit";
    public static final java.lang.String _Deposit = "Deposit";
    public static final java.lang.String _WireTransfer = "WireTransfer";
    public static final java.lang.String _Virtual = "Virtual";
    public static final java.lang.String _Points = "Points";
    public static final java.lang.String _Coupon = "Coupon";
    public static final java.lang.String _PromiseGuarantee = "PromiseGuarantee";
    public static final java.lang.String _ExpressGuarantee = "ExpressGuarantee";
    public static final java.lang.String _GuaranteeCredit = "GuaranteeCredit";
    public static final java.lang.String _MicroCredit = "MicroCredit";
    public static final java.lang.String _OffPayment = "OffPayment";
    public static final PaymentMeans None = new PaymentMeans(_None);
    public static final PaymentMeans CreditCard = new PaymentMeans(_CreditCard);
    public static final PaymentMeans Certificate = new PaymentMeans(_Certificate);
    public static final PaymentMeans Electronic = new PaymentMeans(_Electronic);
    public static final PaymentMeans ElectronicPayu = new PaymentMeans(_ElectronicPayu);
    public static final PaymentMeans Arrival = new PaymentMeans(_Arrival);
    public static final PaymentMeans Store = new PaymentMeans(_Store);
    public static final PaymentMeans Cash = new PaymentMeans(_Cash);
    public static final PaymentMeans Credit = new PaymentMeans(_Credit);
    public static final PaymentMeans Deposit = new PaymentMeans(_Deposit);
    public static final PaymentMeans WireTransfer = new PaymentMeans(_WireTransfer);
    public static final PaymentMeans Virtual = new PaymentMeans(_Virtual);
    public static final PaymentMeans Points = new PaymentMeans(_Points);
    public static final PaymentMeans Coupon = new PaymentMeans(_Coupon);
    public static final PaymentMeans PromiseGuarantee = new PaymentMeans(_PromiseGuarantee);
    public static final PaymentMeans ExpressGuarantee = new PaymentMeans(_ExpressGuarantee);
    public static final PaymentMeans GuaranteeCredit = new PaymentMeans(_GuaranteeCredit);
    public static final PaymentMeans MicroCredit = new PaymentMeans(_MicroCredit);
    public static final PaymentMeans OffPayment = new PaymentMeans(_OffPayment);
    public java.lang.String getValue() { return _value_;}
    public static PaymentMeans fromValue(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        PaymentMeans enumeration = (PaymentMeans)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static PaymentMeans fromString(java.lang.String value)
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
        new org.apache.axis.description.TypeDesc(PaymentMeans.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "PaymentMeans"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
