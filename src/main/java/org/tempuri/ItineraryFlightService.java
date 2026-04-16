/**
 * ItineraryFlightService.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class ItineraryFlightService  implements java.io.Serializable {
    private org.tempuri.ItineraryUser addUser;

    private org.tempuri.ItineraryAgents agents;

    private org.tempuri.BookingItineraryStatus booking;

    private org.tempuri.Cancellation cancellation;

    private float chargeAmount;

    private org.tempuri.Agent collector;

    private org.tempuri.Agent commiter;

    private org.tempuri.Confirmation confirmation;

    private org.tempuri.Person guest;

    private org.tempuri.ItineraryOption itineraryOption;

    private org.tempuri.ItineraryUser modifyUser;

    private java.lang.String notes;

    private java.lang.String notesAccounting;

    private java.lang.String notesProvider;

    private int number;

    private org.tempuri.Passenger[] passengers;

    private org.tempuri.Pax paxes;

    private org.tempuri.Provider provider;

    private java.lang.String specialRequest;

    private org.tempuri.Stretch[] stretches;

    private int flightServiceId;  // attribute

    private int count;  // attribute

    private java.lang.String reservationId;  // attribute

    private java.util.Calendar saleDate;  // attribute

    private org.tempuri.FlightTypes type;  // attribute

    public ItineraryFlightService() {
    }

    public ItineraryFlightService(
           org.tempuri.ItineraryUser addUser,
           org.tempuri.ItineraryAgents agents,
           org.tempuri.BookingItineraryStatus booking,
           org.tempuri.Cancellation cancellation,
           float chargeAmount,
           org.tempuri.Agent collector,
           org.tempuri.Agent commiter,
           org.tempuri.Confirmation confirmation,
           org.tempuri.Person guest,
           org.tempuri.ItineraryOption itineraryOption,
           org.tempuri.ItineraryUser modifyUser,
           java.lang.String notes,
           java.lang.String notesAccounting,
           java.lang.String notesProvider,
           int number,
           org.tempuri.Passenger[] passengers,
           org.tempuri.Pax paxes,
           org.tempuri.Provider provider,
           java.lang.String specialRequest,
           org.tempuri.Stretch[] stretches,
           int flightServiceId,
           int count,
           java.lang.String reservationId,
           java.util.Calendar saleDate,
           org.tempuri.FlightTypes type) {
           this.addUser = addUser;
           this.agents = agents;
           this.booking = booking;
           this.cancellation = cancellation;
           this.chargeAmount = chargeAmount;
           this.collector = collector;
           this.commiter = commiter;
           this.confirmation = confirmation;
           this.guest = guest;
           this.itineraryOption = itineraryOption;
           this.modifyUser = modifyUser;
           this.notes = notes;
           this.notesAccounting = notesAccounting;
           this.notesProvider = notesProvider;
           this.number = number;
           this.passengers = passengers;
           this.paxes = paxes;
           this.provider = provider;
           this.specialRequest = specialRequest;
           this.stretches = stretches;
           this.flightServiceId = flightServiceId;
           this.count = count;
           this.reservationId = reservationId;
           this.saleDate = saleDate;
           this.type = type;
    }


    /**
     * Gets the addUser value for this ItineraryFlightService.
     * 
     * @return addUser
     */
    public org.tempuri.ItineraryUser getAddUser() {
        return addUser;
    }


    /**
     * Sets the addUser value for this ItineraryFlightService.
     * 
     * @param addUser
     */
    public void setAddUser(org.tempuri.ItineraryUser addUser) {
        this.addUser = addUser;
    }


    /**
     * Gets the agents value for this ItineraryFlightService.
     * 
     * @return agents
     */
    public org.tempuri.ItineraryAgents getAgents() {
        return agents;
    }


    /**
     * Sets the agents value for this ItineraryFlightService.
     * 
     * @param agents
     */
    public void setAgents(org.tempuri.ItineraryAgents agents) {
        this.agents = agents;
    }


    /**
     * Gets the booking value for this ItineraryFlightService.
     * 
     * @return booking
     */
    public org.tempuri.BookingItineraryStatus getBooking() {
        return booking;
    }


    /**
     * Sets the booking value for this ItineraryFlightService.
     * 
     * @param booking
     */
    public void setBooking(org.tempuri.BookingItineraryStatus booking) {
        this.booking = booking;
    }


    /**
     * Gets the cancellation value for this ItineraryFlightService.
     * 
     * @return cancellation
     */
    public org.tempuri.Cancellation getCancellation() {
        return cancellation;
    }


    /**
     * Sets the cancellation value for this ItineraryFlightService.
     * 
     * @param cancellation
     */
    public void setCancellation(org.tempuri.Cancellation cancellation) {
        this.cancellation = cancellation;
    }


    /**
     * Gets the chargeAmount value for this ItineraryFlightService.
     * 
     * @return chargeAmount
     */
    public float getChargeAmount() {
        return chargeAmount;
    }


    /**
     * Sets the chargeAmount value for this ItineraryFlightService.
     * 
     * @param chargeAmount
     */
    public void setChargeAmount(float chargeAmount) {
        this.chargeAmount = chargeAmount;
    }


    /**
     * Gets the collector value for this ItineraryFlightService.
     * 
     * @return collector
     */
    public org.tempuri.Agent getCollector() {
        return collector;
    }


    /**
     * Sets the collector value for this ItineraryFlightService.
     * 
     * @param collector
     */
    public void setCollector(org.tempuri.Agent collector) {
        this.collector = collector;
    }


    /**
     * Gets the commiter value for this ItineraryFlightService.
     * 
     * @return commiter
     */
    public org.tempuri.Agent getCommiter() {
        return commiter;
    }


    /**
     * Sets the commiter value for this ItineraryFlightService.
     * 
     * @param commiter
     */
    public void setCommiter(org.tempuri.Agent commiter) {
        this.commiter = commiter;
    }


    /**
     * Gets the confirmation value for this ItineraryFlightService.
     * 
     * @return confirmation
     */
    public org.tempuri.Confirmation getConfirmation() {
        return confirmation;
    }


    /**
     * Sets the confirmation value for this ItineraryFlightService.
     * 
     * @param confirmation
     */
    public void setConfirmation(org.tempuri.Confirmation confirmation) {
        this.confirmation = confirmation;
    }


    /**
     * Gets the guest value for this ItineraryFlightService.
     * 
     * @return guest
     */
    public org.tempuri.Person getGuest() {
        return guest;
    }


    /**
     * Sets the guest value for this ItineraryFlightService.
     * 
     * @param guest
     */
    public void setGuest(org.tempuri.Person guest) {
        this.guest = guest;
    }


    /**
     * Gets the itineraryOption value for this ItineraryFlightService.
     * 
     * @return itineraryOption
     */
    public org.tempuri.ItineraryOption getItineraryOption() {
        return itineraryOption;
    }


    /**
     * Sets the itineraryOption value for this ItineraryFlightService.
     * 
     * @param itineraryOption
     */
    public void setItineraryOption(org.tempuri.ItineraryOption itineraryOption) {
        this.itineraryOption = itineraryOption;
    }


    /**
     * Gets the modifyUser value for this ItineraryFlightService.
     * 
     * @return modifyUser
     */
    public org.tempuri.ItineraryUser getModifyUser() {
        return modifyUser;
    }


    /**
     * Sets the modifyUser value for this ItineraryFlightService.
     * 
     * @param modifyUser
     */
    public void setModifyUser(org.tempuri.ItineraryUser modifyUser) {
        this.modifyUser = modifyUser;
    }


    /**
     * Gets the notes value for this ItineraryFlightService.
     * 
     * @return notes
     */
    public java.lang.String getNotes() {
        return notes;
    }


    /**
     * Sets the notes value for this ItineraryFlightService.
     * 
     * @param notes
     */
    public void setNotes(java.lang.String notes) {
        this.notes = notes;
    }


    /**
     * Gets the notesAccounting value for this ItineraryFlightService.
     * 
     * @return notesAccounting
     */
    public java.lang.String getNotesAccounting() {
        return notesAccounting;
    }


    /**
     * Sets the notesAccounting value for this ItineraryFlightService.
     * 
     * @param notesAccounting
     */
    public void setNotesAccounting(java.lang.String notesAccounting) {
        this.notesAccounting = notesAccounting;
    }


    /**
     * Gets the notesProvider value for this ItineraryFlightService.
     * 
     * @return notesProvider
     */
    public java.lang.String getNotesProvider() {
        return notesProvider;
    }


    /**
     * Sets the notesProvider value for this ItineraryFlightService.
     * 
     * @param notesProvider
     */
    public void setNotesProvider(java.lang.String notesProvider) {
        this.notesProvider = notesProvider;
    }


    /**
     * Gets the number value for this ItineraryFlightService.
     * 
     * @return number
     */
    public int getNumber() {
        return number;
    }


    /**
     * Sets the number value for this ItineraryFlightService.
     * 
     * @param number
     */
    public void setNumber(int number) {
        this.number = number;
    }


    /**
     * Gets the passengers value for this ItineraryFlightService.
     * 
     * @return passengers
     */
    public org.tempuri.Passenger[] getPassengers() {
        return passengers;
    }


    /**
     * Sets the passengers value for this ItineraryFlightService.
     * 
     * @param passengers
     */
    public void setPassengers(org.tempuri.Passenger[] passengers) {
        this.passengers = passengers;
    }


    /**
     * Gets the paxes value for this ItineraryFlightService.
     * 
     * @return paxes
     */
    public org.tempuri.Pax getPaxes() {
        return paxes;
    }


    /**
     * Sets the paxes value for this ItineraryFlightService.
     * 
     * @param paxes
     */
    public void setPaxes(org.tempuri.Pax paxes) {
        this.paxes = paxes;
    }


    /**
     * Gets the provider value for this ItineraryFlightService.
     * 
     * @return provider
     */
    public org.tempuri.Provider getProvider() {
        return provider;
    }


    /**
     * Sets the provider value for this ItineraryFlightService.
     * 
     * @param provider
     */
    public void setProvider(org.tempuri.Provider provider) {
        this.provider = provider;
    }


    /**
     * Gets the specialRequest value for this ItineraryFlightService.
     * 
     * @return specialRequest
     */
    public java.lang.String getSpecialRequest() {
        return specialRequest;
    }


    /**
     * Sets the specialRequest value for this ItineraryFlightService.
     * 
     * @param specialRequest
     */
    public void setSpecialRequest(java.lang.String specialRequest) {
        this.specialRequest = specialRequest;
    }


    /**
     * Gets the stretches value for this ItineraryFlightService.
     * 
     * @return stretches
     */
    public org.tempuri.Stretch[] getStretches() {
        return stretches;
    }


    /**
     * Sets the stretches value for this ItineraryFlightService.
     * 
     * @param stretches
     */
    public void setStretches(org.tempuri.Stretch[] stretches) {
        this.stretches = stretches;
    }


    /**
     * Gets the flightServiceId value for this ItineraryFlightService.
     * 
     * @return flightServiceId
     */
    public int getFlightServiceId() {
        return flightServiceId;
    }


    /**
     * Sets the flightServiceId value for this ItineraryFlightService.
     * 
     * @param flightServiceId
     */
    public void setFlightServiceId(int flightServiceId) {
        this.flightServiceId = flightServiceId;
    }


    /**
     * Gets the count value for this ItineraryFlightService.
     * 
     * @return count
     */
    public int getCount() {
        return count;
    }


    /**
     * Sets the count value for this ItineraryFlightService.
     * 
     * @param count
     */
    public void setCount(int count) {
        this.count = count;
    }


    /**
     * Gets the reservationId value for this ItineraryFlightService.
     * 
     * @return reservationId
     */
    public java.lang.String getReservationId() {
        return reservationId;
    }


    /**
     * Sets the reservationId value for this ItineraryFlightService.
     * 
     * @param reservationId
     */
    public void setReservationId(java.lang.String reservationId) {
        this.reservationId = reservationId;
    }


    /**
     * Gets the saleDate value for this ItineraryFlightService.
     * 
     * @return saleDate
     */
    public java.util.Calendar getSaleDate() {
        return saleDate;
    }


    /**
     * Sets the saleDate value for this ItineraryFlightService.
     * 
     * @param saleDate
     */
    public void setSaleDate(java.util.Calendar saleDate) {
        this.saleDate = saleDate;
    }


    /**
     * Gets the type value for this ItineraryFlightService.
     * 
     * @return type
     */
    public org.tempuri.FlightTypes getType() {
        return type;
    }


    /**
     * Sets the type value for this ItineraryFlightService.
     * 
     * @param type
     */
    public void setType(org.tempuri.FlightTypes type) {
        this.type = type;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ItineraryFlightService)) return false;
        ItineraryFlightService other = (ItineraryFlightService) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.addUser==null && other.getAddUser()==null) || 
             (this.addUser!=null &&
              this.addUser.equals(other.getAddUser()))) &&
            ((this.agents==null && other.getAgents()==null) || 
             (this.agents!=null &&
              this.agents.equals(other.getAgents()))) &&
            ((this.booking==null && other.getBooking()==null) || 
             (this.booking!=null &&
              this.booking.equals(other.getBooking()))) &&
            ((this.cancellation==null && other.getCancellation()==null) || 
             (this.cancellation!=null &&
              this.cancellation.equals(other.getCancellation()))) &&
            this.chargeAmount == other.getChargeAmount() &&
            ((this.collector==null && other.getCollector()==null) || 
             (this.collector!=null &&
              this.collector.equals(other.getCollector()))) &&
            ((this.commiter==null && other.getCommiter()==null) || 
             (this.commiter!=null &&
              this.commiter.equals(other.getCommiter()))) &&
            ((this.confirmation==null && other.getConfirmation()==null) || 
             (this.confirmation!=null &&
              this.confirmation.equals(other.getConfirmation()))) &&
            ((this.guest==null && other.getGuest()==null) || 
             (this.guest!=null &&
              this.guest.equals(other.getGuest()))) &&
            ((this.itineraryOption==null && other.getItineraryOption()==null) || 
             (this.itineraryOption!=null &&
              this.itineraryOption.equals(other.getItineraryOption()))) &&
            ((this.modifyUser==null && other.getModifyUser()==null) || 
             (this.modifyUser!=null &&
              this.modifyUser.equals(other.getModifyUser()))) &&
            ((this.notes==null && other.getNotes()==null) || 
             (this.notes!=null &&
              this.notes.equals(other.getNotes()))) &&
            ((this.notesAccounting==null && other.getNotesAccounting()==null) || 
             (this.notesAccounting!=null &&
              this.notesAccounting.equals(other.getNotesAccounting()))) &&
            ((this.notesProvider==null && other.getNotesProvider()==null) || 
             (this.notesProvider!=null &&
              this.notesProvider.equals(other.getNotesProvider()))) &&
            this.number == other.getNumber() &&
            ((this.passengers==null && other.getPassengers()==null) || 
             (this.passengers!=null &&
              java.util.Arrays.equals(this.passengers, other.getPassengers()))) &&
            ((this.paxes==null && other.getPaxes()==null) || 
             (this.paxes!=null &&
              this.paxes.equals(other.getPaxes()))) &&
            ((this.provider==null && other.getProvider()==null) || 
             (this.provider!=null &&
              this.provider.equals(other.getProvider()))) &&
            ((this.specialRequest==null && other.getSpecialRequest()==null) || 
             (this.specialRequest!=null &&
              this.specialRequest.equals(other.getSpecialRequest()))) &&
            ((this.stretches==null && other.getStretches()==null) || 
             (this.stretches!=null &&
              java.util.Arrays.equals(this.stretches, other.getStretches()))) &&
            this.flightServiceId == other.getFlightServiceId() &&
            this.count == other.getCount() &&
            ((this.reservationId==null && other.getReservationId()==null) || 
             (this.reservationId!=null &&
              this.reservationId.equals(other.getReservationId()))) &&
            ((this.saleDate==null && other.getSaleDate()==null) || 
             (this.saleDate!=null &&
              this.saleDate.equals(other.getSaleDate()))) &&
            ((this.type==null && other.getType()==null) || 
             (this.type!=null &&
              this.type.equals(other.getType())));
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
        if (getAddUser() != null) {
            _hashCode += getAddUser().hashCode();
        }
        if (getAgents() != null) {
            _hashCode += getAgents().hashCode();
        }
        if (getBooking() != null) {
            _hashCode += getBooking().hashCode();
        }
        if (getCancellation() != null) {
            _hashCode += getCancellation().hashCode();
        }
        _hashCode += new Float(getChargeAmount()).hashCode();
        if (getCollector() != null) {
            _hashCode += getCollector().hashCode();
        }
        if (getCommiter() != null) {
            _hashCode += getCommiter().hashCode();
        }
        if (getConfirmation() != null) {
            _hashCode += getConfirmation().hashCode();
        }
        if (getGuest() != null) {
            _hashCode += getGuest().hashCode();
        }
        if (getItineraryOption() != null) {
            _hashCode += getItineraryOption().hashCode();
        }
        if (getModifyUser() != null) {
            _hashCode += getModifyUser().hashCode();
        }
        if (getNotes() != null) {
            _hashCode += getNotes().hashCode();
        }
        if (getNotesAccounting() != null) {
            _hashCode += getNotesAccounting().hashCode();
        }
        if (getNotesProvider() != null) {
            _hashCode += getNotesProvider().hashCode();
        }
        _hashCode += getNumber();
        if (getPassengers() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getPassengers());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getPassengers(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getPaxes() != null) {
            _hashCode += getPaxes().hashCode();
        }
        if (getProvider() != null) {
            _hashCode += getProvider().hashCode();
        }
        if (getSpecialRequest() != null) {
            _hashCode += getSpecialRequest().hashCode();
        }
        if (getStretches() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getStretches());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getStretches(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        _hashCode += getFlightServiceId();
        _hashCode += getCount();
        if (getReservationId() != null) {
            _hashCode += getReservationId().hashCode();
        }
        if (getSaleDate() != null) {
            _hashCode += getSaleDate().hashCode();
        }
        if (getType() != null) {
            _hashCode += getType().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(ItineraryFlightService.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ItineraryFlightService"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("flightServiceId");
        attrField.setXmlName(new javax.xml.namespace.QName("", "FlightServiceId"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("count");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Count"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("reservationId");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ReservationId"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("saleDate");
        attrField.setXmlName(new javax.xml.namespace.QName("", "SaleDate"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("type");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Type"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "FlightTypes"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addUser");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AddUser"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ItineraryUser"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("agents");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Agents"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ItineraryAgents"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("booking");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Booking"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "BookingItineraryStatus"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cancellation");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Cancellation"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Cancellation"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("chargeAmount");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ChargeAmount"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("collector");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Collector"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Agent"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("commiter");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Commiter"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Agent"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("confirmation");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Confirmation"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Confirmation"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("guest");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Guest"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Person"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("itineraryOption");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ItineraryOption"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ItineraryOption"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("modifyUser");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ModifyUser"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ItineraryUser"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("notes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Notes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("notesAccounting");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "NotesAccounting"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("notesProvider");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "NotesProvider"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("number");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Number"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("passengers");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Passengers"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Passenger"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Passenger"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("paxes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Paxes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Pax"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("provider");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Provider"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Provider"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("specialRequest");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "SpecialRequest"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("stretches");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Stretches"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Stretch"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Stretch"));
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
