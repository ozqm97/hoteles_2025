/**
 * ItineraryGenericService.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class ItineraryGenericService  extends org.tempuri.BaseCatalogClass  implements java.io.Serializable {
    private org.tempuri.ItineraryUser addUser;

    private org.tempuri.Agent agent;

    private org.tempuri.BookingItineraryStatus booking;

    private org.tempuri.Cancellation cancellation;

    private float chargeAmount;

    private org.tempuri.Agent collector;

    private float commissionAgentAmount;

    private float commissionAgentPercent;

    private org.tempuri.Agent commiter;

    private org.tempuri.Confirmation confirmation;

    private float creditCardAmount;

    private org.tempuri.ItineraryGuest guest;

    private org.tempuri.Itinerary itinerary;

    private org.tempuri.ItineraryUser modifyUser;

    private java.lang.String notes;

    private java.lang.String notesAccounting;

    private java.lang.String notesProvider;

    private float paidProviderAmount;

    private org.tempuri.Pax paxes;

    private org.tempuri.Provider provider;

    private float providerAmount;

    private float providerTaxPercent;

    private float receivableAmount;

    private float receivableProviderAmount;

    private org.tempuri.Tax tax;

    private float totalAmount;

    private float totalRate;

    private int count;  // attribute

    private int number;  // attribute

    private int reservationId;  // attribute

    private java.util.Calendar saleDate;  // attribute

    public ItineraryGenericService() {
    }

    public ItineraryGenericService(
           java.lang.String id,
           java.lang.String name,
           java.lang.String description,
           int count,
           int number,
           int reservationId,
           java.util.Calendar saleDate,
           org.tempuri.ItineraryUser addUser,
           org.tempuri.Agent agent,
           org.tempuri.BookingItineraryStatus booking,
           org.tempuri.Cancellation cancellation,
           float chargeAmount,
           org.tempuri.Agent collector,
           float commissionAgentAmount,
           float commissionAgentPercent,
           org.tempuri.Agent commiter,
           org.tempuri.Confirmation confirmation,
           float creditCardAmount,
           org.tempuri.ItineraryGuest guest,
           org.tempuri.Itinerary itinerary,
           org.tempuri.ItineraryUser modifyUser,
           java.lang.String notes,
           java.lang.String notesAccounting,
           java.lang.String notesProvider,
           float paidProviderAmount,
           org.tempuri.Pax paxes,
           org.tempuri.Provider provider,
           float providerAmount,
           float providerTaxPercent,
           float receivableAmount,
           float receivableProviderAmount,
           org.tempuri.Tax tax,
           float totalAmount,
           float totalRate) {
        super(
            id,
            name,
            description);
        this.count = count;
        this.number = number;
        this.reservationId = reservationId;
        this.saleDate = saleDate;
        this.addUser = addUser;
        this.agent = agent;
        this.booking = booking;
        this.cancellation = cancellation;
        this.chargeAmount = chargeAmount;
        this.collector = collector;
        this.commissionAgentAmount = commissionAgentAmount;
        this.commissionAgentPercent = commissionAgentPercent;
        this.commiter = commiter;
        this.confirmation = confirmation;
        this.creditCardAmount = creditCardAmount;
        this.guest = guest;
        this.itinerary = itinerary;
        this.modifyUser = modifyUser;
        this.notes = notes;
        this.notesAccounting = notesAccounting;
        this.notesProvider = notesProvider;
        this.paidProviderAmount = paidProviderAmount;
        this.paxes = paxes;
        this.provider = provider;
        this.providerAmount = providerAmount;
        this.providerTaxPercent = providerTaxPercent;
        this.receivableAmount = receivableAmount;
        this.receivableProviderAmount = receivableProviderAmount;
        this.tax = tax;
        this.totalAmount = totalAmount;
        this.totalRate = totalRate;
    }


    /**
     * Gets the addUser value for this ItineraryGenericService.
     * 
     * @return addUser
     */
    public org.tempuri.ItineraryUser getAddUser() {
        return addUser;
    }


    /**
     * Sets the addUser value for this ItineraryGenericService.
     * 
     * @param addUser
     */
    public void setAddUser(org.tempuri.ItineraryUser addUser) {
        this.addUser = addUser;
    }


    /**
     * Gets the agent value for this ItineraryGenericService.
     * 
     * @return agent
     */
    public org.tempuri.Agent getAgent() {
        return agent;
    }


    /**
     * Sets the agent value for this ItineraryGenericService.
     * 
     * @param agent
     */
    public void setAgent(org.tempuri.Agent agent) {
        this.agent = agent;
    }


    /**
     * Gets the booking value for this ItineraryGenericService.
     * 
     * @return booking
     */
    public org.tempuri.BookingItineraryStatus getBooking() {
        return booking;
    }


    /**
     * Sets the booking value for this ItineraryGenericService.
     * 
     * @param booking
     */
    public void setBooking(org.tempuri.BookingItineraryStatus booking) {
        this.booking = booking;
    }


    /**
     * Gets the cancellation value for this ItineraryGenericService.
     * 
     * @return cancellation
     */
    public org.tempuri.Cancellation getCancellation() {
        return cancellation;
    }


    /**
     * Sets the cancellation value for this ItineraryGenericService.
     * 
     * @param cancellation
     */
    public void setCancellation(org.tempuri.Cancellation cancellation) {
        this.cancellation = cancellation;
    }


    /**
     * Gets the chargeAmount value for this ItineraryGenericService.
     * 
     * @return chargeAmount
     */
    public float getChargeAmount() {
        return chargeAmount;
    }


    /**
     * Sets the chargeAmount value for this ItineraryGenericService.
     * 
     * @param chargeAmount
     */
    public void setChargeAmount(float chargeAmount) {
        this.chargeAmount = chargeAmount;
    }


    /**
     * Gets the collector value for this ItineraryGenericService.
     * 
     * @return collector
     */
    public org.tempuri.Agent getCollector() {
        return collector;
    }


    /**
     * Sets the collector value for this ItineraryGenericService.
     * 
     * @param collector
     */
    public void setCollector(org.tempuri.Agent collector) {
        this.collector = collector;
    }


    /**
     * Gets the commissionAgentAmount value for this ItineraryGenericService.
     * 
     * @return commissionAgentAmount
     */
    public float getCommissionAgentAmount() {
        return commissionAgentAmount;
    }


    /**
     * Sets the commissionAgentAmount value for this ItineraryGenericService.
     * 
     * @param commissionAgentAmount
     */
    public void setCommissionAgentAmount(float commissionAgentAmount) {
        this.commissionAgentAmount = commissionAgentAmount;
    }


    /**
     * Gets the commissionAgentPercent value for this ItineraryGenericService.
     * 
     * @return commissionAgentPercent
     */
    public float getCommissionAgentPercent() {
        return commissionAgentPercent;
    }


    /**
     * Sets the commissionAgentPercent value for this ItineraryGenericService.
     * 
     * @param commissionAgentPercent
     */
    public void setCommissionAgentPercent(float commissionAgentPercent) {
        this.commissionAgentPercent = commissionAgentPercent;
    }


    /**
     * Gets the commiter value for this ItineraryGenericService.
     * 
     * @return commiter
     */
    public org.tempuri.Agent getCommiter() {
        return commiter;
    }


    /**
     * Sets the commiter value for this ItineraryGenericService.
     * 
     * @param commiter
     */
    public void setCommiter(org.tempuri.Agent commiter) {
        this.commiter = commiter;
    }


    /**
     * Gets the confirmation value for this ItineraryGenericService.
     * 
     * @return confirmation
     */
    public org.tempuri.Confirmation getConfirmation() {
        return confirmation;
    }


    /**
     * Sets the confirmation value for this ItineraryGenericService.
     * 
     * @param confirmation
     */
    public void setConfirmation(org.tempuri.Confirmation confirmation) {
        this.confirmation = confirmation;
    }


    /**
     * Gets the creditCardAmount value for this ItineraryGenericService.
     * 
     * @return creditCardAmount
     */
    public float getCreditCardAmount() {
        return creditCardAmount;
    }


    /**
     * Sets the creditCardAmount value for this ItineraryGenericService.
     * 
     * @param creditCardAmount
     */
    public void setCreditCardAmount(float creditCardAmount) {
        this.creditCardAmount = creditCardAmount;
    }


    /**
     * Gets the guest value for this ItineraryGenericService.
     * 
     * @return guest
     */
    public org.tempuri.ItineraryGuest getGuest() {
        return guest;
    }


    /**
     * Sets the guest value for this ItineraryGenericService.
     * 
     * @param guest
     */
    public void setGuest(org.tempuri.ItineraryGuest guest) {
        this.guest = guest;
    }


    /**
     * Gets the itinerary value for this ItineraryGenericService.
     * 
     * @return itinerary
     */
    public org.tempuri.Itinerary getItinerary() {
        return itinerary;
    }


    /**
     * Sets the itinerary value for this ItineraryGenericService.
     * 
     * @param itinerary
     */
    public void setItinerary(org.tempuri.Itinerary itinerary) {
        this.itinerary = itinerary;
    }


    /**
     * Gets the modifyUser value for this ItineraryGenericService.
     * 
     * @return modifyUser
     */
    public org.tempuri.ItineraryUser getModifyUser() {
        return modifyUser;
    }


    /**
     * Sets the modifyUser value for this ItineraryGenericService.
     * 
     * @param modifyUser
     */
    public void setModifyUser(org.tempuri.ItineraryUser modifyUser) {
        this.modifyUser = modifyUser;
    }


    /**
     * Gets the notes value for this ItineraryGenericService.
     * 
     * @return notes
     */
    public java.lang.String getNotes() {
        return notes;
    }


    /**
     * Sets the notes value for this ItineraryGenericService.
     * 
     * @param notes
     */
    public void setNotes(java.lang.String notes) {
        this.notes = notes;
    }


    /**
     * Gets the notesAccounting value for this ItineraryGenericService.
     * 
     * @return notesAccounting
     */
    public java.lang.String getNotesAccounting() {
        return notesAccounting;
    }


    /**
     * Sets the notesAccounting value for this ItineraryGenericService.
     * 
     * @param notesAccounting
     */
    public void setNotesAccounting(java.lang.String notesAccounting) {
        this.notesAccounting = notesAccounting;
    }


    /**
     * Gets the notesProvider value for this ItineraryGenericService.
     * 
     * @return notesProvider
     */
    public java.lang.String getNotesProvider() {
        return notesProvider;
    }


    /**
     * Sets the notesProvider value for this ItineraryGenericService.
     * 
     * @param notesProvider
     */
    public void setNotesProvider(java.lang.String notesProvider) {
        this.notesProvider = notesProvider;
    }


    /**
     * Gets the paidProviderAmount value for this ItineraryGenericService.
     * 
     * @return paidProviderAmount
     */
    public float getPaidProviderAmount() {
        return paidProviderAmount;
    }


    /**
     * Sets the paidProviderAmount value for this ItineraryGenericService.
     * 
     * @param paidProviderAmount
     */
    public void setPaidProviderAmount(float paidProviderAmount) {
        this.paidProviderAmount = paidProviderAmount;
    }


    /**
     * Gets the paxes value for this ItineraryGenericService.
     * 
     * @return paxes
     */
    public org.tempuri.Pax getPaxes() {
        return paxes;
    }


    /**
     * Sets the paxes value for this ItineraryGenericService.
     * 
     * @param paxes
     */
    public void setPaxes(org.tempuri.Pax paxes) {
        this.paxes = paxes;
    }


    /**
     * Gets the provider value for this ItineraryGenericService.
     * 
     * @return provider
     */
    public org.tempuri.Provider getProvider() {
        return provider;
    }


    /**
     * Sets the provider value for this ItineraryGenericService.
     * 
     * @param provider
     */
    public void setProvider(org.tempuri.Provider provider) {
        this.provider = provider;
    }


    /**
     * Gets the providerAmount value for this ItineraryGenericService.
     * 
     * @return providerAmount
     */
    public float getProviderAmount() {
        return providerAmount;
    }


    /**
     * Sets the providerAmount value for this ItineraryGenericService.
     * 
     * @param providerAmount
     */
    public void setProviderAmount(float providerAmount) {
        this.providerAmount = providerAmount;
    }


    /**
     * Gets the providerTaxPercent value for this ItineraryGenericService.
     * 
     * @return providerTaxPercent
     */
    public float getProviderTaxPercent() {
        return providerTaxPercent;
    }


    /**
     * Sets the providerTaxPercent value for this ItineraryGenericService.
     * 
     * @param providerTaxPercent
     */
    public void setProviderTaxPercent(float providerTaxPercent) {
        this.providerTaxPercent = providerTaxPercent;
    }


    /**
     * Gets the receivableAmount value for this ItineraryGenericService.
     * 
     * @return receivableAmount
     */
    public float getReceivableAmount() {
        return receivableAmount;
    }


    /**
     * Sets the receivableAmount value for this ItineraryGenericService.
     * 
     * @param receivableAmount
     */
    public void setReceivableAmount(float receivableAmount) {
        this.receivableAmount = receivableAmount;
    }


    /**
     * Gets the receivableProviderAmount value for this ItineraryGenericService.
     * 
     * @return receivableProviderAmount
     */
    public float getReceivableProviderAmount() {
        return receivableProviderAmount;
    }


    /**
     * Sets the receivableProviderAmount value for this ItineraryGenericService.
     * 
     * @param receivableProviderAmount
     */
    public void setReceivableProviderAmount(float receivableProviderAmount) {
        this.receivableProviderAmount = receivableProviderAmount;
    }


    /**
     * Gets the tax value for this ItineraryGenericService.
     * 
     * @return tax
     */
    public org.tempuri.Tax getTax() {
        return tax;
    }


    /**
     * Sets the tax value for this ItineraryGenericService.
     * 
     * @param tax
     */
    public void setTax(org.tempuri.Tax tax) {
        this.tax = tax;
    }


    /**
     * Gets the totalAmount value for this ItineraryGenericService.
     * 
     * @return totalAmount
     */
    public float getTotalAmount() {
        return totalAmount;
    }


    /**
     * Sets the totalAmount value for this ItineraryGenericService.
     * 
     * @param totalAmount
     */
    public void setTotalAmount(float totalAmount) {
        this.totalAmount = totalAmount;
    }


    /**
     * Gets the totalRate value for this ItineraryGenericService.
     * 
     * @return totalRate
     */
    public float getTotalRate() {
        return totalRate;
    }


    /**
     * Sets the totalRate value for this ItineraryGenericService.
     * 
     * @param totalRate
     */
    public void setTotalRate(float totalRate) {
        this.totalRate = totalRate;
    }


    /**
     * Gets the count value for this ItineraryGenericService.
     * 
     * @return count
     */
    public int getCount() {
        return count;
    }


    /**
     * Sets the count value for this ItineraryGenericService.
     * 
     * @param count
     */
    public void setCount(int count) {
        this.count = count;
    }


    /**
     * Gets the number value for this ItineraryGenericService.
     * 
     * @return number
     */
    public int getNumber() {
        return number;
    }


    /**
     * Sets the number value for this ItineraryGenericService.
     * 
     * @param number
     */
    public void setNumber(int number) {
        this.number = number;
    }


    /**
     * Gets the reservationId value for this ItineraryGenericService.
     * 
     * @return reservationId
     */
    public int getReservationId() {
        return reservationId;
    }


    /**
     * Sets the reservationId value for this ItineraryGenericService.
     * 
     * @param reservationId
     */
    public void setReservationId(int reservationId) {
        this.reservationId = reservationId;
    }


    /**
     * Gets the saleDate value for this ItineraryGenericService.
     * 
     * @return saleDate
     */
    public java.util.Calendar getSaleDate() {
        return saleDate;
    }


    /**
     * Sets the saleDate value for this ItineraryGenericService.
     * 
     * @param saleDate
     */
    public void setSaleDate(java.util.Calendar saleDate) {
        this.saleDate = saleDate;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ItineraryGenericService)) return false;
        ItineraryGenericService other = (ItineraryGenericService) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.addUser==null && other.getAddUser()==null) || 
             (this.addUser!=null &&
              this.addUser.equals(other.getAddUser()))) &&
            ((this.agent==null && other.getAgent()==null) || 
             (this.agent!=null &&
              this.agent.equals(other.getAgent()))) &&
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
            this.commissionAgentAmount == other.getCommissionAgentAmount() &&
            this.commissionAgentPercent == other.getCommissionAgentPercent() &&
            ((this.commiter==null && other.getCommiter()==null) || 
             (this.commiter!=null &&
              this.commiter.equals(other.getCommiter()))) &&
            ((this.confirmation==null && other.getConfirmation()==null) || 
             (this.confirmation!=null &&
              this.confirmation.equals(other.getConfirmation()))) &&
            this.creditCardAmount == other.getCreditCardAmount() &&
            ((this.guest==null && other.getGuest()==null) || 
             (this.guest!=null &&
              this.guest.equals(other.getGuest()))) &&
            ((this.itinerary==null && other.getItinerary()==null) || 
             (this.itinerary!=null &&
              this.itinerary.equals(other.getItinerary()))) &&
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
            this.paidProviderAmount == other.getPaidProviderAmount() &&
            ((this.paxes==null && other.getPaxes()==null) || 
             (this.paxes!=null &&
              this.paxes.equals(other.getPaxes()))) &&
            ((this.provider==null && other.getProvider()==null) || 
             (this.provider!=null &&
              this.provider.equals(other.getProvider()))) &&
            this.providerAmount == other.getProviderAmount() &&
            this.providerTaxPercent == other.getProviderTaxPercent() &&
            this.receivableAmount == other.getReceivableAmount() &&
            this.receivableProviderAmount == other.getReceivableProviderAmount() &&
            ((this.tax==null && other.getTax()==null) || 
             (this.tax!=null &&
              this.tax.equals(other.getTax()))) &&
            this.totalAmount == other.getTotalAmount() &&
            this.totalRate == other.getTotalRate() &&
            this.count == other.getCount() &&
            this.number == other.getNumber() &&
            this.reservationId == other.getReservationId() &&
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
        int _hashCode = super.hashCode();
        if (getAddUser() != null) {
            _hashCode += getAddUser().hashCode();
        }
        if (getAgent() != null) {
            _hashCode += getAgent().hashCode();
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
        _hashCode += new Float(getCommissionAgentAmount()).hashCode();
        _hashCode += new Float(getCommissionAgentPercent()).hashCode();
        if (getCommiter() != null) {
            _hashCode += getCommiter().hashCode();
        }
        if (getConfirmation() != null) {
            _hashCode += getConfirmation().hashCode();
        }
        _hashCode += new Float(getCreditCardAmount()).hashCode();
        if (getGuest() != null) {
            _hashCode += getGuest().hashCode();
        }
        if (getItinerary() != null) {
            _hashCode += getItinerary().hashCode();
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
        _hashCode += new Float(getPaidProviderAmount()).hashCode();
        if (getPaxes() != null) {
            _hashCode += getPaxes().hashCode();
        }
        if (getProvider() != null) {
            _hashCode += getProvider().hashCode();
        }
        _hashCode += new Float(getProviderAmount()).hashCode();
        _hashCode += new Float(getProviderTaxPercent()).hashCode();
        _hashCode += new Float(getReceivableAmount()).hashCode();
        _hashCode += new Float(getReceivableProviderAmount()).hashCode();
        if (getTax() != null) {
            _hashCode += getTax().hashCode();
        }
        _hashCode += new Float(getTotalAmount()).hashCode();
        _hashCode += new Float(getTotalRate()).hashCode();
        _hashCode += getCount();
        _hashCode += getNumber();
        _hashCode += getReservationId();
        if (getSaleDate() != null) {
            _hashCode += getSaleDate().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(ItineraryGenericService.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ItineraryGenericService"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("count");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Count"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("number");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Number"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("reservationId");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ReservationId"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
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
        elemField.setFieldName("agent");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Agent"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Agent"));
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
        elemField.setFieldName("commissionAgentAmount");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CommissionAgentAmount"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("commissionAgentPercent");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CommissionAgentPercent"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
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
        elemField.setFieldName("creditCardAmount");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CreditCardAmount"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("guest");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Guest"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ItineraryGuest"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("itinerary");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Itinerary"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Itinerary"));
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
        elemField.setFieldName("paidProviderAmount");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "PaidProviderAmount"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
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
        elemField.setFieldName("providerAmount");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ProviderAmount"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("providerTaxPercent");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ProviderTaxPercent"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("receivableAmount");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ReceivableAmount"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("receivableProviderAmount");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ReceivableProviderAmount"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("tax");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Tax"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Tax"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("totalAmount");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "TotalAmount"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("totalRate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "TotalRate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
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
