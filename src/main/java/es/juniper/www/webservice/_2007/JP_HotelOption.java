/**
 * JP_HotelOption.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_HotelOption  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_Supplier supplier;

    private es.juniper.www.webservice._2007.JP_Board board;

    private es.juniper.www.webservice._2007.JP_Price[] prices;

    private es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicy;

    private es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicyCost;

    private es.juniper.www.webservice._2007.JP_HotelRoom[] hotelRooms;

    private es.juniper.www.webservice._2007.JP_HotelAdditionalElements additionalElements;

    private java.lang.String productType;

    private java.lang.String ratePlanCode;  // attribute

    private boolean paymentDestination;  // attribute

    private es.juniper.www.webservice._2007.JP_AvailStatus status;  // attribute

    private boolean nonRefundable;  // attribute

    private boolean packageContract;  // attribute

    private boolean dynamicInventory;  // attribute

    private boolean extranetContract;  // attribute

    public JP_HotelOption() {
    }

    public JP_HotelOption(
           es.juniper.www.webservice._2007.JP_Supplier supplier,
           es.juniper.www.webservice._2007.JP_Board board,
           es.juniper.www.webservice._2007.JP_Price[] prices,
           es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicy,
           es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicyCost,
           es.juniper.www.webservice._2007.JP_HotelRoom[] hotelRooms,
           es.juniper.www.webservice._2007.JP_HotelAdditionalElements additionalElements,
           java.lang.String productType,
           java.lang.String ratePlanCode,
           boolean paymentDestination,
           es.juniper.www.webservice._2007.JP_AvailStatus status,
           boolean nonRefundable,
           boolean packageContract,
           boolean dynamicInventory,
           boolean extranetContract) {
           this.supplier = supplier;
           this.board = board;
           this.prices = prices;
           this.cancellationPolicy = cancellationPolicy;
           this.cancellationPolicyCost = cancellationPolicyCost;
           this.hotelRooms = hotelRooms;
           this.additionalElements = additionalElements;
           this.productType = productType;
           this.ratePlanCode = ratePlanCode;
           this.paymentDestination = paymentDestination;
           this.status = status;
           this.nonRefundable = nonRefundable;
           this.packageContract = packageContract;
           this.dynamicInventory = dynamicInventory;
           this.extranetContract = extranetContract;
    }


    /**
     * Gets the supplier value for this JP_HotelOption.
     * 
     * @return supplier
     */
    public es.juniper.www.webservice._2007.JP_Supplier getSupplier() {
        return supplier;
    }


    /**
     * Sets the supplier value for this JP_HotelOption.
     * 
     * @param supplier
     */
    public void setSupplier(es.juniper.www.webservice._2007.JP_Supplier supplier) {
        this.supplier = supplier;
    }


    /**
     * Gets the board value for this JP_HotelOption.
     * 
     * @return board
     */
    public es.juniper.www.webservice._2007.JP_Board getBoard() {
        return board;
    }


    /**
     * Sets the board value for this JP_HotelOption.
     * 
     * @param board
     */
    public void setBoard(es.juniper.www.webservice._2007.JP_Board board) {
        this.board = board;
    }


    /**
     * Gets the prices value for this JP_HotelOption.
     * 
     * @return prices
     */
    public es.juniper.www.webservice._2007.JP_Price[] getPrices() {
        return prices;
    }


    /**
     * Sets the prices value for this JP_HotelOption.
     * 
     * @param prices
     */
    public void setPrices(es.juniper.www.webservice._2007.JP_Price[] prices) {
        this.prices = prices;
    }


    /**
     * Gets the cancellationPolicy value for this JP_HotelOption.
     * 
     * @return cancellationPolicy
     */
    public es.juniper.www.webservice._2007.JP_CancellationPolicyRules getCancellationPolicy() {
        return cancellationPolicy;
    }


    /**
     * Sets the cancellationPolicy value for this JP_HotelOption.
     * 
     * @param cancellationPolicy
     */
    public void setCancellationPolicy(es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicy) {
        this.cancellationPolicy = cancellationPolicy;
    }


    /**
     * Gets the cancellationPolicyCost value for this JP_HotelOption.
     * 
     * @return cancellationPolicyCost
     */
    public es.juniper.www.webservice._2007.JP_CancellationPolicyRules getCancellationPolicyCost() {
        return cancellationPolicyCost;
    }


    /**
     * Sets the cancellationPolicyCost value for this JP_HotelOption.
     * 
     * @param cancellationPolicyCost
     */
    public void setCancellationPolicyCost(es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicyCost) {
        this.cancellationPolicyCost = cancellationPolicyCost;
    }


    /**
     * Gets the hotelRooms value for this JP_HotelOption.
     * 
     * @return hotelRooms
     */
    public es.juniper.www.webservice._2007.JP_HotelRoom[] getHotelRooms() {
        return hotelRooms;
    }


    /**
     * Sets the hotelRooms value for this JP_HotelOption.
     * 
     * @param hotelRooms
     */
    public void setHotelRooms(es.juniper.www.webservice._2007.JP_HotelRoom[] hotelRooms) {
        this.hotelRooms = hotelRooms;
    }


    /**
     * Gets the additionalElements value for this JP_HotelOption.
     * 
     * @return additionalElements
     */
    public es.juniper.www.webservice._2007.JP_HotelAdditionalElements getAdditionalElements() {
        return additionalElements;
    }


    /**
     * Sets the additionalElements value for this JP_HotelOption.
     * 
     * @param additionalElements
     */
    public void setAdditionalElements(es.juniper.www.webservice._2007.JP_HotelAdditionalElements additionalElements) {
        this.additionalElements = additionalElements;
    }


    /**
     * Gets the productType value for this JP_HotelOption.
     * 
     * @return productType
     */
    public java.lang.String getProductType() {
        return productType;
    }


    /**
     * Sets the productType value for this JP_HotelOption.
     * 
     * @param productType
     */
    public void setProductType(java.lang.String productType) {
        this.productType = productType;
    }


    /**
     * Gets the ratePlanCode value for this JP_HotelOption.
     * 
     * @return ratePlanCode
     */
    public java.lang.String getRatePlanCode() {
        return ratePlanCode;
    }


    /**
     * Sets the ratePlanCode value for this JP_HotelOption.
     * 
     * @param ratePlanCode
     */
    public void setRatePlanCode(java.lang.String ratePlanCode) {
        this.ratePlanCode = ratePlanCode;
    }


    /**
     * Gets the paymentDestination value for this JP_HotelOption.
     * 
     * @return paymentDestination
     */
    public boolean isPaymentDestination() {
        return paymentDestination;
    }


    /**
     * Sets the paymentDestination value for this JP_HotelOption.
     * 
     * @param paymentDestination
     */
    public void setPaymentDestination(boolean paymentDestination) {
        this.paymentDestination = paymentDestination;
    }


    /**
     * Gets the status value for this JP_HotelOption.
     * 
     * @return status
     */
    public es.juniper.www.webservice._2007.JP_AvailStatus getStatus() {
        return status;
    }


    /**
     * Sets the status value for this JP_HotelOption.
     * 
     * @param status
     */
    public void setStatus(es.juniper.www.webservice._2007.JP_AvailStatus status) {
        this.status = status;
    }


    /**
     * Gets the nonRefundable value for this JP_HotelOption.
     * 
     * @return nonRefundable
     */
    public boolean isNonRefundable() {
        return nonRefundable;
    }


    /**
     * Sets the nonRefundable value for this JP_HotelOption.
     * 
     * @param nonRefundable
     */
    public void setNonRefundable(boolean nonRefundable) {
        this.nonRefundable = nonRefundable;
    }


    /**
     * Gets the packageContract value for this JP_HotelOption.
     * 
     * @return packageContract
     */
    public boolean isPackageContract() {
        return packageContract;
    }


    /**
     * Sets the packageContract value for this JP_HotelOption.
     * 
     * @param packageContract
     */
    public void setPackageContract(boolean packageContract) {
        this.packageContract = packageContract;
    }


    /**
     * Gets the dynamicInventory value for this JP_HotelOption.
     * 
     * @return dynamicInventory
     */
    public boolean isDynamicInventory() {
        return dynamicInventory;
    }


    /**
     * Sets the dynamicInventory value for this JP_HotelOption.
     * 
     * @param dynamicInventory
     */
    public void setDynamicInventory(boolean dynamicInventory) {
        this.dynamicInventory = dynamicInventory;
    }


    /**
     * Gets the extranetContract value for this JP_HotelOption.
     * 
     * @return extranetContract
     */
    public boolean isExtranetContract() {
        return extranetContract;
    }


    /**
     * Sets the extranetContract value for this JP_HotelOption.
     * 
     * @param extranetContract
     */
    public void setExtranetContract(boolean extranetContract) {
        this.extranetContract = extranetContract;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_HotelOption)) return false;
        JP_HotelOption other = (JP_HotelOption) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.supplier==null && other.getSupplier()==null) || 
             (this.supplier!=null &&
              this.supplier.equals(other.getSupplier()))) &&
            ((this.board==null && other.getBoard()==null) || 
             (this.board!=null &&
              this.board.equals(other.getBoard()))) &&
            ((this.prices==null && other.getPrices()==null) || 
             (this.prices!=null &&
              java.util.Arrays.equals(this.prices, other.getPrices()))) &&
            ((this.cancellationPolicy==null && other.getCancellationPolicy()==null) || 
             (this.cancellationPolicy!=null &&
              this.cancellationPolicy.equals(other.getCancellationPolicy()))) &&
            ((this.cancellationPolicyCost==null && other.getCancellationPolicyCost()==null) || 
             (this.cancellationPolicyCost!=null &&
              this.cancellationPolicyCost.equals(other.getCancellationPolicyCost()))) &&
            ((this.hotelRooms==null && other.getHotelRooms()==null) || 
             (this.hotelRooms!=null &&
              java.util.Arrays.equals(this.hotelRooms, other.getHotelRooms()))) &&
            ((this.additionalElements==null && other.getAdditionalElements()==null) || 
             (this.additionalElements!=null &&
              this.additionalElements.equals(other.getAdditionalElements()))) &&
            ((this.productType==null && other.getProductType()==null) || 
             (this.productType!=null &&
              this.productType.equals(other.getProductType()))) &&
            ((this.ratePlanCode==null && other.getRatePlanCode()==null) || 
             (this.ratePlanCode!=null &&
              this.ratePlanCode.equals(other.getRatePlanCode()))) &&
            this.paymentDestination == other.isPaymentDestination() &&
            ((this.status==null && other.getStatus()==null) || 
             (this.status!=null &&
              this.status.equals(other.getStatus()))) &&
            this.nonRefundable == other.isNonRefundable() &&
            this.packageContract == other.isPackageContract() &&
            this.dynamicInventory == other.isDynamicInventory() &&
            this.extranetContract == other.isExtranetContract();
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
        if (getSupplier() != null) {
            _hashCode += getSupplier().hashCode();
        }
        if (getBoard() != null) {
            _hashCode += getBoard().hashCode();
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
        if (getCancellationPolicy() != null) {
            _hashCode += getCancellationPolicy().hashCode();
        }
        if (getCancellationPolicyCost() != null) {
            _hashCode += getCancellationPolicyCost().hashCode();
        }
        if (getHotelRooms() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getHotelRooms());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getHotelRooms(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getAdditionalElements() != null) {
            _hashCode += getAdditionalElements().hashCode();
        }
        if (getProductType() != null) {
            _hashCode += getProductType().hashCode();
        }
        if (getRatePlanCode() != null) {
            _hashCode += getRatePlanCode().hashCode();
        }
        _hashCode += (isPaymentDestination() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        if (getStatus() != null) {
            _hashCode += getStatus().hashCode();
        }
        _hashCode += (isNonRefundable() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isPackageContract() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isDynamicInventory() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isExtranetContract() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_HotelOption.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelOption"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("ratePlanCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RatePlanCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("paymentDestination");
        attrField.setXmlName(new javax.xml.namespace.QName("", "PaymentDestination"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("status");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Status"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AvailStatus"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("nonRefundable");
        attrField.setXmlName(new javax.xml.namespace.QName("", "NonRefundable"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("packageContract");
        attrField.setXmlName(new javax.xml.namespace.QName("", "PackageContract"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("dynamicInventory");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DynamicInventory"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("extranetContract");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ExtranetContract"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("supplier");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Supplier"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Supplier"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("board");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Board"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Board"));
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
        elemField.setFieldName("cancellationPolicy");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CancellationPolicy"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CancellationPolicyRules"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cancellationPolicyCost");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CancellationPolicyCost"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CancellationPolicyRules"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelRooms");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelRooms"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelRoom"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelRoom"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("additionalElements");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AdditionalElements"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelAdditionalElements"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("productType");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ProductType"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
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
