/**
 * JP_Results.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_Results  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_CruiseResult cruiseResult;

    private java.lang.Object extraInfo;

    private es.juniper.www.webservice._2007.JP_Flight flightResult;

    private es.juniper.www.webservice._2007.JP_HotelCalendarResult hotelCalendarResult;

    private es.juniper.www.webservice._2007.JP_HotelFutureRatesResults hotelFutureRatesResults;

    private es.juniper.www.webservice._2007.JP_HotelResult[] hotelResult;

    private es.juniper.www.webservice._2007.JP_InsuranceResult insuranceResult;

    private es.juniper.www.webservice._2007.JP_PackageResult packageResult;

    private es.juniper.www.webservice._2007.JP_RentacarResult rentCarResult;

    private es.juniper.www.webservice._2007.JP_ServiceResult serviceResult;

    private es.juniper.www.webservice._2007.JP_TransferResult transferResult;

    private es.juniper.www.webservice._2007.JP_VisaResult visaResult;

    public JP_Results() {
    }

    public JP_Results(
           es.juniper.www.webservice._2007.JP_CruiseResult cruiseResult,
           java.lang.Object extraInfo,
           es.juniper.www.webservice._2007.JP_Flight flightResult,
           es.juniper.www.webservice._2007.JP_HotelCalendarResult hotelCalendarResult,
           es.juniper.www.webservice._2007.JP_HotelFutureRatesResults hotelFutureRatesResults,
           es.juniper.www.webservice._2007.JP_HotelResult hotelResult[],
           es.juniper.www.webservice._2007.JP_InsuranceResult insuranceResult,
           es.juniper.www.webservice._2007.JP_PackageResult packageResult,
           es.juniper.www.webservice._2007.JP_RentacarResult rentCarResult,
           es.juniper.www.webservice._2007.JP_ServiceResult serviceResult,
           es.juniper.www.webservice._2007.JP_TransferResult transferResult,
           es.juniper.www.webservice._2007.JP_VisaResult visaResult) {
           this.cruiseResult = cruiseResult;
           this.extraInfo = extraInfo;
           this.flightResult = flightResult;
           this.hotelCalendarResult = hotelCalendarResult;
           this.hotelFutureRatesResults = hotelFutureRatesResults;
           this.hotelResult = hotelResult;
           this.insuranceResult = insuranceResult;
           this.packageResult = packageResult;
           this.rentCarResult = rentCarResult;
           this.serviceResult = serviceResult;
           this.transferResult = transferResult;
           this.visaResult = visaResult;
    }


    /**
     * Gets the cruiseResult value for this JP_Results.
     * 
     * @return cruiseResult
     */
    public es.juniper.www.webservice._2007.JP_CruiseResult getCruiseResult() {
        return cruiseResult;
    }


    /**
     * Sets the cruiseResult value for this JP_Results.
     * 
     * @param cruiseResult
     */
    public void setCruiseResult(es.juniper.www.webservice._2007.JP_CruiseResult cruiseResult) {
        this.cruiseResult = cruiseResult;
    }


    /**
     * Gets the extraInfo value for this JP_Results.
     * 
     * @return extraInfo
     */
    public java.lang.Object getExtraInfo() {
        return extraInfo;
    }


    /**
     * Sets the extraInfo value for this JP_Results.
     * 
     * @param extraInfo
     */
    public void setExtraInfo(java.lang.Object extraInfo) {
        this.extraInfo = extraInfo;
    }


    /**
     * Gets the flightResult value for this JP_Results.
     * 
     * @return flightResult
     */
    public es.juniper.www.webservice._2007.JP_Flight getFlightResult() {
        return flightResult;
    }


    /**
     * Sets the flightResult value for this JP_Results.
     * 
     * @param flightResult
     */
    public void setFlightResult(es.juniper.www.webservice._2007.JP_Flight flightResult) {
        this.flightResult = flightResult;
    }


    /**
     * Gets the hotelCalendarResult value for this JP_Results.
     * 
     * @return hotelCalendarResult
     */
    public es.juniper.www.webservice._2007.JP_HotelCalendarResult getHotelCalendarResult() {
        return hotelCalendarResult;
    }


    /**
     * Sets the hotelCalendarResult value for this JP_Results.
     * 
     * @param hotelCalendarResult
     */
    public void setHotelCalendarResult(es.juniper.www.webservice._2007.JP_HotelCalendarResult hotelCalendarResult) {
        this.hotelCalendarResult = hotelCalendarResult;
    }


    /**
     * Gets the hotelFutureRatesResults value for this JP_Results.
     * 
     * @return hotelFutureRatesResults
     */
    public es.juniper.www.webservice._2007.JP_HotelFutureRatesResults getHotelFutureRatesResults() {
        return hotelFutureRatesResults;
    }


    /**
     * Sets the hotelFutureRatesResults value for this JP_Results.
     * 
     * @param hotelFutureRatesResults
     */
    public void setHotelFutureRatesResults(es.juniper.www.webservice._2007.JP_HotelFutureRatesResults hotelFutureRatesResults) {
        this.hotelFutureRatesResults = hotelFutureRatesResults;
    }


    /**
     * Gets the hotelResult value for this JP_Results.
     * 
     * @return hotelResult
     */
    public es.juniper.www.webservice._2007.JP_HotelResult[] getHotelResult() {
        return hotelResult;
    }


    /**
     * Sets the hotelResult value for this JP_Results.
     * 
     * @param hotelResult
     */
    public void setHotelResult(es.juniper.www.webservice._2007.JP_HotelResult hotelResult[]) {
        this.hotelResult = hotelResult;
    }


    /**
     * Gets the insuranceResult value for this JP_Results.
     * 
     * @return insuranceResult
     */
    public es.juniper.www.webservice._2007.JP_InsuranceResult getInsuranceResult() {
        return insuranceResult;
    }


    /**
     * Sets the insuranceResult value for this JP_Results.
     * 
     * @param insuranceResult
     */
    public void setInsuranceResult(es.juniper.www.webservice._2007.JP_InsuranceResult insuranceResult) {
        this.insuranceResult = insuranceResult;
    }


    /**
     * Gets the packageResult value for this JP_Results.
     * 
     * @return packageResult
     */
    public es.juniper.www.webservice._2007.JP_PackageResult getPackageResult() {
        return packageResult;
    }


    /**
     * Sets the packageResult value for this JP_Results.
     * 
     * @param packageResult
     */
    public void setPackageResult(es.juniper.www.webservice._2007.JP_PackageResult packageResult) {
        this.packageResult = packageResult;
    }


    /**
     * Gets the rentCarResult value for this JP_Results.
     * 
     * @return rentCarResult
     */
    public es.juniper.www.webservice._2007.JP_RentacarResult getRentCarResult() {
        return rentCarResult;
    }


    /**
     * Sets the rentCarResult value for this JP_Results.
     * 
     * @param rentCarResult
     */
    public void setRentCarResult(es.juniper.www.webservice._2007.JP_RentacarResult rentCarResult) {
        this.rentCarResult = rentCarResult;
    }


    /**
     * Gets the serviceResult value for this JP_Results.
     * 
     * @return serviceResult
     */
    public es.juniper.www.webservice._2007.JP_ServiceResult getServiceResult() {
        return serviceResult;
    }


    /**
     * Sets the serviceResult value for this JP_Results.
     * 
     * @param serviceResult
     */
    public void setServiceResult(es.juniper.www.webservice._2007.JP_ServiceResult serviceResult) {
        this.serviceResult = serviceResult;
    }


    /**
     * Gets the transferResult value for this JP_Results.
     * 
     * @return transferResult
     */
    public es.juniper.www.webservice._2007.JP_TransferResult getTransferResult() {
        return transferResult;
    }


    /**
     * Sets the transferResult value for this JP_Results.
     * 
     * @param transferResult
     */
    public void setTransferResult(es.juniper.www.webservice._2007.JP_TransferResult transferResult) {
        this.transferResult = transferResult;
    }


    /**
     * Gets the visaResult value for this JP_Results.
     * 
     * @return visaResult
     */
    public es.juniper.www.webservice._2007.JP_VisaResult getVisaResult() {
        return visaResult;
    }


    /**
     * Sets the visaResult value for this JP_Results.
     * 
     * @param visaResult
     */
    public void setVisaResult(es.juniper.www.webservice._2007.JP_VisaResult visaResult) {
        this.visaResult = visaResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_Results)) return false;
        JP_Results other = (JP_Results) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.cruiseResult==null && other.getCruiseResult()==null) || 
             (this.cruiseResult!=null &&
              this.cruiseResult.equals(other.getCruiseResult()))) &&
            ((this.extraInfo==null && other.getExtraInfo()==null) || 
             (this.extraInfo!=null &&
              this.extraInfo.equals(other.getExtraInfo()))) &&
            ((this.flightResult==null && other.getFlightResult()==null) || 
             (this.flightResult!=null &&
              this.flightResult.equals(other.getFlightResult()))) &&
            ((this.hotelCalendarResult==null && other.getHotelCalendarResult()==null) || 
             (this.hotelCalendarResult!=null &&
              this.hotelCalendarResult.equals(other.getHotelCalendarResult()))) &&
            ((this.hotelFutureRatesResults==null && other.getHotelFutureRatesResults()==null) || 
             (this.hotelFutureRatesResults!=null &&
              this.hotelFutureRatesResults.equals(other.getHotelFutureRatesResults()))) &&
            ((this.hotelResult==null && other.getHotelResult()==null) || 
                    (this.hotelResult!=null &&
                     java.util.Arrays.equals(this.hotelResult, other.getHotelResult()))) &&
//            ((this.hotelResult==null && other.getHotelResult()==null) || 
//             (this.hotelResult!=null &&
//              this.hotelResult.equals(other.getHotelResult()))) &&
            ((this.insuranceResult==null && other.getInsuranceResult()==null) || 
             (this.insuranceResult!=null &&
              this.insuranceResult.equals(other.getInsuranceResult()))) &&
            ((this.packageResult==null && other.getPackageResult()==null) || 
             (this.packageResult!=null &&
              this.packageResult.equals(other.getPackageResult()))) &&
            ((this.rentCarResult==null && other.getRentCarResult()==null) || 
             (this.rentCarResult!=null &&
              this.rentCarResult.equals(other.getRentCarResult()))) &&
            ((this.serviceResult==null && other.getServiceResult()==null) || 
             (this.serviceResult!=null &&
              this.serviceResult.equals(other.getServiceResult()))) &&
            ((this.transferResult==null && other.getTransferResult()==null) || 
             (this.transferResult!=null &&
              this.transferResult.equals(other.getTransferResult()))) &&
            ((this.visaResult==null && other.getVisaResult()==null) || 
             (this.visaResult!=null &&
              this.visaResult.equals(other.getVisaResult())));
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
        if (getCruiseResult() != null) {
            _hashCode += getCruiseResult().hashCode();
        }
        if (getExtraInfo() != null) {
            _hashCode += getExtraInfo().hashCode();
        }
        if (getFlightResult() != null) {
            _hashCode += getFlightResult().hashCode();
        }
        if (getHotelCalendarResult() != null) {
            _hashCode += getHotelCalendarResult().hashCode();
        }
        if (getHotelFutureRatesResults() != null) {
            _hashCode += getHotelFutureRatesResults().hashCode();
        }
        if (getHotelResult() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getHotelResult());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getHotelResult(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getInsuranceResult() != null) {
            _hashCode += getInsuranceResult().hashCode();
        }
        if (getPackageResult() != null) {
            _hashCode += getPackageResult().hashCode();
        }
        if (getRentCarResult() != null) {
            _hashCode += getRentCarResult().hashCode();
        }
        if (getServiceResult() != null) {
            _hashCode += getServiceResult().hashCode();
        }
        if (getTransferResult() != null) {
            _hashCode += getTransferResult().hashCode();
        }
        if (getVisaResult() != null) {
            _hashCode += getVisaResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_Results.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Results"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cruiseResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CruiseResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseResult"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("extraInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ExtraInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("flightResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FlightResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Flight"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelCalendarResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelCalendarResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelCalendarResult"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelFutureRatesResults");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelFutureRatesResults"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelFutureRatesResults"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelResult"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("insuranceResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "InsuranceResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InsuranceResult"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("packageResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageResult"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rentCarResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentCarResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarResult"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("serviceResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceResult"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("transferResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TransferResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferResult"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("visaResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "VisaResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaResult"));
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
