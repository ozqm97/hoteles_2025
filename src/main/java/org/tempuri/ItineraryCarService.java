/**
 * ItineraryCarService.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class ItineraryCarService  implements java.io.Serializable {
    private org.tempuri.ItineraryUser addUser;

    private org.tempuri.ItineraryAgents agents;

    private org.tempuri.BookingItineraryStatus booking;

    private org.tempuri.Cancellation cancellation;

    private org.tempuri.Car car;

    private org.tempuri.CarRental carRental;

    private float chargeAmount;

    private org.tempuri.Agent collector;

    private org.tempuri.Agent commiter;

    private org.tempuri.Confirmation confirmation;

    private org.tempuri.ItineraryBranchInfo dropBranch;

    private org.tempuri.Person guest;

    private org.tempuri.ItineraryUser modifyUser;

    private org.tempuri.ItineraryNotes notes;

    private java.lang.String notesAccounting;

    private java.lang.String notesProvider;

    private org.tempuri.Pax paxes;

    private org.tempuri.ItineraryBranchInfo pickBranch;

    private org.tempuri.Provider provider;

    private org.tempuri.Tax tax;

    private java.lang.String voucherInfo;

    private int count;  // attribute

    private boolean cwInsurance;  // attribute

    private boolean liInsurance;  // attribute

    private int number;  // attribute

    private java.lang.String reservationId;  // attribute

    private java.util.Calendar saleDate;  // attribute

    public ItineraryCarService() {
    }

    public ItineraryCarService(
           org.tempuri.ItineraryUser addUser,
           org.tempuri.ItineraryAgents agents,
           org.tempuri.BookingItineraryStatus booking,
           org.tempuri.Cancellation cancellation,
           org.tempuri.Car car,
           org.tempuri.CarRental carRental,
           float chargeAmount,
           org.tempuri.Agent collector,
           org.tempuri.Agent commiter,
           org.tempuri.Confirmation confirmation,
           org.tempuri.ItineraryBranchInfo dropBranch,
           org.tempuri.Person guest,
           org.tempuri.ItineraryUser modifyUser,
           org.tempuri.ItineraryNotes notes,
           java.lang.String notesAccounting,
           java.lang.String notesProvider,
           org.tempuri.Pax paxes,
           org.tempuri.ItineraryBranchInfo pickBranch,
           org.tempuri.Provider provider,
           org.tempuri.Tax tax,
           java.lang.String voucherInfo,
           int count,
           boolean cwInsurance,
           boolean liInsurance,
           int number,
           java.lang.String reservationId,
           java.util.Calendar saleDate) {
           this.addUser = addUser;
           this.agents = agents;
           this.booking = booking;
           this.cancellation = cancellation;
           this.car = car;
           this.carRental = carRental;
           this.chargeAmount = chargeAmount;
           this.collector = collector;
           this.commiter = commiter;
           this.confirmation = confirmation;
           this.dropBranch = dropBranch;
           this.guest = guest;
           this.modifyUser = modifyUser;
           this.notes = notes;
           this.notesAccounting = notesAccounting;
           this.notesProvider = notesProvider;
           this.paxes = paxes;
           this.pickBranch = pickBranch;
           this.provider = provider;
           this.tax = tax;
           this.voucherInfo = voucherInfo;
           this.count = count;
           this.cwInsurance = cwInsurance;
           this.liInsurance = liInsurance;
           this.number = number;
           this.reservationId = reservationId;
           this.saleDate = saleDate;
    }


    /**
     * Gets the addUser value for this ItineraryCarService.
     * 
     * @return addUser
     */
    public org.tempuri.ItineraryUser getAddUser() {
        return addUser;
    }


    /**
     * Sets the addUser value for this ItineraryCarService.
     * 
     * @param addUser
     */
    public void setAddUser(org.tempuri.ItineraryUser addUser) {
        this.addUser = addUser;
    }


    /**
     * Gets the agents value for this ItineraryCarService.
     * 
     * @return agents
     */
    public org.tempuri.ItineraryAgents getAgents() {
        return agents;
    }


    /**
     * Sets the agents value for this ItineraryCarService.
     * 
     * @param agents
     */
    public void setAgents(org.tempuri.ItineraryAgents agents) {
        this.agents = agents;
    }


    /**
     * Gets the booking value for this ItineraryCarService.
     * 
     * @return booking
     */
    public org.tempuri.BookingItineraryStatus getBooking() {
        return booking;
    }


    /**
     * Sets the booking value for this ItineraryCarService.
     * 
     * @param booking
     */
    public void setBooking(org.tempuri.BookingItineraryStatus booking) {
        this.booking = booking;
    }


    /**
     * Gets the cancellation value for this ItineraryCarService.
     * 
     * @return cancellation
     */
    public org.tempuri.Cancellation getCancellation() {
        return cancellation;
    }


    /**
     * Sets the cancellation value for this ItineraryCarService.
     * 
     * @param cancellation
     */
    public void setCancellation(org.tempuri.Cancellation cancellation) {
        this.cancellation = cancellation;
    }


    /**
     * Gets the car value for this ItineraryCarService.
     * 
     * @return car
     */
    public org.tempuri.Car getCar() {
        return car;
    }


    /**
     * Sets the car value for this ItineraryCarService.
     * 
     * @param car
     */
    public void setCar(org.tempuri.Car car) {
        this.car = car;
    }


    /**
     * Gets the carRental value for this ItineraryCarService.
     * 
     * @return carRental
     */
    public org.tempuri.CarRental getCarRental() {
        return carRental;
    }


    /**
     * Sets the carRental value for this ItineraryCarService.
     * 
     * @param carRental
     */
    public void setCarRental(org.tempuri.CarRental carRental) {
        this.carRental = carRental;
    }


    /**
     * Gets the chargeAmount value for this ItineraryCarService.
     * 
     * @return chargeAmount
     */
    public float getChargeAmount() {
        return chargeAmount;
    }


    /**
     * Sets the chargeAmount value for this ItineraryCarService.
     * 
     * @param chargeAmount
     */
    public void setChargeAmount(float chargeAmount) {
        this.chargeAmount = chargeAmount;
    }


    /**
     * Gets the collector value for this ItineraryCarService.
     * 
     * @return collector
     */
    public org.tempuri.Agent getCollector() {
        return collector;
    }


    /**
     * Sets the collector value for this ItineraryCarService.
     * 
     * @param collector
     */
    public void setCollector(org.tempuri.Agent collector) {
        this.collector = collector;
    }


    /**
     * Gets the commiter value for this ItineraryCarService.
     * 
     * @return commiter
     */
    public org.tempuri.Agent getCommiter() {
        return commiter;
    }


    /**
     * Sets the commiter value for this ItineraryCarService.
     * 
     * @param commiter
     */
    public void setCommiter(org.tempuri.Agent commiter) {
        this.commiter = commiter;
    }


    /**
     * Gets the confirmation value for this ItineraryCarService.
     * 
     * @return confirmation
     */
    public org.tempuri.Confirmation getConfirmation() {
        return confirmation;
    }


    /**
     * Sets the confirmation value for this ItineraryCarService.
     * 
     * @param confirmation
     */
    public void setConfirmation(org.tempuri.Confirmation confirmation) {
        this.confirmation = confirmation;
    }


    /**
     * Gets the dropBranch value for this ItineraryCarService.
     * 
     * @return dropBranch
     */
    public org.tempuri.ItineraryBranchInfo getDropBranch() {
        return dropBranch;
    }


    /**
     * Sets the dropBranch value for this ItineraryCarService.
     * 
     * @param dropBranch
     */
    public void setDropBranch(org.tempuri.ItineraryBranchInfo dropBranch) {
        this.dropBranch = dropBranch;
    }


    /**
     * Gets the guest value for this ItineraryCarService.
     * 
     * @return guest
     */
    public org.tempuri.Person getGuest() {
        return guest;
    }


    /**
     * Sets the guest value for this ItineraryCarService.
     * 
     * @param guest
     */
    public void setGuest(org.tempuri.Person guest) {
        this.guest = guest;
    }


    /**
     * Gets the modifyUser value for this ItineraryCarService.
     * 
     * @return modifyUser
     */
    public org.tempuri.ItineraryUser getModifyUser() {
        return modifyUser;
    }


    /**
     * Sets the modifyUser value for this ItineraryCarService.
     * 
     * @param modifyUser
     */
    public void setModifyUser(org.tempuri.ItineraryUser modifyUser) {
        this.modifyUser = modifyUser;
    }


    /**
     * Gets the notes value for this ItineraryCarService.
     * 
     * @return notes
     */
    public org.tempuri.ItineraryNotes getNotes() {
        return notes;
    }


    /**
     * Sets the notes value for this ItineraryCarService.
     * 
     * @param notes
     */
    public void setNotes(org.tempuri.ItineraryNotes notes) {
        this.notes = notes;
    }


    /**
     * Gets the notesAccounting value for this ItineraryCarService.
     * 
     * @return notesAccounting
     */
    public java.lang.String getNotesAccounting() {
        return notesAccounting;
    }


    /**
     * Sets the notesAccounting value for this ItineraryCarService.
     * 
     * @param notesAccounting
     */
    public void setNotesAccounting(java.lang.String notesAccounting) {
        this.notesAccounting = notesAccounting;
    }


    /**
     * Gets the notesProvider value for this ItineraryCarService.
     * 
     * @return notesProvider
     */
    public java.lang.String getNotesProvider() {
        return notesProvider;
    }


    /**
     * Sets the notesProvider value for this ItineraryCarService.
     * 
     * @param notesProvider
     */
    public void setNotesProvider(java.lang.String notesProvider) {
        this.notesProvider = notesProvider;
    }


    /**
     * Gets the paxes value for this ItineraryCarService.
     * 
     * @return paxes
     */
    public org.tempuri.Pax getPaxes() {
        return paxes;
    }


    /**
     * Sets the paxes value for this ItineraryCarService.
     * 
     * @param paxes
     */
    public void setPaxes(org.tempuri.Pax paxes) {
        this.paxes = paxes;
    }


    /**
     * Gets the pickBranch value for this ItineraryCarService.
     * 
     * @return pickBranch
     */
    public org.tempuri.ItineraryBranchInfo getPickBranch() {
        return pickBranch;
    }


    /**
     * Sets the pickBranch value for this ItineraryCarService.
     * 
     * @param pickBranch
     */
    public void setPickBranch(org.tempuri.ItineraryBranchInfo pickBranch) {
        this.pickBranch = pickBranch;
    }


    /**
     * Gets the provider value for this ItineraryCarService.
     * 
     * @return provider
     */
    public org.tempuri.Provider getProvider() {
        return provider;
    }


    /**
     * Sets the provider value for this ItineraryCarService.
     * 
     * @param provider
     */
    public void setProvider(org.tempuri.Provider provider) {
        this.provider = provider;
    }


    /**
     * Gets the tax value for this ItineraryCarService.
     * 
     * @return tax
     */
    public org.tempuri.Tax getTax() {
        return tax;
    }


    /**
     * Sets the tax value for this ItineraryCarService.
     * 
     * @param tax
     */
    public void setTax(org.tempuri.Tax tax) {
        this.tax = tax;
    }


    /**
     * Gets the voucherInfo value for this ItineraryCarService.
     * 
     * @return voucherInfo
     */
    public java.lang.String getVoucherInfo() {
        return voucherInfo;
    }


    /**
     * Sets the voucherInfo value for this ItineraryCarService.
     * 
     * @param voucherInfo
     */
    public void setVoucherInfo(java.lang.String voucherInfo) {
        this.voucherInfo = voucherInfo;
    }


    /**
     * Gets the count value for this ItineraryCarService.
     * 
     * @return count
     */
    public int getCount() {
        return count;
    }


    /**
     * Sets the count value for this ItineraryCarService.
     * 
     * @param count
     */
    public void setCount(int count) {
        this.count = count;
    }


    /**
     * Gets the cwInsurance value for this ItineraryCarService.
     * 
     * @return cwInsurance
     */
    public boolean isCwInsurance() {
        return cwInsurance;
    }


    /**
     * Sets the cwInsurance value for this ItineraryCarService.
     * 
     * @param cwInsurance
     */
    public void setCwInsurance(boolean cwInsurance) {
        this.cwInsurance = cwInsurance;
    }


    /**
     * Gets the liInsurance value for this ItineraryCarService.
     * 
     * @return liInsurance
     */
    public boolean isLiInsurance() {
        return liInsurance;
    }


    /**
     * Sets the liInsurance value for this ItineraryCarService.
     * 
     * @param liInsurance
     */
    public void setLiInsurance(boolean liInsurance) {
        this.liInsurance = liInsurance;
    }


    /**
     * Gets the number value for this ItineraryCarService.
     * 
     * @return number
     */
    public int getNumber() {
        return number;
    }


    /**
     * Sets the number value for this ItineraryCarService.
     * 
     * @param number
     */
    public void setNumber(int number) {
        this.number = number;
    }


    /**
     * Gets the reservationId value for this ItineraryCarService.
     * 
     * @return reservationId
     */
    public java.lang.String getReservationId() {
        return reservationId;
    }


    /**
     * Sets the reservationId value for this ItineraryCarService.
     * 
     * @param reservationId
     */
    public void setReservationId(java.lang.String reservationId) {
        this.reservationId = reservationId;
    }


    /**
     * Gets the saleDate value for this ItineraryCarService.
     * 
     * @return saleDate
     */
    public java.util.Calendar getSaleDate() {
        return saleDate;
    }


    /**
     * Sets the saleDate value for this ItineraryCarService.
     * 
     * @param saleDate
     */
    public void setSaleDate(java.util.Calendar saleDate) {
        this.saleDate = saleDate;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ItineraryCarService)) return false;
        ItineraryCarService other = (ItineraryCarService) obj;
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
            ((this.car==null && other.getCar()==null) || 
             (this.car!=null &&
              this.car.equals(other.getCar()))) &&
            ((this.carRental==null && other.getCarRental()==null) || 
             (this.carRental!=null &&
              this.carRental.equals(other.getCarRental()))) &&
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
            ((this.dropBranch==null && other.getDropBranch()==null) || 
             (this.dropBranch!=null &&
              this.dropBranch.equals(other.getDropBranch()))) &&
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
            ((this.pickBranch==null && other.getPickBranch()==null) || 
             (this.pickBranch!=null &&
              this.pickBranch.equals(other.getPickBranch()))) &&
            ((this.provider==null && other.getProvider()==null) || 
             (this.provider!=null &&
              this.provider.equals(other.getProvider()))) &&
            ((this.tax==null && other.getTax()==null) || 
             (this.tax!=null &&
              this.tax.equals(other.getTax()))) &&
            ((this.voucherInfo==null && other.getVoucherInfo()==null) || 
             (this.voucherInfo!=null &&
              this.voucherInfo.equals(other.getVoucherInfo()))) &&
            this.count == other.getCount() &&
            this.cwInsurance == other.isCwInsurance() &&
            this.liInsurance == other.isLiInsurance() &&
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
        if (getBooking() != null) {
            _hashCode += getBooking().hashCode();
        }
        if (getCancellation() != null) {
            _hashCode += getCancellation().hashCode();
        }
        if (getCar() != null) {
            _hashCode += getCar().hashCode();
        }
        if (getCarRental() != null) {
            _hashCode += getCarRental().hashCode();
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
        if (getDropBranch() != null) {
            _hashCode += getDropBranch().hashCode();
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
        if (getPickBranch() != null) {
            _hashCode += getPickBranch().hashCode();
        }
        if (getProvider() != null) {
            _hashCode += getProvider().hashCode();
        }
        if (getTax() != null) {
            _hashCode += getTax().hashCode();
        }
        if (getVoucherInfo() != null) {
            _hashCode += getVoucherInfo().hashCode();
        }
        _hashCode += getCount();
        _hashCode += (isCwInsurance() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isLiInsurance() ? Boolean.TRUE : Boolean.FALSE).hashCode();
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
        new org.apache.axis.description.TypeDesc(ItineraryCarService.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ItineraryCarService"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("count");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Count"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("cwInsurance");
        attrField.setXmlName(new javax.xml.namespace.QName("", "CwInsurance"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("liInsurance");
        attrField.setXmlName(new javax.xml.namespace.QName("", "LiInsurance"));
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
        elemField.setFieldName("car");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Car"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Car"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("carRental");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CarRental"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "CarRental"));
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
        elemField.setFieldName("dropBranch");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "DropBranch"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ItineraryBranchInfo"));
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
        elemField.setFieldName("pickBranch");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "PickBranch"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ItineraryBranchInfo"));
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
        elemField.setFieldName("tax");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Tax"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Tax"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("voucherInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "VoucherInfo"));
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
