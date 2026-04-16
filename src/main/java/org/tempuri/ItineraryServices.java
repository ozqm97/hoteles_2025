/**
 * ItineraryServices.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class ItineraryServices  implements java.io.Serializable {
    private org.tempuri.ItineraryActivityService[] activityServices;

    private org.tempuri.ItineraryAdjustmentService[] adjustmentServices;

    private org.tempuri.ReservationAmountsSummary amountSummary;

    private org.tempuri.ItineraryCarService[] carServices;

    private org.tempuri.ItineraryCount count;

    private org.tempuri.ItineraryEmissionService[] emissionServices;

    private org.tempuri.ItineraryFlightService[] flightServices;

    private org.tempuri.ItineraryHotelService[] hotelServices;

    private org.tempuri.ItineraryInsuranceService[] insuranceServices;

    private org.tempuri.ItineraryGenericService[] othersServices;

    private org.tempuri.ItineraryShuttleService[] shuttlesServices;

    public ItineraryServices() {
    }

    public ItineraryServices(
           org.tempuri.ItineraryActivityService[] activityServices,
           org.tempuri.ItineraryAdjustmentService[] adjustmentServices,
           org.tempuri.ReservationAmountsSummary amountSummary,
           org.tempuri.ItineraryCarService[] carServices,
           org.tempuri.ItineraryCount count,
           org.tempuri.ItineraryEmissionService[] emissionServices,
           org.tempuri.ItineraryFlightService[] flightServices,
           org.tempuri.ItineraryHotelService[] hotelServices,
           org.tempuri.ItineraryInsuranceService[] insuranceServices,
           org.tempuri.ItineraryGenericService[] othersServices,
           org.tempuri.ItineraryShuttleService[] shuttlesServices) {
           this.activityServices = activityServices;
           this.adjustmentServices = adjustmentServices;
           this.amountSummary = amountSummary;
           this.carServices = carServices;
           this.count = count;
           this.emissionServices = emissionServices;
           this.flightServices = flightServices;
           this.hotelServices = hotelServices;
           this.insuranceServices = insuranceServices;
           this.othersServices = othersServices;
           this.shuttlesServices = shuttlesServices;
    }


    /**
     * Gets the activityServices value for this ItineraryServices.
     * 
     * @return activityServices
     */
    public org.tempuri.ItineraryActivityService[] getActivityServices() {
        return activityServices;
    }


    /**
     * Sets the activityServices value for this ItineraryServices.
     * 
     * @param activityServices
     */
    public void setActivityServices(org.tempuri.ItineraryActivityService[] activityServices) {
        this.activityServices = activityServices;
    }


    /**
     * Gets the adjustmentServices value for this ItineraryServices.
     * 
     * @return adjustmentServices
     */
    public org.tempuri.ItineraryAdjustmentService[] getAdjustmentServices() {
        return adjustmentServices;
    }


    /**
     * Sets the adjustmentServices value for this ItineraryServices.
     * 
     * @param adjustmentServices
     */
    public void setAdjustmentServices(org.tempuri.ItineraryAdjustmentService[] adjustmentServices) {
        this.adjustmentServices = adjustmentServices;
    }


    /**
     * Gets the amountSummary value for this ItineraryServices.
     * 
     * @return amountSummary
     */
    public org.tempuri.ReservationAmountsSummary getAmountSummary() {
        return amountSummary;
    }


    /**
     * Sets the amountSummary value for this ItineraryServices.
     * 
     * @param amountSummary
     */
    public void setAmountSummary(org.tempuri.ReservationAmountsSummary amountSummary) {
        this.amountSummary = amountSummary;
    }


    /**
     * Gets the carServices value for this ItineraryServices.
     * 
     * @return carServices
     */
    public org.tempuri.ItineraryCarService[] getCarServices() {
        return carServices;
    }


    /**
     * Sets the carServices value for this ItineraryServices.
     * 
     * @param carServices
     */
    public void setCarServices(org.tempuri.ItineraryCarService[] carServices) {
        this.carServices = carServices;
    }


    /**
     * Gets the count value for this ItineraryServices.
     * 
     * @return count
     */
    public org.tempuri.ItineraryCount getCount() {
        return count;
    }


    /**
     * Sets the count value for this ItineraryServices.
     * 
     * @param count
     */
    public void setCount(org.tempuri.ItineraryCount count) {
        this.count = count;
    }


    /**
     * Gets the emissionServices value for this ItineraryServices.
     * 
     * @return emissionServices
     */
    public org.tempuri.ItineraryEmissionService[] getEmissionServices() {
        return emissionServices;
    }


    /**
     * Sets the emissionServices value for this ItineraryServices.
     * 
     * @param emissionServices
     */
    public void setEmissionServices(org.tempuri.ItineraryEmissionService[] emissionServices) {
        this.emissionServices = emissionServices;
    }


    /**
     * Gets the flightServices value for this ItineraryServices.
     * 
     * @return flightServices
     */
    public org.tempuri.ItineraryFlightService[] getFlightServices() {
        return flightServices;
    }


    /**
     * Sets the flightServices value for this ItineraryServices.
     * 
     * @param flightServices
     */
    public void setFlightServices(org.tempuri.ItineraryFlightService[] flightServices) {
        this.flightServices = flightServices;
    }


    /**
     * Gets the hotelServices value for this ItineraryServices.
     * 
     * @return hotelServices
     */
    public org.tempuri.ItineraryHotelService[] getHotelServices() {
        return hotelServices;
    }


    /**
     * Sets the hotelServices value for this ItineraryServices.
     * 
     * @param hotelServices
     */
    public void setHotelServices(org.tempuri.ItineraryHotelService[] hotelServices) {
        this.hotelServices = hotelServices;
    }


    /**
     * Gets the insuranceServices value for this ItineraryServices.
     * 
     * @return insuranceServices
     */
    public org.tempuri.ItineraryInsuranceService[] getInsuranceServices() {
        return insuranceServices;
    }


    /**
     * Sets the insuranceServices value for this ItineraryServices.
     * 
     * @param insuranceServices
     */
    public void setInsuranceServices(org.tempuri.ItineraryInsuranceService[] insuranceServices) {
        this.insuranceServices = insuranceServices;
    }


    /**
     * Gets the othersServices value for this ItineraryServices.
     * 
     * @return othersServices
     */
    public org.tempuri.ItineraryGenericService[] getOthersServices() {
        return othersServices;
    }


    /**
     * Sets the othersServices value for this ItineraryServices.
     * 
     * @param othersServices
     */
    public void setOthersServices(org.tempuri.ItineraryGenericService[] othersServices) {
        this.othersServices = othersServices;
    }


    /**
     * Gets the shuttlesServices value for this ItineraryServices.
     * 
     * @return shuttlesServices
     */
    public org.tempuri.ItineraryShuttleService[] getShuttlesServices() {
        return shuttlesServices;
    }


    /**
     * Sets the shuttlesServices value for this ItineraryServices.
     * 
     * @param shuttlesServices
     */
    public void setShuttlesServices(org.tempuri.ItineraryShuttleService[] shuttlesServices) {
        this.shuttlesServices = shuttlesServices;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ItineraryServices)) return false;
        ItineraryServices other = (ItineraryServices) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.activityServices==null && other.getActivityServices()==null) || 
             (this.activityServices!=null &&
              java.util.Arrays.equals(this.activityServices, other.getActivityServices()))) &&
            ((this.adjustmentServices==null && other.getAdjustmentServices()==null) || 
             (this.adjustmentServices!=null &&
              java.util.Arrays.equals(this.adjustmentServices, other.getAdjustmentServices()))) &&
            ((this.amountSummary==null && other.getAmountSummary()==null) || 
             (this.amountSummary!=null &&
              this.amountSummary.equals(other.getAmountSummary()))) &&
            ((this.carServices==null && other.getCarServices()==null) || 
             (this.carServices!=null &&
              java.util.Arrays.equals(this.carServices, other.getCarServices()))) &&
            ((this.count==null && other.getCount()==null) || 
             (this.count!=null &&
              this.count.equals(other.getCount()))) &&
            ((this.emissionServices==null && other.getEmissionServices()==null) || 
             (this.emissionServices!=null &&
              java.util.Arrays.equals(this.emissionServices, other.getEmissionServices()))) &&
            ((this.flightServices==null && other.getFlightServices()==null) || 
             (this.flightServices!=null &&
              java.util.Arrays.equals(this.flightServices, other.getFlightServices()))) &&
            ((this.hotelServices==null && other.getHotelServices()==null) || 
             (this.hotelServices!=null &&
              java.util.Arrays.equals(this.hotelServices, other.getHotelServices()))) &&
            ((this.insuranceServices==null && other.getInsuranceServices()==null) || 
             (this.insuranceServices!=null &&
              java.util.Arrays.equals(this.insuranceServices, other.getInsuranceServices()))) &&
            ((this.othersServices==null && other.getOthersServices()==null) || 
             (this.othersServices!=null &&
              java.util.Arrays.equals(this.othersServices, other.getOthersServices()))) &&
            ((this.shuttlesServices==null && other.getShuttlesServices()==null) || 
             (this.shuttlesServices!=null &&
              java.util.Arrays.equals(this.shuttlesServices, other.getShuttlesServices())));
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
        if (getActivityServices() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getActivityServices());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getActivityServices(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getAdjustmentServices() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAdjustmentServices());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAdjustmentServices(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getAmountSummary() != null) {
            _hashCode += getAmountSummary().hashCode();
        }
        if (getCarServices() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCarServices());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCarServices(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCount() != null) {
            _hashCode += getCount().hashCode();
        }
        if (getEmissionServices() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getEmissionServices());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getEmissionServices(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getFlightServices() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getFlightServices());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getFlightServices(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getHotelServices() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getHotelServices());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getHotelServices(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getInsuranceServices() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getInsuranceServices());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getInsuranceServices(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getOthersServices() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getOthersServices());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getOthersServices(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getShuttlesServices() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getShuttlesServices());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getShuttlesServices(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(ItineraryServices.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ItineraryServices"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("activityServices");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ActivityServices"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ItineraryActivityService"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Activity"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("adjustmentServices");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AdjustmentServices"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ItineraryAdjustmentService"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Adjustment"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("amountSummary");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AmountSummary"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ReservationAmountsSummary"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("carServices");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CarServices"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ItineraryCarService"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Car"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("count");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Count"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ItineraryCount"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("emissionServices");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "EmissionServices"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ItineraryEmissionService"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Emission"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("flightServices");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "FlightServices"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ItineraryFlightService"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Flight"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelServices");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "HotelServices"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ItineraryHotelService"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Hotel"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("insuranceServices");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "InsuranceServices"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ItineraryInsuranceService"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Insurance"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("othersServices");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "OthersServices"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ItineraryGenericService"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Others"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("shuttlesServices");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ShuttlesServices"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ItineraryShuttleService"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Shuttle"));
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
