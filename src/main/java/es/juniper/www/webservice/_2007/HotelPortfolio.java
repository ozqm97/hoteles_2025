/**
 * HotelPortfolio.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class HotelPortfolio  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_HotelPortfolioRQ hotelPortfolioRQ;

    public HotelPortfolio() {
    }

    public HotelPortfolio(
           es.juniper.www.webservice._2007.JP_HotelPortfolioRQ hotelPortfolioRQ) {
           this.hotelPortfolioRQ = hotelPortfolioRQ;
    }


    /**
     * Gets the hotelPortfolioRQ value for this HotelPortfolio.
     * 
     * @return hotelPortfolioRQ
     */
    public es.juniper.www.webservice._2007.JP_HotelPortfolioRQ getHotelPortfolioRQ() {
        return hotelPortfolioRQ;
    }


    /**
     * Sets the hotelPortfolioRQ value for this HotelPortfolio.
     * 
     * @param hotelPortfolioRQ
     */
    public void setHotelPortfolioRQ(es.juniper.www.webservice._2007.JP_HotelPortfolioRQ hotelPortfolioRQ) {
        this.hotelPortfolioRQ = hotelPortfolioRQ;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof HotelPortfolio)) return false;
        HotelPortfolio other = (HotelPortfolio) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.hotelPortfolioRQ==null && other.getHotelPortfolioRQ()==null) || 
             (this.hotelPortfolioRQ!=null &&
              this.hotelPortfolioRQ.equals(other.getHotelPortfolioRQ())));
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
        if (getHotelPortfolioRQ() != null) {
            _hashCode += getHotelPortfolioRQ().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(HotelPortfolio.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">HotelPortfolio"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelPortfolioRQ");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelPortfolioRQ"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelPortfolioRQ"));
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
