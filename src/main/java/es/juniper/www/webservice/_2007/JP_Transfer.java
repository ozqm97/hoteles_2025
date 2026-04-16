/**
 * JP_Transfer.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_Transfer  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_TransferInfo transferInfo;

    private es.juniper.www.webservice._2007.JP_TransferOption[] transferOptions;

    private es.juniper.www.webservice._2007.JP_TransferBookingInfo transferBookingInfo;

    private es.juniper.www.webservice._2007.JP_Origin[] origins;

    private es.juniper.www.webservice._2007.JP_Destination[] destinations;

    private java.lang.String code;  // attribute

    private java.lang.String ICode;  // attribute

    private boolean searchMore;  // attribute

    private int order;  // attribute

    public JP_Transfer() {
    }

    public JP_Transfer(
           es.juniper.www.webservice._2007.JP_TransferInfo transferInfo,
           es.juniper.www.webservice._2007.JP_TransferOption[] transferOptions,
           es.juniper.www.webservice._2007.JP_TransferBookingInfo transferBookingInfo,
           es.juniper.www.webservice._2007.JP_Origin[] origins,
           es.juniper.www.webservice._2007.JP_Destination[] destinations,
           java.lang.String code,
           java.lang.String ICode,
           boolean searchMore,
           int order) {
           this.transferInfo = transferInfo;
           this.transferOptions = transferOptions;
           this.transferBookingInfo = transferBookingInfo;
           this.origins = origins;
           this.destinations = destinations;
           this.code = code;
           this.ICode = ICode;
           this.searchMore = searchMore;
           this.order = order;
    }


    /**
     * Gets the transferInfo value for this JP_Transfer.
     * 
     * @return transferInfo
     */
    public es.juniper.www.webservice._2007.JP_TransferInfo getTransferInfo() {
        return transferInfo;
    }


    /**
     * Sets the transferInfo value for this JP_Transfer.
     * 
     * @param transferInfo
     */
    public void setTransferInfo(es.juniper.www.webservice._2007.JP_TransferInfo transferInfo) {
        this.transferInfo = transferInfo;
    }


    /**
     * Gets the transferOptions value for this JP_Transfer.
     * 
     * @return transferOptions
     */
    public es.juniper.www.webservice._2007.JP_TransferOption[] getTransferOptions() {
        return transferOptions;
    }


    /**
     * Sets the transferOptions value for this JP_Transfer.
     * 
     * @param transferOptions
     */
    public void setTransferOptions(es.juniper.www.webservice._2007.JP_TransferOption[] transferOptions) {
        this.transferOptions = transferOptions;
    }


    /**
     * Gets the transferBookingInfo value for this JP_Transfer.
     * 
     * @return transferBookingInfo
     */
    public es.juniper.www.webservice._2007.JP_TransferBookingInfo getTransferBookingInfo() {
        return transferBookingInfo;
    }


    /**
     * Sets the transferBookingInfo value for this JP_Transfer.
     * 
     * @param transferBookingInfo
     */
    public void setTransferBookingInfo(es.juniper.www.webservice._2007.JP_TransferBookingInfo transferBookingInfo) {
        this.transferBookingInfo = transferBookingInfo;
    }


    /**
     * Gets the origins value for this JP_Transfer.
     * 
     * @return origins
     */
    public es.juniper.www.webservice._2007.JP_Origin[] getOrigins() {
        return origins;
    }


    /**
     * Sets the origins value for this JP_Transfer.
     * 
     * @param origins
     */
    public void setOrigins(es.juniper.www.webservice._2007.JP_Origin[] origins) {
        this.origins = origins;
    }


    /**
     * Gets the destinations value for this JP_Transfer.
     * 
     * @return destinations
     */
    public es.juniper.www.webservice._2007.JP_Destination[] getDestinations() {
        return destinations;
    }


    /**
     * Sets the destinations value for this JP_Transfer.
     * 
     * @param destinations
     */
    public void setDestinations(es.juniper.www.webservice._2007.JP_Destination[] destinations) {
        this.destinations = destinations;
    }


    /**
     * Gets the code value for this JP_Transfer.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_Transfer.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }


    /**
     * Gets the ICode value for this JP_Transfer.
     * 
     * @return ICode
     */
    public java.lang.String getICode() {
        return ICode;
    }


    /**
     * Sets the ICode value for this JP_Transfer.
     * 
     * @param ICode
     */
    public void setICode(java.lang.String ICode) {
        this.ICode = ICode;
    }


    /**
     * Gets the searchMore value for this JP_Transfer.
     * 
     * @return searchMore
     */
    public boolean isSearchMore() {
        return searchMore;
    }


    /**
     * Sets the searchMore value for this JP_Transfer.
     * 
     * @param searchMore
     */
    public void setSearchMore(boolean searchMore) {
        this.searchMore = searchMore;
    }


    /**
     * Gets the order value for this JP_Transfer.
     * 
     * @return order
     */
    public int getOrder() {
        return order;
    }


    /**
     * Sets the order value for this JP_Transfer.
     * 
     * @param order
     */
    public void setOrder(int order) {
        this.order = order;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_Transfer)) return false;
        JP_Transfer other = (JP_Transfer) obj;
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
            ((this.transferBookingInfo==null && other.getTransferBookingInfo()==null) || 
             (this.transferBookingInfo!=null &&
              this.transferBookingInfo.equals(other.getTransferBookingInfo()))) &&
            ((this.origins==null && other.getOrigins()==null) || 
             (this.origins!=null &&
              java.util.Arrays.equals(this.origins, other.getOrigins()))) &&
            ((this.destinations==null && other.getDestinations()==null) || 
             (this.destinations!=null &&
              java.util.Arrays.equals(this.destinations, other.getDestinations()))) &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            ((this.ICode==null && other.getICode()==null) || 
             (this.ICode!=null &&
              this.ICode.equals(other.getICode()))) &&
            this.searchMore == other.isSearchMore() &&
            this.order == other.getOrder();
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
        if (getTransferBookingInfo() != null) {
            _hashCode += getTransferBookingInfo().hashCode();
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
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        if (getICode() != null) {
            _hashCode += getICode().hashCode();
        }
        _hashCode += (isSearchMore() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += getOrder();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_Transfer.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Transfer"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("ICode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ICode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("searchMore");
        attrField.setXmlName(new javax.xml.namespace.QName("", "SearchMore"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("order");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Order"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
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
        elemField.setFieldName("transferBookingInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TransferBookingInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferBookingInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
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
