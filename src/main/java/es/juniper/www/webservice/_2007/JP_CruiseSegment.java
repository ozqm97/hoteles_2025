/**
 * JP_CruiseSegment.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_CruiseSegment  implements java.io.Serializable {
    private java.lang.String departureAirportName;

    private java.lang.String arrivalAirportName;

    private int order;  // attribute

    private java.lang.String departureAirport;  // attribute

    private java.lang.String arrivalAirport;  // attribute

    private java.util.Calendar departureDate;  // attribute

    private java.util.Calendar arrivalDate;  // attribute

    private java.lang.String operatingAirline;  // attribute

    private java.lang.String marquetingAirline;  // attribute

    private java.lang.String flightNumber;  // attribute

    public JP_CruiseSegment() {
    }

    public JP_CruiseSegment(
           java.lang.String departureAirportName,
           java.lang.String arrivalAirportName,
           int order,
           java.lang.String departureAirport,
           java.lang.String arrivalAirport,
           java.util.Calendar departureDate,
           java.util.Calendar arrivalDate,
           java.lang.String operatingAirline,
           java.lang.String marquetingAirline,
           java.lang.String flightNumber) {
           this.departureAirportName = departureAirportName;
           this.arrivalAirportName = arrivalAirportName;
           this.order = order;
           this.departureAirport = departureAirport;
           this.arrivalAirport = arrivalAirport;
           this.departureDate = departureDate;
           this.arrivalDate = arrivalDate;
           this.operatingAirline = operatingAirline;
           this.marquetingAirline = marquetingAirline;
           this.flightNumber = flightNumber;
    }


    /**
     * Gets the departureAirportName value for this JP_CruiseSegment.
     * 
     * @return departureAirportName
     */
    public java.lang.String getDepartureAirportName() {
        return departureAirportName;
    }


    /**
     * Sets the departureAirportName value for this JP_CruiseSegment.
     * 
     * @param departureAirportName
     */
    public void setDepartureAirportName(java.lang.String departureAirportName) {
        this.departureAirportName = departureAirportName;
    }


    /**
     * Gets the arrivalAirportName value for this JP_CruiseSegment.
     * 
     * @return arrivalAirportName
     */
    public java.lang.String getArrivalAirportName() {
        return arrivalAirportName;
    }


    /**
     * Sets the arrivalAirportName value for this JP_CruiseSegment.
     * 
     * @param arrivalAirportName
     */
    public void setArrivalAirportName(java.lang.String arrivalAirportName) {
        this.arrivalAirportName = arrivalAirportName;
    }


    /**
     * Gets the order value for this JP_CruiseSegment.
     * 
     * @return order
     */
    public int getOrder() {
        return order;
    }


    /**
     * Sets the order value for this JP_CruiseSegment.
     * 
     * @param order
     */
    public void setOrder(int order) {
        this.order = order;
    }


    /**
     * Gets the departureAirport value for this JP_CruiseSegment.
     * 
     * @return departureAirport
     */
    public java.lang.String getDepartureAirport() {
        return departureAirport;
    }


    /**
     * Sets the departureAirport value for this JP_CruiseSegment.
     * 
     * @param departureAirport
     */
    public void setDepartureAirport(java.lang.String departureAirport) {
        this.departureAirport = departureAirport;
    }


    /**
     * Gets the arrivalAirport value for this JP_CruiseSegment.
     * 
     * @return arrivalAirport
     */
    public java.lang.String getArrivalAirport() {
        return arrivalAirport;
    }


    /**
     * Sets the arrivalAirport value for this JP_CruiseSegment.
     * 
     * @param arrivalAirport
     */
    public void setArrivalAirport(java.lang.String arrivalAirport) {
        this.arrivalAirport = arrivalAirport;
    }


    /**
     * Gets the departureDate value for this JP_CruiseSegment.
     * 
     * @return departureDate
     */
    public java.util.Calendar getDepartureDate() {
        return departureDate;
    }


    /**
     * Sets the departureDate value for this JP_CruiseSegment.
     * 
     * @param departureDate
     */
    public void setDepartureDate(java.util.Calendar departureDate) {
        this.departureDate = departureDate;
    }


    /**
     * Gets the arrivalDate value for this JP_CruiseSegment.
     * 
     * @return arrivalDate
     */
    public java.util.Calendar getArrivalDate() {
        return arrivalDate;
    }


    /**
     * Sets the arrivalDate value for this JP_CruiseSegment.
     * 
     * @param arrivalDate
     */
    public void setArrivalDate(java.util.Calendar arrivalDate) {
        this.arrivalDate = arrivalDate;
    }


    /**
     * Gets the operatingAirline value for this JP_CruiseSegment.
     * 
     * @return operatingAirline
     */
    public java.lang.String getOperatingAirline() {
        return operatingAirline;
    }


    /**
     * Sets the operatingAirline value for this JP_CruiseSegment.
     * 
     * @param operatingAirline
     */
    public void setOperatingAirline(java.lang.String operatingAirline) {
        this.operatingAirline = operatingAirline;
    }


    /**
     * Gets the marquetingAirline value for this JP_CruiseSegment.
     * 
     * @return marquetingAirline
     */
    public java.lang.String getMarquetingAirline() {
        return marquetingAirline;
    }


    /**
     * Sets the marquetingAirline value for this JP_CruiseSegment.
     * 
     * @param marquetingAirline
     */
    public void setMarquetingAirline(java.lang.String marquetingAirline) {
        this.marquetingAirline = marquetingAirline;
    }


    /**
     * Gets the flightNumber value for this JP_CruiseSegment.
     * 
     * @return flightNumber
     */
    public java.lang.String getFlightNumber() {
        return flightNumber;
    }


    /**
     * Sets the flightNumber value for this JP_CruiseSegment.
     * 
     * @param flightNumber
     */
    public void setFlightNumber(java.lang.String flightNumber) {
        this.flightNumber = flightNumber;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_CruiseSegment)) return false;
        JP_CruiseSegment other = (JP_CruiseSegment) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.departureAirportName==null && other.getDepartureAirportName()==null) || 
             (this.departureAirportName!=null &&
              this.departureAirportName.equals(other.getDepartureAirportName()))) &&
            ((this.arrivalAirportName==null && other.getArrivalAirportName()==null) || 
             (this.arrivalAirportName!=null &&
              this.arrivalAirportName.equals(other.getArrivalAirportName()))) &&
            this.order == other.getOrder() &&
            ((this.departureAirport==null && other.getDepartureAirport()==null) || 
             (this.departureAirport!=null &&
              this.departureAirport.equals(other.getDepartureAirport()))) &&
            ((this.arrivalAirport==null && other.getArrivalAirport()==null) || 
             (this.arrivalAirport!=null &&
              this.arrivalAirport.equals(other.getArrivalAirport()))) &&
            ((this.departureDate==null && other.getDepartureDate()==null) || 
             (this.departureDate!=null &&
              this.departureDate.equals(other.getDepartureDate()))) &&
            ((this.arrivalDate==null && other.getArrivalDate()==null) || 
             (this.arrivalDate!=null &&
              this.arrivalDate.equals(other.getArrivalDate()))) &&
            ((this.operatingAirline==null && other.getOperatingAirline()==null) || 
             (this.operatingAirline!=null &&
              this.operatingAirline.equals(other.getOperatingAirline()))) &&
            ((this.marquetingAirline==null && other.getMarquetingAirline()==null) || 
             (this.marquetingAirline!=null &&
              this.marquetingAirline.equals(other.getMarquetingAirline()))) &&
            ((this.flightNumber==null && other.getFlightNumber()==null) || 
             (this.flightNumber!=null &&
              this.flightNumber.equals(other.getFlightNumber())));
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
        if (getDepartureAirportName() != null) {
            _hashCode += getDepartureAirportName().hashCode();
        }
        if (getArrivalAirportName() != null) {
            _hashCode += getArrivalAirportName().hashCode();
        }
        _hashCode += getOrder();
        if (getDepartureAirport() != null) {
            _hashCode += getDepartureAirport().hashCode();
        }
        if (getArrivalAirport() != null) {
            _hashCode += getArrivalAirport().hashCode();
        }
        if (getDepartureDate() != null) {
            _hashCode += getDepartureDate().hashCode();
        }
        if (getArrivalDate() != null) {
            _hashCode += getArrivalDate().hashCode();
        }
        if (getOperatingAirline() != null) {
            _hashCode += getOperatingAirline().hashCode();
        }
        if (getMarquetingAirline() != null) {
            _hashCode += getMarquetingAirline().hashCode();
        }
        if (getFlightNumber() != null) {
            _hashCode += getFlightNumber().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_CruiseSegment.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseSegment"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("order");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Order"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("departureAirport");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DepartureAirport"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("arrivalAirport");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ArrivalAirport"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("departureDate");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DepartureDate"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("arrivalDate");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ArrivalDate"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("operatingAirline");
        attrField.setXmlName(new javax.xml.namespace.QName("", "OperatingAirline"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("marquetingAirline");
        attrField.setXmlName(new javax.xml.namespace.QName("", "MarquetingAirline"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("flightNumber");
        attrField.setXmlName(new javax.xml.namespace.QName("", "FlightNumber"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("departureAirportName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "DepartureAirportName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("arrivalAirportName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrivalAirportName"));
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
