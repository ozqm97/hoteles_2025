/**
 * ItineraryShuttleService.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class ItineraryShuttleService  implements java.io.Serializable {
    private org.tempuri.ItineraryUser addUser;

    private org.tempuri.ItineraryAgents agents;

    private org.tempuri.Airport airport;

    private org.tempuri.BookingItineraryStatus booking;

    private org.tempuri.Cancellation cancellation;

    private float chargeAmount;

    private org.tempuri.Agent collector;

    private org.tempuri.Agent commiter;

    private org.tempuri.Confirmation confirmation;

    private org.tempuri.BaseDestination destination;

    private org.tempuri.Person guest;

    private org.tempuri.ItineraryUser modifyUser;

    private java.lang.String notes;

    private java.lang.String notesAccounting;

    private java.lang.String notesProvider;

    private org.tempuri.Pax paxes;

    private org.tempuri.Provider provider;

    private org.tempuri.ItineraryShuttle shuttle;

    private org.tempuri.IntervalDate shuttleDates;

    private org.tempuri.Tax tax;

    private java.lang.String arrivalFlight;  // attribute

    private java.lang.String arrivalHotel;  // attribute

    private int count;  // attribute

    private java.lang.String departureFlight;  // attribute

    private java.lang.String departureHotel;  // attribute

    private boolean isPrivate;  // attribute

    private int number;  // attribute

    private java.lang.String reservationId;  // attribute

    private java.util.Calendar saleDate;  // attribute

    public ItineraryShuttleService() {
    }

    public ItineraryShuttleService(
           org.tempuri.ItineraryUser addUser,
           org.tempuri.ItineraryAgents agents,
           org.tempuri.Airport airport,
           org.tempuri.BookingItineraryStatus booking,
           org.tempuri.Cancellation cancellation,
           float chargeAmount,
           org.tempuri.Agent collector,
           org.tempuri.Agent commiter,
           org.tempuri.Confirmation confirmation,
           org.tempuri.BaseDestination destination,
           org.tempuri.Person guest,
           org.tempuri.ItineraryUser modifyUser,
           java.lang.String notes,
           java.lang.String notesAccounting,
           java.lang.String notesProvider,
           org.tempuri.Pax paxes,
           org.tempuri.Provider provider,
           org.tempuri.ItineraryShuttle shuttle,
           org.tempuri.IntervalDate shuttleDates,
           org.tempuri.Tax tax,
           java.lang.String arrivalFlight,
           java.lang.String arrivalHotel,
           int count,
           java.lang.String departureFlight,
           java.lang.String departureHotel,
           boolean isPrivate,
           int number,
           java.lang.String reservationId,
           java.util.Calendar saleDate) {
           this.addUser = addUser;
           this.agents = agents;
           this.airport = airport;
           this.booking = booking;
           this.cancellation = cancellation;
           this.chargeAmount = chargeAmount;
           this.collector = collector;
           this.commiter = commiter;
           this.confirmation = confirmation;
           this.destination = destination;
           this.guest = guest;
           this.modifyUser = modifyUser;
           this.notes = notes;
           this.notesAccounting = notesAccounting;
           this.notesProvider = notesProvider;
           this.paxes = paxes;
           this.provider = provider;
           this.shuttle = shuttle;
           this.shuttleDates = shuttleDates;
           this.tax = tax;
           this.arrivalFlight = arrivalFlight;
           this.arrivalHotel = arrivalHotel;
           this.count = count;
           this.departureFlight = departureFlight;
           this.departureHotel = departureHotel;
           this.isPrivate = isPrivate;
           this.number = number;
           this.reservationId = reservationId;
           this.saleDate = saleDate;
    }


    /**
     * Gets the addUser value for this ItineraryShuttleService.
     * 
     * @return addUser
     */
    public org.tempuri.ItineraryUser getAddUser() {
        return addUser;
    }


    /**
     * Sets the addUser value for this ItineraryShuttleService.
     * 
     * @param addUser
     */
    public void setAddUser(org.tempuri.ItineraryUser addUser) {
        this.addUser = addUser;
    }


    /**
     * Gets the agents value for this ItineraryShuttleService.
     * 
     * @return agents
     */
    public org.tempuri.ItineraryAgents getAgents() {
        return agents;
    }


    /**
     * Sets the agents value for this ItineraryShuttleService.
     * 
     * @param agents
     */
    public void setAgents(org.tempuri.ItineraryAgents agents) {
        this.agents = agents;
    }


    /**
     * Gets the airport value for this ItineraryShuttleService.
     * 
     * @return airport
     */
    public org.tempuri.Airport getAirport() {
        return airport;
    }


    /**
     * Sets the airport value for this ItineraryShuttleService.
     * 
     * @param airport
     */
    public void setAirport(org.tempuri.Airport airport) {
        this.airport = airport;
    }


    /**
     * Gets the booking value for this ItineraryShuttleService.
     * 
     * @return booking
     */
    public org.tempuri.BookingItineraryStatus getBooking() {
        return booking;
    }


    /**
     * Sets the booking value for this ItineraryShuttleService.
     * 
     * @param booking
     */
    public void setBooking(org.tempuri.BookingItineraryStatus booking) {
        this.booking = booking;
    }


    /**
     * Gets the cancellation value for this ItineraryShuttleService.
     * 
     * @return cancellation
     */
    public org.tempuri.Cancellation getCancellation() {
        return cancellation;
    }


    /**
     * Sets the cancellation value for this ItineraryShuttleService.
     * 
     * @param cancellation
     */
    public void setCancellation(org.tempuri.Cancellation cancellation) {
        this.cancellation = cancellation;
    }


    /**
     * Gets the chargeAmount value for this ItineraryShuttleService.
     * 
     * @return chargeAmount
     */
    public float getChargeAmount() {
        return chargeAmount;
    }


    /**
     * Sets the chargeAmount value for this ItineraryShuttleService.
     * 
     * @param chargeAmount
     */
    public void setChargeAmount(float chargeAmount) {
        this.chargeAmount = chargeAmount;
    }


    /**
     * Gets the collector value for this ItineraryShuttleService.
     * 
     * @return collector
     */
    public org.tempuri.Agent getCollector() {
        return collector;
    }


    /**
     * Sets the collector value for this ItineraryShuttleService.
     * 
     * @param collector
     */
    public void setCollector(org.tempuri.Agent collector) {
        this.collector = collector;
    }


    /**
     * Gets the commiter value for this ItineraryShuttleService.
     * 
     * @return commiter
     */
    public org.tempuri.Agent getCommiter() {
        return commiter;
    }


    /**
     * Sets the commiter value for this ItineraryShuttleService.
     * 
     * @param commiter
     */
    public void setCommiter(org.tempuri.Agent commiter) {
        this.commiter = commiter;
    }


    /**
     * Gets the confirmation value for this ItineraryShuttleService.
     * 
     * @return confirmation
     */
    public org.tempuri.Confirmation getConfirmation() {
        return confirmation;
    }


    /**
     * Sets the confirmation value for this ItineraryShuttleService.
     * 
     * @param confirmation
     */
    public void setConfirmation(org.tempuri.Confirmation confirmation) {
        this.confirmation = confirmation;
    }


    /**
     * Gets the destination value for this ItineraryShuttleService.
     * 
     * @return destination
     */
    public org.tempuri.BaseDestination getDestination() {
        return destination;
    }


    /**
     * Sets the destination value for this ItineraryShuttleService.
     * 
     * @param destination
     */
    public void setDestination(org.tempuri.BaseDestination destination) {
        this.destination = destination;
    }


    /**
     * Gets the guest value for this ItineraryShuttleService.
     * 
     * @return guest
     */
    public org.tempuri.Person getGuest() {
        return guest;
    }


    /**
     * Sets the guest value for this ItineraryShuttleService.
     * 
     * @param guest
     */
    public void setGuest(org.tempuri.Person guest) {
        this.guest = guest;
    }


    /**
     * Gets the modifyUser value for this ItineraryShuttleService.
     * 
     * @return modifyUser
     */
    public org.tempuri.ItineraryUser getModifyUser() {
        return modifyUser;
    }


    /**
     * Sets the modifyUser value for this ItineraryShuttleService.
     * 
     * @param modifyUser
     */
    public void setModifyUser(org.tempuri.ItineraryUser modifyUser) {
        this.modifyUser = modifyUser;
    }


    /**
     * Gets the notes value for this ItineraryShuttleService.
     * 
     * @return notes
     */
    public java.lang.String getNotes() {
        return notes;
    }


    /**
     * Sets the notes value for this ItineraryShuttleService.
     * 
     * @param notes
     */
    public void setNotes(java.lang.String notes) {
        this.notes = notes;
    }


    /**
     * Gets the notesAccounting value for this ItineraryShuttleService.
     * 
     * @return notesAccounting
     */
    public java.lang.String getNotesAccounting() {
        return notesAccounting;
    }


    /**
     * Sets the notesAccounting value for this ItineraryShuttleService.
     * 
     * @param notesAccounting
     */
    public void setNotesAccounting(java.lang.String notesAccounting) {
        this.notesAccounting = notesAccounting;
    }


    /**
     * Gets the notesProvider value for this ItineraryShuttleService.
     * 
     * @return notesProvider
     */
    public java.lang.String getNotesProvider() {
        return notesProvider;
    }


    /**
     * Sets the notesProvider value for this ItineraryShuttleService.
     * 
     * @param notesProvider
     */
    public void setNotesProvider(java.lang.String notesProvider) {
        this.notesProvider = notesProvider;
    }


    /**
     * Gets the paxes value for this ItineraryShuttleService.
     * 
     * @return paxes
     */
    public org.tempuri.Pax getPaxes() {
        return paxes;
    }


    /**
     * Sets the paxes value for this ItineraryShuttleService.
     * 
     * @param paxes
     */
    public void setPaxes(org.tempuri.Pax paxes) {
        this.paxes = paxes;
    }


    /**
     * Gets the provider value for this ItineraryShuttleService.
     * 
     * @return provider
     */
    public org.tempuri.Provider getProvider() {
        return provider;
    }


    /**
     * Sets the provider value for this ItineraryShuttleService.
     * 
     * @param provider
     */
    public void setProvider(org.tempuri.Provider provider) {
        this.provider = provider;
    }


    /**
     * Gets the shuttle value for this ItineraryShuttleService.
     * 
     * @return shuttle
     */
    public org.tempuri.ItineraryShuttle getShuttle() {
        return shuttle;
    }


    /**
     * Sets the shuttle value for this ItineraryShuttleService.
     * 
     * @param shuttle
     */
    public void setShuttle(org.tempuri.ItineraryShuttle shuttle) {
        this.shuttle = shuttle;
    }


    /**
     * Gets the shuttleDates value for this ItineraryShuttleService.
     * 
     * @return shuttleDates
     */
    public org.tempuri.IntervalDate getShuttleDates() {
        return shuttleDates;
    }


    /**
     * Sets the shuttleDates value for this ItineraryShuttleService.
     * 
     * @param shuttleDates
     */
    public void setShuttleDates(org.tempuri.IntervalDate shuttleDates) {
        this.shuttleDates = shuttleDates;
    }


    /**
     * Gets the tax value for this ItineraryShuttleService.
     * 
     * @return tax
     */
    public org.tempuri.Tax getTax() {
        return tax;
    }


    /**
     * Sets the tax value for this ItineraryShuttleService.
     * 
     * @param tax
     */
    public void setTax(org.tempuri.Tax tax) {
        this.tax = tax;
    }


    /**
     * Gets the arrivalFlight value for this ItineraryShuttleService.
     * 
     * @return arrivalFlight
     */
    public java.lang.String getArrivalFlight() {
        return arrivalFlight;
    }


    /**
     * Sets the arrivalFlight value for this ItineraryShuttleService.
     * 
     * @param arrivalFlight
     */
    public void setArrivalFlight(java.lang.String arrivalFlight) {
        this.arrivalFlight = arrivalFlight;
    }


    /**
     * Gets the arrivalHotel value for this ItineraryShuttleService.
     * 
     * @return arrivalHotel
     */
    public java.lang.String getArrivalHotel() {
        return arrivalHotel;
    }


    /**
     * Sets the arrivalHotel value for this ItineraryShuttleService.
     * 
     * @param arrivalHotel
     */
    public void setArrivalHotel(java.lang.String arrivalHotel) {
        this.arrivalHotel = arrivalHotel;
    }


    /**
     * Gets the count value for this ItineraryShuttleService.
     * 
     * @return count
     */
    public int getCount() {
        return count;
    }


    /**
     * Sets the count value for this ItineraryShuttleService.
     * 
     * @param count
     */
    public void setCount(int count) {
        this.count = count;
    }


    /**
     * Gets the departureFlight value for this ItineraryShuttleService.
     * 
     * @return departureFlight
     */
    public java.lang.String getDepartureFlight() {
        return departureFlight;
    }


    /**
     * Sets the departureFlight value for this ItineraryShuttleService.
     * 
     * @param departureFlight
     */
    public void setDepartureFlight(java.lang.String departureFlight) {
        this.departureFlight = departureFlight;
    }


    /**
     * Gets the departureHotel value for this ItineraryShuttleService.
     * 
     * @return departureHotel
     */
    public java.lang.String getDepartureHotel() {
        return departureHotel;
    }


    /**
     * Sets the departureHotel value for this ItineraryShuttleService.
     * 
     * @param departureHotel
     */
    public void setDepartureHotel(java.lang.String departureHotel) {
        this.departureHotel = departureHotel;
    }


    /**
     * Gets the isPrivate value for this ItineraryShuttleService.
     * 
     * @return isPrivate
     */
    public boolean isIsPrivate() {
        return isPrivate;
    }


    /**
     * Sets the isPrivate value for this ItineraryShuttleService.
     * 
     * @param isPrivate
     */
    public void setIsPrivate(boolean isPrivate) {
        this.isPrivate = isPrivate;
    }


    /**
     * Gets the number value for this ItineraryShuttleService.
     * 
     * @return number
     */
    public int getNumber() {
        return number;
    }


    /**
     * Sets the number value for this ItineraryShuttleService.
     * 
     * @param number
     */
    public void setNumber(int number) {
        this.number = number;
    }


    /**
     * Gets the reservationId value for this ItineraryShuttleService.
     * 
     * @return reservationId
     */
    public java.lang.String getReservationId() {
        return reservationId;
    }


    /**
     * Sets the reservationId value for this ItineraryShuttleService.
     * 
     * @param reservationId
     */
    public void setReservationId(java.lang.String reservationId) {
        this.reservationId = reservationId;
    }


    /**
     * Gets the saleDate value for this ItineraryShuttleService.
     * 
     * @return saleDate
     */
    public java.util.Calendar getSaleDate() {
        return saleDate;
    }


    /**
     * Sets the saleDate value for this ItineraryShuttleService.
     * 
     * @param saleDate
     */
    public void setSaleDate(java.util.Calendar saleDate) {
        this.saleDate = saleDate;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ItineraryShuttleService)) return false;
        ItineraryShuttleService other = (ItineraryShuttleService) obj;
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
            ((this.airport==null && other.getAirport()==null) || 
             (this.airport!=null &&
              this.airport.equals(other.getAirport()))) &&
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
            ((this.destination==null && other.getDestination()==null) || 
             (this.destination!=null &&
              this.destination.equals(other.getDestination()))) &&
            ((this.guest==null && other.getGuest()==null) || 
             (this.guest!=null &&
              this.guest.equals(other.getGuest()))) &&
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
            ((this.paxes==null && other.getPaxes()==null) || 
             (this.paxes!=null &&
              this.paxes.equals(other.getPaxes()))) &&
            ((this.provider==null && other.getProvider()==null) || 
             (this.provider!=null &&
              this.provider.equals(other.getProvider()))) &&
            ((this.shuttle==null && other.getShuttle()==null) || 
             (this.shuttle!=null &&
              this.shuttle.equals(other.getShuttle()))) &&
            ((this.shuttleDates==null && other.getShuttleDates()==null) || 
             (this.shuttleDates!=null &&
              this.shuttleDates.equals(other.getShuttleDates()))) &&
            ((this.tax==null && other.getTax()==null) || 
             (this.tax!=null &&
              this.tax.equals(other.getTax()))) &&
            ((this.arrivalFlight==null && other.getArrivalFlight()==null) || 
             (this.arrivalFlight!=null &&
              this.arrivalFlight.equals(other.getArrivalFlight()))) &&
            ((this.arrivalHotel==null && other.getArrivalHotel()==null) || 
             (this.arrivalHotel!=null &&
              this.arrivalHotel.equals(other.getArrivalHotel()))) &&
            this.count == other.getCount() &&
            ((this.departureFlight==null && other.getDepartureFlight()==null) || 
             (this.departureFlight!=null &&
              this.departureFlight.equals(other.getDepartureFlight()))) &&
            ((this.departureHotel==null && other.getDepartureHotel()==null) || 
             (this.departureHotel!=null &&
              this.departureHotel.equals(other.getDepartureHotel()))) &&
            this.isPrivate == other.isIsPrivate() &&
            this.number == other.getNumber() &&
            ((this.reservationId==null && other.getReservationId()==null) || 
             (this.reservationId!=null &&
              this.reservationId.equals(other.getReservationId()))) &&
            ((this.saleDate==null && other.getSaleDate()==null) || 
             (this.saleDate!=null &&
              this.saleDate.equals(other.getSaleDate())));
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
        if (getAirport() != null) {
            _hashCode += getAirport().hashCode();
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
        if (getDestination() != null) {
            _hashCode += getDestination().hashCode();
        }
        if (getGuest() != null) {
            _hashCode += getGuest().hashCode();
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
        if (getPaxes() != null) {
            _hashCode += getPaxes().hashCode();
        }
        if (getProvider() != null) {
            _hashCode += getProvider().hashCode();
        }
        if (getShuttle() != null) {
            _hashCode += getShuttle().hashCode();
        }
        if (getShuttleDates() != null) {
            _hashCode += getShuttleDates().hashCode();
        }
        if (getTax() != null) {
            _hashCode += getTax().hashCode();
        }
        if (getArrivalFlight() != null) {
            _hashCode += getArrivalFlight().hashCode();
        }
        if (getArrivalHotel() != null) {
            _hashCode += getArrivalHotel().hashCode();
        }
        _hashCode += getCount();
        if (getDepartureFlight() != null) {
            _hashCode += getDepartureFlight().hashCode();
        }
        if (getDepartureHotel() != null) {
            _hashCode += getDepartureHotel().hashCode();
        }
        _hashCode += (isIsPrivate() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += getNumber();
        if (getReservationId() != null) {
            _hashCode += getReservationId().hashCode();
        }
        if (getSaleDate() != null) {
            _hashCode += getSaleDate().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(ItineraryShuttleService.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ItineraryShuttleService"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("arrivalFlight");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ArrivalFlight"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("arrivalHotel");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ArrivalHotel"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("count");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Count"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("departureFlight");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DepartureFlight"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("departureHotel");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DepartureHotel"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("isPrivate");
        attrField.setXmlName(new javax.xml.namespace.QName("", "IsPrivate"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("number");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Number"));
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
        elemField.setFieldName("airport");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Airport"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Airport"));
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
        elemField.setFieldName("destination");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Destination"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "BaseDestination"));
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
        elemField.setFieldName("shuttle");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Shuttle"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ItineraryShuttle"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("shuttleDates");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ShuttleDates"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "IntervalDate"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("tax");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Tax"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Tax"));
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
