/**
 * CarListFilters.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class CarListFilters  implements java.io.Serializable {
    private org.tempuri.Branch[] branches;

    private org.tempuri.CarOperator[] operators;

    private org.tempuri.Range priceRange;

    private org.tempuri.ListFilterProperties properties;

    private org.tempuri.Type[] types;

    private org.tempuri.CarZone[] zones;

    public CarListFilters() {
    }

    public CarListFilters(
           org.tempuri.Branch[] branches,
           org.tempuri.CarOperator[] operators,
           org.tempuri.Range priceRange,
           org.tempuri.ListFilterProperties properties,
           org.tempuri.Type[] types,
           org.tempuri.CarZone[] zones) {
           this.branches = branches;
           this.operators = operators;
           this.priceRange = priceRange;
           this.properties = properties;
           this.types = types;
           this.zones = zones;
    }


    /**
     * Gets the branches value for this CarListFilters.
     * 
     * @return branches
     */
    public org.tempuri.Branch[] getBranches() {
        return branches;
    }


    /**
     * Sets the branches value for this CarListFilters.
     * 
     * @param branches
     */
    public void setBranches(org.tempuri.Branch[] branches) {
        this.branches = branches;
    }


    /**
     * Gets the operators value for this CarListFilters.
     * 
     * @return operators
     */
    public org.tempuri.CarOperator[] getOperators() {
        return operators;
    }


    /**
     * Sets the operators value for this CarListFilters.
     * 
     * @param operators
     */
    public void setOperators(org.tempuri.CarOperator[] operators) {
        this.operators = operators;
    }


    /**
     * Gets the priceRange value for this CarListFilters.
     * 
     * @return priceRange
     */
    public org.tempuri.Range getPriceRange() {
        return priceRange;
    }


    /**
     * Sets the priceRange value for this CarListFilters.
     * 
     * @param priceRange
     */
    public void setPriceRange(org.tempuri.Range priceRange) {
        this.priceRange = priceRange;
    }


    /**
     * Gets the properties value for this CarListFilters.
     * 
     * @return properties
     */
    public org.tempuri.ListFilterProperties getProperties() {
        return properties;
    }


    /**
     * Sets the properties value for this CarListFilters.
     * 
     * @param properties
     */
    public void setProperties(org.tempuri.ListFilterProperties properties) {
        this.properties = properties;
    }


    /**
     * Gets the types value for this CarListFilters.
     * 
     * @return types
     */
    public org.tempuri.Type[] getTypes() {
        return types;
    }


    /**
     * Sets the types value for this CarListFilters.
     * 
     * @param types
     */
    public void setTypes(org.tempuri.Type[] types) {
        this.types = types;
    }


    /**
     * Gets the zones value for this CarListFilters.
     * 
     * @return zones
     */
    public org.tempuri.CarZone[] getZones() {
        return zones;
    }


    /**
     * Sets the zones value for this CarListFilters.
     * 
     * @param zones
     */
    public void setZones(org.tempuri.CarZone[] zones) {
        this.zones = zones;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof CarListFilters)) return false;
        CarListFilters other = (CarListFilters) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.branches==null && other.getBranches()==null) || 
             (this.branches!=null &&
              java.util.Arrays.equals(this.branches, other.getBranches()))) &&
            ((this.operators==null && other.getOperators()==null) || 
             (this.operators!=null &&
              java.util.Arrays.equals(this.operators, other.getOperators()))) &&
            ((this.priceRange==null && other.getPriceRange()==null) || 
             (this.priceRange!=null &&
              this.priceRange.equals(other.getPriceRange()))) &&
            ((this.properties==null && other.getProperties()==null) || 
             (this.properties!=null &&
              this.properties.equals(other.getProperties()))) &&
            ((this.types==null && other.getTypes()==null) || 
             (this.types!=null &&
              java.util.Arrays.equals(this.types, other.getTypes()))) &&
            ((this.zones==null && other.getZones()==null) || 
             (this.zones!=null &&
              java.util.Arrays.equals(this.zones, other.getZones())));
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
        if (getBranches() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getBranches());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getBranches(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getOperators() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getOperators());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getOperators(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getPriceRange() != null) {
            _hashCode += getPriceRange().hashCode();
        }
        if (getProperties() != null) {
            _hashCode += getProperties().hashCode();
        }
        if (getTypes() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getTypes());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getTypes(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getZones() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getZones());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getZones(), i);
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
        new org.apache.axis.description.TypeDesc(CarListFilters.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "CarListFilters"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("branches");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Branches"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Branch"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Branch"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("operators");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Operators"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "CarOperator"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Operator"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("priceRange");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "PriceRange"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Range"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("properties");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Properties"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ListFilterProperties"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("types");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Types"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Type"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Type"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("zones");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Zones"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "CarZone"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Zone"));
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
