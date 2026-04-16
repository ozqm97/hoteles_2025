/**
 * JP_CruiseSportServices.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_CruiseSportServices  implements java.io.Serializable {
    private java.lang.Integer pools;

    private java.lang.Integer indorpools;

    private java.lang.Integer extpools;

    private boolean basketball;  // attribute

    private boolean tennis;  // attribute

    private boolean golf;  // attribute

    private boolean jogging;  // attribute

    private boolean minigolf;  // attribute

    private boolean rocodrom;  // attribute

    private boolean pathinhileo;  // attribute

    private boolean gym;  // attribute

    private boolean aquaticplant;  // attribute

    public JP_CruiseSportServices() {
    }

    public JP_CruiseSportServices(
           java.lang.Integer pools,
           java.lang.Integer indorpools,
           java.lang.Integer extpools,
           boolean basketball,
           boolean tennis,
           boolean golf,
           boolean jogging,
           boolean minigolf,
           boolean rocodrom,
           boolean pathinhileo,
           boolean gym,
           boolean aquaticplant) {
           this.pools = pools;
           this.indorpools = indorpools;
           this.extpools = extpools;
           this.basketball = basketball;
           this.tennis = tennis;
           this.golf = golf;
           this.jogging = jogging;
           this.minigolf = minigolf;
           this.rocodrom = rocodrom;
           this.pathinhileo = pathinhileo;
           this.gym = gym;
           this.aquaticplant = aquaticplant;
    }


    /**
     * Gets the pools value for this JP_CruiseSportServices.
     * 
     * @return pools
     */
    public java.lang.Integer getPools() {
        return pools;
    }


    /**
     * Sets the pools value for this JP_CruiseSportServices.
     * 
     * @param pools
     */
    public void setPools(java.lang.Integer pools) {
        this.pools = pools;
    }


    /**
     * Gets the indorpools value for this JP_CruiseSportServices.
     * 
     * @return indorpools
     */
    public java.lang.Integer getIndorpools() {
        return indorpools;
    }


    /**
     * Sets the indorpools value for this JP_CruiseSportServices.
     * 
     * @param indorpools
     */
    public void setIndorpools(java.lang.Integer indorpools) {
        this.indorpools = indorpools;
    }


    /**
     * Gets the extpools value for this JP_CruiseSportServices.
     * 
     * @return extpools
     */
    public java.lang.Integer getExtpools() {
        return extpools;
    }


    /**
     * Sets the extpools value for this JP_CruiseSportServices.
     * 
     * @param extpools
     */
    public void setExtpools(java.lang.Integer extpools) {
        this.extpools = extpools;
    }


    /**
     * Gets the basketball value for this JP_CruiseSportServices.
     * 
     * @return basketball
     */
    public boolean isBasketball() {
        return basketball;
    }


    /**
     * Sets the basketball value for this JP_CruiseSportServices.
     * 
     * @param basketball
     */
    public void setBasketball(boolean basketball) {
        this.basketball = basketball;
    }


    /**
     * Gets the tennis value for this JP_CruiseSportServices.
     * 
     * @return tennis
     */
    public boolean isTennis() {
        return tennis;
    }


    /**
     * Sets the tennis value for this JP_CruiseSportServices.
     * 
     * @param tennis
     */
    public void setTennis(boolean tennis) {
        this.tennis = tennis;
    }


    /**
     * Gets the golf value for this JP_CruiseSportServices.
     * 
     * @return golf
     */
    public boolean isGolf() {
        return golf;
    }


    /**
     * Sets the golf value for this JP_CruiseSportServices.
     * 
     * @param golf
     */
    public void setGolf(boolean golf) {
        this.golf = golf;
    }


    /**
     * Gets the jogging value for this JP_CruiseSportServices.
     * 
     * @return jogging
     */
    public boolean isJogging() {
        return jogging;
    }


    /**
     * Sets the jogging value for this JP_CruiseSportServices.
     * 
     * @param jogging
     */
    public void setJogging(boolean jogging) {
        this.jogging = jogging;
    }


    /**
     * Gets the minigolf value for this JP_CruiseSportServices.
     * 
     * @return minigolf
     */
    public boolean isMinigolf() {
        return minigolf;
    }


    /**
     * Sets the minigolf value for this JP_CruiseSportServices.
     * 
     * @param minigolf
     */
    public void setMinigolf(boolean minigolf) {
        this.minigolf = minigolf;
    }


    /**
     * Gets the rocodrom value for this JP_CruiseSportServices.
     * 
     * @return rocodrom
     */
    public boolean isRocodrom() {
        return rocodrom;
    }


    /**
     * Sets the rocodrom value for this JP_CruiseSportServices.
     * 
     * @param rocodrom
     */
    public void setRocodrom(boolean rocodrom) {
        this.rocodrom = rocodrom;
    }


    /**
     * Gets the pathinhileo value for this JP_CruiseSportServices.
     * 
     * @return pathinhileo
     */
    public boolean isPathinhileo() {
        return pathinhileo;
    }


    /**
     * Sets the pathinhileo value for this JP_CruiseSportServices.
     * 
     * @param pathinhileo
     */
    public void setPathinhileo(boolean pathinhileo) {
        this.pathinhileo = pathinhileo;
    }


    /**
     * Gets the gym value for this JP_CruiseSportServices.
     * 
     * @return gym
     */
    public boolean isGym() {
        return gym;
    }


    /**
     * Sets the gym value for this JP_CruiseSportServices.
     * 
     * @param gym
     */
    public void setGym(boolean gym) {
        this.gym = gym;
    }


    /**
     * Gets the aquaticplant value for this JP_CruiseSportServices.
     * 
     * @return aquaticplant
     */
    public boolean isAquaticplant() {
        return aquaticplant;
    }


    /**
     * Sets the aquaticplant value for this JP_CruiseSportServices.
     * 
     * @param aquaticplant
     */
    public void setAquaticplant(boolean aquaticplant) {
        this.aquaticplant = aquaticplant;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_CruiseSportServices)) return false;
        JP_CruiseSportServices other = (JP_CruiseSportServices) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.pools==null && other.getPools()==null) || 
             (this.pools!=null &&
              this.pools.equals(other.getPools()))) &&
            ((this.indorpools==null && other.getIndorpools()==null) || 
             (this.indorpools!=null &&
              this.indorpools.equals(other.getIndorpools()))) &&
            ((this.extpools==null && other.getExtpools()==null) || 
             (this.extpools!=null &&
              this.extpools.equals(other.getExtpools()))) &&
            this.basketball == other.isBasketball() &&
            this.tennis == other.isTennis() &&
            this.golf == other.isGolf() &&
            this.jogging == other.isJogging() &&
            this.minigolf == other.isMinigolf() &&
            this.rocodrom == other.isRocodrom() &&
            this.pathinhileo == other.isPathinhileo() &&
            this.gym == other.isGym() &&
            this.aquaticplant == other.isAquaticplant();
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
        if (getPools() != null) {
            _hashCode += getPools().hashCode();
        }
        if (getIndorpools() != null) {
            _hashCode += getIndorpools().hashCode();
        }
        if (getExtpools() != null) {
            _hashCode += getExtpools().hashCode();
        }
        _hashCode += (isBasketball() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isTennis() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isGolf() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isJogging() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isMinigolf() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isRocodrom() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isPathinhileo() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isGym() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isAquaticplant() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_CruiseSportServices.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseSportServices"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("basketball");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Basketball"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("tennis");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Tennis"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("golf");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Golf"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("jogging");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Jogging"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("minigolf");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Minigolf"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("rocodrom");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Rocodrom"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("pathinhileo");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Pathinhileo"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("gym");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Gym"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("aquaticplant");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Aquaticplant"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("pools");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Pools"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("indorpools");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Indorpools"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("extpools");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Extpools"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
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
