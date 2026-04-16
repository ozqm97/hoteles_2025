/**
 * JP_PackageStay.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_PackageStay  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_PackageHotel[] hotels;

    private es.juniper.www.webservice._2007.JP_Flight[] flights;

    private es.juniper.www.webservice._2007.JP_Transfer[] transfers;

    private es.juniper.www.webservice._2007.JP_ServiceProduct[] services;

    private es.juniper.www.webservice._2007.JP_PackageInsurance[] insurances;

    private es.juniper.www.webservice._2007.JP_Tour[] packages;

    private es.juniper.www.webservice._2007.JP_Car[] rentacars;

    private java.lang.String code;  // attribute

    private int destinationZone;  // attribute

    private java.util.Date start;  // attribute

    private java.util.Date end;  // attribute

    public JP_PackageStay() {
    }

    public JP_PackageStay(
           es.juniper.www.webservice._2007.JP_PackageHotel[] hotels,
           es.juniper.www.webservice._2007.JP_Flight[] flights,
           es.juniper.www.webservice._2007.JP_Transfer[] transfers,
           es.juniper.www.webservice._2007.JP_ServiceProduct[] services,
           es.juniper.www.webservice._2007.JP_PackageInsurance[] insurances,
           es.juniper.www.webservice._2007.JP_Tour[] packages,
           es.juniper.www.webservice._2007.JP_Car[] rentacars,
           java.lang.String code,
           int destinationZone,
           java.util.Date start,
           java.util.Date end) {
           this.hotels = hotels;
           this.flights = flights;
           this.transfers = transfers;
           this.services = services;
           this.insurances = insurances;
           this.packages = packages;
           this.rentacars = rentacars;
           this.code = code;
           this.destinationZone = destinationZone;
           this.start = start;
           this.end = end;
    }


    /**
     * Gets the hotels value for this JP_PackageStay.
     * 
     * @return hotels
     */
    public es.juniper.www.webservice._2007.JP_PackageHotel[] getHotels() {
        return hotels;
    }


    /**
     * Sets the hotels value for this JP_PackageStay.
     * 
     * @param hotels
     */
    public void setHotels(es.juniper.www.webservice._2007.JP_PackageHotel[] hotels) {
        this.hotels = hotels;
    }


    /**
     * Gets the flights value for this JP_PackageStay.
     * 
     * @return flights
     */
    public es.juniper.www.webservice._2007.JP_Flight[] getFlights() {
        return flights;
    }


    /**
     * Sets the flights value for this JP_PackageStay.
     * 
     * @param flights
     */
    public void setFlights(es.juniper.www.webservice._2007.JP_Flight[] flights) {
        this.flights = flights;
    }


    /**
     * Gets the transfers value for this JP_PackageStay.
     * 
     * @return transfers
     */
    public es.juniper.www.webservice._2007.JP_Transfer[] getTransfers() {
        return transfers;
    }


    /**
     * Sets the transfers value for this JP_PackageStay.
     * 
     * @param transfers
     */
    public void setTransfers(es.juniper.www.webservice._2007.JP_Transfer[] transfers) {
        this.transfers = transfers;
    }


    /**
     * Gets the services value for this JP_PackageStay.
     * 
     * @return services
     */
    public es.juniper.www.webservice._2007.JP_ServiceProduct[] getServices() {
        return services;
    }


    /**
     * Sets the services value for this JP_PackageStay.
     * 
     * @param services
     */
    public void setServices(es.juniper.www.webservice._2007.JP_ServiceProduct[] services) {
        this.services = services;
    }


    /**
     * Gets the insurances value for this JP_PackageStay.
     * 
     * @return insurances
     */
    public es.juniper.www.webservice._2007.JP_PackageInsurance[] getInsurances() {
        return insurances;
    }


    /**
     * Sets the insurances value for this JP_PackageStay.
     * 
     * @param insurances
     */
    public void setInsurances(es.juniper.www.webservice._2007.JP_PackageInsurance[] insurances) {
        this.insurances = insurances;
    }


    /**
     * Gets the packages value for this JP_PackageStay.
     * 
     * @return packages
     */
    public es.juniper.www.webservice._2007.JP_Tour[] getPackages() {
        return packages;
    }


    /**
     * Sets the packages value for this JP_PackageStay.
     * 
     * @param packages
     */
    public void setPackages(es.juniper.www.webservice._2007.JP_Tour[] packages) {
        this.packages = packages;
    }


    /**
     * Gets the rentacars value for this JP_PackageStay.
     * 
     * @return rentacars
     */
    public es.juniper.www.webservice._2007.JP_Car[] getRentacars() {
        return rentacars;
    }


    /**
     * Sets the rentacars value for this JP_PackageStay.
     * 
     * @param rentacars
     */
    public void setRentacars(es.juniper.www.webservice._2007.JP_Car[] rentacars) {
        this.rentacars = rentacars;
    }


    /**
     * Gets the code value for this JP_PackageStay.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_PackageStay.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }


    /**
     * Gets the destinationZone value for this JP_PackageStay.
     * 
     * @return destinationZone
     */
    public int getDestinationZone() {
        return destinationZone;
    }


    /**
     * Sets the destinationZone value for this JP_PackageStay.
     * 
     * @param destinationZone
     */
    public void setDestinationZone(int destinationZone) {
        this.destinationZone = destinationZone;
    }


    /**
     * Gets the start value for this JP_PackageStay.
     * 
     * @return start
     */
    public java.util.Date getStart() {
        return start;
    }


    /**
     * Sets the start value for this JP_PackageStay.
     * 
     * @param start
     */
    public void setStart(java.util.Date start) {
        this.start = start;
    }


    /**
     * Gets the end value for this JP_PackageStay.
     * 
     * @return end
     */
    public java.util.Date getEnd() {
        return end;
    }


    /**
     * Sets the end value for this JP_PackageStay.
     * 
     * @param end
     */
    public void setEnd(java.util.Date end) {
        this.end = end;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_PackageStay)) return false;
        JP_PackageStay other = (JP_PackageStay) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.hotels==null && other.getHotels()==null) || 
             (this.hotels!=null &&
              java.util.Arrays.equals(this.hotels, other.getHotels()))) &&
            ((this.flights==null && other.getFlights()==null) || 
             (this.flights!=null &&
              java.util.Arrays.equals(this.flights, other.getFlights()))) &&
            ((this.transfers==null && other.getTransfers()==null) || 
             (this.transfers!=null &&
              java.util.Arrays.equals(this.transfers, other.getTransfers()))) &&
            ((this.services==null && other.getServices()==null) || 
             (this.services!=null &&
              java.util.Arrays.equals(this.services, other.getServices()))) &&
            ((this.insurances==null && other.getInsurances()==null) || 
             (this.insurances!=null &&
              java.util.Arrays.equals(this.insurances, other.getInsurances()))) &&
            ((this.packages==null && other.getPackages()==null) || 
             (this.packages!=null &&
              java.util.Arrays.equals(this.packages, other.getPackages()))) &&
            ((this.rentacars==null && other.getRentacars()==null) || 
             (this.rentacars!=null &&
              java.util.Arrays.equals(this.rentacars, other.getRentacars()))) &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            this.destinationZone == other.getDestinationZone() &&
            ((this.start==null && other.getStart()==null) || 
             (this.start!=null &&
              this.start.equals(other.getStart()))) &&
            ((this.end==null && other.getEnd()==null) || 
             (this.end!=null &&
              this.end.equals(other.getEnd())));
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
        if (getHotels() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getHotels());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getHotels(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getFlights() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getFlights());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getFlights(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getTransfers() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getTransfers());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getTransfers(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getServices() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getServices());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getServices(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getInsurances() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getInsurances());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getInsurances(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getPackages() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getPackages());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getPackages(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getRentacars() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRentacars());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRentacars(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        _hashCode += getDestinationZone();
        if (getStart() != null) {
            _hashCode += getStart().hashCode();
        }
        if (getEnd() != null) {
            _hashCode += getEnd().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_PackageStay.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageStay"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("destinationZone");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DestinationZone"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("start");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Start"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("end");
        attrField.setXmlName(new javax.xml.namespace.QName("", "End"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotels");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Hotels"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageHotel"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Hotel"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("flights");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Flights"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Flight"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Flight"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("transfers");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Transfers"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Transfer"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Transfer"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("services");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Services"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceProduct"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Service"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("insurances");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Insurances"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageInsurance"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Insurance"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("packages");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Packages"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Tour"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Package"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rentacars");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Rentacars"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Car"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Rentacar"));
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
