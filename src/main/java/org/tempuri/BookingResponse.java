/**
 * BookingResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class BookingResponse  implements java.io.Serializable {
    private int confirmationid;

    private java.lang.String airlinepnr;

    private java.lang.String currency;

    private float total;

    private java.lang.String statusinternet;

    private java.lang.String statusbooking;

    private java.lang.String statuspayment;

    private java.lang.String effective;

    private java.lang.String operatorname;

    private java.lang.String operatoremail;

    private org.tempuri.Error error;

    private org.tempuri.RoomBooking[] rooms;

    private org.tempuri.ServiceBooking service;

    public BookingResponse() {
    }
    
    public String toString(){
    	StringBuffer buf = new StringBuffer();
    	
    	if(error != null){
    		buf.append("<Error>");
    		buf.append("<id>"+error.getId()+"</id>");
    		buf.append("<Description>"+error.getDescription()+"</Description>");
    		buf.append("<Data>"+error.getData()+"</Data>");
    		buf.append("</Error>");
    	}else{
    		if(confirmationid != 0){
        		buf.append("<BokingResponse>");
        		buf.append("<confirmationid>"+confirmationid+"</confirmationid>");
        		buf.append("<currency>"+currency+"</currency>");
        		buf.append("<total>"+total+"</total>");
        		buf.append("<statusbooking>"+statusbooking+"</statusbooking>");
        		buf.append("<statuspayment>"+statuspayment+"</statuspayment>");
        		buf.append("<operatorname>"+operatorname+"</operatorname>");
        		buf.append("<operatoremail>"+operatoremail+"</operatoremail>");
        		buf.append("</BokingResponse>");
        	}
    	}
    	
    	
    	
    	return buf.toString();
    }

    public BookingResponse(
           int confirmationid,
           java.lang.String airlinepnr,
           java.lang.String currency,
           float total,
           java.lang.String statusinternet,
           java.lang.String statusbooking,
           java.lang.String statuspayment,
           java.lang.String effective,
           java.lang.String operatorname,
           java.lang.String operatoremail,
           org.tempuri.Error error,
           org.tempuri.RoomBooking[] rooms,
           org.tempuri.ServiceBooking service) {
           this.confirmationid = confirmationid;
           this.airlinepnr = airlinepnr;
           this.currency = currency;
           this.total = total;
           this.statusinternet = statusinternet;
           this.statusbooking = statusbooking;
           this.statuspayment = statuspayment;
           this.effective = effective;
           this.operatorname = operatorname;
           this.operatoremail = operatoremail;
           this.error = error;
           this.rooms = rooms;
           this.service = service;
    }


    /**
     * Gets the confirmationid value for this BookingResponse.
     * 
     * @return confirmationid
     */
    public int getConfirmationid() {
        return confirmationid;
    }


    /**
     * Sets the confirmationid value for this BookingResponse.
     * 
     * @param confirmationid
     */
    public void setConfirmationid(int confirmationid) {
        this.confirmationid = confirmationid;
    }


    /**
     * Gets the airlinepnr value for this BookingResponse.
     * 
     * @return airlinepnr
     */
    public java.lang.String getAirlinepnr() {
        return airlinepnr;
    }


    /**
     * Sets the airlinepnr value for this BookingResponse.
     * 
     * @param airlinepnr
     */
    public void setAirlinepnr(java.lang.String airlinepnr) {
        this.airlinepnr = airlinepnr;
    }


    /**
     * Gets the currency value for this BookingResponse.
     * 
     * @return currency
     */
    public java.lang.String getCurrency() {
        return currency;
    }


    /**
     * Sets the currency value for this BookingResponse.
     * 
     * @param currency
     */
    public void setCurrency(java.lang.String currency) {
        this.currency = currency;
    }


    /**
     * Gets the total value for this BookingResponse.
     * 
     * @return total
     */
    public float getTotal() {
        return total;
    }


    /**
     * Sets the total value for this BookingResponse.
     * 
     * @param total
     */
    public void setTotal(float total) {
        this.total = total;
    }


    /**
     * Gets the statusinternet value for this BookingResponse.
     * 
     * @return statusinternet
     */
    public java.lang.String getStatusinternet() {
        return statusinternet;
    }


    /**
     * Sets the statusinternet value for this BookingResponse.
     * 
     * @param statusinternet
     */
    public void setStatusinternet(java.lang.String statusinternet) {
        this.statusinternet = statusinternet;
    }


    /**
     * Gets the statusbooking value for this BookingResponse.
     * 
     * @return statusbooking
     */
    public java.lang.String getStatusbooking() {
        return statusbooking;
    }


    /**
     * Sets the statusbooking value for this BookingResponse.
     * 
     * @param statusbooking
     */
    public void setStatusbooking(java.lang.String statusbooking) {
        this.statusbooking = statusbooking;
    }


    /**
     * Gets the statuspayment value for this BookingResponse.
     * 
     * @return statuspayment
     */
    public java.lang.String getStatuspayment() {
        return statuspayment;
    }


    /**
     * Sets the statuspayment value for this BookingResponse.
     * 
     * @param statuspayment
     */
    public void setStatuspayment(java.lang.String statuspayment) {
        this.statuspayment = statuspayment;
    }


    /**
     * Gets the effective value for this BookingResponse.
     * 
     * @return effective
     */
    public java.lang.String getEffective() {
        return effective;
    }


    /**
     * Sets the effective value for this BookingResponse.
     * 
     * @param effective
     */
    public void setEffective(java.lang.String effective) {
        this.effective = effective;
    }


    /**
     * Gets the operatorname value for this BookingResponse.
     * 
     * @return operatorname
     */
    public java.lang.String getOperatorname() {
        return operatorname;
    }


    /**
     * Sets the operatorname value for this BookingResponse.
     * 
     * @param operatorname
     */
    public void setOperatorname(java.lang.String operatorname) {
        this.operatorname = operatorname;
    }


    /**
     * Gets the operatoremail value for this BookingResponse.
     * 
     * @return operatoremail
     */
    public java.lang.String getOperatoremail() {
        return operatoremail;
    }


    /**
     * Sets the operatoremail value for this BookingResponse.
     * 
     * @param operatoremail
     */
    public void setOperatoremail(java.lang.String operatoremail) {
        this.operatoremail = operatoremail;
    }


    /**
     * Gets the error value for this BookingResponse.
     * 
     * @return error
     */
    public org.tempuri.Error getError() {
        return error;
    }


    /**
     * Sets the error value for this BookingResponse.
     * 
     * @param error
     */
    public void setError(org.tempuri.Error error) {
        this.error = error;
    }


    /**
     * Gets the rooms value for this BookingResponse.
     * 
     * @return rooms
     */
    public org.tempuri.RoomBooking[] getRooms() {
        return rooms;
    }


    /**
     * Sets the rooms value for this BookingResponse.
     * 
     * @param rooms
     */
    public void setRooms(org.tempuri.RoomBooking[] rooms) {
        this.rooms = rooms;
    }


    /**
     * Gets the service value for this BookingResponse.
     * 
     * @return service
     */
    public org.tempuri.ServiceBooking getService() {
        return service;
    }


    /**
     * Sets the service value for this BookingResponse.
     * 
     * @param service
     */
    public void setService(org.tempuri.ServiceBooking service) {
        this.service = service;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof BookingResponse)) return false;
        BookingResponse other = (BookingResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.confirmationid == other.getConfirmationid() &&
            ((this.airlinepnr==null && other.getAirlinepnr()==null) || 
             (this.airlinepnr!=null &&
              this.airlinepnr.equals(other.getAirlinepnr()))) &&
            ((this.currency==null && other.getCurrency()==null) || 
             (this.currency!=null &&
              this.currency.equals(other.getCurrency()))) &&
            this.total == other.getTotal() &&
            ((this.statusinternet==null && other.getStatusinternet()==null) || 
             (this.statusinternet!=null &&
              this.statusinternet.equals(other.getStatusinternet()))) &&
            ((this.statusbooking==null && other.getStatusbooking()==null) || 
             (this.statusbooking!=null &&
              this.statusbooking.equals(other.getStatusbooking()))) &&
            ((this.statuspayment==null && other.getStatuspayment()==null) || 
             (this.statuspayment!=null &&
              this.statuspayment.equals(other.getStatuspayment()))) &&
            ((this.effective==null && other.getEffective()==null) || 
             (this.effective!=null &&
              this.effective.equals(other.getEffective()))) &&
            ((this.operatorname==null && other.getOperatorname()==null) || 
             (this.operatorname!=null &&
              this.operatorname.equals(other.getOperatorname()))) &&
            ((this.operatoremail==null && other.getOperatoremail()==null) || 
             (this.operatoremail!=null &&
              this.operatoremail.equals(other.getOperatoremail()))) &&
            ((this.error==null && other.getError()==null) || 
             (this.error!=null &&
              this.error.equals(other.getError()))) &&
            ((this.rooms==null && other.getRooms()==null) || 
             (this.rooms!=null &&
              java.util.Arrays.equals(this.rooms, other.getRooms()))) &&
            ((this.service==null && other.getService()==null) || 
             (this.service!=null &&
              this.service.equals(other.getService())));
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
        _hashCode += getConfirmationid();
        if (getAirlinepnr() != null) {
            _hashCode += getAirlinepnr().hashCode();
        }
        if (getCurrency() != null) {
            _hashCode += getCurrency().hashCode();
        }
        _hashCode += new Float(getTotal()).hashCode();
        if (getStatusinternet() != null) {
            _hashCode += getStatusinternet().hashCode();
        }
        if (getStatusbooking() != null) {
            _hashCode += getStatusbooking().hashCode();
        }
        if (getStatuspayment() != null) {
            _hashCode += getStatuspayment().hashCode();
        }
        if (getEffective() != null) {
            _hashCode += getEffective().hashCode();
        }
        if (getOperatorname() != null) {
            _hashCode += getOperatorname().hashCode();
        }
        if (getOperatoremail() != null) {
            _hashCode += getOperatoremail().hashCode();
        }
        if (getError() != null) {
            _hashCode += getError().hashCode();
        }
        if (getRooms() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRooms());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRooms(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getService() != null) {
            _hashCode += getService().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(BookingResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "BookingResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("confirmationid");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "confirmationid"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("airlinepnr");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "airlinepnr"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("currency");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "currency"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("total");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "total"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("statusinternet");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "statusinternet"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("statusbooking");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "statusbooking"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("statuspayment");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "statuspayment"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("effective");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "effective"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("operatorname");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "operatorname"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("operatoremail");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "operatoremail"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("error");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Error"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Error"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rooms");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Rooms"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "RoomBooking"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Room"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("service");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Service"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ServiceBooking"));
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
