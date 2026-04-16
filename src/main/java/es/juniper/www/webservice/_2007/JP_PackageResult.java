/**
 * JP_PackageResult.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_PackageResult  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_PackageInfo packageInfo;

    private es.juniper.www.webservice._2007.JP_PackageInfoAFIPAmount[] AFIPInformation;

    private es.juniper.www.webservice._2007.JP_Price[] prices;

    private es.juniper.www.webservice._2007.JP_PackageStay[] stays;

    private es.juniper.www.webservice._2007.JP_PackageAdditionalElements additionalElements;

    private boolean recommended;  // attribute

    private boolean bestDeal;  // attribute

    private boolean lastMinute;  // attribute

    private java.util.Date start;  // attribute

    private java.util.Date end;  // attribute

    private int originZone;  // attribute

    private int destinationZone;  // attribute

    private java.lang.String code;  // attribute

    private es.juniper.www.webservice._2007.JP_AvailStatus status;  // attribute

    private java.lang.String ratePlanCode;  // attribute

    public JP_PackageResult() {
    }

    public JP_PackageResult(
           es.juniper.www.webservice._2007.JP_PackageInfo packageInfo,
           es.juniper.www.webservice._2007.JP_PackageInfoAFIPAmount[] AFIPInformation,
           es.juniper.www.webservice._2007.JP_Price[] prices,
           es.juniper.www.webservice._2007.JP_PackageStay[] stays,
           es.juniper.www.webservice._2007.JP_PackageAdditionalElements additionalElements,
           boolean recommended,
           boolean bestDeal,
           boolean lastMinute,
           java.util.Date start,
           java.util.Date end,
           int originZone,
           int destinationZone,
           java.lang.String code,
           es.juniper.www.webservice._2007.JP_AvailStatus status,
           java.lang.String ratePlanCode) {
           this.packageInfo = packageInfo;
           this.AFIPInformation = AFIPInformation;
           this.prices = prices;
           this.stays = stays;
           this.additionalElements = additionalElements;
           this.recommended = recommended;
           this.bestDeal = bestDeal;
           this.lastMinute = lastMinute;
           this.start = start;
           this.end = end;
           this.originZone = originZone;
           this.destinationZone = destinationZone;
           this.code = code;
           this.status = status;
           this.ratePlanCode = ratePlanCode;
    }


    /**
     * Gets the packageInfo value for this JP_PackageResult.
     * 
     * @return packageInfo
     */
    public es.juniper.www.webservice._2007.JP_PackageInfo getPackageInfo() {
        return packageInfo;
    }


    /**
     * Sets the packageInfo value for this JP_PackageResult.
     * 
     * @param packageInfo
     */
    public void setPackageInfo(es.juniper.www.webservice._2007.JP_PackageInfo packageInfo) {
        this.packageInfo = packageInfo;
    }


    /**
     * Gets the AFIPInformation value for this JP_PackageResult.
     * 
     * @return AFIPInformation
     */
    public es.juniper.www.webservice._2007.JP_PackageInfoAFIPAmount[] getAFIPInformation() {
        return AFIPInformation;
    }


    /**
     * Sets the AFIPInformation value for this JP_PackageResult.
     * 
     * @param AFIPInformation
     */
    public void setAFIPInformation(es.juniper.www.webservice._2007.JP_PackageInfoAFIPAmount[] AFIPInformation) {
        this.AFIPInformation = AFIPInformation;
    }


    /**
     * Gets the prices value for this JP_PackageResult.
     * 
     * @return prices
     */
    public es.juniper.www.webservice._2007.JP_Price[] getPrices() {
        return prices;
    }


    /**
     * Sets the prices value for this JP_PackageResult.
     * 
     * @param prices
     */
    public void setPrices(es.juniper.www.webservice._2007.JP_Price[] prices) {
        this.prices = prices;
    }


    /**
     * Gets the stays value for this JP_PackageResult.
     * 
     * @return stays
     */
    public es.juniper.www.webservice._2007.JP_PackageStay[] getStays() {
        return stays;
    }


    /**
     * Sets the stays value for this JP_PackageResult.
     * 
     * @param stays
     */
    public void setStays(es.juniper.www.webservice._2007.JP_PackageStay[] stays) {
        this.stays = stays;
    }


    /**
     * Gets the additionalElements value for this JP_PackageResult.
     * 
     * @return additionalElements
     */
    public es.juniper.www.webservice._2007.JP_PackageAdditionalElements getAdditionalElements() {
        return additionalElements;
    }


    /**
     * Sets the additionalElements value for this JP_PackageResult.
     * 
     * @param additionalElements
     */
    public void setAdditionalElements(es.juniper.www.webservice._2007.JP_PackageAdditionalElements additionalElements) {
        this.additionalElements = additionalElements;
    }


    /**
     * Gets the recommended value for this JP_PackageResult.
     * 
     * @return recommended
     */
    public boolean isRecommended() {
        return recommended;
    }


    /**
     * Sets the recommended value for this JP_PackageResult.
     * 
     * @param recommended
     */
    public void setRecommended(boolean recommended) {
        this.recommended = recommended;
    }


    /**
     * Gets the bestDeal value for this JP_PackageResult.
     * 
     * @return bestDeal
     */
    public boolean isBestDeal() {
        return bestDeal;
    }


    /**
     * Sets the bestDeal value for this JP_PackageResult.
     * 
     * @param bestDeal
     */
    public void setBestDeal(boolean bestDeal) {
        this.bestDeal = bestDeal;
    }


    /**
     * Gets the lastMinute value for this JP_PackageResult.
     * 
     * @return lastMinute
     */
    public boolean isLastMinute() {
        return lastMinute;
    }


    /**
     * Sets the lastMinute value for this JP_PackageResult.
     * 
     * @param lastMinute
     */
    public void setLastMinute(boolean lastMinute) {
        this.lastMinute = lastMinute;
    }


    /**
     * Gets the start value for this JP_PackageResult.
     * 
     * @return start
     */
    public java.util.Date getStart() {
        return start;
    }


    /**
     * Sets the start value for this JP_PackageResult.
     * 
     * @param start
     */
    public void setStart(java.util.Date start) {
        this.start = start;
    }


    /**
     * Gets the end value for this JP_PackageResult.
     * 
     * @return end
     */
    public java.util.Date getEnd() {
        return end;
    }


    /**
     * Sets the end value for this JP_PackageResult.
     * 
     * @param end
     */
    public void setEnd(java.util.Date end) {
        this.end = end;
    }


    /**
     * Gets the originZone value for this JP_PackageResult.
     * 
     * @return originZone
     */
    public int getOriginZone() {
        return originZone;
    }


    /**
     * Sets the originZone value for this JP_PackageResult.
     * 
     * @param originZone
     */
    public void setOriginZone(int originZone) {
        this.originZone = originZone;
    }


    /**
     * Gets the destinationZone value for this JP_PackageResult.
     * 
     * @return destinationZone
     */
    public int getDestinationZone() {
        return destinationZone;
    }


    /**
     * Sets the destinationZone value for this JP_PackageResult.
     * 
     * @param destinationZone
     */
    public void setDestinationZone(int destinationZone) {
        this.destinationZone = destinationZone;
    }


    /**
     * Gets the code value for this JP_PackageResult.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_PackageResult.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }


    /**
     * Gets the status value for this JP_PackageResult.
     * 
     * @return status
     */
    public es.juniper.www.webservice._2007.JP_AvailStatus getStatus() {
        return status;
    }


    /**
     * Sets the status value for this JP_PackageResult.
     * 
     * @param status
     */
    public void setStatus(es.juniper.www.webservice._2007.JP_AvailStatus status) {
        this.status = status;
    }


    /**
     * Gets the ratePlanCode value for this JP_PackageResult.
     * 
     * @return ratePlanCode
     */
    public java.lang.String getRatePlanCode() {
        return ratePlanCode;
    }


    /**
     * Sets the ratePlanCode value for this JP_PackageResult.
     * 
     * @param ratePlanCode
     */
    public void setRatePlanCode(java.lang.String ratePlanCode) {
        this.ratePlanCode = ratePlanCode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_PackageResult)) return false;
        JP_PackageResult other = (JP_PackageResult) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.packageInfo==null && other.getPackageInfo()==null) || 
             (this.packageInfo!=null &&
              this.packageInfo.equals(other.getPackageInfo()))) &&
            ((this.AFIPInformation==null && other.getAFIPInformation()==null) || 
             (this.AFIPInformation!=null &&
              java.util.Arrays.equals(this.AFIPInformation, other.getAFIPInformation()))) &&
            ((this.prices==null && other.getPrices()==null) || 
             (this.prices!=null &&
              java.util.Arrays.equals(this.prices, other.getPrices()))) &&
            ((this.stays==null && other.getStays()==null) || 
             (this.stays!=null &&
              java.util.Arrays.equals(this.stays, other.getStays()))) &&
            ((this.additionalElements==null && other.getAdditionalElements()==null) || 
             (this.additionalElements!=null &&
              this.additionalElements.equals(other.getAdditionalElements()))) &&
            this.recommended == other.isRecommended() &&
            this.bestDeal == other.isBestDeal() &&
            this.lastMinute == other.isLastMinute() &&
            ((this.start==null && other.getStart()==null) || 
             (this.start!=null &&
              this.start.equals(other.getStart()))) &&
            ((this.end==null && other.getEnd()==null) || 
             (this.end!=null &&
              this.end.equals(other.getEnd()))) &&
            this.originZone == other.getOriginZone() &&
            this.destinationZone == other.getDestinationZone() &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            ((this.status==null && other.getStatus()==null) || 
             (this.status!=null &&
              this.status.equals(other.getStatus()))) &&
            ((this.ratePlanCode==null && other.getRatePlanCode()==null) || 
             (this.ratePlanCode!=null &&
              this.ratePlanCode.equals(other.getRatePlanCode())));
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
        if (getPackageInfo() != null) {
            _hashCode += getPackageInfo().hashCode();
        }
        if (getAFIPInformation() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAFIPInformation());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAFIPInformation(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getPrices() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getPrices());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getPrices(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getStays() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getStays());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getStays(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getAdditionalElements() != null) {
            _hashCode += getAdditionalElements().hashCode();
        }
        _hashCode += (isRecommended() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isBestDeal() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isLastMinute() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        if (getStart() != null) {
            _hashCode += getStart().hashCode();
        }
        if (getEnd() != null) {
            _hashCode += getEnd().hashCode();
        }
        _hashCode += getOriginZone();
        _hashCode += getDestinationZone();
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        if (getStatus() != null) {
            _hashCode += getStatus().hashCode();
        }
        if (getRatePlanCode() != null) {
            _hashCode += getRatePlanCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_PackageResult.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageResult"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("recommended");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Recommended"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("bestDeal");
        attrField.setXmlName(new javax.xml.namespace.QName("", "BestDeal"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("lastMinute");
        attrField.setXmlName(new javax.xml.namespace.QName("", "LastMinute"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("start");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Start"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("end");
        attrField.setXmlName(new javax.xml.namespace.QName("", "End"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("originZone");
        attrField.setXmlName(new javax.xml.namespace.QName("", "OriginZone"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("destinationZone");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DestinationZone"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("status");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Status"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AvailStatus"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("ratePlanCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RatePlanCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("packageInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("AFIPInformation");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AFIPInformation"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageInfoAFIPAmount"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AFIPAmount"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("prices");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Prices"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Price"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Price"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("stays");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Stays"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageStay"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Stay"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("additionalElements");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AdditionalElements"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageAdditionalElements"));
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
