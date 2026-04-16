/**
 * JP_PriceInformationPackage.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_PriceInformationPackage  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_PackageInfo packageInfo;

    private es.juniper.www.webservice._2007.JP_PackageStay[] stays;

    private es.juniper.www.webservice._2007.JP_PackageAdditionalElements additionalElements;

    private es.juniper.www.webservice._2007.JP_Price[] prices;

    private es.juniper.www.webservice._2007.JP_PackageInfoAFIPAmount[] AFIPInformation;

    public JP_PriceInformationPackage() {
    }

    public JP_PriceInformationPackage(
           es.juniper.www.webservice._2007.JP_PackageInfo packageInfo,
           es.juniper.www.webservice._2007.JP_PackageStay[] stays,
           es.juniper.www.webservice._2007.JP_PackageAdditionalElements additionalElements,
           es.juniper.www.webservice._2007.JP_Price[] prices,
           es.juniper.www.webservice._2007.JP_PackageInfoAFIPAmount[] AFIPInformation) {
           this.packageInfo = packageInfo;
           this.stays = stays;
           this.additionalElements = additionalElements;
           this.prices = prices;
           this.AFIPInformation = AFIPInformation;
    }


    /**
     * Gets the packageInfo value for this JP_PriceInformationPackage.
     * 
     * @return packageInfo
     */
    public es.juniper.www.webservice._2007.JP_PackageInfo getPackageInfo() {
        return packageInfo;
    }


    /**
     * Sets the packageInfo value for this JP_PriceInformationPackage.
     * 
     * @param packageInfo
     */
    public void setPackageInfo(es.juniper.www.webservice._2007.JP_PackageInfo packageInfo) {
        this.packageInfo = packageInfo;
    }


    /**
     * Gets the stays value for this JP_PriceInformationPackage.
     * 
     * @return stays
     */
    public es.juniper.www.webservice._2007.JP_PackageStay[] getStays() {
        return stays;
    }


    /**
     * Sets the stays value for this JP_PriceInformationPackage.
     * 
     * @param stays
     */
    public void setStays(es.juniper.www.webservice._2007.JP_PackageStay[] stays) {
        this.stays = stays;
    }


    /**
     * Gets the additionalElements value for this JP_PriceInformationPackage.
     * 
     * @return additionalElements
     */
    public es.juniper.www.webservice._2007.JP_PackageAdditionalElements getAdditionalElements() {
        return additionalElements;
    }


    /**
     * Sets the additionalElements value for this JP_PriceInformationPackage.
     * 
     * @param additionalElements
     */
    public void setAdditionalElements(es.juniper.www.webservice._2007.JP_PackageAdditionalElements additionalElements) {
        this.additionalElements = additionalElements;
    }


    /**
     * Gets the prices value for this JP_PriceInformationPackage.
     * 
     * @return prices
     */
    public es.juniper.www.webservice._2007.JP_Price[] getPrices() {
        return prices;
    }


    /**
     * Sets the prices value for this JP_PriceInformationPackage.
     * 
     * @param prices
     */
    public void setPrices(es.juniper.www.webservice._2007.JP_Price[] prices) {
        this.prices = prices;
    }


    /**
     * Gets the AFIPInformation value for this JP_PriceInformationPackage.
     * 
     * @return AFIPInformation
     */
    public es.juniper.www.webservice._2007.JP_PackageInfoAFIPAmount[] getAFIPInformation() {
        return AFIPInformation;
    }


    /**
     * Sets the AFIPInformation value for this JP_PriceInformationPackage.
     * 
     * @param AFIPInformation
     */
    public void setAFIPInformation(es.juniper.www.webservice._2007.JP_PackageInfoAFIPAmount[] AFIPInformation) {
        this.AFIPInformation = AFIPInformation;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_PriceInformationPackage)) return false;
        JP_PriceInformationPackage other = (JP_PriceInformationPackage) obj;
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
            ((this.stays==null && other.getStays()==null) || 
             (this.stays!=null &&
              java.util.Arrays.equals(this.stays, other.getStays()))) &&
            ((this.additionalElements==null && other.getAdditionalElements()==null) || 
             (this.additionalElements!=null &&
              this.additionalElements.equals(other.getAdditionalElements()))) &&
            ((this.prices==null && other.getPrices()==null) || 
             (this.prices!=null &&
              java.util.Arrays.equals(this.prices, other.getPrices()))) &&
            ((this.AFIPInformation==null && other.getAFIPInformation()==null) || 
             (this.AFIPInformation!=null &&
              java.util.Arrays.equals(this.AFIPInformation, other.getAFIPInformation())));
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
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_PriceInformationPackage.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PriceInformationPackage"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("packageInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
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
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("prices");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Prices"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Price"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Price"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("AFIPInformation");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AFIPInformation"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageInfoAFIPAmount"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AFIPAmount"));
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
