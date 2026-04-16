/**
 * JP_TransferInfo.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_TransferInfo  implements java.io.Serializable {
    private java.lang.String name;

    private java.lang.String description;

    private es.juniper.www.webservice._2007.JP_ImageLong[] images;

    private es.juniper.www.webservice._2007.JP_CancellationPolicyRules[] cancellationPolicies;

    private es.juniper.www.webservice._2007.JP_InfoDescription[] additionalDescriptions;

    private es.juniper.www.webservice._2007.JP_AdditionalFeature[] additionalFeatures;

    private java.lang.String categoryCode;  // attribute

    public JP_TransferInfo() {
    }

    public JP_TransferInfo(
           java.lang.String name,
           java.lang.String description,
           es.juniper.www.webservice._2007.JP_ImageLong[] images,
           es.juniper.www.webservice._2007.JP_CancellationPolicyRules[] cancellationPolicies,
           es.juniper.www.webservice._2007.JP_InfoDescription[] additionalDescriptions,
           es.juniper.www.webservice._2007.JP_AdditionalFeature[] additionalFeatures,
           java.lang.String categoryCode) {
           this.name = name;
           this.description = description;
           this.images = images;
           this.cancellationPolicies = cancellationPolicies;
           this.additionalDescriptions = additionalDescriptions;
           this.additionalFeatures = additionalFeatures;
           this.categoryCode = categoryCode;
    }


    /**
     * Gets the name value for this JP_TransferInfo.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JP_TransferInfo.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the description value for this JP_TransferInfo.
     * 
     * @return description
     */
    public java.lang.String getDescription() {
        return description;
    }


    /**
     * Sets the description value for this JP_TransferInfo.
     * 
     * @param description
     */
    public void setDescription(java.lang.String description) {
        this.description = description;
    }


    /**
     * Gets the images value for this JP_TransferInfo.
     * 
     * @return images
     */
    public es.juniper.www.webservice._2007.JP_ImageLong[] getImages() {
        return images;
    }


    /**
     * Sets the images value for this JP_TransferInfo.
     * 
     * @param images
     */
    public void setImages(es.juniper.www.webservice._2007.JP_ImageLong[] images) {
        this.images = images;
    }


    /**
     * Gets the cancellationPolicies value for this JP_TransferInfo.
     * 
     * @return cancellationPolicies
     */
    public es.juniper.www.webservice._2007.JP_CancellationPolicyRules[] getCancellationPolicies() {
        return cancellationPolicies;
    }


    /**
     * Sets the cancellationPolicies value for this JP_TransferInfo.
     * 
     * @param cancellationPolicies
     */
    public void setCancellationPolicies(es.juniper.www.webservice._2007.JP_CancellationPolicyRules[] cancellationPolicies) {
        this.cancellationPolicies = cancellationPolicies;
    }


    /**
     * Gets the additionalDescriptions value for this JP_TransferInfo.
     * 
     * @return additionalDescriptions
     */
    public es.juniper.www.webservice._2007.JP_InfoDescription[] getAdditionalDescriptions() {
        return additionalDescriptions;
    }


    /**
     * Sets the additionalDescriptions value for this JP_TransferInfo.
     * 
     * @param additionalDescriptions
     */
    public void setAdditionalDescriptions(es.juniper.www.webservice._2007.JP_InfoDescription[] additionalDescriptions) {
        this.additionalDescriptions = additionalDescriptions;
    }


    /**
     * Gets the additionalFeatures value for this JP_TransferInfo.
     * 
     * @return additionalFeatures
     */
    public es.juniper.www.webservice._2007.JP_AdditionalFeature[] getAdditionalFeatures() {
        return additionalFeatures;
    }


    /**
     * Sets the additionalFeatures value for this JP_TransferInfo.
     * 
     * @param additionalFeatures
     */
    public void setAdditionalFeatures(es.juniper.www.webservice._2007.JP_AdditionalFeature[] additionalFeatures) {
        this.additionalFeatures = additionalFeatures;
    }


    /**
     * Gets the categoryCode value for this JP_TransferInfo.
     * 
     * @return categoryCode
     */
    public java.lang.String getCategoryCode() {
        return categoryCode;
    }


    /**
     * Sets the categoryCode value for this JP_TransferInfo.
     * 
     * @param categoryCode
     */
    public void setCategoryCode(java.lang.String categoryCode) {
        this.categoryCode = categoryCode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_TransferInfo)) return false;
        JP_TransferInfo other = (JP_TransferInfo) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.name==null && other.getName()==null) || 
             (this.name!=null &&
              this.name.equals(other.getName()))) &&
            ((this.description==null && other.getDescription()==null) || 
             (this.description!=null &&
              this.description.equals(other.getDescription()))) &&
            ((this.images==null && other.getImages()==null) || 
             (this.images!=null &&
              java.util.Arrays.equals(this.images, other.getImages()))) &&
            ((this.cancellationPolicies==null && other.getCancellationPolicies()==null) || 
             (this.cancellationPolicies!=null &&
              java.util.Arrays.equals(this.cancellationPolicies, other.getCancellationPolicies()))) &&
            ((this.additionalDescriptions==null && other.getAdditionalDescriptions()==null) || 
             (this.additionalDescriptions!=null &&
              java.util.Arrays.equals(this.additionalDescriptions, other.getAdditionalDescriptions()))) &&
            ((this.additionalFeatures==null && other.getAdditionalFeatures()==null) || 
             (this.additionalFeatures!=null &&
              java.util.Arrays.equals(this.additionalFeatures, other.getAdditionalFeatures()))) &&
            ((this.categoryCode==null && other.getCategoryCode()==null) || 
             (this.categoryCode!=null &&
              this.categoryCode.equals(other.getCategoryCode())));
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
        if (getName() != null) {
            _hashCode += getName().hashCode();
        }
        if (getDescription() != null) {
            _hashCode += getDescription().hashCode();
        }
        if (getImages() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getImages());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getImages(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCancellationPolicies() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCancellationPolicies());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCancellationPolicies(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getAdditionalDescriptions() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAdditionalDescriptions());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAdditionalDescriptions(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getAdditionalFeatures() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAdditionalFeatures());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAdditionalFeatures(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCategoryCode() != null) {
            _hashCode += getCategoryCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_TransferInfo.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferInfo"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("categoryCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "CategoryCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("name");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Name"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("description");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Description"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("images");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Images"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ImageLong"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Image"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cancellationPolicies");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CancellationPolicies"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CancellationPolicyRules"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CancellationPolicy"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("additionalDescriptions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AdditionalDescriptions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InfoDescription"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Description"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("additionalFeatures");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AdditionalFeatures"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AdditionalFeature"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AdditionalFeature"));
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
