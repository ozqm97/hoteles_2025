/**
 * JP_CommonPriceBreakdown.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_CommonPriceBreakdown  implements java.io.Serializable {
    private int[] ttaCodes;

    private es.juniper.www.webservice._2007.JP_CommonPriceBreakdownReduced total;

    private es.juniper.www.webservice._2007.JP_CommonPriceBreakdownReduced commission;

    private es.juniper.www.webservice._2007.JP_CommonPriceBreakdownType type;  // attribute

    private java.lang.String name;  // attribute

    private double value;  // attribute

    private boolean isFix;  // attribute

    private double taxAAmount;  // attribute

    private double taxBAmount;  // attribute

    private boolean byNight;  // attribute

    private boolean commissionable;  // attribute

    private boolean included;  // attribute

    public JP_CommonPriceBreakdown() {
    }

    public JP_CommonPriceBreakdown(
           int[] ttaCodes,
           es.juniper.www.webservice._2007.JP_CommonPriceBreakdownReduced total,
           es.juniper.www.webservice._2007.JP_CommonPriceBreakdownReduced commission,
           es.juniper.www.webservice._2007.JP_CommonPriceBreakdownType type,
           java.lang.String name,
           double value,
           boolean isFix,
           double taxAAmount,
           double taxBAmount,
           boolean byNight,
           boolean commissionable,
           boolean included) {
           this.ttaCodes = ttaCodes;
           this.total = total;
           this.commission = commission;
           this.type = type;
           this.name = name;
           this.value = value;
           this.isFix = isFix;
           this.taxAAmount = taxAAmount;
           this.taxBAmount = taxBAmount;
           this.byNight = byNight;
           this.commissionable = commissionable;
           this.included = included;
    }


    /**
     * Gets the ttaCodes value for this JP_CommonPriceBreakdown.
     * 
     * @return ttaCodes
     */
    public int[] getTtaCodes() {
        return ttaCodes;
    }


    /**
     * Sets the ttaCodes value for this JP_CommonPriceBreakdown.
     * 
     * @param ttaCodes
     */
    public void setTtaCodes(int[] ttaCodes) {
        this.ttaCodes = ttaCodes;
    }


    /**
     * Gets the total value for this JP_CommonPriceBreakdown.
     * 
     * @return total
     */
    public es.juniper.www.webservice._2007.JP_CommonPriceBreakdownReduced getTotal() {
        return total;
    }


    /**
     * Sets the total value for this JP_CommonPriceBreakdown.
     * 
     * @param total
     */
    public void setTotal(es.juniper.www.webservice._2007.JP_CommonPriceBreakdownReduced total) {
        this.total = total;
    }


    /**
     * Gets the commission value for this JP_CommonPriceBreakdown.
     * 
     * @return commission
     */
    public es.juniper.www.webservice._2007.JP_CommonPriceBreakdownReduced getCommission() {
        return commission;
    }


    /**
     * Sets the commission value for this JP_CommonPriceBreakdown.
     * 
     * @param commission
     */
    public void setCommission(es.juniper.www.webservice._2007.JP_CommonPriceBreakdownReduced commission) {
        this.commission = commission;
    }


    /**
     * Gets the type value for this JP_CommonPriceBreakdown.
     * 
     * @return type
     */
    public es.juniper.www.webservice._2007.JP_CommonPriceBreakdownType getType() {
        return type;
    }


    /**
     * Sets the type value for this JP_CommonPriceBreakdown.
     * 
     * @param type
     */
    public void setType(es.juniper.www.webservice._2007.JP_CommonPriceBreakdownType type) {
        this.type = type;
    }


    /**
     * Gets the name value for this JP_CommonPriceBreakdown.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JP_CommonPriceBreakdown.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the value value for this JP_CommonPriceBreakdown.
     * 
     * @return value
     */
    public double getValue() {
        return value;
    }


    /**
     * Sets the value value for this JP_CommonPriceBreakdown.
     * 
     * @param value
     */
    public void setValue(double value) {
        this.value = value;
    }


    /**
     * Gets the isFix value for this JP_CommonPriceBreakdown.
     * 
     * @return isFix
     */
    public boolean isIsFix() {
        return isFix;
    }


    /**
     * Sets the isFix value for this JP_CommonPriceBreakdown.
     * 
     * @param isFix
     */
    public void setIsFix(boolean isFix) {
        this.isFix = isFix;
    }


    /**
     * Gets the taxAAmount value for this JP_CommonPriceBreakdown.
     * 
     * @return taxAAmount
     */
    public double getTaxAAmount() {
        return taxAAmount;
    }


    /**
     * Sets the taxAAmount value for this JP_CommonPriceBreakdown.
     * 
     * @param taxAAmount
     */
    public void setTaxAAmount(double taxAAmount) {
        this.taxAAmount = taxAAmount;
    }


    /**
     * Gets the taxBAmount value for this JP_CommonPriceBreakdown.
     * 
     * @return taxBAmount
     */
    public double getTaxBAmount() {
        return taxBAmount;
    }


    /**
     * Sets the taxBAmount value for this JP_CommonPriceBreakdown.
     * 
     * @param taxBAmount
     */
    public void setTaxBAmount(double taxBAmount) {
        this.taxBAmount = taxBAmount;
    }


    /**
     * Gets the byNight value for this JP_CommonPriceBreakdown.
     * 
     * @return byNight
     */
    public boolean isByNight() {
        return byNight;
    }


    /**
     * Sets the byNight value for this JP_CommonPriceBreakdown.
     * 
     * @param byNight
     */
    public void setByNight(boolean byNight) {
        this.byNight = byNight;
    }


    /**
     * Gets the commissionable value for this JP_CommonPriceBreakdown.
     * 
     * @return commissionable
     */
    public boolean isCommissionable() {
        return commissionable;
    }


    /**
     * Sets the commissionable value for this JP_CommonPriceBreakdown.
     * 
     * @param commissionable
     */
    public void setCommissionable(boolean commissionable) {
        this.commissionable = commissionable;
    }


    /**
     * Gets the included value for this JP_CommonPriceBreakdown.
     * 
     * @return included
     */
    public boolean isIncluded() {
        return included;
    }


    /**
     * Sets the included value for this JP_CommonPriceBreakdown.
     * 
     * @param included
     */
    public void setIncluded(boolean included) {
        this.included = included;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_CommonPriceBreakdown)) return false;
        JP_CommonPriceBreakdown other = (JP_CommonPriceBreakdown) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.ttaCodes==null && other.getTtaCodes()==null) || 
             (this.ttaCodes!=null &&
              java.util.Arrays.equals(this.ttaCodes, other.getTtaCodes()))) &&
            ((this.total==null && other.getTotal()==null) || 
             (this.total!=null &&
              this.total.equals(other.getTotal()))) &&
            ((this.commission==null && other.getCommission()==null) || 
             (this.commission!=null &&
              this.commission.equals(other.getCommission()))) &&
            ((this.type==null && other.getType()==null) || 
             (this.type!=null &&
              this.type.equals(other.getType()))) &&
            ((this.name==null && other.getName()==null) || 
             (this.name!=null &&
              this.name.equals(other.getName()))) &&
            this.value == other.getValue() &&
            this.isFix == other.isIsFix() &&
            this.taxAAmount == other.getTaxAAmount() &&
            this.taxBAmount == other.getTaxBAmount() &&
            this.byNight == other.isByNight() &&
            this.commissionable == other.isCommissionable() &&
            this.included == other.isIncluded();
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = 1;
        if (getTtaCodes() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getTtaCodes());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getTtaCodes(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getTotal() != null) {
            _hashCode += getTotal().hashCode();
        }
        if (getCommission() != null) {
            _hashCode += getCommission().hashCode();
        }
        if (getType() != null) {
            _hashCode += getType().hashCode();
        }
        if (getName() != null) {
            _hashCode += getName().hashCode();
        }
        _hashCode += new Double(getValue()).hashCode();
        _hashCode += (isIsFix() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += new Double(getTaxAAmount()).hashCode();
        _hashCode += new Double(getTaxBAmount()).hashCode();
        _hashCode += (isByNight() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isCommissionable() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isIncluded() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_CommonPriceBreakdown.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CommonPriceBreakdown"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("type");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Type"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_CommonPriceBreakdown>Type"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("name");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Name"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("value");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Value"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "double"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("isFix");
        attrField.setXmlName(new javax.xml.namespace.QName("", "IsFix"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("taxAAmount");
        attrField.setXmlName(new javax.xml.namespace.QName("", "TaxAAmount"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "double"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("taxBAmount");
        attrField.setXmlName(new javax.xml.namespace.QName("", "TaxBAmount"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "double"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("byNight");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ByNight"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("commissionable");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Commissionable"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("included");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Included"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ttaCodes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TtaCodes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TtaCode"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("total");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Total"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CommonPriceBreakdownReduced"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("commission");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Commission"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CommonPriceBreakdownReduced"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
    }

    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

    /**
     * Get Custom Serializer
     */
    public static org.apache.axis.encoding.Serializer getSerializer(
           java.lang.String mechType, 
           java.lang.Class _javaType,  
           javax.xml.namespace.QName _xmlType) {
        return 
          new  org.apache.axis.encoding.ser.BeanSerializer(
            _javaType, _xmlType, typeDesc);
    }

    /**
     * Get Custom Deserializer
     */
    public static org.apache.axis.encoding.Deserializer getDeserializer(
           java.lang.String mechType, 
           java.lang.Class _javaType,  
           javax.xml.namespace.QName _xmlType) {
        return 
          new  org.apache.axis.encoding.ser.BeanDeserializer(
            _javaType, _xmlType, typeDesc);
    }

}
