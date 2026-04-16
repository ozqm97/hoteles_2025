/**
 * JP_RentacarRulesResult.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_RentacarRulesResult  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_RentacarInfo rentacarInfo;

    private es.juniper.www.webservice._2007.JP_RentacarBookingRulesOption[] rentacarOptions;

    private java.lang.Object originZoneName;

    private java.lang.Object destinationZoneName;

    private java.lang.Boolean externalProduct;

    private java.lang.Integer order;

    private es.juniper.www.webservice._2007.JP_Origin[] origins;

    private es.juniper.www.webservice._2007.JP_Destination[] destinations;

    private es.juniper.www.webservice._2007.JP_RentacarLocationDetail[] rentacarLocationDetails;

    private es.juniper.www.webservice._2007.JP_Supplier supplier;

    private java.lang.String code;  // attribute

    private java.lang.String originZone;  // attribute

    private java.lang.String destinationZone;  // attribute

    public JP_RentacarRulesResult() {
    }

    public JP_RentacarRulesResult(
           es.juniper.www.webservice._2007.JP_RentacarInfo rentacarInfo,
           es.juniper.www.webservice._2007.JP_RentacarBookingRulesOption[] rentacarOptions,
           java.lang.Object originZoneName,
           java.lang.Object destinationZoneName,
           java.lang.Boolean externalProduct,
           java.lang.Integer order,
           es.juniper.www.webservice._2007.JP_Origin[] origins,
           es.juniper.www.webservice._2007.JP_Destination[] destinations,
           es.juniper.www.webservice._2007.JP_RentacarLocationDetail[] rentacarLocationDetails,
           es.juniper.www.webservice._2007.JP_Supplier supplier,
           java.lang.String code,
           java.lang.String originZone,
           java.lang.String destinationZone) {
           this.rentacarInfo = rentacarInfo;
           this.rentacarOptions = rentacarOptions;
           this.originZoneName = originZoneName;
           this.destinationZoneName = destinationZoneName;
           this.externalProduct = externalProduct;
           this.order = order;
           this.origins = origins;
           this.destinations = destinations;
           this.rentacarLocationDetails = rentacarLocationDetails;
           this.supplier = supplier;
           this.code = code;
           this.originZone = originZone;
           this.destinationZone = destinationZone;
    }


    /**
     * Gets the rentacarInfo value for this JP_RentacarRulesResult.
     * 
     * @return rentacarInfo
     */
    public es.juniper.www.webservice._2007.JP_RentacarInfo getRentacarInfo() {
        return rentacarInfo;
    }


    /**
     * Sets the rentacarInfo value for this JP_RentacarRulesResult.
     * 
     * @param rentacarInfo
     */
    public void setRentacarInfo(es.juniper.www.webservice._2007.JP_RentacarInfo rentacarInfo) {
        this.rentacarInfo = rentacarInfo;
    }


    /**
     * Gets the rentacarOptions value for this JP_RentacarRulesResult.
     * 
     * @return rentacarOptions
     */
    public es.juniper.www.webservice._2007.JP_RentacarBookingRulesOption[] getRentacarOptions() {
        return rentacarOptions;
    }


    /**
     * Sets the rentacarOptions value for this JP_RentacarRulesResult.
     * 
     * @param rentacarOptions
     */
    public void setRentacarOptions(es.juniper.www.webservice._2007.JP_RentacarBookingRulesOption[] rentacarOptions) {
        this.rentacarOptions = rentacarOptions;
    }


    /**
     * Gets the originZoneName value for this JP_RentacarRulesResult.
     * 
     * @return originZoneName
     */
    public java.lang.Object getOriginZoneName() {
        return originZoneName;
    }


    /**
     * Sets the originZoneName value for this JP_RentacarRulesResult.
     * 
     * @param originZoneName
     */
    public void setOriginZoneName(java.lang.Object originZoneName) {
        this.originZoneName = originZoneName;
    }


    /**
     * Gets the destinationZoneName value for this JP_RentacarRulesResult.
     * 
     * @return destinationZoneName
     */
    public java.lang.Object getDestinationZoneName() {
        return destinationZoneName;
    }


    /**
     * Sets the destinationZoneName value for this JP_RentacarRulesResult.
     * 
     * @param destinationZoneName
     */
    public void setDestinationZoneName(java.lang.Object destinationZoneName) {
        this.destinationZoneName = destinationZoneName;
    }


    /**
     * Gets the externalProduct value for this JP_RentacarRulesResult.
     * 
     * @return externalProduct
     */
    public java.lang.Boolean getExternalProduct() {
        return externalProduct;
    }


    /**
     * Sets the externalProduct value for this JP_RentacarRulesResult.
     * 
     * @param externalProduct
     */
    public void setExternalProduct(java.lang.Boolean externalProduct) {
        this.externalProduct = externalProduct;
    }


    /**
     * Gets the order value for this JP_RentacarRulesResult.
     * 
     * @return order
     */
    public java.lang.Integer getOrder() {
        return order;
    }


    /**
     * Sets the order value for this JP_RentacarRulesResult.
     * 
     * @param order
     */
    public void setOrder(java.lang.Integer order) {
        this.order = order;
    }


    /**
     * Gets the origins value for this JP_RentacarRulesResult.
     * 
     * @return origins
     */
    public es.juniper.www.webservice._2007.JP_Origin[] getOrigins() {
        return origins;
    }


    /**
     * Sets the origins value for this JP_RentacarRulesResult.
     * 
     * @param origins
     */
    public void setOrigins(es.juniper.www.webservice._2007.JP_Origin[] origins) {
        this.origins = origins;
    }


    /**
     * Gets the destinations value for this JP_RentacarRulesResult.
     * 
     * @return destinations
     */
    public es.juniper.www.webservice._2007.JP_Destination[] getDestinations() {
        return destinations;
    }


    /**
     * Sets the destinations value for this JP_RentacarRulesResult.
     * 
     * @param destinations
     */
    public void setDestinations(es.juniper.www.webservice._2007.JP_Destination[] destinations) {
        this.destinations = destinations;
    }


    /**
     * Gets the rentacarLocationDetails value for this JP_RentacarRulesResult.
     * 
     * @return rentacarLocationDetails
     */
    public es.juniper.www.webservice._2007.JP_RentacarLocationDetail[] getRentacarLocationDetails() {
        return rentacarLocationDetails;
    }


    /**
     * Sets the rentacarLocationDetails value for this JP_RentacarRulesResult.
     * 
     * @param rentacarLocationDetails
     */
    public void setRentacarLocationDetails(es.juniper.www.webservice._2007.JP_RentacarLocationDetail[] rentacarLocationDetails) {
        this.rentacarLocationDetails = rentacarLocationDetails;
    }


    /**
     * Gets the supplier value for this JP_RentacarRulesResult.
     * 
     * @return supplier
     */
    public es.juniper.www.webservice._2007.JP_Supplier getSupplier() {
        return supplier;
    }


    /**
     * Sets the supplier value for this JP_RentacarRulesResult.
     * 
     * @param supplier
     */
    public void setSupplier(es.juniper.www.webservice._2007.JP_Supplier supplier) {
        this.supplier = supplier;
    }


    /**
     * Gets the code value for this JP_RentacarRulesResult.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_RentacarRulesResult.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }


    /**
     * Gets the originZone value for this JP_RentacarRulesResult.
     * 
     * @return originZone
     */
    public java.lang.String getOriginZone() {
        return originZone;
    }


    /**
     * Sets the originZone value for this JP_RentacarRulesResult.
     * 
     * @param originZone
     */
    public void setOriginZone(java.lang.String originZone) {
        this.originZone = originZone;
    }


    /**
     * Gets the destinationZone value for this JP_RentacarRulesResult.
     * 
     * @return destinationZone
     */
    public java.lang.String getDestinationZone() {
        return destinationZone;
    }


    /**
     * Sets the destinationZone value for this JP_RentacarRulesResult.
     * 
     * @param destinationZone
     */
    public void setDestinationZone(java.lang.String destinationZone) {
        this.destinationZone = destinationZone;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_RentacarRulesResult)) return false;
        JP_RentacarRulesResult other = (JP_RentacarRulesResult) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.rentacarInfo==null && other.getRentacarInfo()==null) || 
             (this.rentacarInfo!=null &&
              this.rentacarInfo.equals(other.getRentacarInfo()))) &&
            ((this.rentacarOptions==null && other.getRentacarOptions()==null) || 
             (this.rentacarOptions!=null &&
              java.util.Arrays.equals(this.rentacarOptions, other.getRentacarOptions()))) &&
            ((this.originZoneName==null && other.getOriginZoneName()==null) || 
             (this.originZoneName!=null &&
              this.originZoneName.equals(other.getOriginZoneName()))) &&
            ((this.destinationZoneName==null && other.getDestinationZoneName()==null) || 
             (this.destinationZoneName!=null &&
              this.destinationZoneName.equals(other.getDestinationZoneName()))) &&
            ((this.externalProduct==null && other.getExternalProduct()==null) || 
             (this.externalProduct!=null &&
              this.externalProduct.equals(other.getExternalProduct()))) &&
            ((this.order==null && other.getOrder()==null) || 
             (this.order!=null &&
              this.order.equals(other.getOrder()))) &&
            ((this.origins==null && other.getOrigins()==null) || 
             (this.origins!=null &&
              java.util.Arrays.equals(this.origins, other.getOrigins()))) &&
            ((this.destinations==null && other.getDestinations()==null) || 
             (this.destinations!=null &&
              java.util.Arrays.equals(this.destinations, other.getDestinations()))) &&
            ((this.rentacarLocationDetails==null && other.getRentacarLocationDetails()==null) || 
             (this.rentacarLocationDetails!=null &&
              java.util.Arrays.equals(this.rentacarLocationDetails, other.getRentacarLocationDetails()))) &&
            ((this.supplier==null && other.getSupplier()==null) || 
             (this.supplier!=null &&
              this.supplier.equals(other.getSupplier()))) &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            ((this.originZone==null && other.getOriginZone()==null) || 
             (this.originZone!=null &&
              this.originZone.equals(other.getOriginZone()))) &&
            ((this.destinationZone==null && other.getDestinationZone()==null) || 
             (this.destinationZone!=null &&
              this.destinationZone.equals(other.getDestinationZone())));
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
        if (getRentacarInfo() != null) {
            _hashCode += getRentacarInfo().hashCode();
        }
        if (getRentacarOptions() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRentacarOptions());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRentacarOptions(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getOriginZoneName() != null) {
            _hashCode += getOriginZoneName().hashCode();
        }
        if (getDestinationZoneName() != null) {
            _hashCode += getDestinationZoneName().hashCode();
        }
        if (getExternalProduct() != null) {
            _hashCode += getExternalProduct().hashCode();
        }
        if (getOrder() != null) {
            _hashCode += getOrder().hashCode();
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
        if (getRentacarLocationDetails() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRentacarLocationDetails());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRentacarLocationDetails(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getSupplier() != null) {
            _hashCode += getSupplier().hashCode();
        }
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        if (getOriginZone() != null) {
            _hashCode += getOriginZone().hashCode();
        }
        if (getDestinationZone() != null) {
            _hashCode += getDestinationZone().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_RentacarRulesResult.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarRulesResult"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("originZone");
        attrField.setXmlName(new javax.xml.namespace.QName("", "OriginZone"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("destinationZone");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DestinationZone"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rentacarInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rentacarOptions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarOptions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarBookingRulesOption"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarOption"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("originZoneName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "OriginZoneName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("destinationZoneName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "DestinationZoneName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("externalProduct");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ExternalProduct"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("order");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Order"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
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
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rentacarLocationDetails");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarLocationDetails"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarLocationDetail"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarLocationDetail"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("supplier");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Supplier"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Supplier"));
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
