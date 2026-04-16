/**
 * GetPermissionListResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class GetPermissionListResponse  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_StaticDataRS userPermissionsRS;

    public GetPermissionListResponse() {
    }

    public GetPermissionListResponse(
           es.juniper.www.webservice._2007.JP_StaticDataRS userPermissionsRS) {
           this.userPermissionsRS = userPermissionsRS;
    }


    /**
     * Gets the userPermissionsRS value for this GetPermissionListResponse.
     * 
     * @return userPermissionsRS
     */
    public es.juniper.www.webservice._2007.JP_StaticDataRS getUserPermissionsRS() {
        return userPermissionsRS;
    }


    /**
     * Sets the userPermissionsRS value for this GetPermissionListResponse.
     * 
     * @param userPermissionsRS
     */
    public void setUserPermissionsRS(es.juniper.www.webservice._2007.JP_StaticDataRS userPermissionsRS) {
        this.userPermissionsRS = userPermissionsRS;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof GetPermissionListResponse)) return false;
        GetPermissionListResponse other = (GetPermissionListResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.userPermissionsRS==null && other.getUserPermissionsRS()==null) || 
             (this.userPermissionsRS!=null &&
              this.userPermissionsRS.equals(other.getUserPermissionsRS())));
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
        if (getUserPermissionsRS() != null) {
            _hashCode += getUserPermissionsRS().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(GetPermissionListResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">GetPermissionListResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("userPermissionsRS");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "UserPermissionsRS"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_StaticDataRS"));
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
