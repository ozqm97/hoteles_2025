/**
 * JP_SearchSegmentTransfersByHotel.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_SearchSegmentTransfersByHotel  extends es.juniper.www.webservice._2007.JP_SearchSegmentBase  implements java.io.Serializable {
    private java.lang.String[] suppliers;

    private java.lang.String hotelCode;  // attribute

    private org.apache.axis.types.Time hour;  // attribute

    private org.apache.axis.types.Time hourEnd;  // attribute

    private int type;  // attribute

    private es.juniper.www.webservice._2007.JP_RouteType route;  // attribute

    public JP_SearchSegmentTransfersByHotel() {
    }

    public JP_SearchSegmentTransfersByHotel(
           java.util.Date start,
           java.util.Date end,
           int originZone,
           java.lang.String JPDCode,
           int destinationZone,
           java.lang.String hotelCode,
           org.apache.axis.types.Time hour,
           org.apache.axis.types.Time hourEnd,
           int type,
           es.juniper.www.webservice._2007.JP_RouteType route,
           java.lang.String[] suppliers) {
        super(
            start,
            end,
            originZone,
            JPDCode,
            destinationZone);
        this.hotelCode = hotelCode;
        this.hour = hour;
        this.hourEnd = hourEnd;
        this.type = type;
        this.route = route;
        this.suppliers = suppliers;
    }


    /**
     * Gets the suppliers value for this JP_SearchSegmentTransfersByHotel.
     * 
     * @return suppliers
     */
    public java.lang.String[] getSuppliers() {
        return suppliers;
    }


    /**
     * Sets the suppliers value for this JP_SearchSegmentTransfersByHotel.
     * 
     * @param suppliers
     */
    public void setSuppliers(java.lang.String[] suppliers) {
        this.suppliers = suppliers;
    }


    /**
     * Gets the hotelCode value for this JP_SearchSegmentTransfersByHotel.
     * 
     * @return hotelCode
     */
    public java.lang.String getHotelCode() {
        return hotelCode;
    }


    /**
     * Sets the hotelCode value for this JP_SearchSegmentTransfersByHotel.
     * 
     * @param hotelCode
     */
    public void setHotelCode(java.lang.String hotelCode) {
        this.hotelCode = hotelCode;
    }


    /**
     * Gets the hour value for this JP_SearchSegmentTransfersByHotel.
     * 
     * @return hour
     */
    public org.apache.axis.types.Time getHour() {
        return hour;
    }


    /**
     * Sets the hour value for this JP_SearchSegmentTransfersByHotel.
     * 
     * @param hour
     */
    public void setHour(org.apache.axis.types.Time hour) {
        this.hour = hour;
    }


    /**
     * Gets the hourEnd value for this JP_SearchSegmentTransfersByHotel.
     * 
     * @return hourEnd
     */
    public org.apache.axis.types.Time getHourEnd() {
        return hourEnd;
    }


    /**
     * Sets the hourEnd value for this JP_SearchSegmentTransfersByHotel.
     * 
     * @param hourEnd
     */
    public void setHourEnd(org.apache.axis.types.Time hourEnd) {
        this.hourEnd = hourEnd;
    }


    /**
     * Gets the type value for this JP_SearchSegmentTransfersByHotel.
     * 
     * @return type
     */
    public int getType() {
        return type;
    }


    /**
     * Sets the type value for this JP_SearchSegmentTransfersByHotel.
     * 
     * @param type
     */
    public void setType(int type) {
        this.type = type;
    }


    /**
     * Gets the route value for this JP_SearchSegmentTransfersByHotel.
     * 
     * @return route
     */
    public es.juniper.www.webservice._2007.JP_RouteType getRoute() {
        return route;
    }


    /**
     * Sets the route value for this JP_SearchSegmentTransfersByHotel.
     * 
     * @param route
     */
    public void setRoute(es.juniper.www.webservice._2007.JP_RouteType route) {
        this.route = route;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_SearchSegmentTransfersByHotel)) return false;
        JP_SearchSegmentTransfersByHotel other = (JP_SearchSegmentTransfersByHotel) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.suppliers==null && other.getSuppliers()==null) || 
             (this.suppliers!=null &&
              java.util.Arrays.equals(this.suppliers, other.getSuppliers()))) &&
            ((this.hotelCode==null && other.getHotelCode()==null) || 
             (this.hotelCode!=null &&
              this.hotelCode.equals(other.getHotelCode()))) &&
            ((this.hour==null && other.getHour()==null) || 
             (this.hour!=null &&
              this.hour.equals(other.getHour()))) &&
            ((this.hourEnd==null && other.getHourEnd()==null) || 
             (this.hourEnd!=null &&
              this.hourEnd.equals(other.getHourEnd()))) &&
            this.type == other.getType() &&
            ((this.route==null && other.getRoute()==null) || 
             (this.route!=null &&
              this.route.equals(other.getRoute())));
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
        if (getSuppliers() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSuppliers());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSuppliers(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getHotelCode() != null) {
            _hashCode += getHotelCode().hashCode();
        }
        if (getHour() != null) {
            _hashCode += getHour().hashCode();
        }
        if (getHourEnd() != null) {
            _hashCode += getHourEnd().hashCode();
        }
        _hashCode += getType();
        if (getRoute() != null) {
            _hashCode += getRoute().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_SearchSegmentTransfersByHotel.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentTransfersByHotel"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("hotelCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "HotelCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("hour");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Hour"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "time"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("hourEnd");
        attrField.setXmlName(new javax.xml.namespace.QName("", "HourEnd"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "time"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("type");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Type"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("route");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Route"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RouteType"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("suppliers");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Suppliers"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Supplier"));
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
