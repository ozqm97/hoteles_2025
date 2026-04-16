/**
 * JP_HotelPortfolio.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_HotelPortfolio  implements java.io.Serializable {

    private es.juniper.www.webservice._2007.JP_ExtendedHotelInfo[] hotel;

    private int page;  // attribute

    private int recordsPerPage;  // attribute

    private int totalPages;  // attribute

    private int totalRecords;  // attribute

    private java.lang.String nextToken;  // attribute

    public JP_HotelPortfolio() {
    }

    public JP_HotelPortfolio(
           es.juniper.www.webservice._2007.JP_ExtendedHotelInfo[] hotel,
           int page,
           int recordsPerPage,
           int totalPages,
           int totalRecords,
           java.lang.String nextToken) {
           this.hotel = hotel;
           this.page = page;
           this.recordsPerPage = recordsPerPage;
           this.totalPages = totalPages;
           this.totalRecords = totalRecords;
           this.nextToken = nextToken;
    }

    /**
     * Gets the hotel value for this JP_HotelPortfolio.
     * 
     * @return hotel
     */
    public es.juniper.www.webservice._2007.JP_ExtendedHotelInfo[] getHotel() {
        return hotel;
    }


    /**
     * Sets the hotel value for this JP_HotelPortfolio.
     * 
     * @param hotel
     */
    public void setHotel(es.juniper.www.webservice._2007.JP_ExtendedHotelInfo[] hotel) {
        this.hotel = hotel;
    }

    public es.juniper.www.webservice._2007.JP_ExtendedHotelInfo getHotel(int i) {
        return this.hotel[i];
    }

    public void setHotel(int i, es.juniper.www.webservice._2007.JP_ExtendedHotelInfo _value) {
        this.hotel[i] = _value;
    }


    /**
     * Gets the page value for this JP_HotelPortfolio.
     * 
     * @return page
     */
    public int getPage() {
        return page;
    }


    /**
     * Sets the page value for this JP_HotelPortfolio.
     * 
     * @param page
     */
    public void setPage(int page) {
        this.page = page;
    }


    /**
     * Gets the recordsPerPage value for this JP_HotelPortfolio.
     * 
     * @return recordsPerPage
     */
    public int getRecordsPerPage() {
        return recordsPerPage;
    }


    /**
     * Sets the recordsPerPage value for this JP_HotelPortfolio.
     * 
     * @param recordsPerPage
     */
    public void setRecordsPerPage(int recordsPerPage) {
        this.recordsPerPage = recordsPerPage;
    }


    /**
     * Gets the totalPages value for this JP_HotelPortfolio.
     * 
     * @return totalPages
     */
    public int getTotalPages() {
        return totalPages;
    }


    /**
     * Sets the totalPages value for this JP_HotelPortfolio.
     * 
     * @param totalPages
     */
    public void setTotalPages(int totalPages) {
        this.totalPages = totalPages;
    }


    /**
     * Gets the totalRecords value for this JP_HotelPortfolio.
     * 
     * @return totalRecords
     */
    public int getTotalRecords() {
        return totalRecords;
    }


    /**
     * Sets the totalRecords value for this JP_HotelPortfolio.
     * 
     * @param totalRecords
     */
    public void setTotalRecords(int totalRecords) {
        this.totalRecords = totalRecords;
    }


    /**
     * Gets the nextToken value for this JP_HotelPortfolio.
     * 
     * @return nextToken
     */
    public java.lang.String getNextToken() {
        return nextToken;
    }


    /**
     * Sets the nextToken value for this JP_HotelPortfolio.
     * 
     * @param nextToken
     */
    public void setNextToken(java.lang.String nextToken) {
        this.nextToken = nextToken;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_HotelPortfolio)) return false;
        JP_HotelPortfolio other = (JP_HotelPortfolio) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.hotel==null && other.getHotel()==null) || 
             (this.hotel!=null &&
              java.util.Arrays.equals(this.hotel, other.getHotel()))) &&
            this.page == other.getPage() &&
            this.recordsPerPage == other.getRecordsPerPage() &&
            this.totalPages == other.getTotalPages() &&
            this.totalRecords == other.getTotalRecords() &&
            ((this.nextToken==null && other.getNextToken()==null) || 
             (this.nextToken!=null &&
              this.nextToken.equals(other.getNextToken())));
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
        if (getHotel() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getHotel());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getHotel(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        _hashCode += getPage();
        _hashCode += getRecordsPerPage();
        _hashCode += getTotalPages();
        _hashCode += getTotalRecords();
        if (getNextToken() != null) {
            _hashCode += getNextToken().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_HotelPortfolio.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelPortfolio"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("page");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Page"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("recordsPerPage");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RecordsPerPage"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("totalPages");
        attrField.setXmlName(new javax.xml.namespace.QName("", "TotalPages"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("totalRecords");
        attrField.setXmlName(new javax.xml.namespace.QName("", "TotalRecords"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("nextToken");
        attrField.setXmlName(new javax.xml.namespace.QName("", "NextToken"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("zone");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Zone"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ExtendedHotelInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotel");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Hotel"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ExtendedHotelInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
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
