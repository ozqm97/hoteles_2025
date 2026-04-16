/**
 * JP_TransferDestination.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_TransferDestination  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_MeetingPointInfo meetingPointInfo;

    private es.juniper.www.webservice._2007.JP_FlightInfo flightInfo;

    private es.juniper.www.webservice._2007.JP_ShipInfo shipInfo;

    private es.juniper.www.webservice._2007.JP_TrainInfo trainInfo;

    private java.lang.String terminalDeparture;

    private java.lang.String terminalArrival;

    private java.lang.String code;  // attribute

    private es.juniper.www.webservice._2007.JP_ZoneType type;  // attribute

    private java.util.Date start;  // attribute

    private org.apache.axis.types.Time meetingTime;  // attribute

    private java.lang.String hotelCode;  // attribute

    public JP_TransferDestination() {
    }

    public JP_TransferDestination(
           es.juniper.www.webservice._2007.JP_MeetingPointInfo meetingPointInfo,
           es.juniper.www.webservice._2007.JP_FlightInfo flightInfo,
           es.juniper.www.webservice._2007.JP_ShipInfo shipInfo,
           es.juniper.www.webservice._2007.JP_TrainInfo trainInfo,
           java.lang.String terminalDeparture,
           java.lang.String terminalArrival,
           java.lang.String code,
           es.juniper.www.webservice._2007.JP_ZoneType type,
           java.util.Date start,
           org.apache.axis.types.Time meetingTime,
           java.lang.String hotelCode) {
           this.meetingPointInfo = meetingPointInfo;
           this.flightInfo = flightInfo;
           this.shipInfo = shipInfo;
           this.trainInfo = trainInfo;
           this.terminalDeparture = terminalDeparture;
           this.terminalArrival = terminalArrival;
           this.code = code;
           this.type = type;
           this.start = start;
           this.meetingTime = meetingTime;
           this.hotelCode = hotelCode;
    }


    /**
     * Gets the meetingPointInfo value for this JP_TransferDestination.
     * 
     * @return meetingPointInfo
     */
    public es.juniper.www.webservice._2007.JP_MeetingPointInfo getMeetingPointInfo() {
        return meetingPointInfo;
    }


    /**
     * Sets the meetingPointInfo value for this JP_TransferDestination.
     * 
     * @param meetingPointInfo
     */
    public void setMeetingPointInfo(es.juniper.www.webservice._2007.JP_MeetingPointInfo meetingPointInfo) {
        this.meetingPointInfo = meetingPointInfo;
    }


    /**
     * Gets the flightInfo value for this JP_TransferDestination.
     * 
     * @return flightInfo
     */
    public es.juniper.www.webservice._2007.JP_FlightInfo getFlightInfo() {
        return flightInfo;
    }


    /**
     * Sets the flightInfo value for this JP_TransferDestination.
     * 
     * @param flightInfo
     */
    public void setFlightInfo(es.juniper.www.webservice._2007.JP_FlightInfo flightInfo) {
        this.flightInfo = flightInfo;
    }


    /**
     * Gets the shipInfo value for this JP_TransferDestination.
     * 
     * @return shipInfo
     */
    public es.juniper.www.webservice._2007.JP_ShipInfo getShipInfo() {
        return shipInfo;
    }


    /**
     * Sets the shipInfo value for this JP_TransferDestination.
     * 
     * @param shipInfo
     */
    public void setShipInfo(es.juniper.www.webservice._2007.JP_ShipInfo shipInfo) {
        this.shipInfo = shipInfo;
    }


    /**
     * Gets the trainInfo value for this JP_TransferDestination.
     * 
     * @return trainInfo
     */
    public es.juniper.www.webservice._2007.JP_TrainInfo getTrainInfo() {
        return trainInfo;
    }


    /**
     * Sets the trainInfo value for this JP_TransferDestination.
     * 
     * @param trainInfo
     */
    public void setTrainInfo(es.juniper.www.webservice._2007.JP_TrainInfo trainInfo) {
        this.trainInfo = trainInfo;
    }


    /**
     * Gets the terminalDeparture value for this JP_TransferDestination.
     * 
     * @return terminalDeparture
     */
    public java.lang.String getTerminalDeparture() {
        return terminalDeparture;
    }


    /**
     * Sets the terminalDeparture value for this JP_TransferDestination.
     * 
     * @param terminalDeparture
     */
    public void setTerminalDeparture(java.lang.String terminalDeparture) {
        this.terminalDeparture = terminalDeparture;
    }


    /**
     * Gets the terminalArrival value for this JP_TransferDestination.
     * 
     * @return terminalArrival
     */
    public java.lang.String getTerminalArrival() {
        return terminalArrival;
    }


    /**
     * Sets the terminalArrival value for this JP_TransferDestination.
     * 
     * @param terminalArrival
     */
    public void setTerminalArrival(java.lang.String terminalArrival) {
        this.terminalArrival = terminalArrival;
    }


    /**
     * Gets the code value for this JP_TransferDestination.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_TransferDestination.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }


    /**
     * Gets the type value for this JP_TransferDestination.
     * 
     * @return type
     */
    public es.juniper.www.webservice._2007.JP_ZoneType getType() {
        return type;
    }


    /**
     * Sets the type value for this JP_TransferDestination.
     * 
     * @param type
     */
    public void setType(es.juniper.www.webservice._2007.JP_ZoneType type) {
        this.type = type;
    }


    /**
     * Gets the start value for this JP_TransferDestination.
     * 
     * @return start
     */
    public java.util.Date getStart() {
        return start;
    }


    /**
     * Sets the start value for this JP_TransferDestination.
     * 
     * @param start
     */
    public void setStart(java.util.Date start) {
        this.start = start;
    }


    /**
     * Gets the meetingTime value for this JP_TransferDestination.
     * 
     * @return meetingTime
     */
    public org.apache.axis.types.Time getMeetingTime() {
        return meetingTime;
    }


    /**
     * Sets the meetingTime value for this JP_TransferDestination.
     * 
     * @param meetingTime
     */
    public void setMeetingTime(org.apache.axis.types.Time meetingTime) {
        this.meetingTime = meetingTime;
    }


    /**
     * Gets the hotelCode value for this JP_TransferDestination.
     * 
     * @return hotelCode
     */
    public java.lang.String getHotelCode() {
        return hotelCode;
    }


    /**
     * Sets the hotelCode value for this JP_TransferDestination.
     * 
     * @param hotelCode
     */
    public void setHotelCode(java.lang.String hotelCode) {
        this.hotelCode = hotelCode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_TransferDestination)) return false;
        JP_TransferDestination other = (JP_TransferDestination) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.meetingPointInfo==null && other.getMeetingPointInfo()==null) || 
             (this.meetingPointInfo!=null &&
              this.meetingPointInfo.equals(other.getMeetingPointInfo()))) &&
            ((this.flightInfo==null && other.getFlightInfo()==null) || 
             (this.flightInfo!=null &&
              this.flightInfo.equals(other.getFlightInfo()))) &&
            ((this.shipInfo==null && other.getShipInfo()==null) || 
             (this.shipInfo!=null &&
              this.shipInfo.equals(other.getShipInfo()))) &&
            ((this.trainInfo==null && other.getTrainInfo()==null) || 
             (this.trainInfo!=null &&
              this.trainInfo.equals(other.getTrainInfo()))) &&
            ((this.terminalDeparture==null && other.getTerminalDeparture()==null) || 
             (this.terminalDeparture!=null &&
              this.terminalDeparture.equals(other.getTerminalDeparture()))) &&
            ((this.terminalArrival==null && other.getTerminalArrival()==null) || 
             (this.terminalArrival!=null &&
              this.terminalArrival.equals(other.getTerminalArrival()))) &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            ((this.type==null && other.getType()==null) || 
             (this.type!=null &&
              this.type.equals(other.getType()))) &&
            ((this.start==null && other.getStart()==null) || 
             (this.start!=null &&
              this.start.equals(other.getStart()))) &&
            ((this.meetingTime==null && other.getMeetingTime()==null) || 
             (this.meetingTime!=null &&
              this.meetingTime.equals(other.getMeetingTime()))) &&
            ((this.hotelCode==null && other.getHotelCode()==null) || 
             (this.hotelCode!=null &&
              this.hotelCode.equals(other.getHotelCode())));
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
        if (getMeetingPointInfo() != null) {
            _hashCode += getMeetingPointInfo().hashCode();
        }
        if (getFlightInfo() != null) {
            _hashCode += getFlightInfo().hashCode();
        }
        if (getShipInfo() != null) {
            _hashCode += getShipInfo().hashCode();
        }
        if (getTrainInfo() != null) {
            _hashCode += getTrainInfo().hashCode();
        }
        if (getTerminalDeparture() != null) {
            _hashCode += getTerminalDeparture().hashCode();
        }
        if (getTerminalArrival() != null) {
            _hashCode += getTerminalArrival().hashCode();
        }
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        if (getType() != null) {
            _hashCode += getType().hashCode();
        }
        if (getStart() != null) {
            _hashCode += getStart().hashCode();
        }
        if (getMeetingTime() != null) {
            _hashCode += getMeetingTime().hashCode();
        }
        if (getHotelCode() != null) {
            _hashCode += getHotelCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_TransferDestination.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferDestination"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("type");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Type"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ZoneType"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("start");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Start"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("meetingTime");
        attrField.setXmlName(new javax.xml.namespace.QName("", "MeetingTime"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "time"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("hotelCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "HotelCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("meetingPointInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "MeetingPointInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_MeetingPointInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("flightInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FlightInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("shipInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ShipInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ShipInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("trainInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TrainInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TrainInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("terminalDeparture");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TerminalDeparture"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("terminalArrival");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TerminalArrival"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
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
