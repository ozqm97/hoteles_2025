/**
 * JP_Car.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_Car  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_RentacarInfo rentacarInfo;

    private java.lang.String pickupOffice;

    private java.lang.String dropOffOffice;

    private java.lang.String code;  // attribute

    private java.util.Calendar start;  // attribute

    private java.util.Calendar end;  // attribute

    private java.lang.String ICode;  // attribute

    private boolean searchMore;  // attribute

    private int order;  // attribute

    public JP_Car() {
    }

    public JP_Car(
           es.juniper.www.webservice._2007.JP_RentacarInfo rentacarInfo,
           java.lang.String pickupOffice,
           java.lang.String dropOffOffice,
           java.lang.String code,
           java.util.Calendar start,
           java.util.Calendar end,
           java.lang.String ICode,
           boolean searchMore,
           int order) {
           this.rentacarInfo = rentacarInfo;
           this.pickupOffice = pickupOffice;
           this.dropOffOffice = dropOffOffice;
           this.code = code;
           this.start = start;
           this.end = end;
           this.ICode = ICode;
           this.searchMore = searchMore;
           this.order = order;
    }


    /**
     * Gets the rentacarInfo value for this JP_Car.
     * 
     * @return rentacarInfo
     */
    public es.juniper.www.webservice._2007.JP_RentacarInfo getRentacarInfo() {
        return rentacarInfo;
    }


    /**
     * Sets the rentacarInfo value for this JP_Car.
     * 
     * @param rentacarInfo
     */
    public void setRentacarInfo(es.juniper.www.webservice._2007.JP_RentacarInfo rentacarInfo) {
        this.rentacarInfo = rentacarInfo;
    }


    /**
     * Gets the pickupOffice value for this JP_Car.
     * 
     * @return pickupOffice
     */
    public java.lang.String getPickupOffice() {
        return pickupOffice;
    }


    /**
     * Sets the pickupOffice value for this JP_Car.
     * 
     * @param pickupOffice
     */
    public void setPickupOffice(java.lang.String pickupOffice) {
        this.pickupOffice = pickupOffice;
    }


    /**
     * Gets the dropOffOffice value for this JP_Car.
     * 
     * @return dropOffOffice
     */
    public java.lang.String getDropOffOffice() {
        return dropOffOffice;
    }


    /**
     * Sets the dropOffOffice value for this JP_Car.
     * 
     * @param dropOffOffice
     */
    public void setDropOffOffice(java.lang.String dropOffOffice) {
        this.dropOffOffice = dropOffOffice;
    }


    /**
     * Gets the code value for this JP_Car.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_Car.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }


    /**
     * Gets the start value for this JP_Car.
     * 
     * @return start
     */
    public java.util.Calendar getStart() {
        return start;
    }


    /**
     * Sets the start value for this JP_Car.
     * 
     * @param start
     */
    public void setStart(java.util.Calendar start) {
        this.start = start;
    }


    /**
     * Gets the end value for this JP_Car.
     * 
     * @return end
     */
    public java.util.Calendar getEnd() {
        return end;
    }


    /**
     * Sets the end value for this JP_Car.
     * 
     * @param end
     */
    public void setEnd(java.util.Calendar end) {
        this.end = end;
    }


    /**
     * Gets the ICode value for this JP_Car.
     * 
     * @return ICode
     */
    public java.lang.String getICode() {
        return ICode;
    }


    /**
     * Sets the ICode value for this JP_Car.
     * 
     * @param ICode
     */
    public void setICode(java.lang.String ICode) {
        this.ICode = ICode;
    }


    /**
     * Gets the searchMore value for this JP_Car.
     * 
     * @return searchMore
     */
    public boolean isSearchMore() {
        return searchMore;
    }


    /**
     * Sets the searchMore value for this JP_Car.
     * 
     * @param searchMore
     */
    public void setSearchMore(boolean searchMore) {
        this.searchMore = searchMore;
    }


    /**
     * Gets the order value for this JP_Car.
     * 
     * @return order
     */
    public int getOrder() {
        return order;
    }


    /**
     * Sets the order value for this JP_Car.
     * 
     * @param order
     */
    public void setOrder(int order) {
        this.order = order;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_Car)) return false;
        JP_Car other = (JP_Car) obj;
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
            ((this.pickupOffice==null && other.getPickupOffice()==null) || 
             (this.pickupOffice!=null &&
              this.pickupOffice.equals(other.getPickupOffice()))) &&
            ((this.dropOffOffice==null && other.getDropOffOffice()==null) || 
             (this.dropOffOffice!=null &&
              this.dropOffOffice.equals(other.getDropOffOffice()))) &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            ((this.start==null && other.getStart()==null) || 
             (this.start!=null &&
              this.start.equals(other.getStart()))) &&
            ((this.end==null && other.getEnd()==null) || 
             (this.end!=null &&
              this.end.equals(other.getEnd()))) &&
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
        if (getRentacarInfo() != null) {
            _hashCode += getRentacarInfo().hashCode();
        }
        if (getPickupOffice() != null) {
            _hashCode += getPickupOffice().hashCode();
        }
        if (getDropOffOffice() != null) {
            _hashCode += getDropOffOffice().hashCode();
        }
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        if (getStart() != null) {
            _hashCode += getStart().hashCode();
        }
        if (getEnd() != null) {
            _hashCode += getEnd().hashCode();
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
        new org.apache.axis.description.TypeDesc(JP_Car.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Car"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("start");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Start"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("end");
        attrField.setXmlName(new javax.xml.namespace.QName("", "End"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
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
        elemField.setFieldName("rentacarInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("pickupOffice");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PickupOffice"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("dropOffOffice");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "DropOffOffice"));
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
