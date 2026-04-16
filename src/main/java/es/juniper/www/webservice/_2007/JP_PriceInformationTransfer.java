/**
 * JP_PriceInformationTransfer.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_PriceInformationTransfer  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_TransferInfo transferInfo;

    private es.juniper.www.webservice._2007.JP_TransferOption[] transferOptions;

    private es.juniper.www.webservice._2007.JP_Price[] prices;

    private es.juniper.www.webservice._2007.JP_Origin[] origins;

    private es.juniper.www.webservice._2007.JP_Destination[] destinations;

    public JP_PriceInformationTransfer() {
    }

    public JP_PriceInformationTransfer(
           es.juniper.www.webservice._2007.JP_TransferInfo transferInfo,
           es.juniper.www.webservice._2007.JP_TransferOption[] transferOptions,
           es.juniper.www.webservice._2007.JP_Price[] prices,
           es.juniper.www.webservice._2007.JP_Origin[] origins,
           es.juniper.www.webservice._2007.JP_Destination[] destinations) {
           this.transferInfo = transferInfo;
           this.transferOptions = transferOptions;
           this.prices = prices;
           this.origins = origins;
           this.destinations = destinations;
    }


    /**
     * Gets the transferInfo value for this JP_PriceInformationTransfer.
     * 
     * @return transferInfo
     */
    public es.juniper.www.webservice._2007.JP_TransferInfo getTransferInfo() {
        return transferInfo;
    }


    /**
     * Sets the transferInfo value for this JP_PriceInformationTransfer.
     * 
     * @param transferInfo
     */
    public void setTransferInfo(es.juniper.www.webservice._2007.JP_TransferInfo transferInfo) {
        this.transferInfo = transferInfo;
    }


    /**
     * Gets the transferOptions value for this JP_PriceInformationTransfer.
     * 
     * @return transferOptions
     */
    public es.juniper.www.webservice._2007.JP_TransferOption[] getTransferOptions() {
        return transferOptions;
    }


    /**
     * Sets the transferOptions value for this JP_PriceInformationTransfer.
     * 
     * @param transferOptions
     */
    public void setTransferOptions(es.juniper.www.webservice._2007.JP_TransferOption[] transferOptions) {
        this.transferOptions = transferOptions;
    }


    /**
     * Gets the prices value for this JP_PriceInformationTransfer.
     * 
     * @return prices
     */
    public es.juniper.www.webservice._2007.JP_Price[] getPrices() {
        return prices;
    }


    /**
     * Sets the prices value for this JP_PriceInformationTransfer.
     * 
     * @param prices
     */
    public void setPrices(es.juniper.www.webservice._2007.JP_Price[] prices) {
        this.prices = prices;
    }


    /**
     * Gets the origins value for this JP_PriceInformationTransfer.
     * 
     * @return origins
     */
    public es.juniper.www.webservice._2007.JP_Origin[] getOrigins() {
        return origins;
    }


    /**
     * Sets the origins value for this JP_PriceInformationTransfer.
     * 
     * @param origins
     */
    public void setOrigins(es.juniper.www.webservice._2007.JP_Origin[] origins) {
        this.origins = origins;
    }


    /**
     * Gets the destinations value for this JP_PriceInformationTransfer.
     * 
     * @return destinations
     */
    public es.juniper.www.webservice._2007.JP_Destination[] getDestinations() {
        return destinations;
    }


    /**
     * Sets the destinations value for this JP_PriceInformationTransfer.
     * 
     * @param destinations
     */
    public void setDestinations(es.juniper.www.webservice._2007.JP_Destination[] destinations) {
        this.destinations = destinations;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_PriceInformationTransfer)) return false;
        JP_PriceInformationTransfer other = (JP_PriceInformationTransfer) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.transferInfo==null && other.getTransferInfo()==null) || 
             (this.transferInfo!=null &&
              this.transferInfo.equals(other.getTransferInfo()))) &&
            ((this.transferOptions==null && other.getTransferOptions()==null) || 
             (this.transferOptions!=null &&
              java.util.Arrays.equals(this.transferOptions, other.getTransferOptions()))) &&
            ((this.prices==null && other.getPrices()==null) || 
             (this.prices!=null &&
              java.util.Arrays.equals(this.prices, other.getPrices()))) &&
            ((this.origins==null && other.getOrigins()==null) || 
             (this.origins!=null &&
              java.util.Arrays.equals(this.origins, other.getOrigins()))) &&
            ((this.destinations==null && other.getDestinations()==null) || 
             (this.destinations!=null &&
              java.util.Arrays.equals(this.destinations, other.getDestinations())));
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
        if (getTransferInfo() != null) {
            _hashCode += getTransferInfo().hashCode();
        }
        if (getTransferOptions() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getTransferOptions());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getTransferOptions(), i);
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
        if (getOrigins() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getOrigins());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getOrigins(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getDestinations() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getDestinations());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getDestinations(), i);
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
        new org.apache.axis.description.TypeDesc(JP_PriceInformationTransfer.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PriceInformationTransfer"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("transferInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TransferInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("transferOptions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TransferOptions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferOption"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TransferOption"));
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
        elemField.setFieldName("origins");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Origins"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Origin"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Origin"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("destinations");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Destinations"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Destination"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Destination"));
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
