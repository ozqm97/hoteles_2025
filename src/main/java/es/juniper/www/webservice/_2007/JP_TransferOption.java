/**
 * JP_TransferOption.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_TransferOption  implements java.io.Serializable {
    private java.lang.String name;

    private es.juniper.www.webservice._2007.JP_Ocuppancy occupancyAllowed;

    private java.lang.String description;

    private java.lang.String[] images;

    private java.lang.String originName;

    private java.lang.String destinationName;

    private es.juniper.www.webservice._2007.JP_ServiceDate[] dates;

    private es.juniper.www.webservice._2007.JP_Language[] languages;

    private es.juniper.www.webservice._2007.JP_TransferBookingInfo transferBookingInfo;

    private es.juniper.www.webservice._2007.JP_Origin[] origins;

    private es.juniper.www.webservice._2007.JP_Destination[] destinations;

    private java.lang.String code;  // attribute

    private java.util.Calendar start;  // attribute

    private java.util.Calendar end;  // attribute

    private int origin;  // attribute

    private java.lang.String originType;  // attribute

    private int destination;  // attribute

    private java.lang.String destinationType;  // attribute

    private org.apache.axis.types.Duration duration;  // attribute

    private es.juniper.www.webservice._2007.JP_RouteType route;  // attribute

    private java.lang.String startTime;  // attribute

    public JP_TransferOption() {
    }
    public JP_TransferOption(
    		java.lang.String code,
            java.util.Calendar start,
            java.util.Calendar end,
            int origin,
            java.lang.String originType,
            int destination,
            java.lang.String destinationType,
            org.apache.axis.types.Duration duration,
            es.juniper.www.webservice._2007.JP_RouteType route,
            java.lang.String startTime,
           java.lang.String name,
           es.juniper.www.webservice._2007.JP_Ocuppancy occupancyAllowed,
           java.lang.String description,
           java.lang.String[] images,
           java.lang.String originName,
           java.lang.String destinationName,
           es.juniper.www.webservice._2007.JP_ServiceDate[] dates,
           es.juniper.www.webservice._2007.JP_Language[] languages,
           es.juniper.www.webservice._2007.JP_TransferBookingInfo transferBookingInfo,
           es.juniper.www.webservice._2007.JP_Origin[] origins,
           es.juniper.www.webservice._2007.JP_Destination[] destinations
           ) {
           this.name = name;
           this.occupancyAllowed = occupancyAllowed;
           this.description = description;
           this.images = images;
           this.originName = originName;
           this.destinationName = destinationName;
           this.dates = dates;
           this.languages = languages;
           this.transferBookingInfo = transferBookingInfo;
           this.origins = origins;
           this.destinations = destinations;
           this.code = code;
           this.start = start;
           this.end = end;
           this.origin = origin;
           this.originType = originType;
           this.destination = destination;
           this.destinationType = destinationType;
           this.duration = duration;
           this.route = route;
           this.startTime = startTime;
    }


    /**
     * Gets the name value for this JP_TransferOption.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JP_TransferOption.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the occupancyAllowed value for this JP_TransferOption.
     * 
     * @return occupancyAllowed
     */
    public es.juniper.www.webservice._2007.JP_Ocuppancy getOccupancyAllowed() {
        return occupancyAllowed;
    }


    /**
     * Sets the occupancyAllowed value for this JP_TransferOption.
     * 
     * @param occupancyAllowed
     */
    public void setOccupancyAllowed(es.juniper.www.webservice._2007.JP_Ocuppancy occupancyAllowed) {
        this.occupancyAllowed = occupancyAllowed;
    }


    /**
     * Gets the description value for this JP_TransferOption.
     * 
     * @return description
     */
    public java.lang.String getDescription() {
        return description;
    }


    /**
     * Sets the description value for this JP_TransferOption.
     * 
     * @param description
     */
    public void setDescription(java.lang.String description) {
        this.description = description;
    }


    /**
     * Gets the images value for this JP_TransferOption.
     * 
     * @return images
     */
    public java.lang.String[] getImages() {
        return images;
    }


    /**
     * Sets the images value for this JP_TransferOption.
     * 
     * @param images
     */
    public void setImages(java.lang.String[] images) {
        this.images = images;
    }


    /**
     * Gets the originName value for this JP_TransferOption.
     * 
     * @return originName
     */
    public java.lang.String getOriginName() {
        return originName;
    }


    /**
     * Sets the originName value for this JP_TransferOption.
     * 
     * @param originName
     */
    public void setOriginName(java.lang.String originName) {
        this.originName = originName;
    }


    /**
     * Gets the destinationName value for this JP_TransferOption.
     * 
     * @return destinationName
     */
    public java.lang.String getDestinationName() {
        return destinationName;
    }


    /**
     * Sets the destinationName value for this JP_TransferOption.
     * 
     * @param destinationName
     */
    public void setDestinationName(java.lang.String destinationName) {
        this.destinationName = destinationName;
    }


    /**
     * Gets the dates value for this JP_TransferOption.
     * 
     * @return dates
     */
    public es.juniper.www.webservice._2007.JP_ServiceDate[] getDates() {
        return dates;
    }


    /**
     * Sets the dates value for this JP_TransferOption.
     * 
     * @param dates
     */
    public void setDates(es.juniper.www.webservice._2007.JP_ServiceDate[] dates) {
        this.dates = dates;
    }


    /**
     * Gets the languages value for this JP_TransferOption.
     * 
     * @return languages
     */
    public es.juniper.www.webservice._2007.JP_Language[] getLanguages() {
        return languages;
    }


    /**
     * Sets the languages value for this JP_TransferOption.
     * 
     * @param languages
     */
    public void setLanguages(es.juniper.www.webservice._2007.JP_Language[] languages) {
        this.languages = languages;
    }


    /**
     * Gets the transferBookingInfo value for this JP_TransferOption.
     * 
     * @return transferBookingInfo
     */
    public es.juniper.www.webservice._2007.JP_TransferBookingInfo getTransferBookingInfo() {
        return transferBookingInfo;
    }


    /**
     * Sets the transferBookingInfo value for this JP_TransferOption.
     * 
     * @param transferBookingInfo
     */
    public void setTransferBookingInfo(es.juniper.www.webservice._2007.JP_TransferBookingInfo transferBookingInfo) {
        this.transferBookingInfo = transferBookingInfo;
    }


    /**
     * Gets the origins value for this JP_TransferOption.
     * 
     * @return origins
     */
    public es.juniper.www.webservice._2007.JP_Origin[] getOrigins() {
        return origins;
    }


    /**
     * Sets the origins value for this JP_TransferOption.
     * 
     * @param origins
     */
    public void setOrigins(es.juniper.www.webservice._2007.JP_Origin[] origins) {
        this.origins = origins;
    }


    /**
     * Gets the destinations value for this JP_TransferOption.
     * 
     * @return destinations
     */
    public es.juniper.www.webservice._2007.JP_Destination[] getDestinations() {
        return destinations;
    }


    /**
     * Sets the destinations value for this JP_TransferOption.
     * 
     * @param destinations
     */
    public void setDestinations(es.juniper.www.webservice._2007.JP_Destination[] destinations) {
        this.destinations = destinations;
    }


    /**
     * Gets the code value for this JP_TransferOption.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_TransferOption.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }


    /**
     * Gets the start value for this JP_TransferOption.
     * 
     * @return start
     */
    public java.util.Calendar getStart() {
        return start;
    }


    /**
     * Sets the start value for this JP_TransferOption.
     * 
     * @param start
     */
    public void setStart(java.util.Calendar start) {
        this.start = start;
    }


    /**
     * Gets the end value for this JP_TransferOption.
     * 
     * @return end
     */
    public java.util.Calendar getEnd() {
        return end;
    }


    /**
     * Sets the end value for this JP_TransferOption.
     * 
     * @param end
     */
    public void setEnd(java.util.Calendar end) {
        this.end = end;
    }


    /**
     * Gets the origin value for this JP_TransferOption.
     * 
     * @return origin
     */
    public int getOrigin() {
        return origin;
    }


    /**
     * Sets the origin value for this JP_TransferOption.
     * 
     * @param origin
     */
    public void setOrigin(int origin) {
        this.origin = origin;
    }


    /**
     * Gets the originType value for this JP_TransferOption.
     * 
     * @return originType
     */
    public java.lang.String getOriginType() {
        return originType;
    }


    /**
     * Sets the originType value for this JP_TransferOption.
     * 
     * @param originType
     */
    public void setOriginType(java.lang.String originType) {
        this.originType = originType;
    }


    /**
     * Gets the destination value for this JP_TransferOption.
     * 
     * @return destination
     */
    public int getDestination() {
        return destination;
    }


    /**
     * Sets the destination value for this JP_TransferOption.
     * 
     * @param destination
     */
    public void setDestination(int destination) {
        this.destination = destination;
    }


    /**
     * Gets the destinationType value for this JP_TransferOption.
     * 
     * @return destinationType
     */
    public java.lang.String getDestinationType() {
        return destinationType;
    }


    /**
     * Sets the destinationType value for this JP_TransferOption.
     * 
     * @param destinationType
     */
    public void setDestinationType(java.lang.String destinationType) {
        this.destinationType = destinationType;
    }


    /**
     * Gets the duration value for this JP_TransferOption.
     * 
     * @return duration
     */
    public org.apache.axis.types.Duration getDuration() {
        return duration;
    }


    /**
     * Sets the duration value for this JP_TransferOption.
     * 
     * @param duration
     */
    public void setDuration(org.apache.axis.types.Duration duration) {
        this.duration = duration;
    }


    /**
     * Gets the route value for this JP_TransferOption.
     * 
     * @return route
     */
    public es.juniper.www.webservice._2007.JP_RouteType getRoute() {
        return route;
    }


    /**
     * Sets the route value for this JP_TransferOption.
     * 
     * @param route
     */
    public void setRoute(es.juniper.www.webservice._2007.JP_RouteType route) {
        this.route = route;
    }


    /**
     * Gets the startTime value for this JP_TransferOption.
     * 
     * @return startTime
     */
    public java.lang.String getStartTime() {
        return startTime;
    }


    /**
     * Sets the startTime value for this JP_TransferOption.
     * 
     * @param startTime
     */
    public void setStartTime(java.lang.String startTime) {
        this.startTime = startTime;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_TransferOption)) return false;
        JP_TransferOption other = (JP_TransferOption) obj;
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
            ((this.originName==null && other.getOriginName()==null) || 
             (this.originName!=null &&
              this.originName.equals(other.getOriginName()))) &&
            ((this.destinationName==null && other.getDestinationName()==null) || 
             (this.destinationName!=null &&
              this.destinationName.equals(other.getDestinationName()))) &&
            ((this.dates==null && other.getDates()==null) || 
             (this.dates!=null &&
              java.util.Arrays.equals(this.dates, other.getDates()))) &&
            ((this.languages==null && other.getLanguages()==null) || 
             (this.languages!=null &&
              java.util.Arrays.equals(this.languages, other.getLanguages()))) &&
            ((this.transferBookingInfo==null && other.getTransferBookingInfo()==null) || 
             (this.transferBookingInfo!=null &&
              this.transferBookingInfo.equals(other.getTransferBookingInfo()))) &&
            ((this.origins==null && other.getOrigins()==null) || 
             (this.origins!=null &&
              java.util.Arrays.equals(this.origins, other.getOrigins()))) &&
            ((this.destinations==null && other.getDestinations()==null) || 
             (this.destinations!=null &&
              java.util.Arrays.equals(this.destinations, other.getDestinations()))) &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            ((this.start==null && other.getStart()==null) || 
             (this.start!=null &&
              this.start.equals(other.getStart()))) &&
            ((this.end==null && other.getEnd()==null) || 
             (this.end!=null &&
              this.end.equals(other.getEnd()))) &&
            this.origin == other.getOrigin() &&
            ((this.originType==null && other.getOriginType()==null) || 
             (this.originType!=null &&
              this.originType.equals(other.getOriginType()))) &&
            this.destination == other.getDestination() &&
            ((this.destinationType==null && other.getDestinationType()==null) || 
             (this.destinationType!=null &&
              this.destinationType.equals(other.getDestinationType()))) &&
            ((this.duration==null && other.getDuration()==null) || 
             (this.duration!=null &&
              this.duration.equals(other.getDuration()))) &&
            ((this.route==null && other.getRoute()==null) || 
             (this.route!=null &&
              this.route.equals(other.getRoute()))) &&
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
        if (getOriginName() != null) {
            _hashCode += getOriginName().hashCode();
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
        if (getTransferBookingInfo() != null) {
            _hashCode += getTransferBookingInfo().hashCode();
        }
        if (getOrigins() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getOrigins());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getOrigins(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getDestinations() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getDestinations());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getDestinations(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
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
        _hashCode += getOrigin();
        if (getOriginType() != null) {
            _hashCode += getOriginType().hashCode();
        }
        _hashCode += getDestination();
        if (getDestinationType() != null) {
            _hashCode += getDestinationType().hashCode();
        }
        if (getDuration() != null) {
            _hashCode += getDuration().hashCode();
        }
        if (getRoute() != null) {
            _hashCode += getRoute().hashCode();
        }
        if (getStartTime() != null) {
            _hashCode += getStartTime().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_TransferOption.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferOption"));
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
        attrField.setFieldName("origin");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Origin"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("originType");
        attrField.setXmlName(new javax.xml.namespace.QName("", "OriginType"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("destination");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Destination"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("destinationType");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DestinationType"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("duration");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Duration"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "duration"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("route");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Route"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RouteType"));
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
        elemField.setFieldName("originName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "OriginName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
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
        elemField.setFieldName("languages");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Languages"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Language"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Language"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("transferBookingInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TransferBookingInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferBookingInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("origins");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Origins"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Origin"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Origin"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("destinations");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Destinations"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Destination"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Destination"));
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
