/**
 * JP_ServiceOption.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_ServiceOption  implements java.io.Serializable {
    private java.lang.String name;

    private es.juniper.www.webservice._2007.JP_Ocuppancy occupancyAllowed;

    private java.lang.String description;

    private java.lang.String[] images;

    private java.lang.String destinationName;

    private es.juniper.www.webservice._2007.JP_ServiceDate[] dates;

    private es.juniper.www.webservice._2007.JP_ServiceAdditionalElements additionalElements;

    private es.juniper.www.webservice._2007.JP_MeetingPoint[] restrictedMeetingPoints;

    private es.juniper.www.webservice._2007.JP_Language[] languages;

    private es.juniper.www.webservice._2007.JP_ServiceBookingInfo serviceBookingInfo;

    private java.lang.String code;  // attribute

    private java.util.Calendar start;  // attribute

    private java.util.Calendar end;  // attribute

    private int destination;  // attribute

    private org.apache.axis.types.Duration duration;  // attribute

    private int order;  // attribute

    private int numberOfDays;  // attribute

    private java.lang.String startTime;  // attribute

    public JP_ServiceOption() {
    }
    public JP_ServiceOption(
    		java.lang.String code,
            java.util.Calendar start,
            java.util.Calendar end,
            int destination,
            org.apache.axis.types.Duration duration,
            int order,
            int numberOfDays,
            java.lang.String startTime,
           java.lang.String name,
           es.juniper.www.webservice._2007.JP_Ocuppancy occupancyAllowed,
           java.lang.String description,
           java.lang.String[] images,
           java.lang.String destinationName,
           es.juniper.www.webservice._2007.JP_ServiceDate[] dates,
           es.juniper.www.webservice._2007.JP_ServiceAdditionalElements additionalElements,
           es.juniper.www.webservice._2007.JP_MeetingPoint[] restrictedMeetingPoints,
           es.juniper.www.webservice._2007.JP_Language[] languages,
           es.juniper.www.webservice._2007.JP_ServiceBookingInfo serviceBookingInfo
           ) {
           this.name = name;
           this.occupancyAllowed = occupancyAllowed;
           this.description = description;
           this.images = images;
           this.destinationName = destinationName;
           this.dates = dates;
           this.additionalElements = additionalElements;
           this.restrictedMeetingPoints = restrictedMeetingPoints;
           this.languages = languages;
           this.serviceBookingInfo = serviceBookingInfo;
           this.code = code;
           this.start = start;
           this.end = end;
           this.destination = destination;
           this.duration = duration;
           this.order = order;
           this.numberOfDays = numberOfDays;
           this.startTime = startTime;
    }


    /**
     * Gets the name value for this JP_ServiceOption.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JP_ServiceOption.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the occupancyAllowed value for this JP_ServiceOption.
     * 
     * @return occupancyAllowed
     */
    public es.juniper.www.webservice._2007.JP_Ocuppancy getOccupancyAllowed() {
        return occupancyAllowed;
    }


    /**
     * Sets the occupancyAllowed value for this JP_ServiceOption.
     * 
     * @param occupancyAllowed
     */
    public void setOccupancyAllowed(es.juniper.www.webservice._2007.JP_Ocuppancy occupancyAllowed) {
        this.occupancyAllowed = occupancyAllowed;
    }


    /**
     * Gets the description value for this JP_ServiceOption.
     * 
     * @return description
     */
    public java.lang.String getDescription() {
        return description;
    }


    /**
     * Sets the description value for this JP_ServiceOption.
     * 
     * @param description
     */
    public void setDescription(java.lang.String description) {
        this.description = description;
    }


    /**
     * Gets the images value for this JP_ServiceOption.
     * 
     * @return images
     */
    public java.lang.String[] getImages() {
        return images;
    }


    /**
     * Sets the images value for this JP_ServiceOption.
     * 
     * @param images
     */
    public void setImages(java.lang.String[] images) {
        this.images = images;
    }


    /**
     * Gets the destinationName value for this JP_ServiceOption.
     * 
     * @return destinationName
     */
    public java.lang.String getDestinationName() {
        return destinationName;
    }


    /**
     * Sets the destinationName value for this JP_ServiceOption.
     * 
     * @param destinationName
     */
    public void setDestinationName(java.lang.String destinationName) {
        this.destinationName = destinationName;
    }


    /**
     * Gets the dates value for this JP_ServiceOption.
     * 
     * @return dates
     */
    public es.juniper.www.webservice._2007.JP_ServiceDate[] getDates() {
        return dates;
    }


    /**
     * Sets the dates value for this JP_ServiceOption.
     * 
     * @param dates
     */
    public void setDates(es.juniper.www.webservice._2007.JP_ServiceDate[] dates) {
        this.dates = dates;
    }


    /**
     * Gets the additionalElements value for this JP_ServiceOption.
     * 
     * @return additionalElements
     */
    public es.juniper.www.webservice._2007.JP_ServiceAdditionalElements getAdditionalElements() {
        return additionalElements;
    }


    /**
     * Sets the additionalElements value for this JP_ServiceOption.
     * 
     * @param additionalElements
     */
    public void setAdditionalElements(es.juniper.www.webservice._2007.JP_ServiceAdditionalElements additionalElements) {
        this.additionalElements = additionalElements;
    }


    /**
     * Gets the restrictedMeetingPoints value for this JP_ServiceOption.
     * 
     * @return restrictedMeetingPoints
     */
    public es.juniper.www.webservice._2007.JP_MeetingPoint[] getRestrictedMeetingPoints() {
        return restrictedMeetingPoints;
    }


    /**
     * Sets the restrictedMeetingPoints value for this JP_ServiceOption.
     * 
     * @param restrictedMeetingPoints
     */
    public void setRestrictedMeetingPoints(es.juniper.www.webservice._2007.JP_MeetingPoint[] restrictedMeetingPoints) {
        this.restrictedMeetingPoints = restrictedMeetingPoints;
    }


    /**
     * Gets the languages value for this JP_ServiceOption.
     * 
     * @return languages
     */
    public es.juniper.www.webservice._2007.JP_Language[] getLanguages() {
        return languages;
    }


    /**
     * Sets the languages value for this JP_ServiceOption.
     * 
     * @param languages
     */
    public void setLanguages(es.juniper.www.webservice._2007.JP_Language[] languages) {
        this.languages = languages;
    }


    /**
     * Gets the serviceBookingInfo value for this JP_ServiceOption.
     * 
     * @return serviceBookingInfo
     */
    public es.juniper.www.webservice._2007.JP_ServiceBookingInfo getServiceBookingInfo() {
        return serviceBookingInfo;
    }


    /**
     * Sets the serviceBookingInfo value for this JP_ServiceOption.
     * 
     * @param serviceBookingInfo
     */
    public void setServiceBookingInfo(es.juniper.www.webservice._2007.JP_ServiceBookingInfo serviceBookingInfo) {
        this.serviceBookingInfo = serviceBookingInfo;
    }


    /**
     * Gets the code value for this JP_ServiceOption.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_ServiceOption.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }


    /**
     * Gets the start value for this JP_ServiceOption.
     * 
     * @return start
     */
    public java.util.Calendar getStart() {
        return start;
    }


    /**
     * Sets the start value for this JP_ServiceOption.
     * 
     * @param start
     */
    public void setStart(java.util.Calendar start) {
        this.start = start;
    }


    /**
     * Gets the end value for this JP_ServiceOption.
     * 
     * @return end
     */
    public java.util.Calendar getEnd() {
        return end;
    }


    /**
     * Sets the end value for this JP_ServiceOption.
     * 
     * @param end
     */
    public void setEnd(java.util.Calendar end) {
        this.end = end;
    }


    /**
     * Gets the destination value for this JP_ServiceOption.
     * 
     * @return destination
     */
    public int getDestination() {
        return destination;
    }


    /**
     * Sets the destination value for this JP_ServiceOption.
     * 
     * @param destination
     */
    public void setDestination(int destination) {
        this.destination = destination;
    }


    /**
     * Gets the duration value for this JP_ServiceOption.
     * 
     * @return duration
     */
    public org.apache.axis.types.Duration getDuration() {
        return duration;
    }


    /**
     * Sets the duration value for this JP_ServiceOption.
     * 
     * @param duration
     */
    public void setDuration(org.apache.axis.types.Duration duration) {
        this.duration = duration;
    }


    /**
     * Gets the order value for this JP_ServiceOption.
     * 
     * @return order
     */
    public int getOrder() {
        return order;
    }


    /**
     * Sets the order value for this JP_ServiceOption.
     * 
     * @param order
     */
    public void setOrder(int order) {
        this.order = order;
    }


    /**
     * Gets the numberOfDays value for this JP_ServiceOption.
     * 
     * @return numberOfDays
     */
    public int getNumberOfDays() {
        return numberOfDays;
    }


    /**
     * Sets the numberOfDays value for this JP_ServiceOption.
     * 
     * @param numberOfDays
     */
    public void setNumberOfDays(int numberOfDays) {
        this.numberOfDays = numberOfDays;
    }


    /**
     * Gets the startTime value for this JP_ServiceOption.
     * 
     * @return startTime
     */
    public java.lang.String getStartTime() {
        return startTime;
    }


    /**
     * Sets the startTime value for this JP_ServiceOption.
     * 
     * @param startTime
     */
    public void setStartTime(java.lang.String startTime) {
        this.startTime = startTime;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_ServiceOption)) return false;
        JP_ServiceOption other = (JP_ServiceOption) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.name==null && other.getName()==null) || 
             (this.name!=null &&
              this.name.equals(other.getName()))) &&
            ((this.occupancyAllowed==null && other.getOccupancyAllowed()==null) || 
             (this.occupancyAllowed!=null &&
              this.occupancyAllowed.equals(other.getOccupancyAllowed()))) &&
            ((this.description==null && other.getDescription()==null) || 
             (this.description!=null &&
              this.description.equals(other.getDescription()))) &&
            ((this.images==null && other.getImages()==null) || 
             (this.images!=null &&
              java.util.Arrays.equals(this.images, other.getImages()))) &&
            ((this.destinationName==null && other.getDestinationName()==null) || 
             (this.destinationName!=null &&
              this.destinationName.equals(other.getDestinationName()))) &&
            ((this.dates==null && other.getDates()==null) || 
             (this.dates!=null &&
              java.util.Arrays.equals(this.dates, other.getDates()))) &&
            ((this.additionalElements==null && other.getAdditionalElements()==null) || 
             (this.additionalElements!=null &&
              this.additionalElements.equals(other.getAdditionalElements()))) &&
            ((this.restrictedMeetingPoints==null && other.getRestrictedMeetingPoints()==null) || 
             (this.restrictedMeetingPoints!=null &&
              java.util.Arrays.equals(this.restrictedMeetingPoints, other.getRestrictedMeetingPoints()))) &&
            ((this.languages==null && other.getLanguages()==null) || 
             (this.languages!=null &&
              java.util.Arrays.equals(this.languages, other.getLanguages()))) &&
            ((this.serviceBookingInfo==null && other.getServiceBookingInfo()==null) || 
             (this.serviceBookingInfo!=null &&
              this.serviceBookingInfo.equals(other.getServiceBookingInfo()))) &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            ((this.start==null && other.getStart()==null) || 
             (this.start!=null &&
              this.start.equals(other.getStart()))) &&
            ((this.end==null && other.getEnd()==null) || 
             (this.end!=null &&
              this.end.equals(other.getEnd()))) &&
            this.destination == other.getDestination() &&
            ((this.duration==null && other.getDuration()==null) || 
             (this.duration!=null &&
              this.duration.equals(other.getDuration()))) &&
            this.order == other.getOrder() &&
            this.numberOfDays == other.getNumberOfDays() &&
            ((this.startTime==null && other.getStartTime()==null) || 
             (this.startTime!=null &&
              this.startTime.equals(other.getStartTime())));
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
        if (getName() != null) {
            _hashCode += getName().hashCode();
        }
        if (getOccupancyAllowed() != null) {
            _hashCode += getOccupancyAllowed().hashCode();
        }
        if (getDescription() != null) {
            _hashCode += getDescription().hashCode();
        }
        if (getImages() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getImages());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getImages(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getDestinationName() != null) {
            _hashCode += getDestinationName().hashCode();
        }
        if (getDates() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getDates());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getDates(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getAdditionalElements() != null) {
            _hashCode += getAdditionalElements().hashCode();
        }
        if (getRestrictedMeetingPoints() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRestrictedMeetingPoints());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRestrictedMeetingPoints(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getLanguages() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getLanguages());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getLanguages(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getServiceBookingInfo() != null) {
            _hashCode += getServiceBookingInfo().hashCode();
        }
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        if (getStart() != null) {
            _hashCode += getStart().hashCode();
        }
        if (getEnd() != null) {
            _hashCode += getEnd().hashCode();
        }
        _hashCode += getDestination();
        if (getDuration() != null) {
            _hashCode += getDuration().hashCode();
        }
        _hashCode += getOrder();
        _hashCode += getNumberOfDays();
        if (getStartTime() != null) {
            _hashCode += getStartTime().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_ServiceOption.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceOption"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("start");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Start"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("end");
        attrField.setXmlName(new javax.xml.namespace.QName("", "End"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("destination");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Destination"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("duration");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Duration"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "duration"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("order");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Order"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("numberOfDays");
        attrField.setXmlName(new javax.xml.namespace.QName("", "NumberOfDays"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("startTime");
        attrField.setXmlName(new javax.xml.namespace.QName("", "StartTime"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("name");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Name"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("occupancyAllowed");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "OccupancyAllowed"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Ocuppancy"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("description");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Description"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("images");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Images"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Image"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("destinationName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "DestinationName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("dates");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Dates"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceDate"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Date"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("additionalElements");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AdditionalElements"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceAdditionalElements"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("restrictedMeetingPoints");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RestrictedMeetingPoints"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_MeetingPoint"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "MeetingPoint"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("languages");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Languages"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Language"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Language"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("serviceBookingInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceBookingInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceBookingInfo"));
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
