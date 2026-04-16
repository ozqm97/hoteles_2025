/**
 * Itinerary.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class Itinerary  implements java.io.Serializable {
    private org.tempuri.ItineraryUser addUser;

    private org.tempuri.Affiliate affiliate;

    private org.tempuri.Agent agent;

    private org.tempuri.BookingItineraryStatus booking;

    private org.tempuri.Cancellation cancellation;

    private org.tempuri.Channel channel;

    private float chargeAmount;

    private org.tempuri.Agent collector;

    private org.tempuri.Agent commiter;

    private org.tempuri.Company company;

    private org.tempuri.Currency currency;

    private org.tempuri.Currency currencyCharge;

    private org.tempuri.IntervalDate dateCheck;

    private org.tempuri.ItineraryGuest guest;

    private org.tempuri.Language language;

    private org.tempuri.ItineraryUser modifyUser;

    private java.lang.String notes;

    private java.lang.String notesAccounting;

    private java.lang.String notesProvider;

    private org.tempuri.Pax paxes;

    private org.tempuri.Provider provider;

    private org.tempuri.ItineraryServices services;

    private org.tempuri.Site site;

    private org.tempuri.Tax tax;

    private org.tempuri.ContactTypes contactType;  // attribute

    private int count;  // attribute

    private java.lang.String couponId;  // attribute

    private java.lang.String externalId;  // attribute

    private boolean isOnline;  // attribute

    private int number;  // attribute

    private boolean paymentDirect;  // attribute

    private int paymentsCount;  // attribute

    private int reservationId;  // attribute

    private java.util.Calendar saleDate;  // attribute

    private int servicesCount;  // attribute

    private java.lang.String sessionId;  // attribute

    private java.lang.String agencyReference;  // attribute

    private java.lang.String bookingReference;  // attribute

    public Itinerary() {
    }

    public Itinerary(
           org.tempuri.ItineraryUser addUser,
           org.tempuri.Affiliate affiliate,
           org.tempuri.Agent agent,
           org.tempuri.BookingItineraryStatus booking,
           org.tempuri.Cancellation cancellation,
           org.tempuri.Channel channel,
           float chargeAmount,
           org.tempuri.Agent collector,
           org.tempuri.Agent commiter,
           org.tempuri.Company company,
           org.tempuri.Currency currency,
           org.tempuri.Currency currencyCharge,
           org.tempuri.IntervalDate dateCheck,
           org.tempuri.ItineraryGuest guest,
           org.tempuri.Language language,
           org.tempuri.ItineraryUser modifyUser,
           java.lang.String notes,
           java.lang.String notesAccounting,
           java.lang.String notesProvider,
           org.tempuri.Pax paxes,
           org.tempuri.Provider provider,
           org.tempuri.ItineraryServices services,
           org.tempuri.Site site,
           org.tempuri.Tax tax,
           org.tempuri.ContactTypes contactType,
           int count,
           java.lang.String couponId,
           java.lang.String externalId,
           boolean isOnline,
           int number,
           boolean paymentDirect,
           int paymentsCount,
           int reservationId,
           java.util.Calendar saleDate,
           int servicesCount,
           java.lang.String sessionId,
           java.lang.String agencyReference,
           java.lang.String bookingReference) {
           this.addUser = addUser;
           this.affiliate = affiliate;
           this.agent = agent;
           this.booking = booking;
           this.cancellation = cancellation;
           this.channel = channel;
           this.chargeAmount = chargeAmount;
           this.collector = collector;
           this.commiter = commiter;
           this.company = company;
           this.currency = currency;
           this.currencyCharge = currencyCharge;
           this.dateCheck = dateCheck;
           this.guest = guest;
           this.language = language;
           this.modifyUser = modifyUser;
           this.notes = notes;
           this.notesAccounting = notesAccounting;
           this.notesProvider = notesProvider;
           this.paxes = paxes;
           this.provider = provider;
           this.services = services;
           this.site = site;
           this.tax = tax;
           this.contactType = contactType;
           this.count = count;
           this.couponId = couponId;
           this.externalId = externalId;
           this.isOnline = isOnline;
           this.number = number;
           this.paymentDirect = paymentDirect;
           this.paymentsCount = paymentsCount;
           this.reservationId = reservationId;
           this.saleDate = saleDate;
           this.servicesCount = servicesCount;
           this.sessionId = sessionId;
           this.agencyReference = agencyReference;
           this.bookingReference = bookingReference;
    }


    /**
     * Gets the addUser value for this Itinerary.
     * 
     * @return addUser
     */
    public org.tempuri.ItineraryUser getAddUser() {
        return addUser;
    }


    /**
     * Sets the addUser value for this Itinerary.
     * 
     * @param addUser
     */
    public void setAddUser(org.tempuri.ItineraryUser addUser) {
        this.addUser = addUser;
    }


    /**
     * Gets the affiliate value for this Itinerary.
     * 
     * @return affiliate
     */
    public org.tempuri.Affiliate getAffiliate() {
        return affiliate;
    }


    /**
     * Sets the affiliate value for this Itinerary.
     * 
     * @param affiliate
     */
    public void setAffiliate(org.tempuri.Affiliate affiliate) {
        this.affiliate = affiliate;
    }


    /**
     * Gets the agent value for this Itinerary.
     * 
     * @return agent
     */
    public org.tempuri.Agent getAgent() {
        return agent;
    }


    /**
     * Sets the agent value for this Itinerary.
     * 
     * @param agent
     */
    public void setAgent(org.tempuri.Agent agent) {
        this.agent = agent;
    }


    /**
     * Gets the booking value for this Itinerary.
     * 
     * @return booking
     */
    public org.tempuri.BookingItineraryStatus getBooking() {
        return booking;
    }


    /**
     * Sets the booking value for this Itinerary.
     * 
     * @param booking
     */
    public void setBooking(org.tempuri.BookingItineraryStatus booking) {
        this.booking = booking;
    }


    /**
     * Gets the cancellation value for this Itinerary.
     * 
     * @return cancellation
     */
    public org.tempuri.Cancellation getCancellation() {
        return cancellation;
    }


    /**
     * Sets the cancellation value for this Itinerary.
     * 
     * @param cancellation
     */
    public void setCancellation(org.tempuri.Cancellation cancellation) {
        this.cancellation = cancellation;
    }


    /**
     * Gets the channel value for this Itinerary.
     * 
     * @return channel
     */
    public org.tempuri.Channel getChannel() {
        return channel;
    }


    /**
     * Sets the channel value for this Itinerary.
     * 
     * @param channel
     */
    public void setChannel(org.tempuri.Channel channel) {
        this.channel = channel;
    }


    /**
     * Gets the chargeAmount value for this Itinerary.
     * 
     * @return chargeAmount
     */
    public float getChargeAmount() {
        return chargeAmount;
    }


    /**
     * Sets the chargeAmount value for this Itinerary.
     * 
     * @param chargeAmount
     */
    public void setChargeAmount(float chargeAmount) {
        this.chargeAmount = chargeAmount;
    }


    /**
     * Gets the collector value for this Itinerary.
     * 
     * @return collector
     */
    public org.tempuri.Agent getCollector() {
        return collector;
    }


    /**
     * Sets the collector value for this Itinerary.
     * 
     * @param collector
     */
    public void setCollector(org.tempuri.Agent collector) {
        this.collector = collector;
    }


    /**
     * Gets the commiter value for this Itinerary.
     * 
     * @return commiter
     */
    public org.tempuri.Agent getCommiter() {
        return commiter;
    }


    /**
     * Sets the commiter value for this Itinerary.
     * 
     * @param commiter
     */
    public void setCommiter(org.tempuri.Agent commiter) {
        this.commiter = commiter;
    }


    /**
     * Gets the company value for this Itinerary.
     * 
     * @return company
     */
    public org.tempuri.Company getCompany() {
        return company;
    }


    /**
     * Sets the company value for this Itinerary.
     * 
     * @param company
     */
    public void setCompany(org.tempuri.Company company) {
        this.company = company;
    }


    /**
     * Gets the currency value for this Itinerary.
     * 
     * @return currency
     */
    public org.tempuri.Currency getCurrency() {
        return currency;
    }


    /**
     * Sets the currency value for this Itinerary.
     * 
     * @param currency
     */
    public void setCurrency(org.tempuri.Currency currency) {
        this.currency = currency;
    }


    /**
     * Gets the currencyCharge value for this Itinerary.
     * 
     * @return currencyCharge
     */
    public org.tempuri.Currency getCurrencyCharge() {
        return currencyCharge;
    }


    /**
     * Sets the currencyCharge value for this Itinerary.
     * 
     * @param currencyCharge
     */
    public void setCurrencyCharge(org.tempuri.Currency currencyCharge) {
        this.currencyCharge = currencyCharge;
    }


    /**
     * Gets the dateCheck value for this Itinerary.
     * 
     * @return dateCheck
     */
    public org.tempuri.IntervalDate getDateCheck() {
        return dateCheck;
    }


    /**
     * Sets the dateCheck value for this Itinerary.
     * 
     * @param dateCheck
     */
    public void setDateCheck(org.tempuri.IntervalDate dateCheck) {
        this.dateCheck = dateCheck;
    }


    /**
     * Gets the guest value for this Itinerary.
     * 
     * @return guest
     */
    public org.tempuri.ItineraryGuest getGuest() {
        return guest;
    }


    /**
     * Sets the guest value for this Itinerary.
     * 
     * @param guest
     */
    public void setGuest(org.tempuri.ItineraryGuest guest) {
        this.guest = guest;
    }


    /**
     * Gets the language value for this Itinerary.
     * 
     * @return language
     */
    public org.tempuri.Language getLanguage() {
        return language;
    }


    /**
     * Sets the language value for this Itinerary.
     * 
     * @param language
     */
    public void setLanguage(org.tempuri.Language language) {
        this.language = language;
    }


    /**
     * Gets the modifyUser value for this Itinerary.
     * 
     * @return modifyUser
     */
    public org.tempuri.ItineraryUser getModifyUser() {
        return modifyUser;
    }


    /**
     * Sets the modifyUser value for this Itinerary.
     * 
     * @param modifyUser
     */
    public void setModifyUser(org.tempuri.ItineraryUser modifyUser) {
        this.modifyUser = modifyUser;
    }


    /**
     * Gets the notes value for this Itinerary.
     * 
     * @return notes
     */
    public java.lang.String getNotes() {
        return notes;
    }


    /**
     * Sets the notes value for this Itinerary.
     * 
     * @param notes
     */
    public void setNotes(java.lang.String notes) {
        this.notes = notes;
    }


    /**
     * Gets the notesAccounting value for this Itinerary.
     * 
     * @return notesAccounting
     */
    public java.lang.String getNotesAccounting() {
        return notesAccounting;
    }


    /**
     * Sets the notesAccounting value for this Itinerary.
     * 
     * @param notesAccounting
     */
    public void setNotesAccounting(java.lang.String notesAccounting) {
        this.notesAccounting = notesAccounting;
    }


    /**
     * Gets the notesProvider value for this Itinerary.
     * 
     * @return notesProvider
     */
    public java.lang.String getNotesProvider() {
        return notesProvider;
    }


    /**
     * Sets the notesProvider value for this Itinerary.
     * 
     * @param notesProvider
     */
    public void setNotesProvider(java.lang.String notesProvider) {
        this.notesProvider = notesProvider;
    }


    /**
     * Gets the paxes value for this Itinerary.
     * 
     * @return paxes
     */
    public org.tempuri.Pax getPaxes() {
        return paxes;
    }


    /**
     * Sets the paxes value for this Itinerary.
     * 
     * @param paxes
     */
    public void setPaxes(org.tempuri.Pax paxes) {
        this.paxes = paxes;
    }


    /**
     * Gets the provider value for this Itinerary.
     * 
     * @return provider
     */
    public org.tempuri.Provider getProvider() {
        return provider;
    }


    /**
     * Sets the provider value for this Itinerary.
     * 
     * @param provider
     */
    public void setProvider(org.tempuri.Provider provider) {
        this.provider = provider;
    }


    /**
     * Gets the services value for this Itinerary.
     * 
     * @return services
     */
    public org.tempuri.ItineraryServices getServices() {
        return services;
    }


    /**
     * Sets the services value for this Itinerary.
     * 
     * @param services
     */
    public void setServices(org.tempuri.ItineraryServices services) {
        this.services = services;
    }


    /**
     * Gets the site value for this Itinerary.
     * 
     * @return site
     */
    public org.tempuri.Site getSite() {
        return site;
    }


    /**
     * Sets the site value for this Itinerary.
     * 
     * @param site
     */
    public void setSite(org.tempuri.Site site) {
        this.site = site;
    }


    /**
     * Gets the tax value for this Itinerary.
     * 
     * @return tax
     */
    public org.tempuri.Tax getTax() {
        return tax;
    }


    /**
     * Sets the tax value for this Itinerary.
     * 
     * @param tax
     */
    public void setTax(org.tempuri.Tax tax) {
        this.tax = tax;
    }


    /**
     * Gets the contactType value for this Itinerary.
     * 
     * @return contactType
     */
    public org.tempuri.ContactTypes getContactType() {
        return contactType;
    }


    /**
     * Sets the contactType value for this Itinerary.
     * 
     * @param contactType
     */
    public void setContactType(org.tempuri.ContactTypes contactType) {
        this.contactType = contactType;
    }


    /**
     * Gets the count value for this Itinerary.
     * 
     * @return count
     */
    public int getCount() {
        return count;
    }


    /**
     * Sets the count value for this Itinerary.
     * 
     * @param count
     */
    public void setCount(int count) {
        this.count = count;
    }


    /**
     * Gets the couponId value for this Itinerary.
     * 
     * @return couponId
     */
    public java.lang.String getCouponId() {
        return couponId;
    }


    /**
     * Sets the couponId value for this Itinerary.
     * 
     * @param couponId
     */
    public void setCouponId(java.lang.String couponId) {
        this.couponId = couponId;
    }


    /**
     * Gets the externalId value for this Itinerary.
     * 
     * @return externalId
     */
    public java.lang.String getExternalId() {
        return externalId;
    }


    /**
     * Sets the externalId value for this Itinerary.
     * 
     * @param externalId
     */
    public void setExternalId(java.lang.String externalId) {
        this.externalId = externalId;
    }


    /**
     * Gets the isOnline value for this Itinerary.
     * 
     * @return isOnline
     */
    public boolean isIsOnline() {
        return isOnline;
    }


    /**
     * Sets the isOnline value for this Itinerary.
     * 
     * @param isOnline
     */
    public void setIsOnline(boolean isOnline) {
        this.isOnline = isOnline;
    }


    /**
     * Gets the number value for this Itinerary.
     * 
     * @return number
     */
    public int getNumber() {
        return number;
    }


    /**
     * Sets the number value for this Itinerary.
     * 
     * @param number
     */
    public void setNumber(int number) {
        this.number = number;
    }


    /**
     * Gets the paymentDirect value for this Itinerary.
     * 
     * @return paymentDirect
     */
    public boolean isPaymentDirect() {
        return paymentDirect;
    }


    /**
     * Sets the paymentDirect value for this Itinerary.
     * 
     * @param paymentDirect
     */
    public void setPaymentDirect(boolean paymentDirect) {
        this.paymentDirect = paymentDirect;
    }


    /**
     * Gets the paymentsCount value for this Itinerary.
     * 
     * @return paymentsCount
     */
    public int getPaymentsCount() {
        return paymentsCount;
    }


    /**
     * Sets the paymentsCount value for this Itinerary.
     * 
     * @param paymentsCount
     */
    public void setPaymentsCount(int paymentsCount) {
        this.paymentsCount = paymentsCount;
    }


    /**
     * Gets the reservationId value for this Itinerary.
     * 
     * @return reservationId
     */
    public int getReservationId() {
        return reservationId;
    }


    /**
     * Sets the reservationId value for this Itinerary.
     * 
     * @param reservationId
     */
    public void setReservationId(int reservationId) {
        this.reservationId = reservationId;
    }


    /**
     * Gets the saleDate value for this Itinerary.
     * 
     * @return saleDate
     */
    public java.util.Calendar getSaleDate() {
        return saleDate;
    }


    /**
     * Sets the saleDate value for this Itinerary.
     * 
     * @param saleDate
     */
    public void setSaleDate(java.util.Calendar saleDate) {
        this.saleDate = saleDate;
    }


    /**
     * Gets the servicesCount value for this Itinerary.
     * 
     * @return servicesCount
     */
    public int getServicesCount() {
        return servicesCount;
    }


    /**
     * Sets the servicesCount value for this Itinerary.
     * 
     * @param servicesCount
     */
    public void setServicesCount(int servicesCount) {
        this.servicesCount = servicesCount;
    }


    /**
     * Gets the sessionId value for this Itinerary.
     * 
     * @return sessionId
     */
    public java.lang.String getSessionId() {
        return sessionId;
    }


    /**
     * Sets the sessionId value for this Itinerary.
     * 
     * @param sessionId
     */
    public void setSessionId(java.lang.String sessionId) {
        this.sessionId = sessionId;
    }


    /**
     * Gets the agencyReference value for this Itinerary.
     * 
     * @return agencyReference
     */
    public java.lang.String getAgencyReference() {
        return agencyReference;
    }


    /**
     * Sets the agencyReference value for this Itinerary.
     * 
     * @param agencyReference
     */
    public void setAgencyReference(java.lang.String agencyReference) {
        this.agencyReference = agencyReference;
    }


    /**
     * Gets the bookingReference value for this Itinerary.
     * 
     * @return bookingReference
     */
    public java.lang.String getBookingReference() {
        return bookingReference;
    }


    /**
     * Sets the bookingReference value for this Itinerary.
     * 
     * @param bookingReference
     */
    public void setBookingReference(java.lang.String bookingReference) {
        this.bookingReference = bookingReference;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Itinerary)) return false;
        Itinerary other = (Itinerary) obj;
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
            ((this.affiliate==null && other.getAffiliate()==null) || 
             (this.affiliate!=null &&
              this.affiliate.equals(other.getAffiliate()))) &&
            ((this.agent==null && other.getAgent()==null) || 
             (this.agent!=null &&
              this.agent.equals(other.getAgent()))) &&
            ((this.booking==null && other.getBooking()==null) || 
             (this.booking!=null &&
              this.booking.equals(other.getBooking()))) &&
            ((this.cancellation==null && other.getCancellation()==null) || 
             (this.cancellation!=null &&
              this.cancellation.equals(other.getCancellation()))) &&
            ((this.channel==null && other.getChannel()==null) || 
             (this.channel!=null &&
              this.channel.equals(other.getChannel()))) &&
            this.chargeAmount == other.getChargeAmount() &&
            ((this.collector==null && other.getCollector()==null) || 
             (this.collector!=null &&
              this.collector.equals(other.getCollector()))) &&
            ((this.commiter==null && other.getCommiter()==null) || 
             (this.commiter!=null &&
              this.commiter.equals(other.getCommiter()))) &&
            ((this.company==null && other.getCompany()==null) || 
             (this.company!=null &&
              this.company.equals(other.getCompany()))) &&
            ((this.currency==null && other.getCurrency()==null) || 
             (this.currency!=null &&
              this.currency.equals(other.getCurrency()))) &&
            ((this.currencyCharge==null && other.getCurrencyCharge()==null) || 
             (this.currencyCharge!=null &&
              this.currencyCharge.equals(other.getCurrencyCharge()))) &&
            ((this.dateCheck==null && other.getDateCheck()==null) || 
             (this.dateCheck!=null &&
              this.dateCheck.equals(other.getDateCheck()))) &&
            ((this.guest==null && other.getGuest()==null) || 
             (this.guest!=null &&
              this.guest.equals(other.getGuest()))) &&
            ((this.language==null && other.getLanguage()==null) || 
             (this.language!=null &&
              this.language.equals(other.getLanguage()))) &&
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
            ((this.services==null && other.getServices()==null) || 
             (this.services!=null &&
              this.services.equals(other.getServices()))) &&
            ((this.site==null && other.getSite()==null) || 
             (this.site!=null &&
              this.site.equals(other.getSite()))) &&
            ((this.tax==null && other.getTax()==null) || 
             (this.tax!=null &&
              this.tax.equals(other.getTax()))) &&
            ((this.contactType==null && other.getContactType()==null) || 
             (this.contactType!=null &&
              this.contactType.equals(other.getContactType()))) &&
            this.count == other.getCount() &&
            ((this.couponId==null && other.getCouponId()==null) || 
             (this.couponId!=null &&
              this.couponId.equals(other.getCouponId()))) &&
            ((this.externalId==null && other.getExternalId()==null) || 
             (this.externalId!=null &&
              this.externalId.equals(other.getExternalId()))) &&
            this.isOnline == other.isIsOnline() &&
            this.number == other.getNumber() &&
            this.paymentDirect == other.isPaymentDirect() &&
            this.paymentsCount == other.getPaymentsCount() &&
            this.reservationId == other.getReservationId() &&
            ((this.saleDate==null && other.getSaleDate()==null) || 
             (this.saleDate!=null &&
              this.saleDate.equals(other.getSaleDate()))) &&
            this.servicesCount == other.getServicesCount() &&
            ((this.sessionId==null && other.getSessionId()==null) || 
             (this.sessionId!=null &&
              this.sessionId.equals(other.getSessionId()))) &&
            ((this.agencyReference==null && other.getAgencyReference()==null) || 
             (this.agencyReference!=null &&
              this.agencyReference.equals(other.getAgencyReference()))) &&
            ((this.bookingReference==null && other.getBookingReference()==null) || 
             (this.bookingReference!=null &&
              this.bookingReference.equals(other.getBookingReference())));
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
        if (getAffiliate() != null) {
            _hashCode += getAffiliate().hashCode();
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
        if (getChannel() != null) {
            _hashCode += getChannel().hashCode();
        }
        _hashCode += new Float(getChargeAmount()).hashCode();
        if (getCollector() != null) {
            _hashCode += getCollector().hashCode();
        }
        if (getCommiter() != null) {
            _hashCode += getCommiter().hashCode();
        }
        if (getCompany() != null) {
            _hashCode += getCompany().hashCode();
        }
        if (getCurrency() != null) {
            _hashCode += getCurrency().hashCode();
        }
        if (getCurrencyCharge() != null) {
            _hashCode += getCurrencyCharge().hashCode();
        }
        if (getDateCheck() != null) {
            _hashCode += getDateCheck().hashCode();
        }
        if (getGuest() != null) {
            _hashCode += getGuest().hashCode();
        }
        if (getLanguage() != null) {
            _hashCode += getLanguage().hashCode();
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
        if (getServices() != null) {
            _hashCode += getServices().hashCode();
        }
        if (getSite() != null) {
            _hashCode += getSite().hashCode();
        }
        if (getTax() != null) {
            _hashCode += getTax().hashCode();
        }
        if (getContactType() != null) {
            _hashCode += getContactType().hashCode();
        }
        _hashCode += getCount();
        if (getCouponId() != null) {
            _hashCode += getCouponId().hashCode();
        }
        if (getExternalId() != null) {
            _hashCode += getExternalId().hashCode();
        }
        _hashCode += (isIsOnline() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += getNumber();
        _hashCode += (isPaymentDirect() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += getPaymentsCount();
        _hashCode += getReservationId();
        if (getSaleDate() != null) {
            _hashCode += getSaleDate().hashCode();
        }
        _hashCode += getServicesCount();
        if (getSessionId() != null) {
            _hashCode += getSessionId().hashCode();
        }
        if (getAgencyReference() != null) {
            _hashCode += getAgencyReference().hashCode();
        }
        if (getBookingReference() != null) {
            _hashCode += getBookingReference().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Itinerary.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Itinerary"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("contactType");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ContactType"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ContactTypes"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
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
        attrField.setFieldName("externalId");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ExternalId"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("isOnline");
        attrField.setXmlName(new javax.xml.namespace.QName("", "IsOnline"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("number");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Number"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("paymentDirect");
        attrField.setXmlName(new javax.xml.namespace.QName("", "PaymentDirect"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("paymentsCount");
        attrField.setXmlName(new javax.xml.namespace.QName("", "PaymentsCount"));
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
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("servicesCount");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ServicesCount"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("sessionId");
        attrField.setXmlName(new javax.xml.namespace.QName("", "SessionId"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("agencyReference");
        attrField.setXmlName(new javax.xml.namespace.QName("", "AgencyReference"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("bookingReference");
        attrField.setXmlName(new javax.xml.namespace.QName("", "BookingReference"));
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
        elemField.setFieldName("affiliate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Affiliate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Affiliate"));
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
        elemField.setFieldName("channel");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Channel"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Channel"));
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
        elemField.setFieldName("company");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Company"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Company"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("currency");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Currency"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Currency"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("currencyCharge");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CurrencyCharge"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Currency"));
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
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ItineraryGuest"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("language");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Language"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Language"));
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
        elemField.setFieldName("services");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Services"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ItineraryServices"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("site");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Site"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Site"));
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
