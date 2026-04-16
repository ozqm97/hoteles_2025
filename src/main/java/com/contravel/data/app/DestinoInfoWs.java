/**
 * DestinoInfoWs.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.contravel.data.app;

public class DestinoInfoWs  implements java.io.Serializable {
    /**
	 * 
	 */
	private static final long serialVersionUID = -5553324455855733113L;

	private java.lang.String cvePais;

    private int destinoId;

    private java.lang.String nombreDestino;

    private java.lang.String nombrePais;

    private int paisId;

    private int tipoDestino;

    public DestinoInfoWs() {
    }

    public DestinoInfoWs(
           java.lang.String cvePais,
           int destinoId,
           java.lang.String nombreDestino,
           java.lang.String nombrePais,
           int paisId,
           int tipoDestino) {
           this.cvePais = cvePais;
           this.destinoId = destinoId;
           this.nombreDestino = nombreDestino;
           this.nombrePais = nombrePais;
           this.paisId = paisId;
           this.tipoDestino = tipoDestino;
    }


    /**
     * Gets the cvePais value for this DestinoInfoWs.
     * 
     * @return cvePais
     */
    public java.lang.String getCvePais() {
        return cvePais;
    }


    /**
     * Sets the cvePais value for this DestinoInfoWs.
     * 
     * @param cvePais
     */
    public void setCvePais(java.lang.String cvePais) {
        this.cvePais = cvePais;
    }


    /**
     * Gets the destinoId value for this DestinoInfoWs.
     * 
     * @return destinoId
     */
    public int getDestinoId() {
        return destinoId;
    }


    /**
     * Sets the destinoId value for this DestinoInfoWs.
     * 
     * @param destinoId
     */
    public void setDestinoId(int destinoId) {
        this.destinoId = destinoId;
    }


    /**
     * Gets the nombreDestino value for this DestinoInfoWs.
     * 
     * @return nombreDestino
     */
    public java.lang.String getNombreDestino() {
        return nombreDestino;
    }


    /**
     * Sets the nombreDestino value for this DestinoInfoWs.
     * 
     * @param nombreDestino
     */
    public void setNombreDestino(java.lang.String nombreDestino) {
        this.nombreDestino = nombreDestino;
    }


    /**
     * Gets the nombrePais value for this DestinoInfoWs.
     * 
     * @return nombrePais
     */
    public java.lang.String getNombrePais() {
        return nombrePais;
    }


    /**
     * Sets the nombrePais value for this DestinoInfoWs.
     * 
     * @param nombrePais
     */
    public void setNombrePais(java.lang.String nombrePais) {
        this.nombrePais = nombrePais;
    }


    /**
     * Gets the paisId value for this DestinoInfoWs.
     * 
     * @return paisId
     */
    public int getPaisId() {
        return paisId;
    }


    /**
     * Sets the paisId value for this DestinoInfoWs.
     * 
     * @param paisId
     */
    public void setPaisId(int paisId) {
        this.paisId = paisId;
    }


    /**
     * Gets the tipoDestino value for this DestinoInfoWs.
     * 
     * @return tipoDestino
     */
    public int getTipoDestino() {
        return tipoDestino;
    }


    /**
     * Sets the tipoDestino value for this DestinoInfoWs.
     * 
     * @param tipoDestino
     */
    public void setTipoDestino(int tipoDestino) {
        this.tipoDestino = tipoDestino;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof DestinoInfoWs)) return false;
        DestinoInfoWs other = (DestinoInfoWs) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.cvePais==null && other.getCvePais()==null) || 
             (this.cvePais!=null &&
              this.cvePais.equals(other.getCvePais()))) &&
            this.destinoId == other.getDestinoId() &&
            ((this.nombreDestino==null && other.getNombreDestino()==null) || 
             (this.nombreDestino!=null &&
              this.nombreDestino.equals(other.getNombreDestino()))) &&
            ((this.nombrePais==null && other.getNombrePais()==null) || 
             (this.nombrePais!=null &&
              this.nombrePais.equals(other.getNombrePais()))) &&
            this.paisId == other.getPaisId() &&
            this.tipoDestino == other.getTipoDestino();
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
        if (getCvePais() != null) {
            _hashCode += getCvePais().hashCode();
        }
        _hashCode += getDestinoId();
        if (getNombreDestino() != null) {
            _hashCode += getNombreDestino().hashCode();
        }
        if (getNombrePais() != null) {
            _hashCode += getNombrePais().hashCode();
        }
        _hashCode += getPaisId();
        _hashCode += getTipoDestino();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(DestinoInfoWs.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://ws.hoteles.contravel.com.mx", "destinoInfoWs"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cvePais");
        elemField.setXmlName(new javax.xml.namespace.QName("", "cvePais"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("destinoId");
        elemField.setXmlName(new javax.xml.namespace.QName("", "destinoId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("nombreDestino");
        elemField.setXmlName(new javax.xml.namespace.QName("", "nombreDestino"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("nombrePais");
        elemField.setXmlName(new javax.xml.namespace.QName("", "nombrePais"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("paisId");
        elemField.setXmlName(new javax.xml.namespace.QName("", "paisId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("tipoDestino");
        elemField.setXmlName(new javax.xml.namespace.QName("", "tipoDestino"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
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
