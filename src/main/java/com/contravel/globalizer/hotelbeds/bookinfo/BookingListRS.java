//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.2.8-b130911.1802 
// Visite <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2017.07.10 a las 05:37:11 PM CDT 
//


package com.contravel.globalizer.hotelbeds.bookinfo;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

import com.contravel.globalizer.hotelbeds.book.rs.BookingRS;


/**
 * <p>Clase Java para anonymous complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType>
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="auditData">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;attribute name="processTime" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                 &lt;attribute name="timestamp" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                 &lt;attribute name="requestHost" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                 &lt;attribute name="serverId" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                 &lt;attribute name="environment" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                 &lt;attribute name="release" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                 &lt;attribute name="token" type="{http://www.w3.org/2001/XMLSchema}string" />
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="bookings">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="booking" maxOccurs="unbounded">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="holder">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;attribute name="name" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                                     &lt;attribute name="surname" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                             &lt;element name="hotel">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="rooms">
 *                                         &lt;complexType>
 *                                           &lt;complexContent>
 *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                               &lt;sequence>
 *                                                 &lt;element name="room" maxOccurs="unbounded">
 *                                                   &lt;complexType>
 *                                                     &lt;complexContent>
 *                                                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                                         &lt;sequence>
 *                                                           &lt;element name="paxes">
 *                                                             &lt;complexType>
 *                                                               &lt;complexContent>
 *                                                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                                                   &lt;sequence>
 *                                                                     &lt;element name="pax" maxOccurs="unbounded">
 *                                                                       &lt;complexType>
 *                                                                         &lt;complexContent>
 *                                                                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                                                             &lt;attribute name="roomId" type="{http://www.w3.org/2001/XMLSchema}int" />
 *                                                                             &lt;attribute name="type" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                                                                             &lt;attribute name="name" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                                                                             &lt;attribute name="surname" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                                                                           &lt;/restriction>
 *                                                                         &lt;/complexContent>
 *                                                                       &lt;/complexType>
 *                                                                     &lt;/element>
 *                                                                   &lt;/sequence>
 *                                                                 &lt;/restriction>
 *                                                               &lt;/complexContent>
 *                                                             &lt;/complexType>
 *                                                           &lt;/element>
 *                                                           &lt;element name="rates">
 *                                                             &lt;complexType>
 *                                                               &lt;complexContent>
 *                                                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                                                   &lt;sequence>
 *                                                                     &lt;element name="rate">
 *                                                                       &lt;complexType>
 *                                                                         &lt;complexContent>
 *                                                                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                                                             &lt;attribute name="amount" type="{http://www.w3.org/2001/XMLSchema}double" />
 *                                                                             &lt;attribute name="paymentType" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                                                                             &lt;attribute name="boardCode" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                                                                             &lt;attribute name="rooms" type="{http://www.w3.org/2001/XMLSchema}int" />
 *                                                                           &lt;/restriction>
 *                                                                         &lt;/complexContent>
 *                                                                       &lt;/complexType>
 *                                                                     &lt;/element>
 *                                                                   &lt;/sequence>
 *                                                                 &lt;/restriction>
 *                                                               &lt;/complexContent>
 *                                                             &lt;/complexType>
 *                                                           &lt;/element>
 *                                                         &lt;/sequence>
 *                                                         &lt;attribute name="status" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                                                         &lt;attribute name="code" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                                                         &lt;attribute name="name" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                                                       &lt;/restriction>
 *                                                     &lt;/complexContent>
 *                                                   &lt;/complexType>
 *                                                 &lt;/element>
 *                                               &lt;/sequence>
 *                                             &lt;/restriction>
 *                                           &lt;/complexContent>
 *                                         &lt;/complexType>
 *                                       &lt;/element>
 *                                     &lt;/sequence>
 *                                     &lt;attribute name="checkOut" type="{http://www.w3.org/2001/XMLSchema}date" />
 *                                     &lt;attribute name="checkIn" type="{http://www.w3.org/2001/XMLSchema}date" />
 *                                     &lt;attribute name="code" type="{http://www.w3.org/2001/XMLSchema}int" />
 *                                     &lt;attribute name="name" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                                     &lt;attribute name="destinationCode" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                           &lt;/sequence>
 *                           &lt;attribute name="reference" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                           &lt;attribute name="clientReference" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                           &lt;attribute name="creationDate" type="{http://www.w3.org/2001/XMLSchema}date" />
 *                           &lt;attribute name="status" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                           &lt;attribute name="creationUser" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                           &lt;attribute name="totalSellingRate" type="{http://www.w3.org/2001/XMLSchema}double" />
 *                           &lt;attribute name="totalNet" type="{http://www.w3.org/2001/XMLSchema}double" />
 *                           &lt;attribute name="pendingAmount" type="{http://www.w3.org/2001/XMLSchema}double" />
 *                           &lt;attribute name="currency" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                 &lt;/sequence>
 *                 &lt;attribute name="from" type="{http://www.w3.org/2001/XMLSchema}int" />
 *                 &lt;attribute name="to" type="{http://www.w3.org/2001/XMLSchema}int" />
 *                 &lt;attribute name="total" type="{http://www.w3.org/2001/XMLSchema}int" />
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *       &lt;/sequence>
 *       &lt;attribute name="schemaLocation" type="{http://www.w3.org/2001/XMLSchema}string" />
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "auditData",
    "bookings"
})
@XmlRootElement(name = "bookingListRS")
public class BookingListRS {

    @XmlElement(required = true)
    protected BookingListRS.AuditData auditData;
    @XmlElement(required = true)
    protected BookingListRS.Bookings bookings;
    @XmlAttribute(name = "schemaLocation")
    protected String schemaLocation;

    /**
     * Obtiene el valor de la propiedad auditData.
     * 
     * @return
     *     possible object is
     *     {@link BookingListRS.AuditData }
     *     
     */
    public BookingListRS.AuditData getAuditData() {
        return auditData;
    }

    /**
     * Define el valor de la propiedad auditData.
     * 
     * @param value
     *     allowed object is
     *     {@link BookingListRS.AuditData }
     *     
     */
    public void setAuditData(BookingListRS.AuditData value) {
        this.auditData = value;
    }

    /**
     * Obtiene el valor de la propiedad bookings.
     * 
     * @return
     *     possible object is
     *     {@link BookingListRS.Bookings }
     *     
     */
    public BookingListRS.Bookings getBookings() {
        return bookings;
    }

    /**
     * Define el valor de la propiedad bookings.
     * 
     * @param value
     *     allowed object is
     *     {@link BookingListRS.Bookings }
     *     
     */
    public void setBookings(BookingListRS.Bookings value) {
        this.bookings = value;
    }

    /**
     * Obtiene el valor de la propiedad schemaLocation.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSchemaLocation() {
        return schemaLocation;
    }

    /**
     * Define el valor de la propiedad schemaLocation.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSchemaLocation(String value) {
        this.schemaLocation = value;
    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>
     * &lt;complexType>
     *   &lt;complexContent>
     *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       &lt;attribute name="processTime" type="{http://www.w3.org/2001/XMLSchema}string" />
     *       &lt;attribute name="timestamp" type="{http://www.w3.org/2001/XMLSchema}string" />
     *       &lt;attribute name="requestHost" type="{http://www.w3.org/2001/XMLSchema}string" />
     *       &lt;attribute name="serverId" type="{http://www.w3.org/2001/XMLSchema}string" />
     *       &lt;attribute name="environment" type="{http://www.w3.org/2001/XMLSchema}string" />
     *       &lt;attribute name="release" type="{http://www.w3.org/2001/XMLSchema}string" />
     *       &lt;attribute name="token" type="{http://www.w3.org/2001/XMLSchema}string" />
     *     &lt;/restriction>
     *   &lt;/complexContent>
     * &lt;/complexType>
     * </pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "")
    public static class AuditData {

        @XmlAttribute(name = "processTime")
        protected String processTime;
        @XmlAttribute(name = "timestamp")
        protected String timestamp;
        @XmlAttribute(name = "requestHost")
        protected String requestHost;
        @XmlAttribute(name = "serverId")
        protected String serverId;
        @XmlAttribute(name = "environment")
        protected String environment;
        @XmlAttribute(name = "release")
        protected String release;
        @XmlAttribute(name = "token")
        protected String token;

        /**
         * Obtiene el valor de la propiedad processTime.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getProcessTime() {
            return processTime;
        }

        /**
         * Define el valor de la propiedad processTime.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setProcessTime(String value) {
            this.processTime = value;
        }

        /**
         * Obtiene el valor de la propiedad timestamp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTimestamp() {
            return timestamp;
        }

        /**
         * Define el valor de la propiedad timestamp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTimestamp(String value) {
            this.timestamp = value;
        }

        /**
         * Obtiene el valor de la propiedad requestHost.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRequestHost() {
            return requestHost;
        }

        /**
         * Define el valor de la propiedad requestHost.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRequestHost(String value) {
            this.requestHost = value;
        }

        /**
         * Obtiene el valor de la propiedad serverId.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getServerId() {
            return serverId;
        }

        /**
         * Define el valor de la propiedad serverId.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setServerId(String value) {
            this.serverId = value;
        }

        /**
         * Obtiene el valor de la propiedad environment.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEnvironment() {
            return environment;
        }

        /**
         * Define el valor de la propiedad environment.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEnvironment(String value) {
            this.environment = value;
        }

        /**
         * Obtiene el valor de la propiedad release.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRelease() {
            return release;
        }

        /**
         * Define el valor de la propiedad release.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRelease(String value) {
            this.release = value;
        }

        /**
         * Obtiene el valor de la propiedad token.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getToken() {
            return token;
        }

        /**
         * Define el valor de la propiedad token.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setToken(String value) {
            this.token = value;
        }

    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>
     * &lt;complexType>
     *   &lt;complexContent>
     *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       &lt;sequence>
     *         &lt;element name="booking" maxOccurs="unbounded">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="holder">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;attribute name="name" type="{http://www.w3.org/2001/XMLSchema}string" />
     *                           &lt;attribute name="surname" type="{http://www.w3.org/2001/XMLSchema}string" />
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                   &lt;element name="hotel">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="rooms">
     *                               &lt;complexType>
     *                                 &lt;complexContent>
     *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                     &lt;sequence>
     *                                       &lt;element name="room" maxOccurs="unbounded">
     *                                         &lt;complexType>
     *                                           &lt;complexContent>
     *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                               &lt;sequence>
     *                                                 &lt;element name="paxes">
     *                                                   &lt;complexType>
     *                                                     &lt;complexContent>
     *                                                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                                         &lt;sequence>
     *                                                           &lt;element name="pax" maxOccurs="unbounded">
     *                                                             &lt;complexType>
     *                                                               &lt;complexContent>
     *                                                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                                                   &lt;attribute name="roomId" type="{http://www.w3.org/2001/XMLSchema}int" />
     *                                                                   &lt;attribute name="type" type="{http://www.w3.org/2001/XMLSchema}string" />
     *                                                                   &lt;attribute name="name" type="{http://www.w3.org/2001/XMLSchema}string" />
     *                                                                   &lt;attribute name="surname" type="{http://www.w3.org/2001/XMLSchema}string" />
     *                                                                 &lt;/restriction>
     *                                                               &lt;/complexContent>
     *                                                             &lt;/complexType>
     *                                                           &lt;/element>
     *                                                         &lt;/sequence>
     *                                                       &lt;/restriction>
     *                                                     &lt;/complexContent>
     *                                                   &lt;/complexType>
     *                                                 &lt;/element>
     *                                                 &lt;element name="rates">
     *                                                   &lt;complexType>
     *                                                     &lt;complexContent>
     *                                                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                                         &lt;sequence>
     *                                                           &lt;element name="rate">
     *                                                             &lt;complexType>
     *                                                               &lt;complexContent>
     *                                                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                                                   &lt;attribute name="amount" type="{http://www.w3.org/2001/XMLSchema}double" />
     *                                                                   &lt;attribute name="paymentType" type="{http://www.w3.org/2001/XMLSchema}string" />
     *                                                                   &lt;attribute name="boardCode" type="{http://www.w3.org/2001/XMLSchema}string" />
     *                                                                   &lt;attribute name="rooms" type="{http://www.w3.org/2001/XMLSchema}int" />
     *                                                                 &lt;/restriction>
     *                                                               &lt;/complexContent>
     *                                                             &lt;/complexType>
     *                                                           &lt;/element>
     *                                                         &lt;/sequence>
     *                                                       &lt;/restriction>
     *                                                     &lt;/complexContent>
     *                                                   &lt;/complexType>
     *                                                 &lt;/element>
     *                                               &lt;/sequence>
     *                                               &lt;attribute name="status" type="{http://www.w3.org/2001/XMLSchema}string" />
     *                                               &lt;attribute name="code" type="{http://www.w3.org/2001/XMLSchema}string" />
     *                                               &lt;attribute name="name" type="{http://www.w3.org/2001/XMLSchema}string" />
     *                                             &lt;/restriction>
     *                                           &lt;/complexContent>
     *                                         &lt;/complexType>
     *                                       &lt;/element>
     *                                     &lt;/sequence>
     *                                   &lt;/restriction>
     *                                 &lt;/complexContent>
     *                               &lt;/complexType>
     *                             &lt;/element>
     *                           &lt;/sequence>
     *                           &lt;attribute name="checkOut" type="{http://www.w3.org/2001/XMLSchema}date" />
     *                           &lt;attribute name="checkIn" type="{http://www.w3.org/2001/XMLSchema}date" />
     *                           &lt;attribute name="code" type="{http://www.w3.org/2001/XMLSchema}int" />
     *                           &lt;attribute name="name" type="{http://www.w3.org/2001/XMLSchema}string" />
     *                           &lt;attribute name="destinationCode" type="{http://www.w3.org/2001/XMLSchema}string" />
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                 &lt;/sequence>
     *                 &lt;attribute name="reference" type="{http://www.w3.org/2001/XMLSchema}string" />
     *                 &lt;attribute name="clientReference" type="{http://www.w3.org/2001/XMLSchema}string" />
     *                 &lt;attribute name="creationDate" type="{http://www.w3.org/2001/XMLSchema}date" />
     *                 &lt;attribute name="status" type="{http://www.w3.org/2001/XMLSchema}string" />
     *                 &lt;attribute name="creationUser" type="{http://www.w3.org/2001/XMLSchema}string" />
     *                 &lt;attribute name="totalSellingRate" type="{http://www.w3.org/2001/XMLSchema}double" />
     *                 &lt;attribute name="totalNet" type="{http://www.w3.org/2001/XMLSchema}double" />
     *                 &lt;attribute name="pendingAmount" type="{http://www.w3.org/2001/XMLSchema}double" />
     *                 &lt;attribute name="currency" type="{http://www.w3.org/2001/XMLSchema}string" />
     *               &lt;/restriction>
     *             &lt;/complexContent>
     *           &lt;/complexType>
     *         &lt;/element>
     *       &lt;/sequence>
     *       &lt;attribute name="from" type="{http://www.w3.org/2001/XMLSchema}int" />
     *       &lt;attribute name="to" type="{http://www.w3.org/2001/XMLSchema}int" />
     *       &lt;attribute name="total" type="{http://www.w3.org/2001/XMLSchema}int" />
     *     &lt;/restriction>
     *   &lt;/complexContent>
     * &lt;/complexType>
     * </pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "booking"
    })
    public static class Bookings {

        @XmlElement(required = true)
        protected List<BookingRS.Booking> booking;
        @XmlAttribute(name = "from")
        protected Integer from;
        @XmlAttribute(name = "to")
        protected Integer to;
        @XmlAttribute(name = "total")
        protected Integer total;

        /**
         * Gets the value of the booking property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the booking property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getBooking().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link BookingListRS.Bookings.Booking }
         * 
         * 
         */
        public List<BookingRS.Booking> getBooking() {
            if (booking == null) {
                booking = new ArrayList<BookingRS.Booking>();
            }
            return this.booking;
        }

        /**
         * Obtiene el valor de la propiedad from.
         * 
         * @return
         *     possible object is
         *     {@link Integer }
         *     
         */
        public Integer getFrom() {
            return from;
        }

        /**
         * Define el valor de la propiedad from.
         * 
         * @param value
         *     allowed object is
         *     {@link Integer }
         *     
         */
        public void setFrom(Integer value) {
            this.from = value;
        }

        /**
         * Obtiene el valor de la propiedad to.
         * 
         * @return
         *     possible object is
         *     {@link Integer }
         *     
         */
        public Integer getTo() {
            return to;
        }

        /**
         * Define el valor de la propiedad to.
         * 
         * @param value
         *     allowed object is
         *     {@link Integer }
         *     
         */
        public void setTo(Integer value) {
            this.to = value;
        }

        /**
         * Obtiene el valor de la propiedad total.
         * 
         * @return
         *     possible object is
         *     {@link Integer }
         *     
         */
        public Integer getTotal() {
            return total;
        }

        /**
         * Define el valor de la propiedad total.
         * 
         * @param value
         *     allowed object is
         *     {@link Integer }
         *     
         */
        public void setTotal(Integer value) {
            this.total = value;
        }


        /**
         * <p>Clase Java para anonymous complex type.
         * 
         * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
         * 
         * <pre>
         * &lt;complexType>
         *   &lt;complexContent>
         *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *       &lt;sequence>
         *         &lt;element name="holder">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;attribute name="name" type="{http://www.w3.org/2001/XMLSchema}string" />
         *                 &lt;attribute name="surname" type="{http://www.w3.org/2001/XMLSchema}string" />
         *               &lt;/restriction>
         *             &lt;/complexContent>
         *           &lt;/complexType>
         *         &lt;/element>
         *         &lt;element name="hotel">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="rooms">
         *                     &lt;complexType>
         *                       &lt;complexContent>
         *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                           &lt;sequence>
         *                             &lt;element name="room" maxOccurs="unbounded">
         *                               &lt;complexType>
         *                                 &lt;complexContent>
         *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                                     &lt;sequence>
         *                                       &lt;element name="paxes">
         *                                         &lt;complexType>
         *                                           &lt;complexContent>
         *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                                               &lt;sequence>
         *                                                 &lt;element name="pax" maxOccurs="unbounded">
         *                                                   &lt;complexType>
         *                                                     &lt;complexContent>
         *                                                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                                                         &lt;attribute name="roomId" type="{http://www.w3.org/2001/XMLSchema}int" />
         *                                                         &lt;attribute name="type" type="{http://www.w3.org/2001/XMLSchema}string" />
         *                                                         &lt;attribute name="name" type="{http://www.w3.org/2001/XMLSchema}string" />
         *                                                         &lt;attribute name="surname" type="{http://www.w3.org/2001/XMLSchema}string" />
         *                                                       &lt;/restriction>
         *                                                     &lt;/complexContent>
         *                                                   &lt;/complexType>
         *                                                 &lt;/element>
         *                                               &lt;/sequence>
         *                                             &lt;/restriction>
         *                                           &lt;/complexContent>
         *                                         &lt;/complexType>
         *                                       &lt;/element>
         *                                       &lt;element name="rates">
         *                                         &lt;complexType>
         *                                           &lt;complexContent>
         *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                                               &lt;sequence>
         *                                                 &lt;element name="rate">
         *                                                   &lt;complexType>
         *                                                     &lt;complexContent>
         *                                                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                                                         &lt;attribute name="amount" type="{http://www.w3.org/2001/XMLSchema}double" />
         *                                                         &lt;attribute name="paymentType" type="{http://www.w3.org/2001/XMLSchema}string" />
         *                                                         &lt;attribute name="boardCode" type="{http://www.w3.org/2001/XMLSchema}string" />
         *                                                         &lt;attribute name="rooms" type="{http://www.w3.org/2001/XMLSchema}int" />
         *                                                       &lt;/restriction>
         *                                                     &lt;/complexContent>
         *                                                   &lt;/complexType>
         *                                                 &lt;/element>
         *                                               &lt;/sequence>
         *                                             &lt;/restriction>
         *                                           &lt;/complexContent>
         *                                         &lt;/complexType>
         *                                       &lt;/element>
         *                                     &lt;/sequence>
         *                                     &lt;attribute name="status" type="{http://www.w3.org/2001/XMLSchema}string" />
         *                                     &lt;attribute name="code" type="{http://www.w3.org/2001/XMLSchema}string" />
         *                                     &lt;attribute name="name" type="{http://www.w3.org/2001/XMLSchema}string" />
         *                                   &lt;/restriction>
         *                                 &lt;/complexContent>
         *                               &lt;/complexType>
         *                             &lt;/element>
         *                           &lt;/sequence>
         *                         &lt;/restriction>
         *                       &lt;/complexContent>
         *                     &lt;/complexType>
         *                   &lt;/element>
         *                 &lt;/sequence>
         *                 &lt;attribute name="checkOut" type="{http://www.w3.org/2001/XMLSchema}date" />
         *                 &lt;attribute name="checkIn" type="{http://www.w3.org/2001/XMLSchema}date" />
         *                 &lt;attribute name="code" type="{http://www.w3.org/2001/XMLSchema}int" />
         *                 &lt;attribute name="name" type="{http://www.w3.org/2001/XMLSchema}string" />
         *                 &lt;attribute name="destinationCode" type="{http://www.w3.org/2001/XMLSchema}string" />
         *               &lt;/restriction>
         *             &lt;/complexContent>
         *           &lt;/complexType>
         *         &lt;/element>
         *       &lt;/sequence>
         *       &lt;attribute name="reference" type="{http://www.w3.org/2001/XMLSchema}string" />
         *       &lt;attribute name="clientReference" type="{http://www.w3.org/2001/XMLSchema}string" />
         *       &lt;attribute name="creationDate" type="{http://www.w3.org/2001/XMLSchema}date" />
         *       &lt;attribute name="status" type="{http://www.w3.org/2001/XMLSchema}string" />
         *       &lt;attribute name="creationUser" type="{http://www.w3.org/2001/XMLSchema}string" />
         *       &lt;attribute name="totalSellingRate" type="{http://www.w3.org/2001/XMLSchema}double" />
         *       &lt;attribute name="totalNet" type="{http://www.w3.org/2001/XMLSchema}double" />
         *       &lt;attribute name="pendingAmount" type="{http://www.w3.org/2001/XMLSchema}double" />
         *       &lt;attribute name="currency" type="{http://www.w3.org/2001/XMLSchema}string" />
         *     &lt;/restriction>
         *   &lt;/complexContent>
         * &lt;/complexType>
         * </pre>
         * 
         * 
         */
        @XmlAccessorType(XmlAccessType.FIELD)
        @XmlType(name = "", propOrder = {
            "holder",
            "hotel"
        })
        public static class Booking {

            @XmlElement(required = true)
            protected BookingListRS.Bookings.Booking.Holder holder;
            @XmlElement(required = true)
            protected BookingListRS.Bookings.Booking.Hotel hotel;
            @XmlAttribute(name = "reference")
            protected String reference;
            @XmlAttribute(name = "clientReference")
            protected String clientReference;
            @XmlAttribute(name = "creationDate")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar creationDate;
            @XmlAttribute(name = "status")
            protected String status;
            @XmlAttribute(name = "creationUser")
            protected String creationUser;
            @XmlAttribute(name = "totalSellingRate")
            protected Double totalSellingRate;
            @XmlAttribute(name = "totalNet")
            protected Double totalNet;
            @XmlAttribute(name = "pendingAmount")
            protected Double pendingAmount;
            @XmlAttribute(name = "currency")
            protected String currency;

            /**
             * Obtiene el valor de la propiedad holder.
             * 
             * @return
             *     possible object is
             *     {@link BookingListRS.Bookings.Booking.Holder }
             *     
             */
            public BookingListRS.Bookings.Booking.Holder getHolder() {
                return holder;
            }

            /**
             * Define el valor de la propiedad holder.
             * 
             * @param value
             *     allowed object is
             *     {@link BookingListRS.Bookings.Booking.Holder }
             *     
             */
            public void setHolder(BookingListRS.Bookings.Booking.Holder value) {
                this.holder = value;
            }

            /**
             * Obtiene el valor de la propiedad hotel.
             * 
             * @return
             *     possible object is
             *     {@link BookingListRS.Bookings.Booking.Hotel }
             *     
             */
            public BookingListRS.Bookings.Booking.Hotel getHotel() {
                return hotel;
            }

            /**
             * Define el valor de la propiedad hotel.
             * 
             * @param value
             *     allowed object is
             *     {@link BookingListRS.Bookings.Booking.Hotel }
             *     
             */
            public void setHotel(BookingListRS.Bookings.Booking.Hotel value) {
                this.hotel = value;
            }

            /**
             * Obtiene el valor de la propiedad reference.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getReference() {
                return reference;
            }

            /**
             * Define el valor de la propiedad reference.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setReference(String value) {
                this.reference = value;
            }

            /**
             * Obtiene el valor de la propiedad clientReference.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getClientReference() {
                return clientReference;
            }

            /**
             * Define el valor de la propiedad clientReference.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setClientReference(String value) {
                this.clientReference = value;
            }

            /**
             * Obtiene el valor de la propiedad creationDate.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getCreationDate() {
                return creationDate;
            }

            /**
             * Define el valor de la propiedad creationDate.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setCreationDate(XMLGregorianCalendar value) {
                this.creationDate = value;
            }

            /**
             * Obtiene el valor de la propiedad status.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getStatus() {
                return status;
            }

            /**
             * Define el valor de la propiedad status.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setStatus(String value) {
                this.status = value;
            }

            /**
             * Obtiene el valor de la propiedad creationUser.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCreationUser() {
                return creationUser;
            }

            /**
             * Define el valor de la propiedad creationUser.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCreationUser(String value) {
                this.creationUser = value;
            }

            /**
             * Obtiene el valor de la propiedad totalSellingRate.
             * 
             * @return
             *     possible object is
             *     {@link Double }
             *     
             */
            public Double getTotalSellingRate() {
                return totalSellingRate;
            }

            /**
             * Define el valor de la propiedad totalSellingRate.
             * 
             * @param value
             *     allowed object is
             *     {@link Double }
             *     
             */
            public void setTotalSellingRate(Double value) {
                this.totalSellingRate = value;
            }

            /**
             * Obtiene el valor de la propiedad totalNet.
             * 
             * @return
             *     possible object is
             *     {@link Double }
             *     
             */
            public Double getTotalNet() {
                return totalNet;
            }

            /**
             * Define el valor de la propiedad totalNet.
             * 
             * @param value
             *     allowed object is
             *     {@link Double }
             *     
             */
            public void setTotalNet(Double value) {
                this.totalNet = value;
            }

            /**
             * Obtiene el valor de la propiedad pendingAmount.
             * 
             * @return
             *     possible object is
             *     {@link Double }
             *     
             */
            public Double getPendingAmount() {
                return pendingAmount;
            }

            /**
             * Define el valor de la propiedad pendingAmount.
             * 
             * @param value
             *     allowed object is
             *     {@link Double }
             *     
             */
            public void setPendingAmount(Double value) {
                this.pendingAmount = value;
            }

            /**
             * Obtiene el valor de la propiedad currency.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCurrency() {
                return currency;
            }

            /**
             * Define el valor de la propiedad currency.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCurrency(String value) {
                this.currency = value;
            }


            /**
             * <p>Clase Java para anonymous complex type.
             * 
             * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
             * 
             * <pre>
             * &lt;complexType>
             *   &lt;complexContent>
             *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *       &lt;attribute name="name" type="{http://www.w3.org/2001/XMLSchema}string" />
             *       &lt;attribute name="surname" type="{http://www.w3.org/2001/XMLSchema}string" />
             *     &lt;/restriction>
             *   &lt;/complexContent>
             * &lt;/complexType>
             * </pre>
             * 
             * 
             */
            @XmlAccessorType(XmlAccessType.FIELD)
            @XmlType(name = "")
            public static class Holder {

                @XmlAttribute(name = "name")
                protected String name;
                @XmlAttribute(name = "surname")
                protected String surname;

                /**
                 * Obtiene el valor de la propiedad name.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getName() {
                    return name;
                }

                /**
                 * Define el valor de la propiedad name.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setName(String value) {
                    this.name = value;
                }

                /**
                 * Obtiene el valor de la propiedad surname.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getSurname() {
                    return surname;
                }

                /**
                 * Define el valor de la propiedad surname.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setSurname(String value) {
                    this.surname = value;
                }

            }


            /**
             * <p>Clase Java para anonymous complex type.
             * 
             * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
             * 
             * <pre>
             * &lt;complexType>
             *   &lt;complexContent>
             *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *       &lt;sequence>
             *         &lt;element name="rooms">
             *           &lt;complexType>
             *             &lt;complexContent>
             *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                 &lt;sequence>
             *                   &lt;element name="room" maxOccurs="unbounded">
             *                     &lt;complexType>
             *                       &lt;complexContent>
             *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                           &lt;sequence>
             *                             &lt;element name="paxes">
             *                               &lt;complexType>
             *                                 &lt;complexContent>
             *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                                     &lt;sequence>
             *                                       &lt;element name="pax" maxOccurs="unbounded">
             *                                         &lt;complexType>
             *                                           &lt;complexContent>
             *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                                               &lt;attribute name="roomId" type="{http://www.w3.org/2001/XMLSchema}int" />
             *                                               &lt;attribute name="type" type="{http://www.w3.org/2001/XMLSchema}string" />
             *                                               &lt;attribute name="name" type="{http://www.w3.org/2001/XMLSchema}string" />
             *                                               &lt;attribute name="surname" type="{http://www.w3.org/2001/XMLSchema}string" />
             *                                             &lt;/restriction>
             *                                           &lt;/complexContent>
             *                                         &lt;/complexType>
             *                                       &lt;/element>
             *                                     &lt;/sequence>
             *                                   &lt;/restriction>
             *                                 &lt;/complexContent>
             *                               &lt;/complexType>
             *                             &lt;/element>
             *                             &lt;element name="rates">
             *                               &lt;complexType>
             *                                 &lt;complexContent>
             *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                                     &lt;sequence>
             *                                       &lt;element name="rate">
             *                                         &lt;complexType>
             *                                           &lt;complexContent>
             *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                                               &lt;attribute name="amount" type="{http://www.w3.org/2001/XMLSchema}double" />
             *                                               &lt;attribute name="paymentType" type="{http://www.w3.org/2001/XMLSchema}string" />
             *                                               &lt;attribute name="boardCode" type="{http://www.w3.org/2001/XMLSchema}string" />
             *                                               &lt;attribute name="rooms" type="{http://www.w3.org/2001/XMLSchema}int" />
             *                                             &lt;/restriction>
             *                                           &lt;/complexContent>
             *                                         &lt;/complexType>
             *                                       &lt;/element>
             *                                     &lt;/sequence>
             *                                   &lt;/restriction>
             *                                 &lt;/complexContent>
             *                               &lt;/complexType>
             *                             &lt;/element>
             *                           &lt;/sequence>
             *                           &lt;attribute name="status" type="{http://www.w3.org/2001/XMLSchema}string" />
             *                           &lt;attribute name="code" type="{http://www.w3.org/2001/XMLSchema}string" />
             *                           &lt;attribute name="name" type="{http://www.w3.org/2001/XMLSchema}string" />
             *                         &lt;/restriction>
             *                       &lt;/complexContent>
             *                     &lt;/complexType>
             *                   &lt;/element>
             *                 &lt;/sequence>
             *               &lt;/restriction>
             *             &lt;/complexContent>
             *           &lt;/complexType>
             *         &lt;/element>
             *       &lt;/sequence>
             *       &lt;attribute name="checkOut" type="{http://www.w3.org/2001/XMLSchema}date" />
             *       &lt;attribute name="checkIn" type="{http://www.w3.org/2001/XMLSchema}date" />
             *       &lt;attribute name="code" type="{http://www.w3.org/2001/XMLSchema}int" />
             *       &lt;attribute name="name" type="{http://www.w3.org/2001/XMLSchema}string" />
             *       &lt;attribute name="destinationCode" type="{http://www.w3.org/2001/XMLSchema}string" />
             *     &lt;/restriction>
             *   &lt;/complexContent>
             * &lt;/complexType>
             * </pre>
             * 
             * 
             */
            @XmlAccessorType(XmlAccessType.FIELD)
            @XmlType(name = "", propOrder = {
                "rooms"
            })
            public static class Hotel {

                @XmlElement(required = true)
                protected BookingListRS.Bookings.Booking.Hotel.Rooms rooms;
                @XmlAttribute(name = "checkOut")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar checkOut;
                @XmlAttribute(name = "checkIn")
                @XmlSchemaType(name = "date")
                protected XMLGregorianCalendar checkIn;
                @XmlAttribute(name = "code")
                protected Integer code;
                @XmlAttribute(name = "name")
                protected String name;
                @XmlAttribute(name = "destinationCode")
                protected String destinationCode;

                /**
                 * Obtiene el valor de la propiedad rooms.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BookingListRS.Bookings.Booking.Hotel.Rooms }
                 *     
                 */
                public BookingListRS.Bookings.Booking.Hotel.Rooms getRooms() {
                    return rooms;
                }

                /**
                 * Define el valor de la propiedad rooms.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BookingListRS.Bookings.Booking.Hotel.Rooms }
                 *     
                 */
                public void setRooms(BookingListRS.Bookings.Booking.Hotel.Rooms value) {
                    this.rooms = value;
                }

                /**
                 * Obtiene el valor de la propiedad checkOut.
                 * 
                 * @return
                 *     possible object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public XMLGregorianCalendar getCheckOut() {
                    return checkOut;
                }

                /**
                 * Define el valor de la propiedad checkOut.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public void setCheckOut(XMLGregorianCalendar value) {
                    this.checkOut = value;
                }

                /**
                 * Obtiene el valor de la propiedad checkIn.
                 * 
                 * @return
                 *     possible object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public XMLGregorianCalendar getCheckIn() {
                    return checkIn;
                }

                /**
                 * Define el valor de la propiedad checkIn.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link XMLGregorianCalendar }
                 *     
                 */
                public void setCheckIn(XMLGregorianCalendar value) {
                    this.checkIn = value;
                }

                /**
                 * Obtiene el valor de la propiedad code.
                 * 
                 * @return
                 *     possible object is
                 *     {@link Integer }
                 *     
                 */
                public Integer getCode() {
                    return code;
                }

                /**
                 * Define el valor de la propiedad code.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link Integer }
                 *     
                 */
                public void setCode(Integer value) {
                    this.code = value;
                }

                /**
                 * Obtiene el valor de la propiedad name.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getName() {
                    return name;
                }

                /**
                 * Define el valor de la propiedad name.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setName(String value) {
                    this.name = value;
                }

                /**
                 * Obtiene el valor de la propiedad destinationCode.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getDestinationCode() {
                    return destinationCode;
                }

                /**
                 * Define el valor de la propiedad destinationCode.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setDestinationCode(String value) {
                    this.destinationCode = value;
                }


                /**
                 * <p>Clase Java para anonymous complex type.
                 * 
                 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
                 * 
                 * <pre>
                 * &lt;complexType>
                 *   &lt;complexContent>
                 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                 *       &lt;sequence>
                 *         &lt;element name="room" maxOccurs="unbounded">
                 *           &lt;complexType>
                 *             &lt;complexContent>
                 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                 *                 &lt;sequence>
                 *                   &lt;element name="paxes">
                 *                     &lt;complexType>
                 *                       &lt;complexContent>
                 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                 *                           &lt;sequence>
                 *                             &lt;element name="pax" maxOccurs="unbounded">
                 *                               &lt;complexType>
                 *                                 &lt;complexContent>
                 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                 *                                     &lt;attribute name="roomId" type="{http://www.w3.org/2001/XMLSchema}int" />
                 *                                     &lt;attribute name="type" type="{http://www.w3.org/2001/XMLSchema}string" />
                 *                                     &lt;attribute name="name" type="{http://www.w3.org/2001/XMLSchema}string" />
                 *                                     &lt;attribute name="surname" type="{http://www.w3.org/2001/XMLSchema}string" />
                 *                                   &lt;/restriction>
                 *                                 &lt;/complexContent>
                 *                               &lt;/complexType>
                 *                             &lt;/element>
                 *                           &lt;/sequence>
                 *                         &lt;/restriction>
                 *                       &lt;/complexContent>
                 *                     &lt;/complexType>
                 *                   &lt;/element>
                 *                   &lt;element name="rates">
                 *                     &lt;complexType>
                 *                       &lt;complexContent>
                 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                 *                           &lt;sequence>
                 *                             &lt;element name="rate">
                 *                               &lt;complexType>
                 *                                 &lt;complexContent>
                 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                 *                                     &lt;attribute name="amount" type="{http://www.w3.org/2001/XMLSchema}double" />
                 *                                     &lt;attribute name="paymentType" type="{http://www.w3.org/2001/XMLSchema}string" />
                 *                                     &lt;attribute name="boardCode" type="{http://www.w3.org/2001/XMLSchema}string" />
                 *                                     &lt;attribute name="rooms" type="{http://www.w3.org/2001/XMLSchema}int" />
                 *                                   &lt;/restriction>
                 *                                 &lt;/complexContent>
                 *                               &lt;/complexType>
                 *                             &lt;/element>
                 *                           &lt;/sequence>
                 *                         &lt;/restriction>
                 *                       &lt;/complexContent>
                 *                     &lt;/complexType>
                 *                   &lt;/element>
                 *                 &lt;/sequence>
                 *                 &lt;attribute name="status" type="{http://www.w3.org/2001/XMLSchema}string" />
                 *                 &lt;attribute name="code" type="{http://www.w3.org/2001/XMLSchema}string" />
                 *                 &lt;attribute name="name" type="{http://www.w3.org/2001/XMLSchema}string" />
                 *               &lt;/restriction>
                 *             &lt;/complexContent>
                 *           &lt;/complexType>
                 *         &lt;/element>
                 *       &lt;/sequence>
                 *     &lt;/restriction>
                 *   &lt;/complexContent>
                 * &lt;/complexType>
                 * </pre>
                 * 
                 * 
                 */
                @XmlAccessorType(XmlAccessType.FIELD)
                @XmlType(name = "", propOrder = {
                    "room"
                })
                public static class Rooms {

                    @XmlElement(required = true)
                    protected List<BookingListRS.Bookings.Booking.Hotel.Rooms.Room> room;

                    /**
                     * Gets the value of the room property.
                     * 
                     * <p>
                     * This accessor method returns a reference to the live list,
                     * not a snapshot. Therefore any modification you make to the
                     * returned list will be present inside the JAXB object.
                     * This is why there is not a <CODE>set</CODE> method for the room property.
                     * 
                     * <p>
                     * For example, to add a new item, do as follows:
                     * <pre>
                     *    getRoom().add(newItem);
                     * </pre>
                     * 
                     * 
                     * <p>
                     * Objects of the following type(s) are allowed in the list
                     * {@link BookingListRS.Bookings.Booking.Hotel.Rooms.Room }
                     * 
                     * 
                     */
                    public List<BookingListRS.Bookings.Booking.Hotel.Rooms.Room> getRoom() {
                        if (room == null) {
                            room = new ArrayList<BookingListRS.Bookings.Booking.Hotel.Rooms.Room>();
                        }
                        return this.room;
                    }


                    /**
                     * <p>Clase Java para anonymous complex type.
                     * 
                     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
                     * 
                     * <pre>
                     * &lt;complexType>
                     *   &lt;complexContent>
                     *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                     *       &lt;sequence>
                     *         &lt;element name="paxes">
                     *           &lt;complexType>
                     *             &lt;complexContent>
                     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                     *                 &lt;sequence>
                     *                   &lt;element name="pax" maxOccurs="unbounded">
                     *                     &lt;complexType>
                     *                       &lt;complexContent>
                     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                     *                           &lt;attribute name="roomId" type="{http://www.w3.org/2001/XMLSchema}int" />
                     *                           &lt;attribute name="type" type="{http://www.w3.org/2001/XMLSchema}string" />
                     *                           &lt;attribute name="name" type="{http://www.w3.org/2001/XMLSchema}string" />
                     *                           &lt;attribute name="surname" type="{http://www.w3.org/2001/XMLSchema}string" />
                     *                         &lt;/restriction>
                     *                       &lt;/complexContent>
                     *                     &lt;/complexType>
                     *                   &lt;/element>
                     *                 &lt;/sequence>
                     *               &lt;/restriction>
                     *             &lt;/complexContent>
                     *           &lt;/complexType>
                     *         &lt;/element>
                     *         &lt;element name="rates">
                     *           &lt;complexType>
                     *             &lt;complexContent>
                     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                     *                 &lt;sequence>
                     *                   &lt;element name="rate">
                     *                     &lt;complexType>
                     *                       &lt;complexContent>
                     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                     *                           &lt;attribute name="amount" type="{http://www.w3.org/2001/XMLSchema}double" />
                     *                           &lt;attribute name="paymentType" type="{http://www.w3.org/2001/XMLSchema}string" />
                     *                           &lt;attribute name="boardCode" type="{http://www.w3.org/2001/XMLSchema}string" />
                     *                           &lt;attribute name="rooms" type="{http://www.w3.org/2001/XMLSchema}int" />
                     *                         &lt;/restriction>
                     *                       &lt;/complexContent>
                     *                     &lt;/complexType>
                     *                   &lt;/element>
                     *                 &lt;/sequence>
                     *               &lt;/restriction>
                     *             &lt;/complexContent>
                     *           &lt;/complexType>
                     *         &lt;/element>
                     *       &lt;/sequence>
                     *       &lt;attribute name="status" type="{http://www.w3.org/2001/XMLSchema}string" />
                     *       &lt;attribute name="code" type="{http://www.w3.org/2001/XMLSchema}string" />
                     *       &lt;attribute name="name" type="{http://www.w3.org/2001/XMLSchema}string" />
                     *     &lt;/restriction>
                     *   &lt;/complexContent>
                     * &lt;/complexType>
                     * </pre>
                     * 
                     * 
                     */
                    @XmlAccessorType(XmlAccessType.FIELD)
                    @XmlType(name = "", propOrder = {
                        "paxes",
                        "rates"
                    })
                    public static class Room {

                        @XmlElement(required = true)
                        protected BookingListRS.Bookings.Booking.Hotel.Rooms.Room.Paxes paxes;
                        @XmlElement(required = true)
                        protected BookingListRS.Bookings.Booking.Hotel.Rooms.Room.Rates rates;
                        @XmlAttribute(name = "status")
                        protected String status;
                        @XmlAttribute(name = "code")
                        protected String code;
                        @XmlAttribute(name = "name")
                        protected String name;

                        /**
                         * Obtiene el valor de la propiedad paxes.
                         * 
                         * @return
                         *     possible object is
                         *     {@link BookingListRS.Bookings.Booking.Hotel.Rooms.Room.Paxes }
                         *     
                         */
                        public BookingListRS.Bookings.Booking.Hotel.Rooms.Room.Paxes getPaxes() {
                            return paxes;
                        }

                        /**
                         * Define el valor de la propiedad paxes.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link BookingListRS.Bookings.Booking.Hotel.Rooms.Room.Paxes }
                         *     
                         */
                        public void setPaxes(BookingListRS.Bookings.Booking.Hotel.Rooms.Room.Paxes value) {
                            this.paxes = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad rates.
                         * 
                         * @return
                         *     possible object is
                         *     {@link BookingListRS.Bookings.Booking.Hotel.Rooms.Room.Rates }
                         *     
                         */
                        public BookingListRS.Bookings.Booking.Hotel.Rooms.Room.Rates getRates() {
                            return rates;
                        }

                        /**
                         * Define el valor de la propiedad rates.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link BookingListRS.Bookings.Booking.Hotel.Rooms.Room.Rates }
                         *     
                         */
                        public void setRates(BookingListRS.Bookings.Booking.Hotel.Rooms.Room.Rates value) {
                            this.rates = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad status.
                         * 
                         * @return
                         *     possible object is
                         *     {@link String }
                         *     
                         */
                        public String getStatus() {
                            return status;
                        }

                        /**
                         * Define el valor de la propiedad status.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link String }
                         *     
                         */
                        public void setStatus(String value) {
                            this.status = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad code.
                         * 
                         * @return
                         *     possible object is
                         *     {@link String }
                         *     
                         */
                        public String getCode() {
                            return code;
                        }

                        /**
                         * Define el valor de la propiedad code.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link String }
                         *     
                         */
                        public void setCode(String value) {
                            this.code = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad name.
                         * 
                         * @return
                         *     possible object is
                         *     {@link String }
                         *     
                         */
                        public String getName() {
                            return name;
                        }

                        /**
                         * Define el valor de la propiedad name.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link String }
                         *     
                         */
                        public void setName(String value) {
                            this.name = value;
                        }


                        /**
                         * <p>Clase Java para anonymous complex type.
                         * 
                         * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
                         * 
                         * <pre>
                         * &lt;complexType>
                         *   &lt;complexContent>
                         *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                         *       &lt;sequence>
                         *         &lt;element name="pax" maxOccurs="unbounded">
                         *           &lt;complexType>
                         *             &lt;complexContent>
                         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                         *                 &lt;attribute name="roomId" type="{http://www.w3.org/2001/XMLSchema}int" />
                         *                 &lt;attribute name="type" type="{http://www.w3.org/2001/XMLSchema}string" />
                         *                 &lt;attribute name="name" type="{http://www.w3.org/2001/XMLSchema}string" />
                         *                 &lt;attribute name="surname" type="{http://www.w3.org/2001/XMLSchema}string" />
                         *               &lt;/restriction>
                         *             &lt;/complexContent>
                         *           &lt;/complexType>
                         *         &lt;/element>
                         *       &lt;/sequence>
                         *     &lt;/restriction>
                         *   &lt;/complexContent>
                         * &lt;/complexType>
                         * </pre>
                         * 
                         * 
                         */
                        @XmlAccessorType(XmlAccessType.FIELD)
                        @XmlType(name = "", propOrder = {
                            "pax"
                        })
                        public static class Paxes {

                            @XmlElement(required = true)
                            protected List<BookingListRS.Bookings.Booking.Hotel.Rooms.Room.Paxes.Pax> pax;

                            /**
                             * Gets the value of the pax property.
                             * 
                             * <p>
                             * This accessor method returns a reference to the live list,
                             * not a snapshot. Therefore any modification you make to the
                             * returned list will be present inside the JAXB object.
                             * This is why there is not a <CODE>set</CODE> method for the pax property.
                             * 
                             * <p>
                             * For example, to add a new item, do as follows:
                             * <pre>
                             *    getPax().add(newItem);
                             * </pre>
                             * 
                             * 
                             * <p>
                             * Objects of the following type(s) are allowed in the list
                             * {@link BookingListRS.Bookings.Booking.Hotel.Rooms.Room.Paxes.Pax }
                             * 
                             * 
                             */
                            public List<BookingListRS.Bookings.Booking.Hotel.Rooms.Room.Paxes.Pax> getPax() {
                                if (pax == null) {
                                    pax = new ArrayList<BookingListRS.Bookings.Booking.Hotel.Rooms.Room.Paxes.Pax>();
                                }
                                return this.pax;
                            }


                            /**
                             * <p>Clase Java para anonymous complex type.
                             * 
                             * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
                             * 
                             * <pre>
                             * &lt;complexType>
                             *   &lt;complexContent>
                             *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                             *       &lt;attribute name="roomId" type="{http://www.w3.org/2001/XMLSchema}int" />
                             *       &lt;attribute name="type" type="{http://www.w3.org/2001/XMLSchema}string" />
                             *       &lt;attribute name="name" type="{http://www.w3.org/2001/XMLSchema}string" />
                             *       &lt;attribute name="surname" type="{http://www.w3.org/2001/XMLSchema}string" />
                             *     &lt;/restriction>
                             *   &lt;/complexContent>
                             * &lt;/complexType>
                             * </pre>
                             * 
                             * 
                             */
                            @XmlAccessorType(XmlAccessType.FIELD)
                            @XmlType(name = "")
                            public static class Pax {

                                @XmlAttribute(name = "roomId")
                                protected Integer roomId;
                                @XmlAttribute(name = "type")
                                protected String type;
                                @XmlAttribute(name = "name")
                                protected String name;
                                @XmlAttribute(name = "surname")
                                protected String surname;

                                /**
                                 * Obtiene el valor de la propiedad roomId.
                                 * 
                                 * @return
                                 *     possible object is
                                 *     {@link Integer }
                                 *     
                                 */
                                public Integer getRoomId() {
                                    return roomId;
                                }

                                /**
                                 * Define el valor de la propiedad roomId.
                                 * 
                                 * @param value
                                 *     allowed object is
                                 *     {@link Integer }
                                 *     
                                 */
                                public void setRoomId(Integer value) {
                                    this.roomId = value;
                                }

                                /**
                                 * Obtiene el valor de la propiedad type.
                                 * 
                                 * @return
                                 *     possible object is
                                 *     {@link String }
                                 *     
                                 */
                                public String getType() {
                                    return type;
                                }

                                /**
                                 * Define el valor de la propiedad type.
                                 * 
                                 * @param value
                                 *     allowed object is
                                 *     {@link String }
                                 *     
                                 */
                                public void setType(String value) {
                                    this.type = value;
                                }

                                /**
                                 * Obtiene el valor de la propiedad name.
                                 * 
                                 * @return
                                 *     possible object is
                                 *     {@link String }
                                 *     
                                 */
                                public String getName() {
                                    return name;
                                }

                                /**
                                 * Define el valor de la propiedad name.
                                 * 
                                 * @param value
                                 *     allowed object is
                                 *     {@link String }
                                 *     
                                 */
                                public void setName(String value) {
                                    this.name = value;
                                }

                                /**
                                 * Obtiene el valor de la propiedad surname.
                                 * 
                                 * @return
                                 *     possible object is
                                 *     {@link String }
                                 *     
                                 */
                                public String getSurname() {
                                    return surname;
                                }

                                /**
                                 * Define el valor de la propiedad surname.
                                 * 
                                 * @param value
                                 *     allowed object is
                                 *     {@link String }
                                 *     
                                 */
                                public void setSurname(String value) {
                                    this.surname = value;
                                }

                            }

                        }


                        /**
                         * <p>Clase Java para anonymous complex type.
                         * 
                         * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
                         * 
                         * <pre>
                         * &lt;complexType>
                         *   &lt;complexContent>
                         *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                         *       &lt;sequence>
                         *         &lt;element name="rate">
                         *           &lt;complexType>
                         *             &lt;complexContent>
                         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                         *                 &lt;attribute name="amount" type="{http://www.w3.org/2001/XMLSchema}double" />
                         *                 &lt;attribute name="paymentType" type="{http://www.w3.org/2001/XMLSchema}string" />
                         *                 &lt;attribute name="boardCode" type="{http://www.w3.org/2001/XMLSchema}string" />
                         *                 &lt;attribute name="rooms" type="{http://www.w3.org/2001/XMLSchema}int" />
                         *               &lt;/restriction>
                         *             &lt;/complexContent>
                         *           &lt;/complexType>
                         *         &lt;/element>
                         *       &lt;/sequence>
                         *     &lt;/restriction>
                         *   &lt;/complexContent>
                         * &lt;/complexType>
                         * </pre>
                         * 
                         * 
                         */
                        @XmlAccessorType(XmlAccessType.FIELD)
                        @XmlType(name = "", propOrder = {
                            "rate"
                        })
                        public static class Rates {

                            @XmlElement(required = true)
                            protected BookingListRS.Bookings.Booking.Hotel.Rooms.Room.Rates.Rate rate;

                            /**
                             * Obtiene el valor de la propiedad rate.
                             * 
                             * @return
                             *     possible object is
                             *     {@link BookingListRS.Bookings.Booking.Hotel.Rooms.Room.Rates.Rate }
                             *     
                             */
                            public BookingListRS.Bookings.Booking.Hotel.Rooms.Room.Rates.Rate getRate() {
                                return rate;
                            }

                            /**
                             * Define el valor de la propiedad rate.
                             * 
                             * @param value
                             *     allowed object is
                             *     {@link BookingListRS.Bookings.Booking.Hotel.Rooms.Room.Rates.Rate }
                             *     
                             */
                            public void setRate(BookingListRS.Bookings.Booking.Hotel.Rooms.Room.Rates.Rate value) {
                                this.rate = value;
                            }


                            /**
                             * <p>Clase Java para anonymous complex type.
                             * 
                             * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
                             * 
                             * <pre>
                             * &lt;complexType>
                             *   &lt;complexContent>
                             *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                             *       &lt;attribute name="amount" type="{http://www.w3.org/2001/XMLSchema}double" />
                             *       &lt;attribute name="paymentType" type="{http://www.w3.org/2001/XMLSchema}string" />
                             *       &lt;attribute name="boardCode" type="{http://www.w3.org/2001/XMLSchema}string" />
                             *       &lt;attribute name="rooms" type="{http://www.w3.org/2001/XMLSchema}int" />
                             *     &lt;/restriction>
                             *   &lt;/complexContent>
                             * &lt;/complexType>
                             * </pre>
                             * 
                             * 
                             */
                            @XmlAccessorType(XmlAccessType.FIELD)
                            @XmlType(name = "")
                            public static class Rate {

                                @XmlAttribute(name = "amount")
                                protected Double amount;
                                @XmlAttribute(name = "paymentType")
                                protected String paymentType;
                                @XmlAttribute(name = "boardCode")
                                protected String boardCode;
                                @XmlAttribute(name = "rooms")
                                protected Integer rooms;

                                /**
                                 * Obtiene el valor de la propiedad amount.
                                 * 
                                 * @return
                                 *     possible object is
                                 *     {@link Double }
                                 *     
                                 */
                                public Double getAmount() {
                                    return amount;
                                }

                                /**
                                 * Define el valor de la propiedad amount.
                                 * 
                                 * @param value
                                 *     allowed object is
                                 *     {@link Double }
                                 *     
                                 */
                                public void setAmount(Double value) {
                                    this.amount = value;
                                }

                                /**
                                 * Obtiene el valor de la propiedad paymentType.
                                 * 
                                 * @return
                                 *     possible object is
                                 *     {@link String }
                                 *     
                                 */
                                public String getPaymentType() {
                                    return paymentType;
                                }

                                /**
                                 * Define el valor de la propiedad paymentType.
                                 * 
                                 * @param value
                                 *     allowed object is
                                 *     {@link String }
                                 *     
                                 */
                                public void setPaymentType(String value) {
                                    this.paymentType = value;
                                }

                                /**
                                 * Obtiene el valor de la propiedad boardCode.
                                 * 
                                 * @return
                                 *     possible object is
                                 *     {@link String }
                                 *     
                                 */
                                public String getBoardCode() {
                                    return boardCode;
                                }

                                /**
                                 * Define el valor de la propiedad boardCode.
                                 * 
                                 * @param value
                                 *     allowed object is
                                 *     {@link String }
                                 *     
                                 */
                                public void setBoardCode(String value) {
                                    this.boardCode = value;
                                }

                                /**
                                 * Obtiene el valor de la propiedad rooms.
                                 * 
                                 * @return
                                 *     possible object is
                                 *     {@link Integer }
                                 *     
                                 */
                                public Integer getRooms() {
                                    return rooms;
                                }

                                /**
                                 * Define el valor de la propiedad rooms.
                                 * 
                                 * @param value
                                 *     allowed object is
                                 *     {@link Integer }
                                 *     
                                 */
                                public void setRooms(Integer value) {
                                    this.rooms = value;
                                }

                            }

                        }

                    }

                }

            }

        }

    }

}
