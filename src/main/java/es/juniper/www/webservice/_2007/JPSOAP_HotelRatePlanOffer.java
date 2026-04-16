/**
 * JPSOAP_HotelRatePlanOffer.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_HotelRatePlanOffer  extends es.juniper.www.webservice._2007.JPSOAP_BaseSupleOfferRest  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JPSOAP_ApplicationRulesOffers applicationRules;

    private es.juniper.www.webservice._2007.JPSOAP_SuppleOfferPrice[] prices;

    private es.juniper.www.webservice._2007.JPSOAP_Allotment[] allotment;

    private es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanFreeNightsOffer freeNights;

    private es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanFreePaxesOffer freePaxes;

    private es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanBoardUpgradeOffer boardUpgrade;

    private es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanRoomUpgradeOffer roomUpgrade;

    private es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanOfferPaymentConditions paymentConditions;

    private es.juniper.www.webservice._2007.JPSOAP_OfferType type;  // attribute

    private int priority;  // attribute

    private java.lang.String promoCode;  // attribute

    private boolean mandatoryPromoCode;  // attribute

    private int baseBoardCode;  // attribute

    private int seasonOrder;  // attribute

    public JPSOAP_HotelRatePlanOffer() {
    }

    public JPSOAP_HotelRatePlanOffer(
           int code,
           boolean active,
           boolean onRequest,
           int categoryCode,
           int specialTypeCode,
           boolean specialTax,
           java.lang.String name,
           es.juniper.www.webservice._2007.JPSOAP_Ages ages,
           es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] roomTypes,
           es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] boards,
           es.juniper.www.webservice._2007.JP_Country[] countryOfResidence,
           es.juniper.www.webservice._2007.JPSOAP_OfferType type,
           int priority,
           java.lang.String promoCode,
           boolean mandatoryPromoCode,
           int baseBoardCode,
           int seasonOrder,
           es.juniper.www.webservice._2007.JPSOAP_ApplicationRulesOffers applicationRules,
           es.juniper.www.webservice._2007.JPSOAP_SuppleOfferPrice[] prices,
           es.juniper.www.webservice._2007.JPSOAP_Allotment[] allotment,
           es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanFreeNightsOffer freeNights,
           es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanFreePaxesOffer freePaxes,
           es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanBoardUpgradeOffer boardUpgrade,
           es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanRoomUpgradeOffer roomUpgrade,
           es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanOfferPaymentConditions paymentConditions) {
        super(
            code,
            active,
            onRequest,
            categoryCode,
            specialTypeCode,
            specialTax,
            name,
            ages,
            roomTypes,
            boards,
            countryOfResidence);
        this.type = type;
        this.priority = priority;
        this.promoCode = promoCode;
        this.mandatoryPromoCode = mandatoryPromoCode;
        this.baseBoardCode = baseBoardCode;
        this.seasonOrder = seasonOrder;
        this.applicationRules = applicationRules;
        this.prices = prices;
        this.allotment = allotment;
        this.freeNights = freeNights;
        this.freePaxes = freePaxes;
        this.boardUpgrade = boardUpgrade;
        this.roomUpgrade = roomUpgrade;
        this.paymentConditions = paymentConditions;
    }


    /**
     * Gets the applicationRules value for this JPSOAP_HotelRatePlanOffer.
     * 
     * @return applicationRules
     */
    public es.juniper.www.webservice._2007.JPSOAP_ApplicationRulesOffers getApplicationRules() {
        return applicationRules;
    }


    /**
     * Sets the applicationRules value for this JPSOAP_HotelRatePlanOffer.
     * 
     * @param applicationRules
     */
    public void setApplicationRules(es.juniper.www.webservice._2007.JPSOAP_ApplicationRulesOffers applicationRules) {
        this.applicationRules = applicationRules;
    }


    /**
     * Gets the prices value for this JPSOAP_HotelRatePlanOffer.
     * 
     * @return prices
     */
    public es.juniper.www.webservice._2007.JPSOAP_SuppleOfferPrice[] getPrices() {
        return prices;
    }


    /**
     * Sets the prices value for this JPSOAP_HotelRatePlanOffer.
     * 
     * @param prices
     */
    public void setPrices(es.juniper.www.webservice._2007.JPSOAP_SuppleOfferPrice[] prices) {
        this.prices = prices;
    }


    /**
     * Gets the allotment value for this JPSOAP_HotelRatePlanOffer.
     * 
     * @return allotment
     */
    public es.juniper.www.webservice._2007.JPSOAP_Allotment[] getAllotment() {
        return allotment;
    }


    /**
     * Sets the allotment value for this JPSOAP_HotelRatePlanOffer.
     * 
     * @param allotment
     */
    public void setAllotment(es.juniper.www.webservice._2007.JPSOAP_Allotment[] allotment) {
        this.allotment = allotment;
    }


    /**
     * Gets the freeNights value for this JPSOAP_HotelRatePlanOffer.
     * 
     * @return freeNights
     */
    public es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanFreeNightsOffer getFreeNights() {
        return freeNights;
    }


    /**
     * Sets the freeNights value for this JPSOAP_HotelRatePlanOffer.
     * 
     * @param freeNights
     */
    public void setFreeNights(es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanFreeNightsOffer freeNights) {
        this.freeNights = freeNights;
    }


    /**
     * Gets the freePaxes value for this JPSOAP_HotelRatePlanOffer.
     * 
     * @return freePaxes
     */
    public es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanFreePaxesOffer getFreePaxes() {
        return freePaxes;
    }


    /**
     * Sets the freePaxes value for this JPSOAP_HotelRatePlanOffer.
     * 
     * @param freePaxes
     */
    public void setFreePaxes(es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanFreePaxesOffer freePaxes) {
        this.freePaxes = freePaxes;
    }


    /**
     * Gets the boardUpgrade value for this JPSOAP_HotelRatePlanOffer.
     * 
     * @return boardUpgrade
     */
    public es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanBoardUpgradeOffer getBoardUpgrade() {
        return boardUpgrade;
    }


    /**
     * Sets the boardUpgrade value for this JPSOAP_HotelRatePlanOffer.
     * 
     * @param boardUpgrade
     */
    public void setBoardUpgrade(es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanBoardUpgradeOffer boardUpgrade) {
        this.boardUpgrade = boardUpgrade;
    }


    /**
     * Gets the roomUpgrade value for this JPSOAP_HotelRatePlanOffer.
     * 
     * @return roomUpgrade
     */
    public es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanRoomUpgradeOffer getRoomUpgrade() {
        return roomUpgrade;
    }


    /**
     * Sets the roomUpgrade value for this JPSOAP_HotelRatePlanOffer.
     * 
     * @param roomUpgrade
     */
    public void setRoomUpgrade(es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanRoomUpgradeOffer roomUpgrade) {
        this.roomUpgrade = roomUpgrade;
    }


    /**
     * Gets the paymentConditions value for this JPSOAP_HotelRatePlanOffer.
     * 
     * @return paymentConditions
     */
    public es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanOfferPaymentConditions getPaymentConditions() {
        return paymentConditions;
    }


    /**
     * Sets the paymentConditions value for this JPSOAP_HotelRatePlanOffer.
     * 
     * @param paymentConditions
     */
    public void setPaymentConditions(es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanOfferPaymentConditions paymentConditions) {
        this.paymentConditions = paymentConditions;
    }


    /**
     * Gets the type value for this JPSOAP_HotelRatePlanOffer.
     * 
     * @return type
     */
    public es.juniper.www.webservice._2007.JPSOAP_OfferType getType() {
        return type;
    }


    /**
     * Sets the type value for this JPSOAP_HotelRatePlanOffer.
     * 
     * @param type
     */
    public void setType(es.juniper.www.webservice._2007.JPSOAP_OfferType type) {
        this.type = type;
    }


    /**
     * Gets the priority value for this JPSOAP_HotelRatePlanOffer.
     * 
     * @return priority
     */
    public int getPriority() {
        return priority;
    }


    /**
     * Sets the priority value for this JPSOAP_HotelRatePlanOffer.
     * 
     * @param priority
     */
    public void setPriority(int priority) {
        this.priority = priority;
    }


    /**
     * Gets the promoCode value for this JPSOAP_HotelRatePlanOffer.
     * 
     * @return promoCode
     */
    public java.lang.String getPromoCode() {
        return promoCode;
    }


    /**
     * Sets the promoCode value for this JPSOAP_HotelRatePlanOffer.
     * 
     * @param promoCode
     */
    public void setPromoCode(java.lang.String promoCode) {
        this.promoCode = promoCode;
    }


    /**
     * Gets the mandatoryPromoCode value for this JPSOAP_HotelRatePlanOffer.
     * 
     * @return mandatoryPromoCode
     */
    public boolean isMandatoryPromoCode() {
        return mandatoryPromoCode;
    }


    /**
     * Sets the mandatoryPromoCode value for this JPSOAP_HotelRatePlanOffer.
     * 
     * @param mandatoryPromoCode
     */
    public void setMandatoryPromoCode(boolean mandatoryPromoCode) {
        this.mandatoryPromoCode = mandatoryPromoCode;
    }


    /**
     * Gets the baseBoardCode value for this JPSOAP_HotelRatePlanOffer.
     * 
     * @return baseBoardCode
     */
    public int getBaseBoardCode() {
        return baseBoardCode;
    }


    /**
     * Sets the baseBoardCode value for this JPSOAP_HotelRatePlanOffer.
     * 
     * @param baseBoardCode
     */
    public void setBaseBoardCode(int baseBoardCode) {
        this.baseBoardCode = baseBoardCode;
    }


    /**
     * Gets the seasonOrder value for this JPSOAP_HotelRatePlanOffer.
     * 
     * @return seasonOrder
     */
    public int getSeasonOrder() {
        return seasonOrder;
    }


    /**
     * Sets the seasonOrder value for this JPSOAP_HotelRatePlanOffer.
     * 
     * @param seasonOrder
     */
    public void setSeasonOrder(int seasonOrder) {
        this.seasonOrder = seasonOrder;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JPSOAP_HotelRatePlanOffer)) return false;
        JPSOAP_HotelRatePlanOffer other = (JPSOAP_HotelRatePlanOffer) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.applicationRules==null && other.getApplicationRules()==null) || 
             (this.applicationRules!=null &&
              this.applicationRules.equals(other.getApplicationRules()))) &&
            ((this.prices==null && other.getPrices()==null) || 
             (this.prices!=null &&
              java.util.Arrays.equals(this.prices, other.getPrices()))) &&
            ((this.allotment==null && other.getAllotment()==null) || 
             (this.allotment!=null &&
              java.util.Arrays.equals(this.allotment, other.getAllotment()))) &&
            ((this.freeNights==null && other.getFreeNights()==null) || 
             (this.freeNights!=null &&
              this.freeNights.equals(other.getFreeNights()))) &&
            ((this.freePaxes==null && other.getFreePaxes()==null) || 
             (this.freePaxes!=null &&
              this.freePaxes.equals(other.getFreePaxes()))) &&
            ((this.boardUpgrade==null && other.getBoardUpgrade()==null) || 
             (this.boardUpgrade!=null &&
              this.boardUpgrade.equals(other.getBoardUpgrade()))) &&
            ((this.roomUpgrade==null && other.getRoomUpgrade()==null) || 
             (this.roomUpgrade!=null &&
              this.roomUpgrade.equals(other.getRoomUpgrade()))) &&
            ((this.paymentConditions==null && other.getPaymentConditions()==null) || 
             (this.paymentConditions!=null &&
              this.paymentConditions.equals(other.getPaymentConditions()))) &&
            ((this.type==null && other.getType()==null) || 
             (this.type!=null &&
              this.type.equals(other.getType()))) &&
            this.priority == other.getPriority() &&
            ((this.promoCode==null && other.getPromoCode()==null) || 
             (this.promoCode!=null &&
              this.promoCode.equals(other.getPromoCode()))) &&
            this.mandatoryPromoCode == other.isMandatoryPromoCode() &&
            this.baseBoardCode == other.getBaseBoardCode() &&
            this.seasonOrder == other.getSeasonOrder();
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = super.hashCode();
        if (getApplicationRules() != null) {
            _hashCode += getApplicationRules().hashCode();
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
        if (getAllotment() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAllotment());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAllotment(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getFreeNights() != null) {
            _hashCode += getFreeNights().hashCode();
        }
        if (getFreePaxes() != null) {
            _hashCode += getFreePaxes().hashCode();
        }
        if (getBoardUpgrade() != null) {
            _hashCode += getBoardUpgrade().hashCode();
        }
        if (getRoomUpgrade() != null) {
            _hashCode += getRoomUpgrade().hashCode();
        }
        if (getPaymentConditions() != null) {
            _hashCode += getPaymentConditions().hashCode();
        }
        if (getType() != null) {
            _hashCode += getType().hashCode();
        }
        _hashCode += getPriority();
        if (getPromoCode() != null) {
            _hashCode += getPromoCode().hashCode();
        }
        _hashCode += (isMandatoryPromoCode() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += getBaseBoardCode();
        _hashCode += getSeasonOrder();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JPSOAP_HotelRatePlanOffer.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelRatePlanOffer"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("type");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Type"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_OfferType"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("priority");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Priority"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("promoCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "PromoCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("mandatoryPromoCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "MandatoryPromoCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("baseBoardCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "BaseBoardCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("seasonOrder");
        attrField.setXmlName(new javax.xml.namespace.QName("", "SeasonOrder"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("applicationRules");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ApplicationRules"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_ApplicationRulesOffers"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("prices");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Prices"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_SuppleOfferPrice"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Price"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("allotment");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Allotment"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_Allotment"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Allotment"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("freeNights");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FreeNights"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelRatePlanFreeNightsOffer"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("freePaxes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FreePaxes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelRatePlanFreePaxesOffer"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("boardUpgrade");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "BoardUpgrade"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelRatePlanBoardUpgradeOffer"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("roomUpgrade");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RoomUpgrade"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelRatePlanRoomUpgradeOffer"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("paymentConditions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PaymentConditions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelRatePlanOfferPaymentConditions"));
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
