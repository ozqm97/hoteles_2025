//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.2.8-b130911.1802 
// Visite <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2017.08.08 a las 04:39:16 PM CDT 
//


package com.contravel.globalizer.hoteldo.info;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.bind.annotation.XmlValue;
import javax.xml.datatype.XMLGregorianCalendar;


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
 *         &lt;element name="Itinerary">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *                   &lt;element name="Currency">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="ISO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                           &lt;/sequence>
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                   &lt;element name="CurrencyCharge">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="ISO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                           &lt;/sequence>
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                   &lt;element name="Guest">
 *                     &lt;complexType>
 *                       &lt;simpleContent>
 *                         &lt;extension base="&lt;http://www.w3.org/2001/XMLSchema>string">
 *                           &lt;attribute name="Age" type="{http://www.w3.org/2001/XMLSchema}int" />
 *                           &lt;attribute name="LastName" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                           &lt;attribute name="Name" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                           &lt;attribute name="Id" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                         &lt;/extension>
 *                       &lt;/simpleContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                   &lt;element name="Services">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="HotelServices">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="Hotel" maxOccurs="unbounded" minOccurs="0">
 *                                         &lt;complexType>
 *                                           &lt;complexContent>
 *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                               &lt;sequence>
 *                                                 &lt;element name="Agents">
 *                                                   &lt;complexType>
 *                                                     &lt;complexContent>
 *                                                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                                         &lt;sequence>
 *                                                           &lt;element name="Saler">
 *                                                             &lt;complexType>
 *                                                               &lt;simpleContent>
 *                                                                 &lt;extension base="&lt;http://www.w3.org/2001/XMLSchema>string">
 *                                                                   &lt;attribute name="Id" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                                                                   &lt;attribute name="Name" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                                                                   &lt;attribute name="Email" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                                                                 &lt;/extension>
 *                                                               &lt;/simpleContent>
 *                                                             &lt;/complexType>
 *                                                           &lt;/element>
 *                                                         &lt;/sequence>
 *                                                       &lt;/restriction>
 *                                                     &lt;/complexContent>
 *                                                   &lt;/complexType>
 *                                                 &lt;/element>
 *                                                 &lt;element name="Booking">
 *                                                   &lt;complexType>
 *                                                     &lt;simpleContent>
 *                                                       &lt;extension base="&lt;http://www.w3.org/2001/XMLSchema>string">
 *                                                         &lt;attribute name="Availability" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                                                         &lt;attribute name="Book" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                                                         &lt;attribute name="Effective" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                                                         &lt;attribute name="Payment" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                                                         &lt;attribute name="Process" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                                                       &lt;/extension>
 *                                                     &lt;/simpleContent>
 *                                                   &lt;/complexType>
 *                                                 &lt;/element>
 *                                                 &lt;element name="Cancellation">
 *                                                   &lt;complexType>
 *                                                     &lt;complexContent>
 *                                                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                                         &lt;sequence>
 *                                                           &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                           &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                           &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                           &lt;element name="OtherReason" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                           &lt;element name="PenaltyNights" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *                                                           &lt;element name="PenaltyStartDate" type="{http://www.w3.org/2001/XMLSchema}dateTime"/>
 *                                                           &lt;element name="PolicyId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                         &lt;/sequence>
 *                                                       &lt;/restriction>
 *                                                     &lt;/complexContent>
 *                                                   &lt;/complexType>
 *                                                 &lt;/element>
 *                                                 &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *                                                 &lt;element name="Confirmation">
 *                                                   &lt;complexType>
 *                                                     &lt;simpleContent>
 *                                                       &lt;extension base="&lt;http://www.w3.org/2001/XMLSchema>string">
 *                                                         &lt;attribute name="DateTime" type="{http://www.w3.org/2001/XMLSchema}dateTime" />
 *                                                         &lt;attribute name="Number" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                                                       &lt;/extension>
 *                                                     &lt;/simpleContent>
 *                                                   &lt;/complexType>
 *                                                 &lt;/element>
 *                                                 &lt;element name="Guest">
 *                                                   &lt;complexType>
 *                                                     &lt;simpleContent>
 *                                                       &lt;extension base="&lt;http://www.w3.org/2001/XMLSchema>string">
 *                                                         &lt;attribute name="Age" type="{http://www.w3.org/2001/XMLSchema}int" />
 *                                                         &lt;attribute name="LastName" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                                                         &lt;attribute name="Name" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                                                       &lt;/extension>
 *                                                     &lt;/simpleContent>
 *                                                   &lt;/complexType>
 *                                                 &lt;/element>
 *                                                 &lt;element name="Hotel">
 *                                                   &lt;complexType>
 *                                                     &lt;complexContent>
 *                                                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                                         &lt;sequence>
 *                                                           &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}short"/>
 *                                                           &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                           &lt;element name="Address">
 *                                                             &lt;complexType>
 *                                                               &lt;complexContent>
 *                                                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                                                   &lt;sequence>
 *                                                                     &lt;element name="City">
 *                                                                       &lt;complexType>
 *                                                                         &lt;complexContent>
 *                                                                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                                                             &lt;sequence>
 *                                                                               &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                                               &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                                             &lt;/sequence>
 *                                                                           &lt;/restriction>
 *                                                                         &lt;/complexContent>
 *                                                                       &lt;/complexType>
 *                                                                     &lt;/element>
 *                                                                     &lt;element name="Country">
 *                                                                       &lt;complexType>
 *                                                                         &lt;complexContent>
 *                                                                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                                                             &lt;sequence>
 *                                                                               &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                                               &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                                             &lt;/sequence>
 *                                                                           &lt;/restriction>
 *                                                                         &lt;/complexContent>
 *                                                                       &lt;/complexType>
 *                                                                     &lt;/element>
 *                                                                     &lt;element name="GeoLocation">
 *                                                                       &lt;complexType>
 *                                                                         &lt;complexContent>
 *                                                                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                                                             &lt;sequence>
 *                                                                               &lt;element name="Distance" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *                                                                               &lt;element name="DistanceUnit" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                                               &lt;element name="Latitude" type="{http://www.w3.org/2001/XMLSchema}float"/>
 *                                                                               &lt;element name="Longitude" type="{http://www.w3.org/2001/XMLSchema}float"/>
 *                                                                             &lt;/sequence>
 *                                                                           &lt;/restriction>
 *                                                                         &lt;/complexContent>
 *                                                                       &lt;/complexType>
 *                                                                     &lt;/element>
 *                                                                     &lt;element name="State">
 *                                                                       &lt;complexType>
 *                                                                         &lt;complexContent>
 *                                                                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                                                             &lt;sequence>
 *                                                                               &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                                               &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                                             &lt;/sequence>
 *                                                                           &lt;/restriction>
 *                                                                         &lt;/complexContent>
 *                                                                       &lt;/complexType>
 *                                                                     &lt;/element>
 *                                                                     &lt;element name="Street" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                                     &lt;element name="ZipCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                                   &lt;/sequence>
 *                                                                 &lt;/restriction>
 *                                                               &lt;/complexContent>
 *                                                             &lt;/complexType>
 *                                                           &lt;/element>
 *                                                           &lt;element name="Category">
 *                                                             &lt;complexType>
 *                                                               &lt;complexContent>
 *                                                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                                                   &lt;sequence>
 *                                                                     &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                                     &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                                     &lt;element name="Activity" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                                   &lt;/sequence>
 *                                                                 &lt;/restriction>
 *                                                               &lt;/complexContent>
 *                                                             &lt;/complexType>
 *                                                           &lt;/element>
 *                                                           &lt;element name="MealPlan">
 *                                                             &lt;complexType>
 *                                                               &lt;complexContent>
 *                                                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                                                   &lt;sequence>
 *                                                                     &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                                     &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                                   &lt;/sequence>
 *                                                                 &lt;/restriction>
 *                                                               &lt;/complexContent>
 *                                                             &lt;/complexType>
 *                                                           &lt;/element>
 *                                                           &lt;element name="Room">
 *                                                             &lt;complexType>
 *                                                               &lt;complexContent>
 *                                                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                                                   &lt;sequence>
 *                                                                     &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                                     &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                                   &lt;/sequence>
 *                                                                 &lt;/restriction>
 *                                                               &lt;/complexContent>
 *                                                             &lt;/complexType>
 *                                                           &lt;/element>
 *                                                         &lt;/sequence>
 *                                                       &lt;/restriction>
 *                                                     &lt;/complexContent>
 *                                                   &lt;/complexType>
 *                                                 &lt;/element>
 *                                                 &lt;element name="Nights">
 *                                                   &lt;complexType>
 *                                                     &lt;complexContent>
 *                                                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                                         &lt;sequence>
 *                                                           &lt;element name="Night">
 *                                                             &lt;complexType>
 *                                                               &lt;complexContent>
 *                                                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                                                   &lt;sequence>
 *                                                                     &lt;element name="Date" type="{http://www.w3.org/2001/XMLSchema}dateTime"/>
 *                                                                     &lt;element name="GrossNormal" type="{http://www.w3.org/2001/XMLSchema}float"/>
 *                                                                     &lt;element name="GrossTotal" type="{http://www.w3.org/2001/XMLSchema}float"/>
 *                                                                     &lt;element name="Normal" type="{http://www.w3.org/2001/XMLSchema}float"/>
 *                                                                     &lt;element name="PromoId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                                     &lt;element name="Total" type="{http://www.w3.org/2001/XMLSchema}float"/>
 *                                                                   &lt;/sequence>
 *                                                                 &lt;/restriction>
 *                                                               &lt;/complexContent>
 *                                                             &lt;/complexType>
 *                                                           &lt;/element>
 *                                                         &lt;/sequence>
 *                                                       &lt;/restriction>
 *                                                     &lt;/complexContent>
 *                                                   &lt;/complexType>
 *                                                 &lt;/element>
 *                                                 &lt;element name="Notes">
 *                                                   &lt;complexType>
 *                                                     &lt;simpleContent>
 *                                                       &lt;extension base="&lt;http://www.w3.org/2001/XMLSchema>string">
 *                                                         &lt;attribute name="Client" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                                                         &lt;attribute name="Provider" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                                                       &lt;/extension>
 *                                                     &lt;/simpleContent>
 *                                                   &lt;/complexType>
 *                                                 &lt;/element>
 *                                                 &lt;element name="Paxes">
 *                                                   &lt;complexType>
 *                                                     &lt;complexContent>
 *                                                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                                         &lt;sequence>
 *                                                           &lt;element name="Adults" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                                                           &lt;element name="Children" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                                                           &lt;element name="Infant" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                                                           &lt;element name="Senior" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                                                         &lt;/sequence>
 *                                                       &lt;/restriction>
 *                                                     &lt;/complexContent>
 *                                                   &lt;/complexType>
 *                                                 &lt;/element>
 *                                               &lt;/sequence>
 *                                               &lt;attribute name="Count" type="{http://www.w3.org/2001/XMLSchema}int" />
 *                                               &lt;attribute name="IsPackage" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                                               &lt;attribute name="Number" type="{http://www.w3.org/2001/XMLSchema}int" />
 *                                               &lt;attribute name="ReservationId" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                                               &lt;attribute name="SaleDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" />
 *                                               &lt;attribute name="TotalNights" type="{http://www.w3.org/2001/XMLSchema}int" />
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
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                 &lt;/sequence>
 *                 &lt;attribute name="ContactType" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                 &lt;attribute name="Count" type="{http://www.w3.org/2001/XMLSchema}int" />
 *                 &lt;attribute name="IsOnline" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                 &lt;attribute name="Number" type="{http://www.w3.org/2001/XMLSchema}int" />
 *                 &lt;attribute name="PaymentDirect" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                 &lt;attribute name="PaymentsCount" type="{http://www.w3.org/2001/XMLSchema}int" />
 *                 &lt;attribute name="ReservationId" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                 &lt;attribute name="SaleDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" />
 *                 &lt;attribute name="ServicesCount" type="{http://www.w3.org/2001/XMLSchema}int" />
 *                 &lt;attribute name="AgencyReference" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                 &lt;attribute name="BookingReference" type="{http://www.w3.org/2001/XMLSchema}string" />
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
    "itinerary"
})
@XmlRootElement(name = "ItineraryResponse")
public class ItineraryResponse {

    @XmlElement(name = "Itinerary", required = true)
    protected ItineraryResponse.Itinerary itinerary;

    /**
     * Obtiene el valor de la propiedad itinerary.
     * 
     * @return
     *     possible object is
     *     {@link ItineraryResponse.Itinerary }
     *     
     */
    public ItineraryResponse.Itinerary getItinerary() {
        return itinerary;
    }

    /**
     * Define el valor de la propiedad itinerary.
     * 
     * @param value
     *     allowed object is
     *     {@link ItineraryResponse.Itinerary }
     *     
     */
    public void setItinerary(ItineraryResponse.Itinerary value) {
        this.itinerary = value;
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
     *         &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}double"/>
     *         &lt;element name="Currency">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="ISO" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                 &lt;/sequence>
     *               &lt;/restriction>
     *             &lt;/complexContent>
     *           &lt;/complexType>
     *         &lt;/element>
     *         &lt;element name="CurrencyCharge">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="ISO" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                 &lt;/sequence>
     *               &lt;/restriction>
     *             &lt;/complexContent>
     *           &lt;/complexType>
     *         &lt;/element>
     *         &lt;element name="Guest">
     *           &lt;complexType>
     *             &lt;simpleContent>
     *               &lt;extension base="&lt;http://www.w3.org/2001/XMLSchema>string">
     *                 &lt;attribute name="Age" type="{http://www.w3.org/2001/XMLSchema}int" />
     *                 &lt;attribute name="LastName" type="{http://www.w3.org/2001/XMLSchema}string" />
     *                 &lt;attribute name="Name" type="{http://www.w3.org/2001/XMLSchema}string" />
     *                 &lt;attribute name="Id" type="{http://www.w3.org/2001/XMLSchema}string" />
     *               &lt;/extension>
     *             &lt;/simpleContent>
     *           &lt;/complexType>
     *         &lt;/element>
     *         &lt;element name="Services">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="HotelServices">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="Hotel" maxOccurs="unbounded" minOccurs="0">
     *                               &lt;complexType>
     *                                 &lt;complexContent>
     *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                     &lt;sequence>
     *                                       &lt;element name="Agents">
     *                                         &lt;complexType>
     *                                           &lt;complexContent>
     *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                               &lt;sequence>
     *                                                 &lt;element name="Saler">
     *                                                   &lt;complexType>
     *                                                     &lt;simpleContent>
     *                                                       &lt;extension base="&lt;http://www.w3.org/2001/XMLSchema>string">
     *                                                         &lt;attribute name="Id" type="{http://www.w3.org/2001/XMLSchema}string" />
     *                                                         &lt;attribute name="Name" type="{http://www.w3.org/2001/XMLSchema}string" />
     *                                                         &lt;attribute name="Email" type="{http://www.w3.org/2001/XMLSchema}string" />
     *                                                       &lt;/extension>
     *                                                     &lt;/simpleContent>
     *                                                   &lt;/complexType>
     *                                                 &lt;/element>
     *                                               &lt;/sequence>
     *                                             &lt;/restriction>
     *                                           &lt;/complexContent>
     *                                         &lt;/complexType>
     *                                       &lt;/element>
     *                                       &lt;element name="Booking">
     *                                         &lt;complexType>
     *                                           &lt;simpleContent>
     *                                             &lt;extension base="&lt;http://www.w3.org/2001/XMLSchema>string">
     *                                               &lt;attribute name="Availability" type="{http://www.w3.org/2001/XMLSchema}string" />
     *                                               &lt;attribute name="Book" type="{http://www.w3.org/2001/XMLSchema}string" />
     *                                               &lt;attribute name="Effective" type="{http://www.w3.org/2001/XMLSchema}string" />
     *                                               &lt;attribute name="Payment" type="{http://www.w3.org/2001/XMLSchema}string" />
     *                                               &lt;attribute name="Process" type="{http://www.w3.org/2001/XMLSchema}string" />
     *                                             &lt;/extension>
     *                                           &lt;/simpleContent>
     *                                         &lt;/complexType>
     *                                       &lt;/element>
     *                                       &lt;element name="Cancellation">
     *                                         &lt;complexType>
     *                                           &lt;complexContent>
     *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                               &lt;sequence>
     *                                                 &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                 &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                 &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                 &lt;element name="OtherReason" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                 &lt;element name="PenaltyNights" type="{http://www.w3.org/2001/XMLSchema}double"/>
     *                                                 &lt;element name="PenaltyStartDate" type="{http://www.w3.org/2001/XMLSchema}dateTime"/>
     *                                                 &lt;element name="PolicyId" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                               &lt;/sequence>
     *                                             &lt;/restriction>
     *                                           &lt;/complexContent>
     *                                         &lt;/complexType>
     *                                       &lt;/element>
     *                                       &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}double"/>
     *                                       &lt;element name="Confirmation">
     *                                         &lt;complexType>
     *                                           &lt;simpleContent>
     *                                             &lt;extension base="&lt;http://www.w3.org/2001/XMLSchema>string">
     *                                               &lt;attribute name="DateTime" type="{http://www.w3.org/2001/XMLSchema}dateTime" />
     *                                               &lt;attribute name="Number" type="{http://www.w3.org/2001/XMLSchema}string" />
     *                                             &lt;/extension>
     *                                           &lt;/simpleContent>
     *                                         &lt;/complexType>
     *                                       &lt;/element>
     *                                       &lt;element name="Guest">
     *                                         &lt;complexType>
     *                                           &lt;simpleContent>
     *                                             &lt;extension base="&lt;http://www.w3.org/2001/XMLSchema>string">
     *                                               &lt;attribute name="Age" type="{http://www.w3.org/2001/XMLSchema}int" />
     *                                               &lt;attribute name="LastName" type="{http://www.w3.org/2001/XMLSchema}string" />
     *                                               &lt;attribute name="Name" type="{http://www.w3.org/2001/XMLSchema}string" />
     *                                             &lt;/extension>
     *                                           &lt;/simpleContent>
     *                                         &lt;/complexType>
     *                                       &lt;/element>
     *                                       &lt;element name="Hotel">
     *                                         &lt;complexType>
     *                                           &lt;complexContent>
     *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                               &lt;sequence>
     *                                                 &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}short"/>
     *                                                 &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                 &lt;element name="Address">
     *                                                   &lt;complexType>
     *                                                     &lt;complexContent>
     *                                                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                                         &lt;sequence>
     *                                                           &lt;element name="City">
     *                                                             &lt;complexType>
     *                                                               &lt;complexContent>
     *                                                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                                                   &lt;sequence>
     *                                                                     &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                                     &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                                   &lt;/sequence>
     *                                                                 &lt;/restriction>
     *                                                               &lt;/complexContent>
     *                                                             &lt;/complexType>
     *                                                           &lt;/element>
     *                                                           &lt;element name="Country">
     *                                                             &lt;complexType>
     *                                                               &lt;complexContent>
     *                                                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                                                   &lt;sequence>
     *                                                                     &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                                     &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                                   &lt;/sequence>
     *                                                                 &lt;/restriction>
     *                                                               &lt;/complexContent>
     *                                                             &lt;/complexType>
     *                                                           &lt;/element>
     *                                                           &lt;element name="GeoLocation">
     *                                                             &lt;complexType>
     *                                                               &lt;complexContent>
     *                                                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                                                   &lt;sequence>
     *                                                                     &lt;element name="Distance" type="{http://www.w3.org/2001/XMLSchema}double"/>
     *                                                                     &lt;element name="DistanceUnit" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                                     &lt;element name="Latitude" type="{http://www.w3.org/2001/XMLSchema}float"/>
     *                                                                     &lt;element name="Longitude" type="{http://www.w3.org/2001/XMLSchema}float"/>
     *                                                                   &lt;/sequence>
     *                                                                 &lt;/restriction>
     *                                                               &lt;/complexContent>
     *                                                             &lt;/complexType>
     *                                                           &lt;/element>
     *                                                           &lt;element name="State">
     *                                                             &lt;complexType>
     *                                                               &lt;complexContent>
     *                                                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                                                   &lt;sequence>
     *                                                                     &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                                     &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                                   &lt;/sequence>
     *                                                                 &lt;/restriction>
     *                                                               &lt;/complexContent>
     *                                                             &lt;/complexType>
     *                                                           &lt;/element>
     *                                                           &lt;element name="Street" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                           &lt;element name="ZipCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                         &lt;/sequence>
     *                                                       &lt;/restriction>
     *                                                     &lt;/complexContent>
     *                                                   &lt;/complexType>
     *                                                 &lt;/element>
     *                                                 &lt;element name="Category">
     *                                                   &lt;complexType>
     *                                                     &lt;complexContent>
     *                                                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                                         &lt;sequence>
     *                                                           &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                           &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                           &lt;element name="Activity" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                         &lt;/sequence>
     *                                                       &lt;/restriction>
     *                                                     &lt;/complexContent>
     *                                                   &lt;/complexType>
     *                                                 &lt;/element>
     *                                                 &lt;element name="MealPlan">
     *                                                   &lt;complexType>
     *                                                     &lt;complexContent>
     *                                                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                                         &lt;sequence>
     *                                                           &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                           &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                         &lt;/sequence>
     *                                                       &lt;/restriction>
     *                                                     &lt;/complexContent>
     *                                                   &lt;/complexType>
     *                                                 &lt;/element>
     *                                                 &lt;element name="Room">
     *                                                   &lt;complexType>
     *                                                     &lt;complexContent>
     *                                                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                                         &lt;sequence>
     *                                                           &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                           &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                         &lt;/sequence>
     *                                                       &lt;/restriction>
     *                                                     &lt;/complexContent>
     *                                                   &lt;/complexType>
     *                                                 &lt;/element>
     *                                               &lt;/sequence>
     *                                             &lt;/restriction>
     *                                           &lt;/complexContent>
     *                                         &lt;/complexType>
     *                                       &lt;/element>
     *                                       &lt;element name="Nights">
     *                                         &lt;complexType>
     *                                           &lt;complexContent>
     *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                               &lt;sequence>
     *                                                 &lt;element name="Night">
     *                                                   &lt;complexType>
     *                                                     &lt;complexContent>
     *                                                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                                         &lt;sequence>
     *                                                           &lt;element name="Date" type="{http://www.w3.org/2001/XMLSchema}dateTime"/>
     *                                                           &lt;element name="GrossNormal" type="{http://www.w3.org/2001/XMLSchema}float"/>
     *                                                           &lt;element name="GrossTotal" type="{http://www.w3.org/2001/XMLSchema}float"/>
     *                                                           &lt;element name="Normal" type="{http://www.w3.org/2001/XMLSchema}float"/>
     *                                                           &lt;element name="PromoId" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                           &lt;element name="Total" type="{http://www.w3.org/2001/XMLSchema}float"/>
     *                                                         &lt;/sequence>
     *                                                       &lt;/restriction>
     *                                                     &lt;/complexContent>
     *                                                   &lt;/complexType>
     *                                                 &lt;/element>
     *                                               &lt;/sequence>
     *                                             &lt;/restriction>
     *                                           &lt;/complexContent>
     *                                         &lt;/complexType>
     *                                       &lt;/element>
     *                                       &lt;element name="Notes">
     *                                         &lt;complexType>
     *                                           &lt;simpleContent>
     *                                             &lt;extension base="&lt;http://www.w3.org/2001/XMLSchema>string">
     *                                               &lt;attribute name="Client" type="{http://www.w3.org/2001/XMLSchema}string" />
     *                                               &lt;attribute name="Provider" type="{http://www.w3.org/2001/XMLSchema}string" />
     *                                             &lt;/extension>
     *                                           &lt;/simpleContent>
     *                                         &lt;/complexType>
     *                                       &lt;/element>
     *                                       &lt;element name="Paxes">
     *                                         &lt;complexType>
     *                                           &lt;complexContent>
     *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                               &lt;sequence>
     *                                                 &lt;element name="Adults" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *                                                 &lt;element name="Children" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *                                                 &lt;element name="Infant" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *                                                 &lt;element name="Senior" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *                                               &lt;/sequence>
     *                                             &lt;/restriction>
     *                                           &lt;/complexContent>
     *                                         &lt;/complexType>
     *                                       &lt;/element>
     *                                     &lt;/sequence>
     *                                     &lt;attribute name="Count" type="{http://www.w3.org/2001/XMLSchema}int" />
     *                                     &lt;attribute name="IsPackage" type="{http://www.w3.org/2001/XMLSchema}string" />
     *                                     &lt;attribute name="Number" type="{http://www.w3.org/2001/XMLSchema}int" />
     *                                     &lt;attribute name="ReservationId" type="{http://www.w3.org/2001/XMLSchema}string" />
     *                                     &lt;attribute name="SaleDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" />
     *                                     &lt;attribute name="TotalNights" type="{http://www.w3.org/2001/XMLSchema}int" />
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
     *               &lt;/restriction>
     *             &lt;/complexContent>
     *           &lt;/complexType>
     *         &lt;/element>
     *       &lt;/sequence>
     *       &lt;attribute name="ContactType" type="{http://www.w3.org/2001/XMLSchema}string" />
     *       &lt;attribute name="Count" type="{http://www.w3.org/2001/XMLSchema}int" />
     *       &lt;attribute name="IsOnline" type="{http://www.w3.org/2001/XMLSchema}string" />
     *       &lt;attribute name="Number" type="{http://www.w3.org/2001/XMLSchema}int" />
     *       &lt;attribute name="PaymentDirect" type="{http://www.w3.org/2001/XMLSchema}string" />
     *       &lt;attribute name="PaymentsCount" type="{http://www.w3.org/2001/XMLSchema}int" />
     *       &lt;attribute name="ReservationId" type="{http://www.w3.org/2001/XMLSchema}string" />
     *       &lt;attribute name="SaleDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" />
     *       &lt;attribute name="ServicesCount" type="{http://www.w3.org/2001/XMLSchema}int" />
     *       &lt;attribute name="AgencyReference" type="{http://www.w3.org/2001/XMLSchema}string" />
     *       &lt;attribute name="BookingReference" type="{http://www.w3.org/2001/XMLSchema}string" />
     *     &lt;/restriction>
     *   &lt;/complexContent>
     * &lt;/complexType>
     * </pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "chargeAmount",
        "currency",
        "currencyCharge",
        "guest",
        "services"
    })
    public static class Itinerary {

        @XmlElement(name = "ChargeAmount")
        protected double chargeAmount;
        @XmlElement(name = "Currency", required = true)
        protected ItineraryResponse.Itinerary.Currency currency;
        @XmlElement(name = "CurrencyCharge", required = true)
        protected ItineraryResponse.Itinerary.CurrencyCharge currencyCharge;
        @XmlElement(name = "Guest", required = true)
        protected ItineraryResponse.Itinerary.Guest guest;
        @XmlElement(name = "Services", required = true)
        protected ItineraryResponse.Itinerary.Services services;
        @XmlAttribute(name = "ContactType")
        protected String contactType;
        @XmlAttribute(name = "Count")
        protected Integer count;
        @XmlAttribute(name = "IsOnline")
        protected String isOnline;
        @XmlAttribute(name = "Number")
        protected Integer number;
        @XmlAttribute(name = "PaymentDirect")
        protected String paymentDirect;
        @XmlAttribute(name = "PaymentsCount")
        protected Integer paymentsCount;
        @XmlAttribute(name = "ReservationId")
        protected String reservationId;
        @XmlAttribute(name = "SaleDate")
        @XmlSchemaType(name = "dateTime")
        protected XMLGregorianCalendar saleDate;
        @XmlAttribute(name = "ServicesCount")
        protected Integer servicesCount;
        @XmlAttribute(name = "AgencyReference")
        protected String agencyReference;
        @XmlAttribute(name = "BookingReference")
        protected String bookingReference;

        /**
         * Obtiene el valor de la propiedad chargeAmount.
         * 
         */
        public double getChargeAmount() {
            return chargeAmount;
        }

        /**
         * Define el valor de la propiedad chargeAmount.
         * 
         */
        public void setChargeAmount(double value) {
            this.chargeAmount = value;
        }

        /**
         * Obtiene el valor de la propiedad currency.
         * 
         * @return
         *     possible object is
         *     {@link ItineraryResponse.Itinerary.Currency }
         *     
         */
        public ItineraryResponse.Itinerary.Currency getCurrency() {
            return currency;
        }

        /**
         * Define el valor de la propiedad currency.
         * 
         * @param value
         *     allowed object is
         *     {@link ItineraryResponse.Itinerary.Currency }
         *     
         */
        public void setCurrency(ItineraryResponse.Itinerary.Currency value) {
            this.currency = value;
        }

        /**
         * Obtiene el valor de la propiedad currencyCharge.
         * 
         * @return
         *     possible object is
         *     {@link ItineraryResponse.Itinerary.CurrencyCharge }
         *     
         */
        public ItineraryResponse.Itinerary.CurrencyCharge getCurrencyCharge() {
            return currencyCharge;
        }

        /**
         * Define el valor de la propiedad currencyCharge.
         * 
         * @param value
         *     allowed object is
         *     {@link ItineraryResponse.Itinerary.CurrencyCharge }
         *     
         */
        public void setCurrencyCharge(ItineraryResponse.Itinerary.CurrencyCharge value) {
            this.currencyCharge = value;
        }

        /**
         * Obtiene el valor de la propiedad guest.
         * 
         * @return
         *     possible object is
         *     {@link ItineraryResponse.Itinerary.Guest }
         *     
         */
        public ItineraryResponse.Itinerary.Guest getGuest() {
            return guest;
        }

        /**
         * Define el valor de la propiedad guest.
         * 
         * @param value
         *     allowed object is
         *     {@link ItineraryResponse.Itinerary.Guest }
         *     
         */
        public void setGuest(ItineraryResponse.Itinerary.Guest value) {
            this.guest = value;
        }

        /**
         * Obtiene el valor de la propiedad services.
         * 
         * @return
         *     possible object is
         *     {@link ItineraryResponse.Itinerary.Services }
         *     
         */
        public ItineraryResponse.Itinerary.Services getServices() {
            return services;
        }

        /**
         * Define el valor de la propiedad services.
         * 
         * @param value
         *     allowed object is
         *     {@link ItineraryResponse.Itinerary.Services }
         *     
         */
        public void setServices(ItineraryResponse.Itinerary.Services value) {
            this.services = value;
        }

        /**
         * Obtiene el valor de la propiedad contactType.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getContactType() {
            return contactType;
        }

        /**
         * Define el valor de la propiedad contactType.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setContactType(String value) {
            this.contactType = value;
        }

        /**
         * Obtiene el valor de la propiedad count.
         * 
         * @return
         *     possible object is
         *     {@link Integer }
         *     
         */
        public Integer getCount() {
            return count;
        }

        /**
         * Define el valor de la propiedad count.
         * 
         * @param value
         *     allowed object is
         *     {@link Integer }
         *     
         */
        public void setCount(Integer value) {
            this.count = value;
        }

        /**
         * Obtiene el valor de la propiedad isOnline.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getIsOnline() {
            return isOnline;
        }

        /**
         * Define el valor de la propiedad isOnline.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setIsOnline(String value) {
            this.isOnline = value;
        }

        /**
         * Obtiene el valor de la propiedad number.
         * 
         * @return
         *     possible object is
         *     {@link Integer }
         *     
         */
        public Integer getNumber() {
            return number;
        }

        /**
         * Define el valor de la propiedad number.
         * 
         * @param value
         *     allowed object is
         *     {@link Integer }
         *     
         */
        public void setNumber(Integer value) {
            this.number = value;
        }

        /**
         * Obtiene el valor de la propiedad paymentDirect.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPaymentDirect() {
            return paymentDirect;
        }

        /**
         * Define el valor de la propiedad paymentDirect.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPaymentDirect(String value) {
            this.paymentDirect = value;
        }

        /**
         * Obtiene el valor de la propiedad paymentsCount.
         * 
         * @return
         *     possible object is
         *     {@link Integer }
         *     
         */
        public Integer getPaymentsCount() {
            return paymentsCount;
        }

        /**
         * Define el valor de la propiedad paymentsCount.
         * 
         * @param value
         *     allowed object is
         *     {@link Integer }
         *     
         */
        public void setPaymentsCount(Integer value) {
            this.paymentsCount = value;
        }

        /**
         * Obtiene el valor de la propiedad reservationId.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getReservationId() {
            return reservationId;
        }

        /**
         * Define el valor de la propiedad reservationId.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setReservationId(String value) {
            this.reservationId = value;
        }

        /**
         * Obtiene el valor de la propiedad saleDate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getSaleDate() {
            return saleDate;
        }

        /**
         * Define el valor de la propiedad saleDate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setSaleDate(XMLGregorianCalendar value) {
            this.saleDate = value;
        }

        /**
         * Obtiene el valor de la propiedad servicesCount.
         * 
         * @return
         *     possible object is
         *     {@link Integer }
         *     
         */
        public Integer getServicesCount() {
            return servicesCount;
        }

        /**
         * Define el valor de la propiedad servicesCount.
         * 
         * @param value
         *     allowed object is
         *     {@link Integer }
         *     
         */
        public void setServicesCount(Integer value) {
            this.servicesCount = value;
        }

        /**
         * Obtiene el valor de la propiedad agencyReference.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAgencyReference() {
            return agencyReference;
        }

        /**
         * Define el valor de la propiedad agencyReference.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAgencyReference(String value) {
            this.agencyReference = value;
        }

        /**
         * Obtiene el valor de la propiedad bookingReference.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBookingReference() {
            return bookingReference;
        }

        /**
         * Define el valor de la propiedad bookingReference.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBookingReference(String value) {
            this.bookingReference = value;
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
         *         &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="ISO" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
            "id",
            "name",
            "iso"
        })
        public static class Currency {

            @XmlElement(name = "Id", required = true)
            protected String id;
            @XmlElement(name = "Name", required = true)
            protected String name;
            @XmlElement(name = "ISO", required = true)
            protected String iso;

            /**
             * Obtiene el valor de la propiedad id.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getId() {
                return id;
            }

            /**
             * Define el valor de la propiedad id.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setId(String value) {
                this.id = value;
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
             * Obtiene el valor de la propiedad iso.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getISO() {
                return iso;
            }

            /**
             * Define el valor de la propiedad iso.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setISO(String value) {
                this.iso = value;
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
         *         &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="ISO" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
            "id",
            "name",
            "iso"
        })
        public static class CurrencyCharge {

            @XmlElement(name = "Id", required = true)
            protected String id;
            @XmlElement(name = "Name", required = true)
            protected String name;
            @XmlElement(name = "ISO", required = true)
            protected String iso;

            /**
             * Obtiene el valor de la propiedad id.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getId() {
                return id;
            }

            /**
             * Define el valor de la propiedad id.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setId(String value) {
                this.id = value;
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
             * Obtiene el valor de la propiedad iso.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getISO() {
                return iso;
            }

            /**
             * Define el valor de la propiedad iso.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setISO(String value) {
                this.iso = value;
            }

        }


        /**
         * <p>Clase Java para anonymous complex type.
         * 
         * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
         * 
         * <pre>
         * &lt;complexType>
         *   &lt;simpleContent>
         *     &lt;extension base="&lt;http://www.w3.org/2001/XMLSchema>string">
         *       &lt;attribute name="Age" type="{http://www.w3.org/2001/XMLSchema}int" />
         *       &lt;attribute name="LastName" type="{http://www.w3.org/2001/XMLSchema}string" />
         *       &lt;attribute name="Name" type="{http://www.w3.org/2001/XMLSchema}string" />
         *       &lt;attribute name="Id" type="{http://www.w3.org/2001/XMLSchema}string" />
         *     &lt;/extension>
         *   &lt;/simpleContent>
         * &lt;/complexType>
         * </pre>
         * 
         * 
         */
        @XmlAccessorType(XmlAccessType.FIELD)
        @XmlType(name = "", propOrder = {
            "value"
        })
        public static class Guest {

            @XmlValue
            protected String value;
            @XmlAttribute(name = "Age")
            protected Integer age;
            @XmlAttribute(name = "LastName")
            protected String lastName;
            @XmlAttribute(name = "Name")
            protected String name;
            @XmlAttribute(name = "Id")
            protected String id;

            /**
             * Obtiene el valor de la propiedad value.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getValue() {
                return value;
            }

            /**
             * Define el valor de la propiedad value.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setValue(String value) {
                this.value = value;
            }

            /**
             * Obtiene el valor de la propiedad age.
             * 
             * @return
             *     possible object is
             *     {@link Integer }
             *     
             */
            public Integer getAge() {
                return age;
            }

            /**
             * Define el valor de la propiedad age.
             * 
             * @param value
             *     allowed object is
             *     {@link Integer }
             *     
             */
            public void setAge(Integer value) {
                this.age = value;
            }

            /**
             * Obtiene el valor de la propiedad lastName.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getLastName() {
                return lastName;
            }

            /**
             * Define el valor de la propiedad lastName.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setLastName(String value) {
                this.lastName = value;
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
             * Obtiene el valor de la propiedad id.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getId() {
                return id;
            }

            /**
             * Define el valor de la propiedad id.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setId(String value) {
                this.id = value;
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
         *         &lt;element name="HotelServices">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="Hotel" maxOccurs="unbounded" minOccurs="0">
         *                     &lt;complexType>
         *                       &lt;complexContent>
         *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                           &lt;sequence>
         *                             &lt;element name="Agents">
         *                               &lt;complexType>
         *                                 &lt;complexContent>
         *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                                     &lt;sequence>
         *                                       &lt;element name="Saler">
         *                                         &lt;complexType>
         *                                           &lt;simpleContent>
         *                                             &lt;extension base="&lt;http://www.w3.org/2001/XMLSchema>string">
         *                                               &lt;attribute name="Id" type="{http://www.w3.org/2001/XMLSchema}string" />
         *                                               &lt;attribute name="Name" type="{http://www.w3.org/2001/XMLSchema}string" />
         *                                               &lt;attribute name="Email" type="{http://www.w3.org/2001/XMLSchema}string" />
         *                                             &lt;/extension>
         *                                           &lt;/simpleContent>
         *                                         &lt;/complexType>
         *                                       &lt;/element>
         *                                     &lt;/sequence>
         *                                   &lt;/restriction>
         *                                 &lt;/complexContent>
         *                               &lt;/complexType>
         *                             &lt;/element>
         *                             &lt;element name="Booking">
         *                               &lt;complexType>
         *                                 &lt;simpleContent>
         *                                   &lt;extension base="&lt;http://www.w3.org/2001/XMLSchema>string">
         *                                     &lt;attribute name="Availability" type="{http://www.w3.org/2001/XMLSchema}string" />
         *                                     &lt;attribute name="Book" type="{http://www.w3.org/2001/XMLSchema}string" />
         *                                     &lt;attribute name="Effective" type="{http://www.w3.org/2001/XMLSchema}string" />
         *                                     &lt;attribute name="Payment" type="{http://www.w3.org/2001/XMLSchema}string" />
         *                                     &lt;attribute name="Process" type="{http://www.w3.org/2001/XMLSchema}string" />
         *                                   &lt;/extension>
         *                                 &lt;/simpleContent>
         *                               &lt;/complexType>
         *                             &lt;/element>
         *                             &lt;element name="Cancellation">
         *                               &lt;complexType>
         *                                 &lt;complexContent>
         *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                                     &lt;sequence>
         *                                       &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                       &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                       &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                       &lt;element name="OtherReason" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                       &lt;element name="PenaltyNights" type="{http://www.w3.org/2001/XMLSchema}double"/>
         *                                       &lt;element name="PenaltyStartDate" type="{http://www.w3.org/2001/XMLSchema}dateTime"/>
         *                                       &lt;element name="PolicyId" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                     &lt;/sequence>
         *                                   &lt;/restriction>
         *                                 &lt;/complexContent>
         *                               &lt;/complexType>
         *                             &lt;/element>
         *                             &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}double"/>
         *                             &lt;element name="Confirmation">
         *                               &lt;complexType>
         *                                 &lt;simpleContent>
         *                                   &lt;extension base="&lt;http://www.w3.org/2001/XMLSchema>string">
         *                                     &lt;attribute name="DateTime" type="{http://www.w3.org/2001/XMLSchema}dateTime" />
         *                                     &lt;attribute name="Number" type="{http://www.w3.org/2001/XMLSchema}string" />
         *                                   &lt;/extension>
         *                                 &lt;/simpleContent>
         *                               &lt;/complexType>
         *                             &lt;/element>
         *                             &lt;element name="Guest">
         *                               &lt;complexType>
         *                                 &lt;simpleContent>
         *                                   &lt;extension base="&lt;http://www.w3.org/2001/XMLSchema>string">
         *                                     &lt;attribute name="Age" type="{http://www.w3.org/2001/XMLSchema}int" />
         *                                     &lt;attribute name="LastName" type="{http://www.w3.org/2001/XMLSchema}string" />
         *                                     &lt;attribute name="Name" type="{http://www.w3.org/2001/XMLSchema}string" />
         *                                   &lt;/extension>
         *                                 &lt;/simpleContent>
         *                               &lt;/complexType>
         *                             &lt;/element>
         *                             &lt;element name="Hotel">
         *                               &lt;complexType>
         *                                 &lt;complexContent>
         *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                                     &lt;sequence>
         *                                       &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}short"/>
         *                                       &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                       &lt;element name="Address">
         *                                         &lt;complexType>
         *                                           &lt;complexContent>
         *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                                               &lt;sequence>
         *                                                 &lt;element name="City">
         *                                                   &lt;complexType>
         *                                                     &lt;complexContent>
         *                                                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                                                         &lt;sequence>
         *                                                           &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                                           &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                                         &lt;/sequence>
         *                                                       &lt;/restriction>
         *                                                     &lt;/complexContent>
         *                                                   &lt;/complexType>
         *                                                 &lt;/element>
         *                                                 &lt;element name="Country">
         *                                                   &lt;complexType>
         *                                                     &lt;complexContent>
         *                                                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                                                         &lt;sequence>
         *                                                           &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                                           &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                                         &lt;/sequence>
         *                                                       &lt;/restriction>
         *                                                     &lt;/complexContent>
         *                                                   &lt;/complexType>
         *                                                 &lt;/element>
         *                                                 &lt;element name="GeoLocation">
         *                                                   &lt;complexType>
         *                                                     &lt;complexContent>
         *                                                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                                                         &lt;sequence>
         *                                                           &lt;element name="Distance" type="{http://www.w3.org/2001/XMLSchema}double"/>
         *                                                           &lt;element name="DistanceUnit" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                                           &lt;element name="Latitude" type="{http://www.w3.org/2001/XMLSchema}float"/>
         *                                                           &lt;element name="Longitude" type="{http://www.w3.org/2001/XMLSchema}float"/>
         *                                                         &lt;/sequence>
         *                                                       &lt;/restriction>
         *                                                     &lt;/complexContent>
         *                                                   &lt;/complexType>
         *                                                 &lt;/element>
         *                                                 &lt;element name="State">
         *                                                   &lt;complexType>
         *                                                     &lt;complexContent>
         *                                                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                                                         &lt;sequence>
         *                                                           &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                                           &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                                         &lt;/sequence>
         *                                                       &lt;/restriction>
         *                                                     &lt;/complexContent>
         *                                                   &lt;/complexType>
         *                                                 &lt;/element>
         *                                                 &lt;element name="Street" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                                 &lt;element name="ZipCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                               &lt;/sequence>
         *                                             &lt;/restriction>
         *                                           &lt;/complexContent>
         *                                         &lt;/complexType>
         *                                       &lt;/element>
         *                                       &lt;element name="Category">
         *                                         &lt;complexType>
         *                                           &lt;complexContent>
         *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                                               &lt;sequence>
         *                                                 &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                                 &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                                 &lt;element name="Activity" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                               &lt;/sequence>
         *                                             &lt;/restriction>
         *                                           &lt;/complexContent>
         *                                         &lt;/complexType>
         *                                       &lt;/element>
         *                                       &lt;element name="MealPlan">
         *                                         &lt;complexType>
         *                                           &lt;complexContent>
         *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                                               &lt;sequence>
         *                                                 &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                                 &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                               &lt;/sequence>
         *                                             &lt;/restriction>
         *                                           &lt;/complexContent>
         *                                         &lt;/complexType>
         *                                       &lt;/element>
         *                                       &lt;element name="Room">
         *                                         &lt;complexType>
         *                                           &lt;complexContent>
         *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                                               &lt;sequence>
         *                                                 &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                                 &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                               &lt;/sequence>
         *                                             &lt;/restriction>
         *                                           &lt;/complexContent>
         *                                         &lt;/complexType>
         *                                       &lt;/element>
         *                                     &lt;/sequence>
         *                                   &lt;/restriction>
         *                                 &lt;/complexContent>
         *                               &lt;/complexType>
         *                             &lt;/element>
         *                             &lt;element name="Nights">
         *                               &lt;complexType>
         *                                 &lt;complexContent>
         *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                                     &lt;sequence>
         *                                       &lt;element name="Night">
         *                                         &lt;complexType>
         *                                           &lt;complexContent>
         *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                                               &lt;sequence>
         *                                                 &lt;element name="Date" type="{http://www.w3.org/2001/XMLSchema}dateTime"/>
         *                                                 &lt;element name="GrossNormal" type="{http://www.w3.org/2001/XMLSchema}float"/>
         *                                                 &lt;element name="GrossTotal" type="{http://www.w3.org/2001/XMLSchema}float"/>
         *                                                 &lt;element name="Normal" type="{http://www.w3.org/2001/XMLSchema}float"/>
         *                                                 &lt;element name="PromoId" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                                 &lt;element name="Total" type="{http://www.w3.org/2001/XMLSchema}float"/>
         *                                               &lt;/sequence>
         *                                             &lt;/restriction>
         *                                           &lt;/complexContent>
         *                                         &lt;/complexType>
         *                                       &lt;/element>
         *                                     &lt;/sequence>
         *                                   &lt;/restriction>
         *                                 &lt;/complexContent>
         *                               &lt;/complexType>
         *                             &lt;/element>
         *                             &lt;element name="Notes">
         *                               &lt;complexType>
         *                                 &lt;simpleContent>
         *                                   &lt;extension base="&lt;http://www.w3.org/2001/XMLSchema>string">
         *                                     &lt;attribute name="Client" type="{http://www.w3.org/2001/XMLSchema}string" />
         *                                     &lt;attribute name="Provider" type="{http://www.w3.org/2001/XMLSchema}string" />
         *                                   &lt;/extension>
         *                                 &lt;/simpleContent>
         *                               &lt;/complexType>
         *                             &lt;/element>
         *                             &lt;element name="Paxes">
         *                               &lt;complexType>
         *                                 &lt;complexContent>
         *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                                     &lt;sequence>
         *                                       &lt;element name="Adults" type="{http://www.w3.org/2001/XMLSchema}int"/>
         *                                       &lt;element name="Children" type="{http://www.w3.org/2001/XMLSchema}int"/>
         *                                       &lt;element name="Infant" type="{http://www.w3.org/2001/XMLSchema}int"/>
         *                                       &lt;element name="Senior" type="{http://www.w3.org/2001/XMLSchema}int"/>
         *                                     &lt;/sequence>
         *                                   &lt;/restriction>
         *                                 &lt;/complexContent>
         *                               &lt;/complexType>
         *                             &lt;/element>
         *                           &lt;/sequence>
         *                           &lt;attribute name="Count" type="{http://www.w3.org/2001/XMLSchema}int" />
         *                           &lt;attribute name="IsPackage" type="{http://www.w3.org/2001/XMLSchema}string" />
         *                           &lt;attribute name="Number" type="{http://www.w3.org/2001/XMLSchema}int" />
         *                           &lt;attribute name="ReservationId" type="{http://www.w3.org/2001/XMLSchema}string" />
         *                           &lt;attribute name="SaleDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" />
         *                           &lt;attribute name="TotalNights" type="{http://www.w3.org/2001/XMLSchema}int" />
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
         *     &lt;/restriction>
         *   &lt;/complexContent>
         * &lt;/complexType>
         * </pre>
         * 
         * 
         */
        @XmlAccessorType(XmlAccessType.FIELD)
        @XmlType(name = "", propOrder = {
            "hotelServices"
        })
        public static class Services {

            @XmlElement(name = "HotelServices", required = true)
            protected ItineraryResponse.Itinerary.Services.HotelServices hotelServices;

            /**
             * Obtiene el valor de la propiedad hotelServices.
             * 
             * @return
             *     possible object is
             *     {@link ItineraryResponse.Itinerary.Services.HotelServices }
             *     
             */
            public ItineraryResponse.Itinerary.Services.HotelServices getHotelServices() {
                return hotelServices;
            }

            /**
             * Define el valor de la propiedad hotelServices.
             * 
             * @param value
             *     allowed object is
             *     {@link ItineraryResponse.Itinerary.Services.HotelServices }
             *     
             */
            public void setHotelServices(ItineraryResponse.Itinerary.Services.HotelServices value) {
                this.hotelServices = value;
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
             *         &lt;element name="Hotel" maxOccurs="unbounded" minOccurs="0">
             *           &lt;complexType>
             *             &lt;complexContent>
             *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                 &lt;sequence>
             *                   &lt;element name="Agents">
             *                     &lt;complexType>
             *                       &lt;complexContent>
             *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                           &lt;sequence>
             *                             &lt;element name="Saler">
             *                               &lt;complexType>
             *                                 &lt;simpleContent>
             *                                   &lt;extension base="&lt;http://www.w3.org/2001/XMLSchema>string">
             *                                     &lt;attribute name="Id" type="{http://www.w3.org/2001/XMLSchema}string" />
             *                                     &lt;attribute name="Name" type="{http://www.w3.org/2001/XMLSchema}string" />
             *                                     &lt;attribute name="Email" type="{http://www.w3.org/2001/XMLSchema}string" />
             *                                   &lt;/extension>
             *                                 &lt;/simpleContent>
             *                               &lt;/complexType>
             *                             &lt;/element>
             *                           &lt;/sequence>
             *                         &lt;/restriction>
             *                       &lt;/complexContent>
             *                     &lt;/complexType>
             *                   &lt;/element>
             *                   &lt;element name="Booking">
             *                     &lt;complexType>
             *                       &lt;simpleContent>
             *                         &lt;extension base="&lt;http://www.w3.org/2001/XMLSchema>string">
             *                           &lt;attribute name="Availability" type="{http://www.w3.org/2001/XMLSchema}string" />
             *                           &lt;attribute name="Book" type="{http://www.w3.org/2001/XMLSchema}string" />
             *                           &lt;attribute name="Effective" type="{http://www.w3.org/2001/XMLSchema}string" />
             *                           &lt;attribute name="Payment" type="{http://www.w3.org/2001/XMLSchema}string" />
             *                           &lt;attribute name="Process" type="{http://www.w3.org/2001/XMLSchema}string" />
             *                         &lt;/extension>
             *                       &lt;/simpleContent>
             *                     &lt;/complexType>
             *                   &lt;/element>
             *                   &lt;element name="Cancellation">
             *                     &lt;complexType>
             *                       &lt;complexContent>
             *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                           &lt;sequence>
             *                             &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                             &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                             &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                             &lt;element name="OtherReason" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                             &lt;element name="PenaltyNights" type="{http://www.w3.org/2001/XMLSchema}double"/>
             *                             &lt;element name="PenaltyStartDate" type="{http://www.w3.org/2001/XMLSchema}dateTime"/>
             *                             &lt;element name="PolicyId" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                           &lt;/sequence>
             *                         &lt;/restriction>
             *                       &lt;/complexContent>
             *                     &lt;/complexType>
             *                   &lt;/element>
             *                   &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}double"/>
             *                   &lt;element name="Confirmation">
             *                     &lt;complexType>
             *                       &lt;simpleContent>
             *                         &lt;extension base="&lt;http://www.w3.org/2001/XMLSchema>string">
             *                           &lt;attribute name="DateTime" type="{http://www.w3.org/2001/XMLSchema}dateTime" />
             *                           &lt;attribute name="Number" type="{http://www.w3.org/2001/XMLSchema}string" />
             *                         &lt;/extension>
             *                       &lt;/simpleContent>
             *                     &lt;/complexType>
             *                   &lt;/element>
             *                   &lt;element name="Guest">
             *                     &lt;complexType>
             *                       &lt;simpleContent>
             *                         &lt;extension base="&lt;http://www.w3.org/2001/XMLSchema>string">
             *                           &lt;attribute name="Age" type="{http://www.w3.org/2001/XMLSchema}int" />
             *                           &lt;attribute name="LastName" type="{http://www.w3.org/2001/XMLSchema}string" />
             *                           &lt;attribute name="Name" type="{http://www.w3.org/2001/XMLSchema}string" />
             *                         &lt;/extension>
             *                       &lt;/simpleContent>
             *                     &lt;/complexType>
             *                   &lt;/element>
             *                   &lt;element name="Hotel">
             *                     &lt;complexType>
             *                       &lt;complexContent>
             *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                           &lt;sequence>
             *                             &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}short"/>
             *                             &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                             &lt;element name="Address">
             *                               &lt;complexType>
             *                                 &lt;complexContent>
             *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                                     &lt;sequence>
             *                                       &lt;element name="City">
             *                                         &lt;complexType>
             *                                           &lt;complexContent>
             *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                                               &lt;sequence>
             *                                                 &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                                                 &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                                               &lt;/sequence>
             *                                             &lt;/restriction>
             *                                           &lt;/complexContent>
             *                                         &lt;/complexType>
             *                                       &lt;/element>
             *                                       &lt;element name="Country">
             *                                         &lt;complexType>
             *                                           &lt;complexContent>
             *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                                               &lt;sequence>
             *                                                 &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                                                 &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                                               &lt;/sequence>
             *                                             &lt;/restriction>
             *                                           &lt;/complexContent>
             *                                         &lt;/complexType>
             *                                       &lt;/element>
             *                                       &lt;element name="GeoLocation">
             *                                         &lt;complexType>
             *                                           &lt;complexContent>
             *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                                               &lt;sequence>
             *                                                 &lt;element name="Distance" type="{http://www.w3.org/2001/XMLSchema}double"/>
             *                                                 &lt;element name="DistanceUnit" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                                                 &lt;element name="Latitude" type="{http://www.w3.org/2001/XMLSchema}float"/>
             *                                                 &lt;element name="Longitude" type="{http://www.w3.org/2001/XMLSchema}float"/>
             *                                               &lt;/sequence>
             *                                             &lt;/restriction>
             *                                           &lt;/complexContent>
             *                                         &lt;/complexType>
             *                                       &lt;/element>
             *                                       &lt;element name="State">
             *                                         &lt;complexType>
             *                                           &lt;complexContent>
             *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                                               &lt;sequence>
             *                                                 &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                                                 &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                                               &lt;/sequence>
             *                                             &lt;/restriction>
             *                                           &lt;/complexContent>
             *                                         &lt;/complexType>
             *                                       &lt;/element>
             *                                       &lt;element name="Street" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                                       &lt;element name="ZipCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                                     &lt;/sequence>
             *                                   &lt;/restriction>
             *                                 &lt;/complexContent>
             *                               &lt;/complexType>
             *                             &lt;/element>
             *                             &lt;element name="Category">
             *                               &lt;complexType>
             *                                 &lt;complexContent>
             *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                                     &lt;sequence>
             *                                       &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                                       &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                                       &lt;element name="Activity" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                                     &lt;/sequence>
             *                                   &lt;/restriction>
             *                                 &lt;/complexContent>
             *                               &lt;/complexType>
             *                             &lt;/element>
             *                             &lt;element name="MealPlan">
             *                               &lt;complexType>
             *                                 &lt;complexContent>
             *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                                     &lt;sequence>
             *                                       &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                                       &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                                     &lt;/sequence>
             *                                   &lt;/restriction>
             *                                 &lt;/complexContent>
             *                               &lt;/complexType>
             *                             &lt;/element>
             *                             &lt;element name="Room">
             *                               &lt;complexType>
             *                                 &lt;complexContent>
             *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                                     &lt;sequence>
             *                                       &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                                       &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                                     &lt;/sequence>
             *                                   &lt;/restriction>
             *                                 &lt;/complexContent>
             *                               &lt;/complexType>
             *                             &lt;/element>
             *                           &lt;/sequence>
             *                         &lt;/restriction>
             *                       &lt;/complexContent>
             *                     &lt;/complexType>
             *                   &lt;/element>
             *                   &lt;element name="Nights">
             *                     &lt;complexType>
             *                       &lt;complexContent>
             *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                           &lt;sequence>
             *                             &lt;element name="Night">
             *                               &lt;complexType>
             *                                 &lt;complexContent>
             *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                                     &lt;sequence>
             *                                       &lt;element name="Date" type="{http://www.w3.org/2001/XMLSchema}dateTime"/>
             *                                       &lt;element name="GrossNormal" type="{http://www.w3.org/2001/XMLSchema}float"/>
             *                                       &lt;element name="GrossTotal" type="{http://www.w3.org/2001/XMLSchema}float"/>
             *                                       &lt;element name="Normal" type="{http://www.w3.org/2001/XMLSchema}float"/>
             *                                       &lt;element name="PromoId" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                                       &lt;element name="Total" type="{http://www.w3.org/2001/XMLSchema}float"/>
             *                                     &lt;/sequence>
             *                                   &lt;/restriction>
             *                                 &lt;/complexContent>
             *                               &lt;/complexType>
             *                             &lt;/element>
             *                           &lt;/sequence>
             *                         &lt;/restriction>
             *                       &lt;/complexContent>
             *                     &lt;/complexType>
             *                   &lt;/element>
             *                   &lt;element name="Notes">
             *                     &lt;complexType>
             *                       &lt;simpleContent>
             *                         &lt;extension base="&lt;http://www.w3.org/2001/XMLSchema>string">
             *                           &lt;attribute name="Client" type="{http://www.w3.org/2001/XMLSchema}string" />
             *                           &lt;attribute name="Provider" type="{http://www.w3.org/2001/XMLSchema}string" />
             *                         &lt;/extension>
             *                       &lt;/simpleContent>
             *                     &lt;/complexType>
             *                   &lt;/element>
             *                   &lt;element name="Paxes">
             *                     &lt;complexType>
             *                       &lt;complexContent>
             *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                           &lt;sequence>
             *                             &lt;element name="Adults" type="{http://www.w3.org/2001/XMLSchema}int"/>
             *                             &lt;element name="Children" type="{http://www.w3.org/2001/XMLSchema}int"/>
             *                             &lt;element name="Infant" type="{http://www.w3.org/2001/XMLSchema}int"/>
             *                             &lt;element name="Senior" type="{http://www.w3.org/2001/XMLSchema}int"/>
             *                           &lt;/sequence>
             *                         &lt;/restriction>
             *                       &lt;/complexContent>
             *                     &lt;/complexType>
             *                   &lt;/element>
             *                 &lt;/sequence>
             *                 &lt;attribute name="Count" type="{http://www.w3.org/2001/XMLSchema}int" />
             *                 &lt;attribute name="IsPackage" type="{http://www.w3.org/2001/XMLSchema}string" />
             *                 &lt;attribute name="Number" type="{http://www.w3.org/2001/XMLSchema}int" />
             *                 &lt;attribute name="ReservationId" type="{http://www.w3.org/2001/XMLSchema}string" />
             *                 &lt;attribute name="SaleDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" />
             *                 &lt;attribute name="TotalNights" type="{http://www.w3.org/2001/XMLSchema}int" />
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
                "hotel"
            })
            public static class HotelServices {

                @XmlElement(name = "Hotel")
                protected List<ItineraryResponse.Itinerary.Services.HotelServices.Hotel> hotel;

                /**
                 * Gets the value of the hotel property.
                 * 
                 * <p>
                 * This accessor method returns a reference to the live list,
                 * not a snapshot. Therefore any modification you make to the
                 * returned list will be present inside the JAXB object.
                 * This is why there is not a <CODE>set</CODE> method for the hotel property.
                 * 
                 * <p>
                 * For example, to add a new item, do as follows:
                 * <pre>
                 *    getHotel().add(newItem);
                 * </pre>
                 * 
                 * 
                 * <p>
                 * Objects of the following type(s) are allowed in the list
                 * {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel }
                 * 
                 * 
                 */
                public List<ItineraryResponse.Itinerary.Services.HotelServices.Hotel> getHotel() {
                    if (hotel == null) {
                        hotel = new ArrayList<ItineraryResponse.Itinerary.Services.HotelServices.Hotel>();
                    }
                    return this.hotel;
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
                 *         &lt;element name="Agents">
                 *           &lt;complexType>
                 *             &lt;complexContent>
                 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                 *                 &lt;sequence>
                 *                   &lt;element name="Saler">
                 *                     &lt;complexType>
                 *                       &lt;simpleContent>
                 *                         &lt;extension base="&lt;http://www.w3.org/2001/XMLSchema>string">
                 *                           &lt;attribute name="Id" type="{http://www.w3.org/2001/XMLSchema}string" />
                 *                           &lt;attribute name="Name" type="{http://www.w3.org/2001/XMLSchema}string" />
                 *                           &lt;attribute name="Email" type="{http://www.w3.org/2001/XMLSchema}string" />
                 *                         &lt;/extension>
                 *                       &lt;/simpleContent>
                 *                     &lt;/complexType>
                 *                   &lt;/element>
                 *                 &lt;/sequence>
                 *               &lt;/restriction>
                 *             &lt;/complexContent>
                 *           &lt;/complexType>
                 *         &lt;/element>
                 *         &lt;element name="Booking">
                 *           &lt;complexType>
                 *             &lt;simpleContent>
                 *               &lt;extension base="&lt;http://www.w3.org/2001/XMLSchema>string">
                 *                 &lt;attribute name="Availability" type="{http://www.w3.org/2001/XMLSchema}string" />
                 *                 &lt;attribute name="Book" type="{http://www.w3.org/2001/XMLSchema}string" />
                 *                 &lt;attribute name="Effective" type="{http://www.w3.org/2001/XMLSchema}string" />
                 *                 &lt;attribute name="Payment" type="{http://www.w3.org/2001/XMLSchema}string" />
                 *                 &lt;attribute name="Process" type="{http://www.w3.org/2001/XMLSchema}string" />
                 *               &lt;/extension>
                 *             &lt;/simpleContent>
                 *           &lt;/complexType>
                 *         &lt;/element>
                 *         &lt;element name="Cancellation">
                 *           &lt;complexType>
                 *             &lt;complexContent>
                 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                 *                 &lt;sequence>
                 *                   &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                   &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                   &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                   &lt;element name="OtherReason" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                   &lt;element name="PenaltyNights" type="{http://www.w3.org/2001/XMLSchema}double"/>
                 *                   &lt;element name="PenaltyStartDate" type="{http://www.w3.org/2001/XMLSchema}dateTime"/>
                 *                   &lt;element name="PolicyId" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                 &lt;/sequence>
                 *               &lt;/restriction>
                 *             &lt;/complexContent>
                 *           &lt;/complexType>
                 *         &lt;/element>
                 *         &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}double"/>
                 *         &lt;element name="Confirmation">
                 *           &lt;complexType>
                 *             &lt;simpleContent>
                 *               &lt;extension base="&lt;http://www.w3.org/2001/XMLSchema>string">
                 *                 &lt;attribute name="DateTime" type="{http://www.w3.org/2001/XMLSchema}dateTime" />
                 *                 &lt;attribute name="Number" type="{http://www.w3.org/2001/XMLSchema}string" />
                 *               &lt;/extension>
                 *             &lt;/simpleContent>
                 *           &lt;/complexType>
                 *         &lt;/element>
                 *         &lt;element name="Guest">
                 *           &lt;complexType>
                 *             &lt;simpleContent>
                 *               &lt;extension base="&lt;http://www.w3.org/2001/XMLSchema>string">
                 *                 &lt;attribute name="Age" type="{http://www.w3.org/2001/XMLSchema}int" />
                 *                 &lt;attribute name="LastName" type="{http://www.w3.org/2001/XMLSchema}string" />
                 *                 &lt;attribute name="Name" type="{http://www.w3.org/2001/XMLSchema}string" />
                 *               &lt;/extension>
                 *             &lt;/simpleContent>
                 *           &lt;/complexType>
                 *         &lt;/element>
                 *         &lt;element name="Hotel">
                 *           &lt;complexType>
                 *             &lt;complexContent>
                 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                 *                 &lt;sequence>
                 *                   &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}short"/>
                 *                   &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                   &lt;element name="Address">
                 *                     &lt;complexType>
                 *                       &lt;complexContent>
                 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                 *                           &lt;sequence>
                 *                             &lt;element name="City">
                 *                               &lt;complexType>
                 *                                 &lt;complexContent>
                 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                 *                                     &lt;sequence>
                 *                                       &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                                       &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                                     &lt;/sequence>
                 *                                   &lt;/restriction>
                 *                                 &lt;/complexContent>
                 *                               &lt;/complexType>
                 *                             &lt;/element>
                 *                             &lt;element name="Country">
                 *                               &lt;complexType>
                 *                                 &lt;complexContent>
                 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                 *                                     &lt;sequence>
                 *                                       &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                                       &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                                     &lt;/sequence>
                 *                                   &lt;/restriction>
                 *                                 &lt;/complexContent>
                 *                               &lt;/complexType>
                 *                             &lt;/element>
                 *                             &lt;element name="GeoLocation">
                 *                               &lt;complexType>
                 *                                 &lt;complexContent>
                 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                 *                                     &lt;sequence>
                 *                                       &lt;element name="Distance" type="{http://www.w3.org/2001/XMLSchema}double"/>
                 *                                       &lt;element name="DistanceUnit" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                                       &lt;element name="Latitude" type="{http://www.w3.org/2001/XMLSchema}float"/>
                 *                                       &lt;element name="Longitude" type="{http://www.w3.org/2001/XMLSchema}float"/>
                 *                                     &lt;/sequence>
                 *                                   &lt;/restriction>
                 *                                 &lt;/complexContent>
                 *                               &lt;/complexType>
                 *                             &lt;/element>
                 *                             &lt;element name="State">
                 *                               &lt;complexType>
                 *                                 &lt;complexContent>
                 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                 *                                     &lt;sequence>
                 *                                       &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                                       &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                                     &lt;/sequence>
                 *                                   &lt;/restriction>
                 *                                 &lt;/complexContent>
                 *                               &lt;/complexType>
                 *                             &lt;/element>
                 *                             &lt;element name="Street" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                             &lt;element name="ZipCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                           &lt;/sequence>
                 *                         &lt;/restriction>
                 *                       &lt;/complexContent>
                 *                     &lt;/complexType>
                 *                   &lt;/element>
                 *                   &lt;element name="Category">
                 *                     &lt;complexType>
                 *                       &lt;complexContent>
                 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                 *                           &lt;sequence>
                 *                             &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                             &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                             &lt;element name="Activity" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                           &lt;/sequence>
                 *                         &lt;/restriction>
                 *                       &lt;/complexContent>
                 *                     &lt;/complexType>
                 *                   &lt;/element>
                 *                   &lt;element name="MealPlan">
                 *                     &lt;complexType>
                 *                       &lt;complexContent>
                 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                 *                           &lt;sequence>
                 *                             &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                             &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                           &lt;/sequence>
                 *                         &lt;/restriction>
                 *                       &lt;/complexContent>
                 *                     &lt;/complexType>
                 *                   &lt;/element>
                 *                   &lt;element name="Room">
                 *                     &lt;complexType>
                 *                       &lt;complexContent>
                 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                 *                           &lt;sequence>
                 *                             &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                             &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                           &lt;/sequence>
                 *                         &lt;/restriction>
                 *                       &lt;/complexContent>
                 *                     &lt;/complexType>
                 *                   &lt;/element>
                 *                 &lt;/sequence>
                 *               &lt;/restriction>
                 *             &lt;/complexContent>
                 *           &lt;/complexType>
                 *         &lt;/element>
                 *         &lt;element name="Nights">
                 *           &lt;complexType>
                 *             &lt;complexContent>
                 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                 *                 &lt;sequence>
                 *                   &lt;element name="Night">
                 *                     &lt;complexType>
                 *                       &lt;complexContent>
                 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                 *                           &lt;sequence>
                 *                             &lt;element name="Date" type="{http://www.w3.org/2001/XMLSchema}dateTime"/>
                 *                             &lt;element name="GrossNormal" type="{http://www.w3.org/2001/XMLSchema}float"/>
                 *                             &lt;element name="GrossTotal" type="{http://www.w3.org/2001/XMLSchema}float"/>
                 *                             &lt;element name="Normal" type="{http://www.w3.org/2001/XMLSchema}float"/>
                 *                             &lt;element name="PromoId" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                             &lt;element name="Total" type="{http://www.w3.org/2001/XMLSchema}float"/>
                 *                           &lt;/sequence>
                 *                         &lt;/restriction>
                 *                       &lt;/complexContent>
                 *                     &lt;/complexType>
                 *                   &lt;/element>
                 *                 &lt;/sequence>
                 *               &lt;/restriction>
                 *             &lt;/complexContent>
                 *           &lt;/complexType>
                 *         &lt;/element>
                 *         &lt;element name="Notes">
                 *           &lt;complexType>
                 *             &lt;simpleContent>
                 *               &lt;extension base="&lt;http://www.w3.org/2001/XMLSchema>string">
                 *                 &lt;attribute name="Client" type="{http://www.w3.org/2001/XMLSchema}string" />
                 *                 &lt;attribute name="Provider" type="{http://www.w3.org/2001/XMLSchema}string" />
                 *               &lt;/extension>
                 *             &lt;/simpleContent>
                 *           &lt;/complexType>
                 *         &lt;/element>
                 *         &lt;element name="Paxes">
                 *           &lt;complexType>
                 *             &lt;complexContent>
                 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                 *                 &lt;sequence>
                 *                   &lt;element name="Adults" type="{http://www.w3.org/2001/XMLSchema}int"/>
                 *                   &lt;element name="Children" type="{http://www.w3.org/2001/XMLSchema}int"/>
                 *                   &lt;element name="Infant" type="{http://www.w3.org/2001/XMLSchema}int"/>
                 *                   &lt;element name="Senior" type="{http://www.w3.org/2001/XMLSchema}int"/>
                 *                 &lt;/sequence>
                 *               &lt;/restriction>
                 *             &lt;/complexContent>
                 *           &lt;/complexType>
                 *         &lt;/element>
                 *       &lt;/sequence>
                 *       &lt;attribute name="Count" type="{http://www.w3.org/2001/XMLSchema}int" />
                 *       &lt;attribute name="IsPackage" type="{http://www.w3.org/2001/XMLSchema}string" />
                 *       &lt;attribute name="Number" type="{http://www.w3.org/2001/XMLSchema}int" />
                 *       &lt;attribute name="ReservationId" type="{http://www.w3.org/2001/XMLSchema}string" />
                 *       &lt;attribute name="SaleDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" />
                 *       &lt;attribute name="TotalNights" type="{http://www.w3.org/2001/XMLSchema}int" />
                 *     &lt;/restriction>
                 *   &lt;/complexContent>
                 * &lt;/complexType>
                 * </pre>
                 * 
                 * 
                 */
                @XmlAccessorType(XmlAccessType.FIELD)
                @XmlType(name = "", propOrder = {
                    "agents",
                    "booking",
                    "cancellation",
                    "chargeAmount",
                    "confirmation",
                    "guest",
                    "hotel",
                    "nights",
                    "notes",
                    "paxes"
                })
                public static class Hotel {

                    @XmlElement(name = "Agents", required = true)
                    protected ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Agents agents;
                    @XmlElement(name = "Booking", required = true)
                    protected ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Booking booking;
                    @XmlElement(name = "Cancellation", required = true)
                    protected ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Cancellation cancellation;
                    @XmlElement(name = "ChargeAmount")
                    protected double chargeAmount;
                    @XmlElement(name = "Confirmation", required = true)
                    protected ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Confirmation confirmation;
                    @XmlElement(name = "Guest", required = true)
                    protected ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Guest guest;
                    @XmlElement(name = "Hotel", required = true)
                    protected ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel2 hotel;
                    @XmlElement(name = "Nights", required = true)
                    protected ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Nights nights;
                    @XmlElement(name = "Notes", required = true)
                    protected ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Notes notes;
                    @XmlElement(name = "Paxes", required = true)
                    protected ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Paxes paxes;
                    @XmlAttribute(name = "Count")
                    protected Integer count;
                    @XmlAttribute(name = "IsPackage")
                    protected String isPackage;
                    @XmlAttribute(name = "Number")
                    protected Integer number;
                    @XmlAttribute(name = "ReservationId")
                    protected String reservationId;
                    @XmlAttribute(name = "SaleDate")
                    @XmlSchemaType(name = "dateTime")
                    protected XMLGregorianCalendar saleDate;
                    @XmlAttribute(name = "TotalNights")
                    protected Integer totalNights;

                    /**
                     * Obtiene el valor de la propiedad agents.
                     * 
                     * @return
                     *     possible object is
                     *     {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Agents }
                     *     
                     */
                    public ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Agents getAgents() {
                        return agents;
                    }

                    /**
                     * Define el valor de la propiedad agents.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Agents }
                     *     
                     */
                    public void setAgents(ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Agents value) {
                        this.agents = value;
                    }

                    /**
                     * Obtiene el valor de la propiedad booking.
                     * 
                     * @return
                     *     possible object is
                     *     {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Booking }
                     *     
                     */
                    public ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Booking getBooking() {
                        return booking;
                    }

                    /**
                     * Define el valor de la propiedad booking.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Booking }
                     *     
                     */
                    public void setBooking(ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Booking value) {
                        this.booking = value;
                    }

                    /**
                     * Obtiene el valor de la propiedad cancellation.
                     * 
                     * @return
                     *     possible object is
                     *     {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Cancellation }
                     *     
                     */
                    public ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Cancellation getCancellation() {
                        return cancellation;
                    }

                    /**
                     * Define el valor de la propiedad cancellation.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Cancellation }
                     *     
                     */
                    public void setCancellation(ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Cancellation value) {
                        this.cancellation = value;
                    }

                    /**
                     * Obtiene el valor de la propiedad chargeAmount.
                     * 
                     */
                    public double getChargeAmount() {
                        return chargeAmount;
                    }

                    /**
                     * Define el valor de la propiedad chargeAmount.
                     * 
                     */
                    public void setChargeAmount(double value) {
                        this.chargeAmount = value;
                    }

                    /**
                     * Obtiene el valor de la propiedad confirmation.
                     * 
                     * @return
                     *     possible object is
                     *     {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Confirmation }
                     *     
                     */
                    public ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Confirmation getConfirmation() {
                        return confirmation;
                    }

                    /**
                     * Define el valor de la propiedad confirmation.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Confirmation }
                     *     
                     */
                    public void setConfirmation(ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Confirmation value) {
                        this.confirmation = value;
                    }

                    /**
                     * Obtiene el valor de la propiedad guest.
                     * 
                     * @return
                     *     possible object is
                     *     {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Guest }
                     *     
                     */
                    public ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Guest getGuest() {
                        return guest;
                    }

                    /**
                     * Define el valor de la propiedad guest.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Guest }
                     *     
                     */
                    public void setGuest(ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Guest value) {
                        this.guest = value;
                    }

                    /**
                     * Obtiene el valor de la propiedad hotel.
                     * 
                     * @return
                     *     possible object is
                     *     {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel }
                     *     
                     */
                    public ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel2 getHotel() {
                        return hotel;
                    }

                    /**
                     * Define el valor de la propiedad hotel.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel }
                     *     
                     */
                    public void setHotel(ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel2 value) {
                        this.hotel = value;
                    }

                    /**
                     * Obtiene el valor de la propiedad nights.
                     * 
                     * @return
                     *     possible object is
                     *     {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Nights }
                     *     
                     */
                    public ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Nights getNights() {
                        return nights;
                    }

                    /**
                     * Define el valor de la propiedad nights.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Nights }
                     *     
                     */
                    public void setNights(ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Nights value) {
                        this.nights = value;
                    }

                    /**
                     * Obtiene el valor de la propiedad notes.
                     * 
                     * @return
                     *     possible object is
                     *     {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Notes }
                     *     
                     */
                    public ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Notes getNotes() {
                        return notes;
                    }

                    /**
                     * Define el valor de la propiedad notes.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Notes }
                     *     
                     */
                    public void setNotes(ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Notes value) {
                        this.notes = value;
                    }

                    /**
                     * Obtiene el valor de la propiedad paxes.
                     * 
                     * @return
                     *     possible object is
                     *     {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Paxes }
                     *     
                     */
                    public ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Paxes getPaxes() {
                        return paxes;
                    }

                    /**
                     * Define el valor de la propiedad paxes.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Paxes }
                     *     
                     */
                    public void setPaxes(ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Paxes value) {
                        this.paxes = value;
                    }

                    /**
                     * Obtiene el valor de la propiedad count.
                     * 
                     * @return
                     *     possible object is
                     *     {@link Integer }
                     *     
                     */
                    public Integer getCount() {
                        return count;
                    }

                    /**
                     * Define el valor de la propiedad count.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link Integer }
                     *     
                     */
                    public void setCount(Integer value) {
                        this.count = value;
                    }

                    /**
                     * Obtiene el valor de la propiedad isPackage.
                     * 
                     * @return
                     *     possible object is
                     *     {@link String }
                     *     
                     */
                    public String getIsPackage() {
                        return isPackage;
                    }

                    /**
                     * Define el valor de la propiedad isPackage.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link String }
                     *     
                     */
                    public void setIsPackage(String value) {
                        this.isPackage = value;
                    }

                    /**
                     * Obtiene el valor de la propiedad number.
                     * 
                     * @return
                     *     possible object is
                     *     {@link Integer }
                     *     
                     */
                    public Integer getNumber() {
                        return number;
                    }

                    /**
                     * Define el valor de la propiedad number.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link Integer }
                     *     
                     */
                    public void setNumber(Integer value) {
                        this.number = value;
                    }

                    /**
                     * Obtiene el valor de la propiedad reservationId.
                     * 
                     * @return
                     *     possible object is
                     *     {@link String }
                     *     
                     */
                    public String getReservationId() {
                        return reservationId;
                    }

                    /**
                     * Define el valor de la propiedad reservationId.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link String }
                     *     
                     */
                    public void setReservationId(String value) {
                        this.reservationId = value;
                    }

                    /**
                     * Obtiene el valor de la propiedad saleDate.
                     * 
                     * @return
                     *     possible object is
                     *     {@link XMLGregorianCalendar }
                     *     
                     */
                    public XMLGregorianCalendar getSaleDate() {
                        return saleDate;
                    }

                    /**
                     * Define el valor de la propiedad saleDate.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link XMLGregorianCalendar }
                     *     
                     */
                    public void setSaleDate(XMLGregorianCalendar value) {
                        this.saleDate = value;
                    }

                    /**
                     * Obtiene el valor de la propiedad totalNights.
                     * 
                     * @return
                     *     possible object is
                     *     {@link Integer }
                     *     
                     */
                    public Integer getTotalNights() {
                        return totalNights;
                    }

                    /**
                     * Define el valor de la propiedad totalNights.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link Integer }
                     *     
                     */
                    public void setTotalNights(Integer value) {
                        this.totalNights = value;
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
                     *         &lt;element name="Saler">
                     *           &lt;complexType>
                     *             &lt;simpleContent>
                     *               &lt;extension base="&lt;http://www.w3.org/2001/XMLSchema>string">
                     *                 &lt;attribute name="Id" type="{http://www.w3.org/2001/XMLSchema}string" />
                     *                 &lt;attribute name="Name" type="{http://www.w3.org/2001/XMLSchema}string" />
                     *                 &lt;attribute name="Email" type="{http://www.w3.org/2001/XMLSchema}string" />
                     *               &lt;/extension>
                     *             &lt;/simpleContent>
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
                        "saler"
                    })
                    public static class Agents {

                        @XmlElement(name = "Saler", required = true)
                        protected ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Agents.Saler saler;

                        /**
                         * Obtiene el valor de la propiedad saler.
                         * 
                         * @return
                         *     possible object is
                         *     {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Agents.Saler }
                         *     
                         */
                        public ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Agents.Saler getSaler() {
                            return saler;
                        }

                        /**
                         * Define el valor de la propiedad saler.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Agents.Saler }
                         *     
                         */
                        public void setSaler(ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Agents.Saler value) {
                            this.saler = value;
                        }


                        /**
                         * <p>Clase Java para anonymous complex type.
                         * 
                         * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
                         * 
                         * <pre>
                         * &lt;complexType>
                         *   &lt;simpleContent>
                         *     &lt;extension base="&lt;http://www.w3.org/2001/XMLSchema>string">
                         *       &lt;attribute name="Id" type="{http://www.w3.org/2001/XMLSchema}string" />
                         *       &lt;attribute name="Name" type="{http://www.w3.org/2001/XMLSchema}string" />
                         *       &lt;attribute name="Email" type="{http://www.w3.org/2001/XMLSchema}string" />
                         *     &lt;/extension>
                         *   &lt;/simpleContent>
                         * &lt;/complexType>
                         * </pre>
                         * 
                         * 
                         */
                        @XmlAccessorType(XmlAccessType.FIELD)
                        @XmlType(name = "", propOrder = {
                            "value"
                        })
                        public static class Saler {

                            @XmlValue
                            protected String value;
                            @XmlAttribute(name = "Id")
                            protected String id;
                            @XmlAttribute(name = "Name")
                            protected String name;
                            @XmlAttribute(name = "Email")
                            protected String email;

                            /**
                             * Obtiene el valor de la propiedad value.
                             * 
                             * @return
                             *     possible object is
                             *     {@link String }
                             *     
                             */
                            public String getValue() {
                                return value;
                            }

                            /**
                             * Define el valor de la propiedad value.
                             * 
                             * @param value
                             *     allowed object is
                             *     {@link String }
                             *     
                             */
                            public void setValue(String value) {
                                this.value = value;
                            }

                            /**
                             * Obtiene el valor de la propiedad id.
                             * 
                             * @return
                             *     possible object is
                             *     {@link String }
                             *     
                             */
                            public String getId() {
                                return id;
                            }

                            /**
                             * Define el valor de la propiedad id.
                             * 
                             * @param value
                             *     allowed object is
                             *     {@link String }
                             *     
                             */
                            public void setId(String value) {
                                this.id = value;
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
                             * Obtiene el valor de la propiedad email.
                             * 
                             * @return
                             *     possible object is
                             *     {@link String }
                             *     
                             */
                            public String getEmail() {
                                return email;
                            }

                            /**
                             * Define el valor de la propiedad email.
                             * 
                             * @param value
                             *     allowed object is
                             *     {@link String }
                             *     
                             */
                            public void setEmail(String value) {
                                this.email = value;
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
                     *   &lt;simpleContent>
                     *     &lt;extension base="&lt;http://www.w3.org/2001/XMLSchema>string">
                     *       &lt;attribute name="Availability" type="{http://www.w3.org/2001/XMLSchema}string" />
                     *       &lt;attribute name="Book" type="{http://www.w3.org/2001/XMLSchema}string" />
                     *       &lt;attribute name="Effective" type="{http://www.w3.org/2001/XMLSchema}string" />
                     *       &lt;attribute name="Payment" type="{http://www.w3.org/2001/XMLSchema}string" />
                     *       &lt;attribute name="Process" type="{http://www.w3.org/2001/XMLSchema}string" />
                     *     &lt;/extension>
                     *   &lt;/simpleContent>
                     * &lt;/complexType>
                     * </pre>
                     * 
                     * 
                     */
                    @XmlAccessorType(XmlAccessType.FIELD)
                    @XmlType(name = "", propOrder = {
                        "value"
                    })
                    public static class Booking {

                        @XmlValue
                        protected String value;
                        @XmlAttribute(name = "Availability")
                        protected String availability;
                        @XmlAttribute(name = "Book")
                        protected String book;
                        @XmlAttribute(name = "Effective")
                        protected String effective;
                        @XmlAttribute(name = "Payment")
                        protected String payment;
                        @XmlAttribute(name = "Process")
                        protected String process;

                        /**
                         * Obtiene el valor de la propiedad value.
                         * 
                         * @return
                         *     possible object is
                         *     {@link String }
                         *     
                         */
                        public String getValue() {
                            return value;
                        }

                        /**
                         * Define el valor de la propiedad value.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link String }
                         *     
                         */
                        public void setValue(String value) {
                            this.value = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad availability.
                         * 
                         * @return
                         *     possible object is
                         *     {@link String }
                         *     
                         */
                        public String getAvailability() {
                            return availability;
                        }

                        /**
                         * Define el valor de la propiedad availability.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link String }
                         *     
                         */
                        public void setAvailability(String value) {
                            this.availability = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad book.
                         * 
                         * @return
                         *     possible object is
                         *     {@link String }
                         *     
                         */
                        public String getBook() {
                            return book;
                        }

                        /**
                         * Define el valor de la propiedad book.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link String }
                         *     
                         */
                        public void setBook(String value) {
                            this.book = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad effective.
                         * 
                         * @return
                         *     possible object is
                         *     {@link String }
                         *     
                         */
                        public String getEffective() {
                            return effective;
                        }

                        /**
                         * Define el valor de la propiedad effective.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link String }
                         *     
                         */
                        public void setEffective(String value) {
                            this.effective = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad payment.
                         * 
                         * @return
                         *     possible object is
                         *     {@link String }
                         *     
                         */
                        public String getPayment() {
                            return payment;
                        }

                        /**
                         * Define el valor de la propiedad payment.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link String }
                         *     
                         */
                        public void setPayment(String value) {
                            this.payment = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad process.
                         * 
                         * @return
                         *     possible object is
                         *     {@link String }
                         *     
                         */
                        public String getProcess() {
                            return process;
                        }

                        /**
                         * Define el valor de la propiedad process.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link String }
                         *     
                         */
                        public void setProcess(String value) {
                            this.process = value;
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
                     *         &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
                     *         &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
                     *         &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string"/>
                     *         &lt;element name="OtherReason" type="{http://www.w3.org/2001/XMLSchema}string"/>
                     *         &lt;element name="PenaltyNights" type="{http://www.w3.org/2001/XMLSchema}double"/>
                     *         &lt;element name="PenaltyStartDate" type="{http://www.w3.org/2001/XMLSchema}dateTime"/>
                     *         &lt;element name="PolicyId" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
                        "id",
                        "name",
                        "description",
                        "otherReason",
                        "penaltyNights",
                        "penaltyStartDate",
                        "policyId"
                    })
                    public static class Cancellation {

                        @XmlElement(name = "Id", required = true)
                        protected String id;
                        @XmlElement(name = "Name", required = true)
                        protected String name;
                        @XmlElement(name = "Description", required = true)
                        protected String description;
                        @XmlElement(name = "OtherReason", required = true)
                        protected String otherReason;
                        @XmlElement(name = "PenaltyNights")
                        protected double penaltyNights;
                        @XmlElement(name = "PenaltyStartDate", required = true)
                        @XmlSchemaType(name = "dateTime")
                        protected XMLGregorianCalendar penaltyStartDate;
                        @XmlElement(name = "PolicyId", required = true)
                        protected String policyId;

                        /**
                         * Obtiene el valor de la propiedad id.
                         * 
                         * @return
                         *     possible object is
                         *     {@link String }
                         *     
                         */
                        public String getId() {
                            return id;
                        }

                        /**
                         * Define el valor de la propiedad id.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link String }
                         *     
                         */
                        public void setId(String value) {
                            this.id = value;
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
                         * Obtiene el valor de la propiedad description.
                         * 
                         * @return
                         *     possible object is
                         *     {@link String }
                         *     
                         */
                        public String getDescription() {
                            return description;
                        }

                        /**
                         * Define el valor de la propiedad description.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link String }
                         *     
                         */
                        public void setDescription(String value) {
                            this.description = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad otherReason.
                         * 
                         * @return
                         *     possible object is
                         *     {@link String }
                         *     
                         */
                        public String getOtherReason() {
                            return otherReason;
                        }

                        /**
                         * Define el valor de la propiedad otherReason.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link String }
                         *     
                         */
                        public void setOtherReason(String value) {
                            this.otherReason = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad penaltyNights.
                         * 
                         */
                        public double getPenaltyNights() {
                            return penaltyNights;
                        }

                        /**
                         * Define el valor de la propiedad penaltyNights.
                         * 
                         */
                        public void setPenaltyNights(double value) {
                            this.penaltyNights = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad penaltyStartDate.
                         * 
                         * @return
                         *     possible object is
                         *     {@link XMLGregorianCalendar }
                         *     
                         */
                        public XMLGregorianCalendar getPenaltyStartDate() {
                            return penaltyStartDate;
                        }

                        /**
                         * Define el valor de la propiedad penaltyStartDate.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link XMLGregorianCalendar }
                         *     
                         */
                        public void setPenaltyStartDate(XMLGregorianCalendar value) {
                            this.penaltyStartDate = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad policyId.
                         * 
                         * @return
                         *     possible object is
                         *     {@link String }
                         *     
                         */
                        public String getPolicyId() {
                            return policyId;
                        }

                        /**
                         * Define el valor de la propiedad policyId.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link String }
                         *     
                         */
                        public void setPolicyId(String value) {
                            this.policyId = value;
                        }

                    }


                    /**
                     * <p>Clase Java para anonymous complex type.
                     * 
                     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
                     * 
                     * <pre>
                     * &lt;complexType>
                     *   &lt;simpleContent>
                     *     &lt;extension base="&lt;http://www.w3.org/2001/XMLSchema>string">
                     *       &lt;attribute name="DateTime" type="{http://www.w3.org/2001/XMLSchema}dateTime" />
                     *       &lt;attribute name="Number" type="{http://www.w3.org/2001/XMLSchema}string" />
                     *     &lt;/extension>
                     *   &lt;/simpleContent>
                     * &lt;/complexType>
                     * </pre>
                     * 
                     * 
                     */
                    @XmlAccessorType(XmlAccessType.FIELD)
                    @XmlType(name = "", propOrder = {
                        "value"
                    })
                    public static class Confirmation {

                        @XmlValue
                        protected String value;
                        @XmlAttribute(name = "DateTime")
                        @XmlSchemaType(name = "dateTime")
                        protected XMLGregorianCalendar dateTime;
                        @XmlAttribute(name = "Number")
                        protected String number;

                        /**
                         * Obtiene el valor de la propiedad value.
                         * 
                         * @return
                         *     possible object is
                         *     {@link String }
                         *     
                         */
                        public String getValue() {
                            return value;
                        }

                        /**
                         * Define el valor de la propiedad value.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link String }
                         *     
                         */
                        public void setValue(String value) {
                            this.value = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad dateTime.
                         * 
                         * @return
                         *     possible object is
                         *     {@link XMLGregorianCalendar }
                         *     
                         */
                        public XMLGregorianCalendar getDateTime() {
                            return dateTime;
                        }

                        /**
                         * Define el valor de la propiedad dateTime.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link XMLGregorianCalendar }
                         *     
                         */
                        public void setDateTime(XMLGregorianCalendar value) {
                            this.dateTime = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad number.
                         * 
                         * @return
                         *     possible object is
                         *     {@link String }
                         *     
                         */
                        public String getNumber() {
                            return number;
                        }

                        /**
                         * Define el valor de la propiedad number.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link String }
                         *     
                         */
                        public void setNumber(String value) {
                            this.number = value;
                        }

                    }


                    /**
                     * <p>Clase Java para anonymous complex type.
                     * 
                     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
                     * 
                     * <pre>
                     * &lt;complexType>
                     *   &lt;simpleContent>
                     *     &lt;extension base="&lt;http://www.w3.org/2001/XMLSchema>string">
                     *       &lt;attribute name="Age" type="{http://www.w3.org/2001/XMLSchema}int" />
                     *       &lt;attribute name="LastName" type="{http://www.w3.org/2001/XMLSchema}string" />
                     *       &lt;attribute name="Name" type="{http://www.w3.org/2001/XMLSchema}string" />
                     *     &lt;/extension>
                     *   &lt;/simpleContent>
                     * &lt;/complexType>
                     * </pre>
                     * 
                     * 
                     */
                    @XmlAccessorType(XmlAccessType.FIELD)
                    @XmlType(name = "", propOrder = {
                        "value"
                    })
                    public static class Guest {

                        @XmlValue
                        protected String value;
                        @XmlAttribute(name = "Age")
                        protected Integer age;
                        @XmlAttribute(name = "LastName")
                        protected String lastName;
                        @XmlAttribute(name = "Name")
                        protected String name;

                        /**
                         * Obtiene el valor de la propiedad value.
                         * 
                         * @return
                         *     possible object is
                         *     {@link String }
                         *     
                         */
                        public String getValue() {
                            return value;
                        }

                        /**
                         * Define el valor de la propiedad value.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link String }
                         *     
                         */
                        public void setValue(String value) {
                            this.value = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad age.
                         * 
                         * @return
                         *     possible object is
                         *     {@link Integer }
                         *     
                         */
                        public Integer getAge() {
                            return age;
                        }

                        /**
                         * Define el valor de la propiedad age.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link Integer }
                         *     
                         */
                        public void setAge(Integer value) {
                            this.age = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad lastName.
                         * 
                         * @return
                         *     possible object is
                         *     {@link String }
                         *     
                         */
                        public String getLastName() {
                            return lastName;
                        }

                        /**
                         * Define el valor de la propiedad lastName.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link String }
                         *     
                         */
                        public void setLastName(String value) {
                            this.lastName = value;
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
                     *         &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}short"/>
                     *         &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
                     *         &lt;element name="Address">
                     *           &lt;complexType>
                     *             &lt;complexContent>
                     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                     *                 &lt;sequence>
                     *                   &lt;element name="City">
                     *                     &lt;complexType>
                     *                       &lt;complexContent>
                     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                     *                           &lt;sequence>
                     *                             &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
                     *                             &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
                     *                           &lt;/sequence>
                     *                         &lt;/restriction>
                     *                       &lt;/complexContent>
                     *                     &lt;/complexType>
                     *                   &lt;/element>
                     *                   &lt;element name="Country">
                     *                     &lt;complexType>
                     *                       &lt;complexContent>
                     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                     *                           &lt;sequence>
                     *                             &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
                     *                             &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
                     *                           &lt;/sequence>
                     *                         &lt;/restriction>
                     *                       &lt;/complexContent>
                     *                     &lt;/complexType>
                     *                   &lt;/element>
                     *                   &lt;element name="GeoLocation">
                     *                     &lt;complexType>
                     *                       &lt;complexContent>
                     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                     *                           &lt;sequence>
                     *                             &lt;element name="Distance" type="{http://www.w3.org/2001/XMLSchema}double"/>
                     *                             &lt;element name="DistanceUnit" type="{http://www.w3.org/2001/XMLSchema}string"/>
                     *                             &lt;element name="Latitude" type="{http://www.w3.org/2001/XMLSchema}float"/>
                     *                             &lt;element name="Longitude" type="{http://www.w3.org/2001/XMLSchema}float"/>
                     *                           &lt;/sequence>
                     *                         &lt;/restriction>
                     *                       &lt;/complexContent>
                     *                     &lt;/complexType>
                     *                   &lt;/element>
                     *                   &lt;element name="State">
                     *                     &lt;complexType>
                     *                       &lt;complexContent>
                     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                     *                           &lt;sequence>
                     *                             &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
                     *                             &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
                     *                           &lt;/sequence>
                     *                         &lt;/restriction>
                     *                       &lt;/complexContent>
                     *                     &lt;/complexType>
                     *                   &lt;/element>
                     *                   &lt;element name="Street" type="{http://www.w3.org/2001/XMLSchema}string"/>
                     *                   &lt;element name="ZipCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
                     *                 &lt;/sequence>
                     *               &lt;/restriction>
                     *             &lt;/complexContent>
                     *           &lt;/complexType>
                     *         &lt;/element>
                     *         &lt;element name="Category">
                     *           &lt;complexType>
                     *             &lt;complexContent>
                     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                     *                 &lt;sequence>
                     *                   &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
                     *                   &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
                     *                   &lt;element name="Activity" type="{http://www.w3.org/2001/XMLSchema}string"/>
                     *                 &lt;/sequence>
                     *               &lt;/restriction>
                     *             &lt;/complexContent>
                     *           &lt;/complexType>
                     *         &lt;/element>
                     *         &lt;element name="MealPlan">
                     *           &lt;complexType>
                     *             &lt;complexContent>
                     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                     *                 &lt;sequence>
                     *                   &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
                     *                   &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
                     *                 &lt;/sequence>
                     *               &lt;/restriction>
                     *             &lt;/complexContent>
                     *           &lt;/complexType>
                     *         &lt;/element>
                     *         &lt;element name="Room">
                     *           &lt;complexType>
                     *             &lt;complexContent>
                     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                     *                 &lt;sequence>
                     *                   &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
                     *                   &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
                     *                 &lt;/sequence>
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
                    @XmlType(name = "Hotel", propOrder = {
                        "id",
                        "name",
                        "address",
                        "category",
                        "mealPlan",
                        "room"
                    })
                    public static class Hotel2 {

                        @XmlElement(name = "Id")
                        protected short id;
                        @XmlElement(name = "Name", required = true)
                        protected String name;
                        @XmlElement(name = "Address", required = true)
                        protected ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel2.Address address;
                        @XmlElement(name = "Category", required = true)
                        protected ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel2.Category category;
                        @XmlElement(name = "MealPlan", required = true)
                        protected ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel2.MealPlan mealPlan;
                        @XmlElement(name = "Room", required = true)
                        protected ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel2.Room room;

                        /**
                         * Obtiene el valor de la propiedad id.
                         * 
                         */
                        public short getId() {
                            return id;
                        }

                        /**
                         * Define el valor de la propiedad id.
                         * 
                         */
                        public void setId(short value) {
                            this.id = value;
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
                         * Obtiene el valor de la propiedad address.
                         * 
                         * @return
                         *     possible object is
                         *     {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel.Address }
                         *     
                         */
                        public ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel2.Address getAddress() {
                            return address;
                        }

                        /**
                         * Define el valor de la propiedad address.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel.Address }
                         *     
                         */
                        public void setAddress(ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel2.Address value) {
                            this.address = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad category.
                         * 
                         * @return
                         *     possible object is
                         *     {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel.Category }
                         *     
                         */
                        public ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel2.Category getCategory() {
                            return category;
                        }

                        /**
                         * Define el valor de la propiedad category.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel.Category }
                         *     
                         */
                        public void setCategory(ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel2.Category value) {
                            this.category = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad mealPlan.
                         * 
                         * @return
                         *     possible object is
                         *     {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel.MealPlan }
                         *     
                         */
                        public ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel2.MealPlan getMealPlan() {
                            return mealPlan;
                        }

                        /**
                         * Define el valor de la propiedad mealPlan.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel.MealPlan }
                         *     
                         */
                        public void setMealPlan(ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel2.MealPlan value) {
                            this.mealPlan = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad room.
                         * 
                         * @return
                         *     possible object is
                         *     {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel.Room }
                         *     
                         */
                        public ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel2.Room getRoom() {
                            return room;
                        }

                        /**
                         * Define el valor de la propiedad room.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel.Room }
                         *     
                         */
                        public void setRoom(ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel2.Room value) {
                            this.room = value;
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
                         *         &lt;element name="City">
                         *           &lt;complexType>
                         *             &lt;complexContent>
                         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                         *                 &lt;sequence>
                         *                   &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
                         *                   &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
                         *                 &lt;/sequence>
                         *               &lt;/restriction>
                         *             &lt;/complexContent>
                         *           &lt;/complexType>
                         *         &lt;/element>
                         *         &lt;element name="Country">
                         *           &lt;complexType>
                         *             &lt;complexContent>
                         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                         *                 &lt;sequence>
                         *                   &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
                         *                   &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
                         *                 &lt;/sequence>
                         *               &lt;/restriction>
                         *             &lt;/complexContent>
                         *           &lt;/complexType>
                         *         &lt;/element>
                         *         &lt;element name="GeoLocation">
                         *           &lt;complexType>
                         *             &lt;complexContent>
                         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                         *                 &lt;sequence>
                         *                   &lt;element name="Distance" type="{http://www.w3.org/2001/XMLSchema}double"/>
                         *                   &lt;element name="DistanceUnit" type="{http://www.w3.org/2001/XMLSchema}string"/>
                         *                   &lt;element name="Latitude" type="{http://www.w3.org/2001/XMLSchema}float"/>
                         *                   &lt;element name="Longitude" type="{http://www.w3.org/2001/XMLSchema}float"/>
                         *                 &lt;/sequence>
                         *               &lt;/restriction>
                         *             &lt;/complexContent>
                         *           &lt;/complexType>
                         *         &lt;/element>
                         *         &lt;element name="State">
                         *           &lt;complexType>
                         *             &lt;complexContent>
                         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                         *                 &lt;sequence>
                         *                   &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
                         *                   &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
                         *                 &lt;/sequence>
                         *               &lt;/restriction>
                         *             &lt;/complexContent>
                         *           &lt;/complexType>
                         *         &lt;/element>
                         *         &lt;element name="Street" type="{http://www.w3.org/2001/XMLSchema}string"/>
                         *         &lt;element name="ZipCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
                            "city",
                            "country",
                            "geoLocation",
                            "state",
                            "street",
                            "zipCode"
                        })
                        public static class Address {

                            @XmlElement(name = "City", required = true)
                            protected ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel2.Address.City city;
                            @XmlElement(name = "Country", required = true)
                            protected ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel2.Address.Country country;
                            @XmlElement(name = "GeoLocation", required = true)
                            protected ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel2.Address.GeoLocation geoLocation;
                            @XmlElement(name = "State", required = true)
                            protected ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel2.Address.State state;
                            @XmlElement(name = "Street", required = true)
                            protected String street;
                            @XmlElement(name = "ZipCode", required = true)
                            protected String zipCode;

                            /**
                             * Obtiene el valor de la propiedad city.
                             * 
                             * @return
                             *     possible object is
                             *     {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel.Address.City }
                             *     
                             */
                            public ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel2.Address.City getCity() {
                                return city;
                            }

                            /**
                             * Define el valor de la propiedad city.
                             * 
                             * @param value
                             *     allowed object is
                             *     {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel.Address.City }
                             *     
                             */
                            public void setCity(ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel2.Address.City value) {
                                this.city = value;
                            }

                            /**
                             * Obtiene el valor de la propiedad country.
                             * 
                             * @return
                             *     possible object is
                             *     {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel.Address.Country }
                             *     
                             */
                            public ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel2.Address.Country getCountry() {
                                return country;
                            }

                            /**
                             * Define el valor de la propiedad country.
                             * 
                             * @param value
                             *     allowed object is
                             *     {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel.Address.Country }
                             *     
                             */
                            public void setCountry(ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel2.Address.Country value) {
                                this.country = value;
                            }

                            /**
                             * Obtiene el valor de la propiedad geoLocation.
                             * 
                             * @return
                             *     possible object is
                             *     {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel.Address.GeoLocation }
                             *     
                             */
                            public ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel2.Address.GeoLocation getGeoLocation() {
                                return geoLocation;
                            }

                            /**
                             * Define el valor de la propiedad geoLocation.
                             * 
                             * @param value
                             *     allowed object is
                             *     {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel.Address.GeoLocation }
                             *     
                             */
                            public void setGeoLocation(ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel2.Address.GeoLocation value) {
                                this.geoLocation = value;
                            }

                            /**
                             * Obtiene el valor de la propiedad state.
                             * 
                             * @return
                             *     possible object is
                             *     {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel.Address.State }
                             *     
                             */
                            public ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel2.Address.State getState() {
                                return state;
                            }

                            /**
                             * Define el valor de la propiedad state.
                             * 
                             * @param value
                             *     allowed object is
                             *     {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel.Address.State }
                             *     
                             */
                            public void setState(ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel2.Address.State value) {
                                this.state = value;
                            }

                            /**
                             * Obtiene el valor de la propiedad street.
                             * 
                             * @return
                             *     possible object is
                             *     {@link String }
                             *     
                             */
                            public String getStreet() {
                                return street;
                            }

                            /**
                             * Define el valor de la propiedad street.
                             * 
                             * @param value
                             *     allowed object is
                             *     {@link String }
                             *     
                             */
                            public void setStreet(String value) {
                                this.street = value;
                            }

                            /**
                             * Obtiene el valor de la propiedad zipCode.
                             * 
                             * @return
                             *     possible object is
                             *     {@link String }
                             *     
                             */
                            public String getZipCode() {
                                return zipCode;
                            }

                            /**
                             * Define el valor de la propiedad zipCode.
                             * 
                             * @param value
                             *     allowed object is
                             *     {@link String }
                             *     
                             */
                            public void setZipCode(String value) {
                                this.zipCode = value;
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
                             *         &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
                             *         &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
                                "id",
                                "name"
                            })
                            public static class City {

                                @XmlElement(name = "Id", required = true)
                                protected String id;
                                @XmlElement(name = "Name", required = true)
                                protected String name;

                                /**
                                 * Obtiene el valor de la propiedad id.
                                 * 
                                 * @return
                                 *     possible object is
                                 *     {@link String }
                                 *     
                                 */
                                public String getId() {
                                    return id;
                                }

                                /**
                                 * Define el valor de la propiedad id.
                                 * 
                                 * @param value
                                 *     allowed object is
                                 *     {@link String }
                                 *     
                                 */
                                public void setId(String value) {
                                    this.id = value;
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
                             *         &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
                             *         &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
                                "id",
                                "name"
                            })
                            public static class Country {

                                @XmlElement(name = "Id", required = true)
                                protected String id;
                                @XmlElement(name = "Name", required = true)
                                protected String name;

                                /**
                                 * Obtiene el valor de la propiedad id.
                                 * 
                                 * @return
                                 *     possible object is
                                 *     {@link String }
                                 *     
                                 */
                                public String getId() {
                                    return id;
                                }

                                /**
                                 * Define el valor de la propiedad id.
                                 * 
                                 * @param value
                                 *     allowed object is
                                 *     {@link String }
                                 *     
                                 */
                                public void setId(String value) {
                                    this.id = value;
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
                             *         &lt;element name="Distance" type="{http://www.w3.org/2001/XMLSchema}double"/>
                             *         &lt;element name="DistanceUnit" type="{http://www.w3.org/2001/XMLSchema}string"/>
                             *         &lt;element name="Latitude" type="{http://www.w3.org/2001/XMLSchema}float"/>
                             *         &lt;element name="Longitude" type="{http://www.w3.org/2001/XMLSchema}float"/>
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
                                "distance",
                                "distanceUnit",
                                "latitude",
                                "longitude"
                            })
                            public static class GeoLocation {

                                @XmlElement(name = "Distance")
                                protected double distance;
                                @XmlElement(name = "DistanceUnit", required = true)
                                protected String distanceUnit;
                                @XmlElement(name = "Latitude")
                                protected float latitude;
                                @XmlElement(name = "Longitude")
                                protected float longitude;

                                /**
                                 * Obtiene el valor de la propiedad distance.
                                 * 
                                 */
                                public double getDistance() {
                                    return distance;
                                }

                                /**
                                 * Define el valor de la propiedad distance.
                                 * 
                                 */
                                public void setDistance(double value) {
                                    this.distance = value;
                                }

                                /**
                                 * Obtiene el valor de la propiedad distanceUnit.
                                 * 
                                 * @return
                                 *     possible object is
                                 *     {@link String }
                                 *     
                                 */
                                public String getDistanceUnit() {
                                    return distanceUnit;
                                }

                                /**
                                 * Define el valor de la propiedad distanceUnit.
                                 * 
                                 * @param value
                                 *     allowed object is
                                 *     {@link String }
                                 *     
                                 */
                                public void setDistanceUnit(String value) {
                                    this.distanceUnit = value;
                                }

                                /**
                                 * Obtiene el valor de la propiedad latitude.
                                 * 
                                 */
                                public float getLatitude() {
                                    return latitude;
                                }

                                /**
                                 * Define el valor de la propiedad latitude.
                                 * 
                                 */
                                public void setLatitude(float value) {
                                    this.latitude = value;
                                }

                                /**
                                 * Obtiene el valor de la propiedad longitude.
                                 * 
                                 */
                                public float getLongitude() {
                                    return longitude;
                                }

                                /**
                                 * Define el valor de la propiedad longitude.
                                 * 
                                 */
                                public void setLongitude(float value) {
                                    this.longitude = value;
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
                             *         &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
                             *         &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
                                "id",
                                "name"
                            })
                            public static class State {

                                @XmlElement(name = "Id", required = true)
                                protected String id;
                                @XmlElement(name = "Name", required = true)
                                protected String name;

                                /**
                                 * Obtiene el valor de la propiedad id.
                                 * 
                                 * @return
                                 *     possible object is
                                 *     {@link String }
                                 *     
                                 */
                                public String getId() {
                                    return id;
                                }

                                /**
                                 * Define el valor de la propiedad id.
                                 * 
                                 * @param value
                                 *     allowed object is
                                 *     {@link String }
                                 *     
                                 */
                                public void setId(String value) {
                                    this.id = value;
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
                         *         &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
                         *         &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
                         *         &lt;element name="Activity" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
                            "id",
                            "name",
                            "activity"
                        })
                        public static class Category {

                            @XmlElement(name = "Id", required = true)
                            protected String id;
                            @XmlElement(name = "Name", required = true)
                            protected String name;
                            @XmlElement(name = "Activity", required = true)
                            protected String activity;

                            /**
                             * Obtiene el valor de la propiedad id.
                             * 
                             * @return
                             *     possible object is
                             *     {@link String }
                             *     
                             */
                            public String getId() {
                                return id;
                            }

                            /**
                             * Define el valor de la propiedad id.
                             * 
                             * @param value
                             *     allowed object is
                             *     {@link String }
                             *     
                             */
                            public void setId(String value) {
                                this.id = value;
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
                             * Obtiene el valor de la propiedad activity.
                             * 
                             * @return
                             *     possible object is
                             *     {@link String }
                             *     
                             */
                            public String getActivity() {
                                return activity;
                            }

                            /**
                             * Define el valor de la propiedad activity.
                             * 
                             * @param value
                             *     allowed object is
                             *     {@link String }
                             *     
                             */
                            public void setActivity(String value) {
                                this.activity = value;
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
                         *         &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
                         *         &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
                            "id",
                            "name"
                        })
                        public static class MealPlan {

                            @XmlElement(name = "Id", required = true)
                            protected String id;
                            @XmlElement(name = "Name", required = true)
                            protected String name;

                            /**
                             * Obtiene el valor de la propiedad id.
                             * 
                             * @return
                             *     possible object is
                             *     {@link String }
                             *     
                             */
                            public String getId() {
                                return id;
                            }

                            /**
                             * Define el valor de la propiedad id.
                             * 
                             * @param value
                             *     allowed object is
                             *     {@link String }
                             *     
                             */
                            public void setId(String value) {
                                this.id = value;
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
                         *         &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
                         *         &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
                            "id",
                            "name"
                        })
                        public static class Room {

                            @XmlElement(name = "Id", required = true)
                            protected String id;
                            @XmlElement(name = "Description", required = true)
                            protected String name;

                            /**
                             * Obtiene el valor de la propiedad id.
                             * 
                             * @return
                             *     possible object is
                             *     {@link String }
                             *     
                             */
                            public String getId() {
                                return id;
                            }

                            /**
                             * Define el valor de la propiedad id.
                             * 
                             * @param value
                             *     allowed object is
                             *     {@link String }
                             *     
                             */
                            public void setId(String value) {
                                this.id = value;
                            }

                            /**
                             * Obtiene el valor de la propiedad name.
                             * 
                             * @return
                             *     possible object is
                             *     {@link String }
                             *     
                             */
                            public String getDescription() {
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
                            public void setDescription(String value) {
                                this.name = value;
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
                     *         &lt;element name="Night">
                     *           &lt;complexType>
                     *             &lt;complexContent>
                     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                     *                 &lt;sequence>
                     *                   &lt;element name="Date" type="{http://www.w3.org/2001/XMLSchema}dateTime"/>
                     *                   &lt;element name="GrossNormal" type="{http://www.w3.org/2001/XMLSchema}float"/>
                     *                   &lt;element name="GrossTotal" type="{http://www.w3.org/2001/XMLSchema}float"/>
                     *                   &lt;element name="Normal" type="{http://www.w3.org/2001/XMLSchema}float"/>
                     *                   &lt;element name="PromoId" type="{http://www.w3.org/2001/XMLSchema}string"/>
                     *                   &lt;element name="Total" type="{http://www.w3.org/2001/XMLSchema}float"/>
                     *                 &lt;/sequence>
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
                        "night"
                    })
                    public static class Nights {

                        @XmlElement(name = "Night", required = true)
                        protected ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Nights.Night night;

                        /**
                         * Obtiene el valor de la propiedad night.
                         * 
                         * @return
                         *     possible object is
                         *     {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Nights.Night }
                         *     
                         */
                        public ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Nights.Night getNight() {
                            return night;
                        }

                        /**
                         * Define el valor de la propiedad night.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Nights.Night }
                         *     
                         */
                        public void setNight(ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Nights.Night value) {
                            this.night = value;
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
                         *         &lt;element name="Date" type="{http://www.w3.org/2001/XMLSchema}dateTime"/>
                         *         &lt;element name="GrossNormal" type="{http://www.w3.org/2001/XMLSchema}float"/>
                         *         &lt;element name="GrossTotal" type="{http://www.w3.org/2001/XMLSchema}float"/>
                         *         &lt;element name="Normal" type="{http://www.w3.org/2001/XMLSchema}float"/>
                         *         &lt;element name="PromoId" type="{http://www.w3.org/2001/XMLSchema}string"/>
                         *         &lt;element name="Total" type="{http://www.w3.org/2001/XMLSchema}float"/>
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
                            "date",
                            "grossNormal",
                            "grossTotal",
                            "normal",
                            "promoId",
                            "total"
                        })
                        public static class Night {

                            @XmlElement(name = "Date", required = true)
                            @XmlSchemaType(name = "dateTime")
                            protected XMLGregorianCalendar date;
                            @XmlElement(name = "GrossNormal")
                            protected float grossNormal;
                            @XmlElement(name = "GrossTotal")
                            protected float grossTotal;
                            @XmlElement(name = "Normal")
                            protected float normal;
                            @XmlElement(name = "PromoId", required = true)
                            protected String promoId;
                            @XmlElement(name = "Total")
                            protected float total;

                            /**
                             * Obtiene el valor de la propiedad date.
                             * 
                             * @return
                             *     possible object is
                             *     {@link XMLGregorianCalendar }
                             *     
                             */
                            public XMLGregorianCalendar getDate() {
                                return date;
                            }

                            /**
                             * Define el valor de la propiedad date.
                             * 
                             * @param value
                             *     allowed object is
                             *     {@link XMLGregorianCalendar }
                             *     
                             */
                            public void setDate(XMLGregorianCalendar value) {
                                this.date = value;
                            }

                            /**
                             * Obtiene el valor de la propiedad grossNormal.
                             * 
                             */
                            public float getGrossNormal() {
                                return grossNormal;
                            }

                            /**
                             * Define el valor de la propiedad grossNormal.
                             * 
                             */
                            public void setGrossNormal(float value) {
                                this.grossNormal = value;
                            }

                            /**
                             * Obtiene el valor de la propiedad grossTotal.
                             * 
                             */
                            public float getGrossTotal() {
                                return grossTotal;
                            }

                            /**
                             * Define el valor de la propiedad grossTotal.
                             * 
                             */
                            public void setGrossTotal(float value) {
                                this.grossTotal = value;
                            }

                            /**
                             * Obtiene el valor de la propiedad normal.
                             * 
                             */
                            public float getNormal() {
                                return normal;
                            }

                            /**
                             * Define el valor de la propiedad normal.
                             * 
                             */
                            public void setNormal(float value) {
                                this.normal = value;
                            }

                            /**
                             * Obtiene el valor de la propiedad promoId.
                             * 
                             * @return
                             *     possible object is
                             *     {@link String }
                             *     
                             */
                            public String getPromoId() {
                                return promoId;
                            }

                            /**
                             * Define el valor de la propiedad promoId.
                             * 
                             * @param value
                             *     allowed object is
                             *     {@link String }
                             *     
                             */
                            public void setPromoId(String value) {
                                this.promoId = value;
                            }

                            /**
                             * Obtiene el valor de la propiedad total.
                             * 
                             */
                            public float getTotal() {
                                return total;
                            }

                            /**
                             * Define el valor de la propiedad total.
                             * 
                             */
                            public void setTotal(float value) {
                                this.total = value;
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
                     *   &lt;simpleContent>
                     *     &lt;extension base="&lt;http://www.w3.org/2001/XMLSchema>string">
                     *       &lt;attribute name="Client" type="{http://www.w3.org/2001/XMLSchema}string" />
                     *       &lt;attribute name="Provider" type="{http://www.w3.org/2001/XMLSchema}string" />
                     *     &lt;/extension>
                     *   &lt;/simpleContent>
                     * &lt;/complexType>
                     * </pre>
                     * 
                     * 
                     */
                    @XmlAccessorType(XmlAccessType.FIELD)
                    @XmlType(name = "", propOrder = {
                        "value"
                    })
                    public static class Notes {

                        @XmlValue
                        protected String value;
                        @XmlAttribute(name = "Client")
                        protected String client;
                        @XmlAttribute(name = "Provider")
                        protected String provider;

                        /**
                         * Obtiene el valor de la propiedad value.
                         * 
                         * @return
                         *     possible object is
                         *     {@link String }
                         *     
                         */
                        public String getValue() {
                            return value;
                        }

                        /**
                         * Define el valor de la propiedad value.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link String }
                         *     
                         */
                        public void setValue(String value) {
                            this.value = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad client.
                         * 
                         * @return
                         *     possible object is
                         *     {@link String }
                         *     
                         */
                        public String getClient() {
                            return client;
                        }

                        /**
                         * Define el valor de la propiedad client.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link String }
                         *     
                         */
                        public void setClient(String value) {
                            this.client = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad provider.
                         * 
                         * @return
                         *     possible object is
                         *     {@link String }
                         *     
                         */
                        public String getProvider() {
                            return provider;
                        }

                        /**
                         * Define el valor de la propiedad provider.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link String }
                         *     
                         */
                        public void setProvider(String value) {
                            this.provider = value;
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
                     *         &lt;element name="Adults" type="{http://www.w3.org/2001/XMLSchema}int"/>
                     *         &lt;element name="Children" type="{http://www.w3.org/2001/XMLSchema}int"/>
                     *         &lt;element name="Infant" type="{http://www.w3.org/2001/XMLSchema}int"/>
                     *         &lt;element name="Senior" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
                        "adults",
                        "children",
                        "infant",
                        "senior"
                    })
                    public static class Paxes {

                        @XmlElement(name = "Adults")
                        protected int adults;
                        @XmlElement(name = "Children")
                        protected int children;
                        @XmlElement(name = "Infant")
                        protected int infant;
                        @XmlElement(name = "Senior")
                        protected int senior;

                        /**
                         * Obtiene el valor de la propiedad adults.
                         * 
                         */
                        public int getAdults() {
                            return adults;
                        }

                        /**
                         * Define el valor de la propiedad adults.
                         * 
                         */
                        public void setAdults(int value) {
                            this.adults = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad children.
                         * 
                         */
                        public int getChildren() {
                            return children;
                        }

                        /**
                         * Define el valor de la propiedad children.
                         * 
                         */
                        public void setChildren(int value) {
                            this.children = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad infant.
                         * 
                         */
                        public int getInfant() {
                            return infant;
                        }

                        /**
                         * Define el valor de la propiedad infant.
                         * 
                         */
                        public void setInfant(int value) {
                            this.infant = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad senior.
                         * 
                         */
                        public int getSenior() {
                            return senior;
                        }

                        /**
                         * Define el valor de la propiedad senior.
                         * 
                         */
                        public void setSenior(int value) {
                            this.senior = value;
                        }

                    }

                }

            }

        }

    }

}
