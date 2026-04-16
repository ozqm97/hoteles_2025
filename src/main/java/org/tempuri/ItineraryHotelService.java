/**
 * ItineraryHotelService.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class ItineraryHotelService  implements java.io.Serializable {
    private org.tempuri.ItineraryUser addUser;

    private org.tempuri.ItineraryAgents agents;

    private org.tempuri.BookingItineraryStatus booking;

    private org.tempuri.Cancellation cancellation;

    private float chargeAmount;

    private org.tempuri.Agent collector;

    private org.tempuri.Agent commiter;

    private org.tempuri.Confirmation confirmation;

    private java.lang.String contractNotificationType;

    private org.tempuri.Country country;

    private org.tempuri.IntervalDate dateCheck;

    private org.tempuri.Person guest;

    private org.tempuri.ItineraryHotel hotel;

    private org.tempuri.ItineraryUser modifyUser;

    private org.tempuri.NightlyRate[] nights;

    private org.tempuri.ItineraryNotes notes;

    private java.lang.String notesAccounting;

    private java.lang.String notesProvider;

    private org.tempuri.Pax paxes;

    private org.tempuri.Promotion[] promotions;

    private org.tempuri.Provider provider;

    private org.tempuri.Type providerPaymentType;

    private org.tempuri.Tax tax;

    private int count;  // attribute

    private java.lang.String couponId;  // attribute

    private boolean isPackage;  // attribute

    private int number;  // attribute

    private java.lang.String reservationId;  // attribute

    private java.util.Calendar saleDate;  // attribute

    private int totalNights;  // attribute

    private java.lang.String virtualCreditCard;  // attribute

    public ItineraryHotelService() {
    }

    public ItineraryHotelService(
           org.tempuri.ItineraryUser addUser,
           org.tempuri.ItineraryAgents agents,
           org.tempuri.BookingItineraryStatus booking,
           org.tempuri.Cancellation cancellation,
           float chargeAmount,
           org.tempuri.Agent collector,
           org.tempuri.Agent commiter,
           org.tempuri.Confirmation confirmation,
           java.lang.String contractNotificationType,
           org.tempuri.Country country,
           org.tempuri.IntervalDate dateCheck,
           org.tempuri.Person guest,
           org.tempuri.ItineraryHotel hotel,
           org.tempuri.ItineraryUser modifyUser,
           org.tempuri.NightlyRate[] nights,
           org.tempuri.ItineraryNotes notes,
           java.lang.String notesAccounting,
           java.lang.String notesProvider,
           org.tempuri.Pax paxes,
           org.tempuri.Promotion[] promotions,
           org.tempuri.Provider provider,
           org.tempuri.Type providerPaymentType,
           org.tempuri.Tax tax,
           int count,
           java.lang.String couponId,
           boolean isPackage,
           int number,
           java.lang.String reservationId,
           java.util.Calendar saleDate,
           int totalNights,
           java.lang.String virtualCreditCard) {
           this.addUser = addUser;
           this.agents = agents;
           this.booking = booking;
           this.cancellation = cancellation;
           this.chargeAmount = chargeAmount;
           this.collector = collector;
           this.commiter = commiter;
           this.confirmation = confirmation;
           this.contractNotificationType = contractNotificationType;
           this.country = country;
           this.dateCheck = dateCheck;
           this.guest = guest;
           this.hotel = hotel;
           this.modifyUser = modifyUser;
           this.nights = nights;
           this.notes = notes;
           this.notesAccounting = notesAccounting;
           this.notesProvider = notesProvider;
           this.paxes = paxes;
           this.promotions = promotions;
           this.provider = provider;
           this.providerPaymentType = providerPaymentType;
           this.tax = tax;
           this.count = count;
           this.couponId = couponId;
           this.isPackage = isPackage;
           this.number = number;
           this.reservationId = reservationId;
           this.saleDate = saleDate;
           this.totalNights = totalNights;
           this.virtualCreditCard = virtualCreditCard;
    }


    /**
     * Gets the addUser value for this ItineraryHotelService.
     * 
     * @return addUser
     */
    public org.tempuri.ItineraryUser getAddUser() {
        return addUser;
    }


    /**
     * Sets the addUser value for this ItineraryHotelService.
     * 
     * @param addUser
     */
    public void setAddUser(org.tempuri.ItineraryUser addUser) {
        this.addUser = addUser;
    }


    /**
     * Gets the agents value for this ItineraryHotelService.
     * 
     * @return agents
     */
    public org.tempuri.ItineraryAgents getAgents() {
        return agents;
    }


    /**
     * Sets the agents value for this ItineraryHotelService.
     * 
     * @param agents
     */
    public void setAgents(org.tempuri.ItineraryAgents agents) {
        this.agents = agents;
    }


    /**
     * Gets the booking value for this ItineraryHotelService.
     * 
     * @return booking
     */
    public org.tempuri.BookingItineraryStatus getBooking() {
        return booking;
    }


    /**
     * Sets the booking value for this ItineraryHotelService.
     * 
     * @param booking
     */
    public void setBooking(org.tempuri.BookingItineraryStatus booking) {
        this.booking = booking;
    }


    /**
     * Gets the cancellation value for this ItineraryHotelService.
     * 
     * @return cancellation
     */
    public org.tempuri.Cancellation getCancellation() {
        return cancellation;
    }


    /**
     * Sets the cancellation value for this ItineraryHotelService.
     * 
     * @param cancellation
     */
    public void setCancellation(org.tempuri.Cancellation cancellation) {
        this.cancellation = cancellation;
    }


    /**
     * Gets the chargeAmount value for this ItineraryHotelService.
     * 
     * @return chargeAmount
     */
    public float getChargeAmount() {
        return chargeAmount;
    }


    /**
     * Sets the chargeAmount value for this ItineraryHotelService.
     * 
     * @param chargeAmount
     */
    public void setChargeAmount(float chargeAmount) {
        this.chargeAmount = chargeAmount;
    }


    /**
     * Gets the collector value for this ItineraryHotelService.
     * 
     * @return collector
     */
    public org.tempuri.Agent getCollector() {
        return collector;
    }


    /**
     * Sets the collector value for this ItineraryHotelService.
     * 
     * @param collector
     */
    public void setCollector(org.tempuri.Agent collector) {
        this.collector = collector;
    }


    /**
     * Gets the commiter value for this ItineraryHotelService.
     * 
     * @return commiter
     */
    public org.tempuri.Agent getCommiter() {
        return commiter;
    }


    /**
     * Sets the commiter value for this ItineraryHotelService.
     * 
     * @param commiter
     */
    public void setCommiter(org.tempuri.Agent commiter) {
        this.commiter = commiter;
    }


    /**
     * Gets the confirmation value for this ItineraryHotelService.
     * 
     * @return confirmation
     */
    public org.tempuri.Confirmation getConfirmation() {
        return confirmation;
    }


    /**
     * Sets the confirmation value for this ItineraryHotelService.
     * 
     * @param confirmation
     */
    public void setConfirmation(org.tempuri.Confirmation confirmation) {
        this.confirmation = confirmation;
    }


    /**
     * Gets the contractNotificationType value for this ItineraryHotelService.
     * 
     * @return contractNotificationType
     */
    public java.lang.String getContractNotificationType() {
        return contractNotificationType;
    }


    /**
     * Sets the contractNotificationType value for this ItineraryHotelService.
     * 
     * @param contractNotificationType
     */
    public void setContractNotificationType(java.lang.String contractNotificationType) {
        this.contractNotificationType = contractNotificationType;
    }


    /**
     * Gets the country value for this ItineraryHotelService.
     * 
     * @return country
     */
    public org.tempuri.Country getCountry() {
        return country;
    }


    /**
     * Sets the country value for this ItineraryHotelService.
     * 
     * @param country
     */
    public void setCountry(org.tempuri.Country country) {
        this.country = country;
    }


    /**
     * Gets the dateCheck value for this ItineraryHotelService.
     * 
     * @return dateCheck
     */
    public org.tempuri.IntervalDate getDateCheck() {
        return dateCheck;
    }


    /**
     * Sets the dateCheck value for this ItineraryHotelService.
     * 
     * @param dateCheck
     */
    public void setDateCheck(org.tempuri.IntervalDate dateCheck) {
        this.dateCheck = dateCheck;
    }


    /**
     * Gets the guest value for this ItineraryHotelService.
     * 
     * @return guest
     */
    public org.tempuri.Person getGuest() {
        return guest;
    }


    /**
     * Sets the guest value for this ItineraryHotelService.
     * 
     * @param guest
     */
    public void setGuest(org.tempuri.Person guest) {
        this.guest = guest;
    }


    /**
     * Gets the hotel value for this ItineraryHotelService.
     * 
     * @return hotel
     */
    public org.tempuri.ItineraryHotel getHotel() {
        return hotel;
    }


    /**
     * Sets the hotel value for this ItineraryHotelService.
     * 
     * @param hotel
     */
    public void setHotel(org.tempuri.ItineraryHotel hotel) {
        this.hotel = hotel;
    }


    /**
     * Gets the modifyUser value for this ItineraryHotelService.
     * 
     * @return modifyUser
     */
    public org.tempuri.ItineraryUser getModifyUser() {
        return modifyUser;
    }


    /**
     * Sets the modifyUser value for this ItineraryHotelService.
     * 
     * @param modifyUser
     */
    public void setModifyUser(org.tempuri.ItineraryUser modifyUser) {
        this.modifyUser = modifyUser;
    }


    /**
     * Gets the nights value for this ItineraryHotelService.
     * 
     * @return nights
     */
    public org.tempuri.NightlyRate[] getNights() {
        return nights;
    }


    /**
     * Sets the nights value for this ItineraryHotelService.
     * 
     * @param nights
     */
    public void setNights(org.tempuri.NightlyRate[] nights) {
        this.nights = nights;
    }


    /**
     * Gets the notes value for this ItineraryHotelService.
     * 
     * @return notes
     */
    public org.tempuri.ItineraryNotes getNotes() {
        return notes;
    }


    /**
     * Sets the notes value for this ItineraryHotelService.
     * 
     * @param notes
     */
    public void setNotes(org.tempuri.ItineraryNotes notes) {
        this.notes = notes;
    }


    /**
     * Gets the notesAccounting value for this ItineraryHotelService.
     * 
     * @return notesAccounting
     */
    public java.lang.String getNotesAccounting() {
        return notesAccounting;
    }


    /**
     * Sets the notesAccounting value for this ItineraryHotelService.
     * 
     * @param notesAccounting
     */
    public void setNotesAccounting(java.lang.String notesAccounting) {
        this.notesAccounting = notesAccounting;
    }


    /**
     * Gets the notesProvider value for this ItineraryHotelService.
     * 
     * @return notesProvider
     */
    public java.lang.String getNotesProvider() {
        return notesProvider;
    }


    /**
     * Sets the notesProvider value for this ItineraryHotelService.
     * 
     * @param notesProvider
     */
    public void setNotesProvider(java.lang.String notesProvider) {
        this.notesProvider = notesProvider;
    }


    /**
     * Gets the paxes value for this ItineraryHotelService.
     * 
     * @return paxes
     */
    public org.tempuri.Pax getPaxes() {
        return paxes;
    }


    /**
     * Sets the paxes value for this ItineraryHotelService.
     * 
     * @param paxes
     */
    public void setPaxes(org.tempuri.Pax paxes) {
        this.paxes = paxes;
    }


    /**
     * Gets the promotions value for this ItineraryHotelService.
     * 
     * @return promotions
     */
    public org.tempuri.Promotion[] getPromotions() {
        return promotions;
    }


    /**
     * Sets the promotions value for this ItineraryHotelService.
     * 
     * @param promotions
     */
    public void setPromotions(org.tempuri.Promotion[] promotions) {
        this.promotions = promotions;
    }

    public org.tempuri.Promotion getPromotions(int i) {
        return this.promotions[i];
    }

    public void setPromotions(int i, org.tempuri.Promotion _value) {
        this.promotions[i] = _value;
    }


    /**
     * Gets the provider value for this ItineraryHotelService.
     * 
     * @return provider
     */
    public org.tempuri.Provider getProvider() {
        return provider;
    }


    /**
     * Sets the provider value for this ItineraryHotelService.
     * 
     * @param provider
     */
    public void setProvider(org.tempuri.Provider provider) {
        this.provider = provider;
    }


    /**
     * Gets the providerPaymentType value for this ItineraryHotelService.
     * 
     * @return providerPaymentType
     */
    public org.tempuri.Type getProviderPaymentType() {
        return providerPaymentType;
    }


    /**
     * Sets the providerPaymentType value for this ItineraryHotelService.
     * 
     * @param providerPaymentType
     */
    public void setProviderPaymentType(org.tempuri.Type providerPaymentType) {
        this.providerPaymentType = providerPaymentType;
    }


    /**
     * Gets the tax value for this ItineraryHotelService.
     * 
     * @return tax
     */
    public org.tempuri.Tax getTax() {
        return tax;
    }


    /**
     * Sets the tax value for this ItineraryHotelService.
     * 
     * @param tax
     */
    public void setTax(org.tempuri.Tax tax) {
        this.tax = tax;
    }


    /**
     * Gets the count value for this ItineraryHotelService.
     * 
     * @return count
     */
    public int getCount() {
        return count;
    }


    /**
     * Sets the count value for this ItineraryHotelService.
     * 
     * @param count
     */
    public void setCount(int count) {
        this.count = count;
    }


    /**
     * Gets the couponId value for this ItineraryHotelService.
     * 
     * @return couponId
     */
    public java.lang.String getCouponId() {
        return couponId;
    }


    /**
     * Sets the couponId value for this ItineraryHotelService.
     * 
     * @param couponId
     */
    public void setCouponId(java.lang.String couponId) {
        this.couponId = couponId;
    }


    /**
     * Gets the isPackage value for this ItineraryHotelService.
     * 
     * @return isPackage
     */
    public boolean isIsPackage() {
        return isPackage;
    }


    /**
     * Sets the isPackage value for this ItineraryHotelService.
     * 
     * @param isPackage
     */
    public void setIsPackage(boolean isPackage) {
        this.isPackage = isPackage;
    }


    /**
     * Gets the number value for this ItineraryHotelService.
     * 
     * @return number
     */
    public int getNumber() {
        return number;
    }


    /**
     * Sets the number value for this ItineraryHotelService.
     * 
     * @param number
     */
    public void setNumber(int number) {
        this.number = number;
    }


    /**
     * Gets the reservationId value for this ItineraryHotelService.
     * 
     * @return reservationId
     */
    public java.lang.String getReservationId() {
        return reservationId;
    }


    /**
     * Sets the reservationId value for this ItineraryHotelService.
     * 
     * @param reservationId
     */
    public void setReservationId(java.lang.String reservationId) {
        this.reservationId = reservationId;
    }


    /**
     * Gets the saleDate value for this ItineraryHotelService.
     * 
     * @return saleDate
     */
    public java.util.Calendar getSaleDate() {
        return saleDate;
    }


    /**
     * Sets the saleDate value for this ItineraryHotelService.
     * 
     * @param saleDate
     */
    public void setSaleDate(java.util.Calendar saleDate) {
        this.saleDate = saleDate;
    }


    /**
     * Gets the totalNights value for this ItineraryHotelService.
     * 
     * @return totalNights
     */
    public int getTotalNights() {
        return totalNights;
    }


    /**
     * Sets the totalNights value for this ItineraryHotelService.
     * 
     * @param totalNights
     */
    public void setTotalNights(int totalNights) {
        this.totalNights = totalNights;
    }


    /**
     * Gets the virtualCreditCard value for this ItineraryHotelService.
     * 
     * @return virtualCreditCard
     */
    public java.lang.String getVirtualCreditCard() {
        return virtualCreditCard;
    }


    /**
     * Sets the virtualCreditCard value for this ItineraryHotelService.
     * 
     * @param virtualCreditCard
     */
    public void setVirtualCreditCard(java.lang.String virtualCreditCard) {
        this.virtualCreditCard = virtualCreditCard;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ItineraryHotelService)) return false;
        ItineraryHotelService other = (ItineraryHotelService) obj;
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
            ((this.contractNotificationType==null && other.getContractNotificationType()==null) || 
             (this.contractNotificationType!=null &&
              this.contractNotificationType.equals(other.getContractNotificationType()))) &&
            ((this.country==null && other.getCountry()==null) || 
             (this.country!=null &&
              this.country.equals(other.getCountry()))) &&
            ((this.dateCheck==null && other.getDateCheck()==null) || 
             (this.dateCheck!=null &&
              this.dateCheck.equals(other.getDateCheck()))) &&
            ((this.guest==null && other.getGuest()==null) || 
             (this.guest!=null &&
              this.guest.equals(other.getGuest()))) &&
            ((this.hotel==null && other.getHotel()==null) || 
             (this.hotel!=null &&
              this.hotel.equals(other.getHotel()))) &&
            ((this.modifyUser==null && other.getModifyUser()==null) || 
             (this.modifyUser!=null &&
              this.modifyUser.equals(other.getModifyUser()))) &&
            ((this.nights==null && other.getNights()==null) || 
             (this.nights!=null &&
              java.util.Arrays.equals(this.nights, other.getNights()))) &&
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
            ((this.promotions==null && other.getPromotions()==null) || 
             (this.promotions!=null &&
              java.util.Arrays.equals(this.promotions, other.getPromotions()))) &&
            ((this.provider==null && other.getProvider()==null) || 
             (this.provider!=null &&
              this.provider.equals(other.getProvider()))) &&
            ((this.providerPaymentType==null && other.getProviderPaymentType()==null) || 
             (this.providerPaymentType!=null &&
              this.providerPaymentType.equals(other.getProviderPaymentType()))) &&
            ((this.tax==null && other.getTax()==null) || 
             (this.tax!=null &&
              this.tax.equals(other.getTax()))) &&
            this.count == other.getCount() &&
            ((this.couponId==null && other.getCouponId()==null) || 
             (this.couponId!=null &&
              this.couponId.equals(other.getCouponId()))) &&
            this.isPackage == other.isIsPackage() &&
            this.number == other.getNumber() &&
            ((this.reservationId==null && other.getReservationId()==null) || 
             (this.reservationId!=null &&
              this.reservationId.equals(other.getReservationId()))) &&
            ((this.saleDate==null && other.getSaleDate()==null) || 
             (this.saleDate!=null &&
              this.saleDate.equals(other.getSaleDate()))) &&
            this.totalNights == other.getTotalNights() &&
            ((this.virtualCreditCard==null && other.getVirtualCreditCard()==null) || 
             (this.virtualCreditCard!=null &&
              this.virtualCreditCard.equals(other.getVirtualCreditCard())));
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
        if (getContractNotificationType() != null) {
            _hashCode += getContractNotificationType().hashCode();
        }
        if (getCountry() != null) {
            _hashCode += getCountry().hashCode();
        }
        if (getDateCheck() != null) {
            _hashCode += getDateCheck().hashCode();
        }
        if (getGuest() != null) {
            _hashCode += getGuest().hashCode();
        }
        if (getHotel() != null) {
            _hashCode += getHotel().hashCode();
        }
        if (getModifyUser() != null) {
            _hashCode += getModifyUser().hashCode();
        }
        if (getNights() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getNights());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getNights(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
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
        if (getPromotions() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getPromotions());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getPromotions(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getProvider() != null) {
            _hashCode += getProvider().hashCode();
        }
        if (getProviderPaymentType() != null) {
            _hashCode += getProviderPaymentType().hashCode();
        }
        if (getTax() != null) {
            _hashCode += getTax().hashCode();
        }
        _hashCode += getCount();
        if (getCouponId() != null) {
            _hashCode += getCouponId().hashCode();
        }
        _hashCode += (isIsPackage() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += getNumber();
        if (getReservationId() != null) {
            _hashCode += getReservationId().hashCode();
        }
        if (getSaleDate() != null) {
            _hashCode += getSaleDate().hashCode();
        }
        _hashCode += getTotalNights();
        if (getVirtualCreditCard() != null) {
            _hashCode += getVirtualCreditCard().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(ItineraryHotelService.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ItineraryHotelService"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("count");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Count"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("couponId");
        attrField.setXmlName(new javax.xml.namespace.QName("", "CouponId"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("isPackage");
        attrField.setXmlName(new javax.xml.namespace.QName("", "IsPackage"));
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
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("totalNights");
        attrField.setXmlName(new javax.xml.namespace.QName("", "TotalNights"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("virtualCreditCard");
        attrField.setXmlName(new javax.xml.namespace.QName("", "VirtualCreditCard"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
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
        elemField.setFieldName("contractNotificationType");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ContractNotificationType"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("country");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Country"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Country"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("dateCheck");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "DateCheck"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "IntervalDate"));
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
        elemField.setFieldName("hotel");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Hotel"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ItineraryHotel"));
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
        elemField.setFieldName("nights");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Nights"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "NightlyRate"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Night"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("notes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Notes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ItineraryNotes"));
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
        elemField.setFieldName("promotions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Promotions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Promotion"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("provider");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Provider"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Provider"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("providerPaymentType");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ProviderPaymentType"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Type"));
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
