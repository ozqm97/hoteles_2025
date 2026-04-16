/**
 * JP_SeatGroup.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_SeatGroup  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_GroupFee groupFee;

    private es.juniper.www.webservice._2007.JP_GroupDetail groupDetail;

    private int group;  // attribute

    public JP_SeatGroup() {
    }

    public JP_SeatGroup(
           es.juniper.www.webservice._2007.JP_GroupFee groupFee,
           es.juniper.www.webservice._2007.JP_GroupDetail groupDetail,
           int group) {
           this.groupFee = groupFee;
           this.groupDetail = groupDetail;
           this.group = group;
    }


    /**
     * Gets the groupFee value for this JP_SeatGroup.
     * 
     * @return groupFee
     */
    public es.juniper.www.webservice._2007.JP_GroupFee getGroupFee() {
        return groupFee;
    }


    /**
     * Sets the groupFee value for this JP_SeatGroup.
     * 
     * @param groupFee
     */
    public void setGroupFee(es.juniper.www.webservice._2007.JP_GroupFee groupFee) {
        this.groupFee = groupFee;
    }


    /**
     * Gets the groupDetail value for this JP_SeatGroup.
     * 
     * @return groupDetail
     */
    public es.juniper.www.webservice._2007.JP_GroupDetail getGroupDetail() {
        return groupDetail;
    }


    /**
     * Sets the groupDetail value for this JP_SeatGroup.
     * 
     * @param groupDetail
     */
    public void setGroupDetail(es.juniper.www.webservice._2007.JP_GroupDetail groupDetail) {
        this.groupDetail = groupDetail;
    }


    /**
     * Gets the group value for this JP_SeatGroup.
     * 
     * @return group
     */
    public int getGroup() {
        return group;
    }


    /**
     * Sets the group value for this JP_SeatGroup.
     * 
     * @param group
     */
    public void setGroup(int group) {
        this.group = group;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_SeatGroup)) return false;
        JP_SeatGroup other = (JP_SeatGroup) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.groupFee==null && other.getGroupFee()==null) || 
             (this.groupFee!=null &&
              this.groupFee.equals(other.getGroupFee()))) &&
            ((this.groupDetail==null && other.getGroupDetail()==null) || 
             (this.groupDetail!=null &&
              this.groupDetail.equals(other.getGroupDetail()))) &&
            this.group == other.getGroup();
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
        if (getGroupFee() != null) {
            _hashCode += getGroupFee().hashCode();
        }
        if (getGroupDetail() != null) {
            _hashCode += getGroupDetail().hashCode();
        }
        _hashCode += getGroup();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_SeatGroup.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SeatGroup"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("group");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Group"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("groupFee");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "GroupFee"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_GroupFee"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("groupDetail");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "GroupDetail"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_GroupDetail"));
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
