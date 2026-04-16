/**
 * RateService.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class RateService  extends org.tempuri.BaseCatalogClassInt  implements java.io.Serializable {
    private org.tempuri.AdmissionRate[] admissions;

    private org.tempuri.CancellationPolicies cancellationPolicies;

    private org.tempuri.Range capacity;

    private java.lang.String itinerary;

    private int minimumPax;

    private java.lang.String[] schedules;

    private boolean transport;

    public RateService() {
    }

    public RateService(
           int id,
           java.lang.String name,
           java.lang.String description,
           org.tempuri.AdmissionRate[] admissions,
           org.tempuri.CancellationPolicies cancellationPolicies,
           org.tempuri.Range capacity,
           java.lang.String itinerary,
           int minimumPax,
           java.lang.String[] schedules,
           boolean transport) {
        super(
            id,
            name,
            description);
        this.admissions = admissions;
        this.cancellationPolicies = cancellationPolicies;
        this.capacity = capacity;
        this.itinerary = itinerary;
        this.minimumPax = minimumPax;
        this.schedules = schedules;
        this.transport = transport;
    }


    /**
     * Gets the admissions value for this RateService.
     * 
     * @return admissions
     */
    public org.tempuri.AdmissionRate[] getAdmissions() {
        return admissions;
    }


    /**
     * Sets the admissions value for this RateService.
     * 
     * @param admissions
     */
    public void setAdmissions(org.tempuri.AdmissionRate[] admissions) {
        this.admissions = admissions;
    }


    /**
     * Gets the cancellationPolicies value for this RateService.
     * 
     * @return cancellationPolicies
     */
    public org.tempuri.CancellationPolicies getCancellationPolicies() {
        return cancellationPolicies;
    }


    /**
     * Sets the cancellationPolicies value for this RateService.
     * 
     * @param cancellationPolicies
     */
    public void setCancellationPolicies(org.tempuri.CancellationPolicies cancellationPolicies) {
        this.cancellationPolicies = cancellationPolicies;
    }


    /**
     * Gets the capacity value for this RateService.
     * 
     * @return capacity
     */
    public org.tempuri.Range getCapacity() {
        return capacity;
    }


    /**
     * Sets the capacity value for this RateService.
     * 
     * @param capacity
     */
    public void setCapacity(org.tempuri.Range capacity) {
        this.capacity = capacity;
    }


    /**
     * Gets the itinerary value for this RateService.
     * 
     * @return itinerary
     */
    public java.lang.String getItinerary() {
        return itinerary;
    }


    /**
     * Sets the itinerary value for this RateService.
     * 
     * @param itinerary
     */
    public void setItinerary(java.lang.String itinerary) {
        this.itinerary = itinerary;
    }


    /**
     * Gets the minimumPax value for this RateService.
     * 
     * @return minimumPax
     */
    public int getMinimumPax() {
        return minimumPax;
    }


    /**
     * Sets the minimumPax value for this RateService.
     * 
     * @param minimumPax
     */
    public void setMinimumPax(int minimumPax) {
        this.minimumPax = minimumPax;
    }


    /**
     * Gets the schedules value for this RateService.
     * 
     * @return schedules
     */
    public java.lang.String[] getSchedules() {
        return schedules;
    }


    /**
     * Sets the schedules value for this RateService.
     * 
     * @param schedules
     */
    public void setSchedules(java.lang.String[] schedules) {
        this.schedules = schedules;
    }


    /**
     * Gets the transport value for this RateService.
     * 
     * @return transport
     */
    public boolean isTransport() {
        return transport;
    }


    /**
     * Sets the transport value for this RateService.
     * 
     * @param transport
     */
    public void setTransport(boolean transport) {
        this.transport = transport;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof RateService)) return false;
        RateService other = (RateService) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.admissions==null && other.getAdmissions()==null) || 
             (this.admissions!=null &&
              java.util.Arrays.equals(this.admissions, other.getAdmissions()))) &&
            ((this.cancellationPolicies==null && other.getCancellationPolicies()==null) || 
             (this.cancellationPolicies!=null &&
              this.cancellationPolicies.equals(other.getCancellationPolicies()))) &&
            ((this.capacity==null && other.getCapacity()==null) || 
             (this.capacity!=null &&
              this.capacity.equals(other.getCapacity()))) &&
            ((this.itinerary==null && other.getItinerary()==null) || 
             (this.itinerary!=null &&
              this.itinerary.equals(other.getItinerary()))) &&
            this.minimumPax == other.getMinimumPax() &&
            ((this.schedules==null && other.getSchedules()==null) || 
             (this.schedules!=null &&
              java.util.Arrays.equals(this.schedules, other.getSchedules()))) &&
            this.transport == other.isTransport();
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
        if (getAdmissions() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAdmissions());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAdmissions(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCancellationPolicies() != null) {
            _hashCode += getCancellationPolicies().hashCode();
        }
        if (getCapacity() != null) {
            _hashCode += getCapacity().hashCode();
        }
        if (getItinerary() != null) {
            _hashCode += getItinerary().hashCode();
        }
        _hashCode += getMinimumPax();
        if (getSchedules() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSchedules());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSchedules(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        _hashCode += (isTransport() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(RateService.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "RateService"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("admissions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Admissions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "AdmissionRate"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "AdmissionRate"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cancellationPolicies");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CancellationPolicies"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "CancellationPolicies"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("capacity");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Capacity"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Range"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("itinerary");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Itinerary"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("minimumPax");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "MinimumPax"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("schedules");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Schedules"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Schedule"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("transport");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Transport"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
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
