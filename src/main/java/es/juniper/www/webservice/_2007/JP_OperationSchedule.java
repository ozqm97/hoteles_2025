/**
 * JP_OperationSchedule.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_OperationSchedule  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_OperationTime[] operationTimes;

    public JP_OperationSchedule() {
    }

    public JP_OperationSchedule(
           es.juniper.www.webservice._2007.JP_OperationTime[] operationTimes) {
           this.operationTimes = operationTimes;
    }


    /**
     * Gets the operationTimes value for this JP_OperationSchedule.
     * 
     * @return operationTimes
     */
    public es.juniper.www.webservice._2007.JP_OperationTime[] getOperationTimes() {
        return operationTimes;
    }


    /**
     * Sets the operationTimes value for this JP_OperationSchedule.
     * 
     * @param operationTimes
     */
    public void setOperationTimes(es.juniper.www.webservice._2007.JP_OperationTime[] operationTimes) {
        this.operationTimes = operationTimes;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_OperationSchedule)) return false;
        JP_OperationSchedule other = (JP_OperationSchedule) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.operationTimes==null && other.getOperationTimes()==null) || 
             (this.operationTimes!=null &&
              java.util.Arrays.equals(this.operationTimes, other.getOperationTimes())));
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
        if (getOperationTimes() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getOperationTimes());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getOperationTimes(), i);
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
        new org.apache.axis.description.TypeDesc(JP_OperationSchedule.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_OperationSchedule"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("operationTimes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "OperationTimes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_OperationTime"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "OperationTime"));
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
