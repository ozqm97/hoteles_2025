//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.2.8-b130911.1802 
// Visite <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2018.05.11 a las 04:03:43 PM CDT 
//


package com.contravel.operator.hoteldo.hotelrate;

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
 *         &lt;element name="Hotel">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                   &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="HotelPath" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="Activities">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="Activity">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="ExtraCharge" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="Order" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
 *                   &lt;element name="CheckIn" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="CheckOut" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="TotalRooms" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                   &lt;element name="Facilities">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;choice maxOccurs="unbounded" minOccurs="0">
 *                             &lt;element name="Comfort">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="name" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="ExtraCharge" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="image" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="Order" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                           &lt;/choice>
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                   &lt;element name="Image" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="AdultOnly" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="chainId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="Themes">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="Theme" maxOccurs="unbounded" minOccurs="0">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
 *                                       &lt;element name="Distance" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                                       &lt;element name="DistanceUnit" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="Latitude" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *                                       &lt;element name="Longitude" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                             &lt;element name="Neighborhood" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
 *                             &lt;element name="ZipCode" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                           &lt;/sequence>
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                   &lt;element name="AirportReference">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="DistanceTo" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                             &lt;element name="MinutesTo" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                           &lt;/sequence>
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                   &lt;element name="Available">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                             &lt;element name="Information" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                           &lt;/sequence>
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                   &lt;element name="Services">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="Service" maxOccurs="unbounded" minOccurs="0">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="ExtraCharge" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="Order" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
 *                   &lt;element name="Rooms">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="Room" maxOccurs="unbounded" minOccurs="0">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="Bedding" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="AdultOnly" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="Adults" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                                       &lt;element name="Children" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                                       &lt;element name="ChildrenAgeFrom" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                                       &lt;element name="ChildrenAgeTo" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                                       &lt;element name="Extras" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                                       &lt;element name="Services">
 *                                         &lt;complexType>
 *                                           &lt;complexContent>
 *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                               &lt;sequence>
 *                                                 &lt;element name="Service" maxOccurs="unbounded" minOccurs="0">
 *                                                   &lt;complexType>
 *                                                     &lt;complexContent>
 *                                                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                                         &lt;sequence>
 *                                                           &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                           &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                           &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                           &lt;element name="ExtraCharge" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                           &lt;element name="Image" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                           &lt;element name="Order" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
 *                                       &lt;element name="MealPlans">
 *                                         &lt;complexType>
 *                                           &lt;complexContent>
 *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                               &lt;sequence>
 *                                                 &lt;element name="MealPlan" maxOccurs="unbounded" minOccurs="0">
 *                                                   &lt;complexType>
 *                                                     &lt;complexContent>
 *                                                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                                         &lt;sequence>
 *                                                           &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                           &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                           &lt;element name="AgencyPublic">
 *                                                             &lt;complexType>
 *                                                               &lt;complexContent>
 *                                                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                                                   &lt;sequence>
 *                                                                     &lt;element name="AgencyPublic" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *                                                                     &lt;element name="GrossAgencyPublic" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *                                                                   &lt;/sequence>
 *                                                                 &lt;/restriction>
 *                                                               &lt;/complexContent>
 *                                                             &lt;/complexType>
 *                                                           &lt;/element>
 *                                                           &lt;element name="Available">
 *                                                             &lt;complexType>
 *                                                               &lt;complexContent>
 *                                                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                                                   &lt;sequence>
 *                                                                     &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                                                                     &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                                   &lt;/sequence>
 *                                                                 &lt;/restriction>
 *                                                               &lt;/complexContent>
 *                                                             &lt;/complexType>
 *                                                           &lt;/element>
 *                                                           &lt;element name="AverageGrossNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *                                                           &lt;element name="AverageGrossTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *                                                           &lt;element name="AverageNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *                                                           &lt;element name="AverageTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *                                                           &lt;element name="DutyAmount" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                                                           &lt;element name="GrossNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *                                                           &lt;element name="GrossTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *                                                           &lt;element name="Normal" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *                                                           &lt;element name="RateKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                           &lt;element name="RoomsCount" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                                                           &lt;element name="Total" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *                                                           &lt;element name="MarketId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                           &lt;element name="Contract" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                                                           &lt;element name="Currency" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                           &lt;element name="NightsDetail">
 *                                                             &lt;complexType>
 *                                                               &lt;complexContent>
 *                                                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                                                   &lt;sequence>
 *                                                                     &lt;element name="NightlyRate">
 *                                                                       &lt;complexType>
 *                                                                         &lt;complexContent>
 *                                                                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                                                             &lt;sequence>
 *                                                                               &lt;element name="Available" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                                               &lt;element name="Date" type="{http://www.w3.org/2001/XMLSchema}dateTime"/>
 *                                                                               &lt;element name="GrossNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *                                                                               &lt;element name="GrossTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *                                                                               &lt;element name="Normal" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *                                                                               &lt;element name="PromoId" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                                                                               &lt;element name="Total" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *                                                                             &lt;/sequence>
 *                                                                           &lt;/restriction>
 *                                                                         &lt;/complexContent>
 *                                                                       &lt;/complexType>
 *                                                                     &lt;/element>
 *                                                                   &lt;/sequence>
 *                                                                 &lt;/restriction>
 *                                                               &lt;/complexContent>
 *                                                             &lt;/complexType>
 *                                                           &lt;/element>
 *                                                           &lt;element name="Promotions" minOccurs="0">
 *                                                             &lt;complexType>
 *                                                               &lt;complexContent>
 *                                                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                                                   &lt;sequence>
 *                                                                     &lt;element name="Promotion">
 *                                                                       &lt;complexType>
 *                                                                         &lt;complexContent>
 *                                                                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                                                             &lt;sequence>
 *                                                                               &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                                                                               &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                                               &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                                               &lt;element name="Rate" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                                                                               &lt;element name="Saving" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *                                                                               &lt;element name="PromotionTypeId" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *                                                                             &lt;/sequence>
 *                                                                           &lt;/restriction>
 *                                                                         &lt;/complexContent>
 *                                                                       &lt;/complexType>
 *                                                                     &lt;/element>
 *                                                                   &lt;/sequence>
 *                                                                 &lt;/restriction>
 *                                                               &lt;/complexContent>
 *                                                             &lt;/complexType>
 *                                                           &lt;/element>
 *                                                           &lt;element name="RateDetails">
 *                                                             &lt;complexType>
 *                                                               &lt;complexContent>
 *                                                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                                                   &lt;sequence>
 *                                                                     &lt;element name="RateDetail" maxOccurs="unbounded" minOccurs="0">
 *                                                                       &lt;complexType>
 *                                                                         &lt;complexContent>
 *                                                                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                                                             &lt;sequence>
 *                                                                               &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                                               &lt;element name="AgencyPublic">
 *                                                                                 &lt;complexType>
 *                                                                                   &lt;complexContent>
 *                                                                                     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                                                                       &lt;sequence>
 *                                                                                         &lt;element name="AgencyPublic" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *                                                                                         &lt;element name="GrossAgencyPublic" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *                                                                                       &lt;/sequence>
 *                                                                                     &lt;/restriction>
 *                                                                                   &lt;/complexContent>
 *                                                                                 &lt;/complexType>
 *                                                                               &lt;/element>
 *                                                                               &lt;element name="Available">
 *                                                                                 &lt;complexType>
 *                                                                                   &lt;complexContent>
 *                                                                                     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                                                                       &lt;sequence>
 *                                                                                         &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                                                                                         &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                                                       &lt;/sequence>
 *                                                                                     &lt;/restriction>
 *                                                                                   &lt;/complexContent>
 *                                                                                 &lt;/complexType>
 *                                                                               &lt;/element>
 *                                                                               &lt;element name="AverageGrossNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *                                                                               &lt;element name="AverageGrossTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *                                                                               &lt;element name="AverageNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *                                                                               &lt;element name="AverageTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *                                                                               &lt;element name="CancellationPolicy">
 *                                                                                 &lt;complexType>
 *                                                                                   &lt;complexContent>
 *                                                                                     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                                                                       &lt;sequence>
 *                                                                                         &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                                                                                         &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                                                         &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                                                                                         &lt;element name="DaysToApplyCancellation" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                                                                                         &lt;element name="NightsPenalty" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                                                                                       &lt;/sequence>
 *                                                                                     &lt;/restriction>
 *                                                                                   &lt;/complexContent>
 *                                                                                 &lt;/complexType>
 *                                                                               &lt;/element>
 *                                                                               &lt;element name="DutyAmount" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                                                                               &lt;element name="GrossNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *                                                                               &lt;element name="GrossTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *                                                                               &lt;element name="Normal" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *                                                                               &lt;element name="PaxCount" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                                               &lt;element name="RateKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                                               &lt;element name="RoomsCount" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                                                                               &lt;element name="Total" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *                                                                             &lt;/sequence>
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
 *                                                       &lt;/restriction>
 *                                                     &lt;/complexContent>
 *                                                   &lt;/complexType>
 *                                                 &lt;/element>
 *                                               &lt;/sequence>
 *                                             &lt;/restriction>
 *                                           &lt;/complexContent>
 *                                         &lt;/complexType>
 *                                       &lt;/element>
 *                                       &lt;element name="Image" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
 *                   &lt;element name="Category" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="Contact">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="Telephones">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="Telephone" maxOccurs="unbounded" minOccurs="0">
 *                                         &lt;complexType>
 *                                           &lt;simpleContent>
 *                                             &lt;extension base="&lt;http://www.w3.org/2001/XMLSchema>string">
 *                                               &lt;attribute name="Id" type="{http://www.w3.org/2001/XMLSchema}int" />
 *                                               &lt;attribute name="Number" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                                               &lt;attribute name="Type" type="{http://www.w3.org/2001/XMLSchema}int" />
 *                                             &lt;/extension>
 *                                           &lt;/simpleContent>
 *                                         &lt;/complexType>
 *                                       &lt;/element>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                           &lt;/sequence>
 *                           &lt;attribute name="Age" type="{http://www.w3.org/2001/XMLSchema}int" />
 *                           &lt;attribute name="Email" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                           &lt;attribute name="Id" type="{http://www.w3.org/2001/XMLSchema}int" />
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                   &lt;element name="DestinationId" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                   &lt;element name="Reviews">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="Review">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="Rating" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *                                       &lt;element name="Source" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="Count" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
 *                   &lt;element name="Galleries">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="Image" maxOccurs="unbounded" minOccurs="0">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="Title" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="URL" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
    "hotel",
	"error"
})
@XmlRootElement(name = "QuoteHotelRate")
public class QuoteHotelRate {

    @XmlElement(name = "Hotel", required = true)
    protected QuoteHotelRate.Hotel hotel;
	
	@XmlElement(name = "Error")
    protected QuoteHotelRate.Error error;

    public QuoteHotelRate.Error getError() {
		return error;
	}

	public void setError(QuoteHotelRate.Error error) {
		this.error = error;
	}

	/**
     * Gets the value of the hotel property.
     * 
     * @return
     *     possible object is
     *     {@link QuoteHotelRate.Hotel }
     *     
     */
    public QuoteHotelRate.Hotel getHotel() {
        return hotel;
    }

    /**
     * Define el valor de la propiedad hotel.
     * 
     * @param value
     *     allowed object is
     *     {@link QuoteHotelRate.Hotel }
     *     
     */
    public void setHotel(QuoteHotelRate.Hotel value) {
        this.hotel = value;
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
     *         &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *         &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="HotelPath" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="Activities">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="Activity">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="ExtraCharge" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="Order" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
     *         &lt;element name="CheckIn" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="CheckOut" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="TotalRooms" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *         &lt;element name="Facilities">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;choice maxOccurs="unbounded" minOccurs="0">
     *                   &lt;element name="Comfort">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="name" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="ExtraCharge" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="image" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="Order" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *                           &lt;/sequence>
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                 &lt;/choice>
     *               &lt;/restriction>
     *             &lt;/complexContent>
     *           &lt;/complexType>
     *         &lt;/element>
     *         &lt;element name="Image" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="AdultOnly" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="chainId" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="Themes">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="Theme" maxOccurs="unbounded" minOccurs="0">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
     *                             &lt;element name="Distance" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *                             &lt;element name="DistanceUnit" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="Latitude" type="{http://www.w3.org/2001/XMLSchema}double"/>
     *                             &lt;element name="Longitude" type="{http://www.w3.org/2001/XMLSchema}double"/>
     *                           &lt;/sequence>
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                   &lt;element name="Neighborhood" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
     *                   &lt;element name="ZipCode" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *                 &lt;/sequence>
     *               &lt;/restriction>
     *             &lt;/complexContent>
     *           &lt;/complexType>
     *         &lt;/element>
     *         &lt;element name="AirportReference">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="DistanceTo" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *                   &lt;element name="MinutesTo" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *                 &lt;/sequence>
     *               &lt;/restriction>
     *             &lt;/complexContent>
     *           &lt;/complexType>
     *         &lt;/element>
     *         &lt;element name="Available">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *                   &lt;element name="Information" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                 &lt;/sequence>
     *               &lt;/restriction>
     *             &lt;/complexContent>
     *           &lt;/complexType>
     *         &lt;/element>
     *         &lt;element name="Services">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="Service" maxOccurs="unbounded" minOccurs="0">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="ExtraCharge" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="Order" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
     *         &lt;element name="Rooms">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="Room" maxOccurs="unbounded" minOccurs="0">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="Bedding" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="AdultOnly" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="Adults" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *                             &lt;element name="Children" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *                             &lt;element name="ChildrenAgeFrom" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *                             &lt;element name="ChildrenAgeTo" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *                             &lt;element name="Extras" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *                             &lt;element name="Services">
     *                               &lt;complexType>
     *                                 &lt;complexContent>
     *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                     &lt;sequence>
     *                                       &lt;element name="Service" maxOccurs="unbounded" minOccurs="0">
     *                                         &lt;complexType>
     *                                           &lt;complexContent>
     *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                               &lt;sequence>
     *                                                 &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                 &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                 &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                 &lt;element name="ExtraCharge" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                 &lt;element name="Image" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                 &lt;element name="Order" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
     *                             &lt;element name="MealPlans">
     *                               &lt;complexType>
     *                                 &lt;complexContent>
     *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                     &lt;sequence>
     *                                       &lt;element name="MealPlan" maxOccurs="unbounded" minOccurs="0">
     *                                         &lt;complexType>
     *                                           &lt;complexContent>
     *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                               &lt;sequence>
     *                                                 &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                 &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                 &lt;element name="AgencyPublic">
     *                                                   &lt;complexType>
     *                                                     &lt;complexContent>
     *                                                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                                         &lt;sequence>
     *                                                           &lt;element name="AgencyPublic" type="{http://www.w3.org/2001/XMLSchema}double"/>
     *                                                           &lt;element name="GrossAgencyPublic" type="{http://www.w3.org/2001/XMLSchema}double"/>
     *                                                         &lt;/sequence>
     *                                                       &lt;/restriction>
     *                                                     &lt;/complexContent>
     *                                                   &lt;/complexType>
     *                                                 &lt;/element>
     *                                                 &lt;element name="Available">
     *                                                   &lt;complexType>
     *                                                     &lt;complexContent>
     *                                                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                                         &lt;sequence>
     *                                                           &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *                                                           &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                         &lt;/sequence>
     *                                                       &lt;/restriction>
     *                                                     &lt;/complexContent>
     *                                                   &lt;/complexType>
     *                                                 &lt;/element>
     *                                                 &lt;element name="AverageGrossNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
     *                                                 &lt;element name="AverageGrossTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
     *                                                 &lt;element name="AverageNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
     *                                                 &lt;element name="AverageTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
     *                                                 &lt;element name="DutyAmount" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *                                                 &lt;element name="GrossNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
     *                                                 &lt;element name="GrossTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
     *                                                 &lt;element name="Normal" type="{http://www.w3.org/2001/XMLSchema}double"/>
     *                                                 &lt;element name="RateKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                 &lt;element name="RoomsCount" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *                                                 &lt;element name="Total" type="{http://www.w3.org/2001/XMLSchema}double"/>
     *                                                 &lt;element name="MarketId" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                 &lt;element name="Contract" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *                                                 &lt;element name="Currency" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                 &lt;element name="NightsDetail">
     *                                                   &lt;complexType>
     *                                                     &lt;complexContent>
     *                                                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                                         &lt;sequence>
     *                                                           &lt;element name="NightlyRate">
     *                                                             &lt;complexType>
     *                                                               &lt;complexContent>
     *                                                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                                                   &lt;sequence>
     *                                                                     &lt;element name="Available" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                                     &lt;element name="Date" type="{http://www.w3.org/2001/XMLSchema}dateTime"/>
     *                                                                     &lt;element name="GrossNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
     *                                                                     &lt;element name="GrossTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
     *                                                                     &lt;element name="Normal" type="{http://www.w3.org/2001/XMLSchema}double"/>
     *                                                                     &lt;element name="PromoId" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *                                                                     &lt;element name="Total" type="{http://www.w3.org/2001/XMLSchema}double"/>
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
     *                                                 &lt;element name="Promotions" minOccurs="0">
     *                                                   &lt;complexType>
     *                                                     &lt;complexContent>
     *                                                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                                         &lt;sequence>
     *                                                           &lt;element name="Promotion">
     *                                                             &lt;complexType>
     *                                                               &lt;complexContent>
     *                                                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                                                   &lt;sequence>
     *                                                                     &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *                                                                     &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                                     &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                                     &lt;element name="Rate" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *                                                                     &lt;element name="Saving" type="{http://www.w3.org/2001/XMLSchema}double"/>
     *                                                                     &lt;element name="PromotionTypeId" type="{http://www.w3.org/2001/XMLSchema}double"/>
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
     *                                                 &lt;element name="RateDetails">
     *                                                   &lt;complexType>
     *                                                     &lt;complexContent>
     *                                                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                                         &lt;sequence>
     *                                                           &lt;element name="RateDetail" maxOccurs="unbounded" minOccurs="0">
     *                                                             &lt;complexType>
     *                                                               &lt;complexContent>
     *                                                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                                                   &lt;sequence>
     *                                                                     &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                                     &lt;element name="AgencyPublic">
     *                                                                       &lt;complexType>
     *                                                                         &lt;complexContent>
     *                                                                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                                                             &lt;sequence>
     *                                                                               &lt;element name="AgencyPublic" type="{http://www.w3.org/2001/XMLSchema}double"/>
     *                                                                               &lt;element name="GrossAgencyPublic" type="{http://www.w3.org/2001/XMLSchema}double"/>
     *                                                                             &lt;/sequence>
     *                                                                           &lt;/restriction>
     *                                                                         &lt;/complexContent>
     *                                                                       &lt;/complexType>
     *                                                                     &lt;/element>
     *                                                                     &lt;element name="Available">
     *                                                                       &lt;complexType>
     *                                                                         &lt;complexContent>
     *                                                                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                                                             &lt;sequence>
     *                                                                               &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *                                                                               &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                                             &lt;/sequence>
     *                                                                           &lt;/restriction>
     *                                                                         &lt;/complexContent>
     *                                                                       &lt;/complexType>
     *                                                                     &lt;/element>
     *                                                                     &lt;element name="AverageGrossNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
     *                                                                     &lt;element name="AverageGrossTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
     *                                                                     &lt;element name="AverageNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
     *                                                                     &lt;element name="AverageTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
     *                                                                     &lt;element name="CancellationPolicy">
     *                                                                       &lt;complexType>
     *                                                                         &lt;complexContent>
     *                                                                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                                                             &lt;sequence>
     *                                                                               &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *                                                                               &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                                               &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *                                                                               &lt;element name="DaysToApplyCancellation" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *                                                                               &lt;element name="NightsPenalty" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *                                                                             &lt;/sequence>
     *                                                                           &lt;/restriction>
     *                                                                         &lt;/complexContent>
     *                                                                       &lt;/complexType>
     *                                                                     &lt;/element>
     *                                                                     &lt;element name="DutyAmount" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *                                                                     &lt;element name="GrossNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
     *                                                                     &lt;element name="GrossTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
     *                                                                     &lt;element name="Normal" type="{http://www.w3.org/2001/XMLSchema}double"/>
     *                                                                     &lt;element name="PaxCount" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                                     &lt;element name="RateKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                                                     &lt;element name="RoomsCount" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *                                                                     &lt;element name="Total" type="{http://www.w3.org/2001/XMLSchema}double"/>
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
     *                             &lt;element name="Image" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
     *         &lt;element name="Category" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="Contact">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="Telephones">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="Telephone" maxOccurs="unbounded" minOccurs="0">
     *                               &lt;complexType>
     *                                 &lt;simpleContent>
     *                                   &lt;extension base="&lt;http://www.w3.org/2001/XMLSchema>string">
     *                                     &lt;attribute name="Id" type="{http://www.w3.org/2001/XMLSchema}int" />
     *                                     &lt;attribute name="Number" type="{http://www.w3.org/2001/XMLSchema}string" />
     *                                     &lt;attribute name="Type" type="{http://www.w3.org/2001/XMLSchema}int" />
     *                                   &lt;/extension>
     *                                 &lt;/simpleContent>
     *                               &lt;/complexType>
     *                             &lt;/element>
     *                           &lt;/sequence>
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                 &lt;/sequence>
     *                 &lt;attribute name="Age" type="{http://www.w3.org/2001/XMLSchema}int" />
     *                 &lt;attribute name="Email" type="{http://www.w3.org/2001/XMLSchema}string" />
     *                 &lt;attribute name="Id" type="{http://www.w3.org/2001/XMLSchema}int" />
     *               &lt;/restriction>
     *             &lt;/complexContent>
     *           &lt;/complexType>
     *         &lt;/element>
     *         &lt;element name="DestinationId" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *         &lt;element name="Reviews">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="Review">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="Rating" type="{http://www.w3.org/2001/XMLSchema}double"/>
     *                             &lt;element name="Source" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="Count" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
     *         &lt;element name="Galleries">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="Image" maxOccurs="unbounded" minOccurs="0">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="Title" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="URL" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
        "hotelPath",
        "additionalCharges",
        "activities",
        "checkIn",
        "checkOut",
        "totalRooms",
        "facilities",
        "image",
        "adultOnly",
        "chainId",
        "themes",
        "address",
        "airportReference",
        "available",
        "services",
        "rooms",
        "category",
        "contact",
        "destinationId",
        "reviews",
        "galleries"
    })
    public static class Hotel {

        @XmlElement(name = "Id")
        protected int id;
        @XmlElement(name = "Name", required = true)
        protected String name;
        @XmlElement(name = "Description", required = true)
        protected String description;
        @XmlElement(name = "HotelPath", required = true)
        protected String hotelPath;
        @XmlElement(name = "AdditionalCharges", required = true)
        protected String additionalCharges;
        @XmlElement(name = "Activities", required = true)
        protected QuoteHotelRate.Hotel.Activities activities;
        @XmlElement(name = "CheckIn", required = true)
        protected String checkIn;
        @XmlElement(name = "CheckOut", required = true)
        protected String checkOut;
        @XmlElement(name = "TotalRooms")
        protected int totalRooms;
        @XmlElement(name = "Facilities", required = true)
        protected QuoteHotelRate.Hotel.Facilities facilities;
        @XmlElement(name = "Image", required = true)
        protected String image;
        @XmlElement(name = "AdultOnly", required = true)
        protected String adultOnly;
        @XmlElement(required = true)
        protected String chainId;
        @XmlElement(name = "Themes", required = true)
        protected QuoteHotelRate.Hotel.Themes themes;
        @XmlElement(name = "Address", required = true)
        protected QuoteHotelRate.Hotel.Address address;
        @XmlElement(name = "AirportReference", required = true)
        protected QuoteHotelRate.Hotel.AirportReference airportReference;
        @XmlElement(name = "Available", required = true)
        protected QuoteHotelRate.Hotel.Available available;
        @XmlElement(name = "Services", required = true)
        protected QuoteHotelRate.Hotel.Services services;
        @XmlElement(name = "Rooms", required = true)
        protected QuoteHotelRate.Hotel.Rooms rooms;
        @XmlElement(name = "Category", required = true)
        protected String category;
        @XmlElement(name = "Contact", required = true)
        protected QuoteHotelRate.Hotel.Contact contact;
        @XmlElement(name = "DestinationId")
        protected int destinationId;
        @XmlElement(name = "Reviews", required = true)
        protected QuoteHotelRate.Hotel.Reviews reviews;
        @XmlElement(name = "Galleries", required = true)
        protected QuoteHotelRate.Hotel.Galleries galleries;

        /**
         * Obtiene el valor de la propiedad id.
         * 
         */
        public int getId() {
            return id;
        }

        /**
         * Define el valor de la propiedad id.
         * 
         */
        public void setId(int value) {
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
         * Obtiene el valor de la propiedad hotelPath.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getHotelPath() {
            return hotelPath;
        }

        /**
         * Define el valor de la propiedad hotelPath.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setHotelPath(String value) {
            this.hotelPath = value;
        }

        /**
         * Obtiene el valor de la propiedad activities.
         * 
         * @return
         *     possible object is
         *     {@link QuoteHotelRate.Hotel.Activities }
         *     
         */
        public QuoteHotelRate.Hotel.Activities getActivities() {
            return activities;
        }

        /**
         * Define el valor de la propiedad activities.
         * 
         * @param value
         *     allowed object is
         *     {@link QuoteHotelRate.Hotel.Activities }
         *     
         */
        public void setActivities(QuoteHotelRate.Hotel.Activities value) {
            this.activities = value;
        }

        /**
         * Obtiene el valor de la propiedad checkIn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCheckIn() {
            return checkIn;
        }

        /**
         * Define el valor de la propiedad checkIn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCheckIn(String value) {
            this.checkIn = value;
        }

        /**
         * Obtiene el valor de la propiedad checkOut.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCheckOut() {
            return checkOut;
        }

        /**
         * Define el valor de la propiedad checkOut.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCheckOut(String value) {
            this.checkOut = value;
        }

        /**
         * Obtiene el valor de la propiedad totalRooms.
         * 
         */
        public int getTotalRooms() {
            return totalRooms;
        }

        /**
         * Define el valor de la propiedad totalRooms.
         * 
         */
        public void setTotalRooms(int value) {
            this.totalRooms = value;
        }

        /**
         * Obtiene el valor de la propiedad facilities.
         * 
         * @return
         *     possible object is
         *     {@link QuoteHotelRate.Hotel.Facilities }
         *     
         */
        public QuoteHotelRate.Hotel.Facilities getFacilities() {
            return facilities;
        }

        /**
         * Define el valor de la propiedad facilities.
         * 
         * @param value
         *     allowed object is
         *     {@link QuoteHotelRate.Hotel.Facilities }
         *     
         */
        public void setFacilities(QuoteHotelRate.Hotel.Facilities value) {
            this.facilities = value;
        }

        /**
         * Obtiene el valor de la propiedad image.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getImage() {
            return image;
        }

        /**
         * Define el valor de la propiedad image.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setImage(String value) {
            this.image = value;
        }

        /**
         * Obtiene el valor de la propiedad adultOnly.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAdultOnly() {
            return adultOnly;
        }

        /**
         * Define el valor de la propiedad adultOnly.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAdultOnly(String value) {
            this.adultOnly = value;
        }

        /**
         * Obtiene el valor de la propiedad chainId.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getChainId() {
            return chainId;
        }

        /**
         * Define el valor de la propiedad chainId.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setChainId(String value) {
            this.chainId = value;
        }

        /**
         * Obtiene el valor de la propiedad themes.
         * 
         * @return
         *     possible object is
         *     {@link QuoteHotelRate.Hotel.Themes }
         *     
         */
        public QuoteHotelRate.Hotel.Themes getThemes() {
            return themes;
        }

        /**
         * Define el valor de la propiedad themes.
         * 
         * @param value
         *     allowed object is
         *     {@link QuoteHotelRate.Hotel.Themes }
         *     
         */
        public void setThemes(QuoteHotelRate.Hotel.Themes value) {
            this.themes = value;
        }

        /**
         * Obtiene el valor de la propiedad address.
         * 
         * @return
         *     possible object is
         *     {@link QuoteHotelRate.Hotel.Address }
         *     
         */
        public QuoteHotelRate.Hotel.Address getAddress() {
            return address;
        }

        /**
         * Define el valor de la propiedad address.
         * 
         * @param value
         *     allowed object is
         *     {@link QuoteHotelRate.Hotel.Address }
         *     
         */
        public void setAddress(QuoteHotelRate.Hotel.Address value) {
            this.address = value;
        }

        /**
         * Obtiene el valor de la propiedad airportReference.
         * 
         * @return
         *     possible object is
         *     {@link QuoteHotelRate.Hotel.AirportReference }
         *     
         */
        public QuoteHotelRate.Hotel.AirportReference getAirportReference() {
            return airportReference;
        }

        /**
         * Define el valor de la propiedad airportReference.
         * 
         * @param value
         *     allowed object is
         *     {@link QuoteHotelRate.Hotel.AirportReference }
         *     
         */
        public void setAirportReference(QuoteHotelRate.Hotel.AirportReference value) {
            this.airportReference = value;
        }

        /**
         * Obtiene el valor de la propiedad available.
         * 
         * @return
         *     possible object is
         *     {@link QuoteHotelRate.Hotel.Available }
         *     
         */
        public QuoteHotelRate.Hotel.Available getAvailable() {
            return available;
        }

        /**
         * Define el valor de la propiedad available.
         * 
         * @param value
         *     allowed object is
         *     {@link QuoteHotelRate.Hotel.Available }
         *     
         */
        public void setAvailable(QuoteHotelRate.Hotel.Available value) {
            this.available = value;
        }

        /**
         * Obtiene el valor de la propiedad services.
         * 
         * @return
         *     possible object is
         *     {@link QuoteHotelRate.Hotel.Services }
         *     
         */
        public QuoteHotelRate.Hotel.Services getServices() {
            return services;
        }

        /**
         * Define el valor de la propiedad services.
         * 
         * @param value
         *     allowed object is
         *     {@link QuoteHotelRate.Hotel.Services }
         *     
         */
        public void setServices(QuoteHotelRate.Hotel.Services value) {
            this.services = value;
        }

        /**
         * Obtiene el valor de la propiedad rooms.
         * 
         * @return
         *     possible object is
         *     {@link QuoteHotelRate.Hotel.Rooms }
         *     
         */
        public QuoteHotelRate.Hotel.Rooms getRooms() {
            return rooms;
        }

        /**
         * Define el valor de la propiedad rooms.
         * 
         * @param value
         *     allowed object is
         *     {@link QuoteHotelRate.Hotel.Rooms }
         *     
         */
        public void setRooms(QuoteHotelRate.Hotel.Rooms value) {
            this.rooms = value;
        }

        /**
         * Obtiene el valor de la propiedad category.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCategory() {
            return category;
        }

        /**
         * Define el valor de la propiedad category.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCategory(String value) {
            this.category = value;
        }

        /**
         * Obtiene el valor de la propiedad contact.
         * 
         * @return
         *     possible object is
         *     {@link QuoteHotelRate.Hotel.Contact }
         *     
         */
        public QuoteHotelRate.Hotel.Contact getContact() {
            return contact;
        }

        /**
         * Define el valor de la propiedad contact.
         * 
         * @param value
         *     allowed object is
         *     {@link QuoteHotelRate.Hotel.Contact }
         *     
         */
        public void setContact(QuoteHotelRate.Hotel.Contact value) {
            this.contact = value;
        }

        /**
         * Obtiene el valor de la propiedad destinationId.
         * 
         */
        public int getDestinationId() {
            return destinationId;
        }

        /**
         * Define el valor de la propiedad destinationId.
         * 
         */
        public void setDestinationId(int value) {
            this.destinationId = value;
        }

        /**
         * Obtiene el valor de la propiedad reviews.
         * 
         * @return
         *     possible object is
         *     {@link QuoteHotelRate.Hotel.Reviews }
         *     
         */
        public QuoteHotelRate.Hotel.Reviews getReviews() {
            return reviews;
        }

        /**
         * Define el valor de la propiedad reviews.
         * 
         * @param value
         *     allowed object is
         *     {@link QuoteHotelRate.Hotel.Reviews }
         *     
         */
        public void setReviews(QuoteHotelRate.Hotel.Reviews value) {
            this.reviews = value;
        }

        /**
         * Obtiene el valor de la propiedad galleries.
         * 
         * @return
         *     possible object is
         *     {@link QuoteHotelRate.Hotel.Galleries }
         *     
         */
        public QuoteHotelRate.Hotel.Galleries getGalleries() {
            return galleries;
        }

        /**
         * Define el valor de la propiedad galleries.
         * 
         * @param value
         *     allowed object is
         *     {@link QuoteHotelRate.Hotel.Galleries }
         *     
         */
        public void setGalleries(QuoteHotelRate.Hotel.Galleries value) {
            this.galleries = value;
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
         *         &lt;element name="Activity">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="ExtraCharge" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="Order" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
            "activity"
        })
        public static class Activities {

            @XmlElement(name = "Activity", required = true)
            protected QuoteHotelRate.Hotel.Activities.Activity activity;

            /**
             * Obtiene el valor de la propiedad activity.
             * 
             * @return
             *     possible object is
             *     {@link QuoteHotelRate.Hotel.Activities.Activity }
             *     
             */
            public QuoteHotelRate.Hotel.Activities.Activity getActivity() {
                return activity;
            }

            /**
             * Define el valor de la propiedad activity.
             * 
             * @param value
             *     allowed object is
             *     {@link QuoteHotelRate.Hotel.Activities.Activity }
             *     
             */
            public void setActivity(QuoteHotelRate.Hotel.Activities.Activity value) {
                this.activity = value;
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
             *         &lt;element name="ExtraCharge" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="Order" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
                "extraCharge",
                "order"
            })
            public static class Activity {

                @XmlElement(name = "Id", required = true)
                protected String id;
                @XmlElement(name = "ExtraCharge", required = true)
                protected String extraCharge;
                @XmlElement(name = "Order")
                protected int order;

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
                 * Obtiene el valor de la propiedad extraCharge.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getExtraCharge() {
                    return extraCharge;
                }

                /**
                 * Define el valor de la propiedad extraCharge.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setExtraCharge(String value) {
                    this.extraCharge = value;
                }

                /**
                 * Obtiene el valor de la propiedad order.
                 * 
                 */
                public int getOrder() {
                    return order;
                }

                /**
                 * Define el valor de la propiedad order.
                 * 
                 */
                public void setOrder(int value) {
                    this.order = value;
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
         *                   &lt;element name="Distance" type="{http://www.w3.org/2001/XMLSchema}int"/>
         *                   &lt;element name="DistanceUnit" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="Latitude" type="{http://www.w3.org/2001/XMLSchema}double"/>
         *                   &lt;element name="Longitude" type="{http://www.w3.org/2001/XMLSchema}double"/>
         *                 &lt;/sequence>
         *               &lt;/restriction>
         *             &lt;/complexContent>
         *           &lt;/complexType>
         *         &lt;/element>
         *         &lt;element name="Neighborhood" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
         *         &lt;element name="ZipCode" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
            "neighborhood",
            "state",
            "street",
            "zipCode"
        })
        public static class Address {

            @XmlElement(name = "City", required = true)
            protected QuoteHotelRate.Hotel.Address.City city;
            @XmlElement(name = "Country", required = true)
            protected QuoteHotelRate.Hotel.Address.Country country;
            @XmlElement(name = "GeoLocation", required = true)
            protected QuoteHotelRate.Hotel.Address.GeoLocation geoLocation;
            @XmlElement(name = "Neighborhood", required = true)
            protected String neighborhood;
            @XmlElement(name = "State", required = true)
            protected QuoteHotelRate.Hotel.Address.State state;
            @XmlElement(name = "Street", required = true)
            protected String street;
            @XmlElement(name = "ZipCode")
            protected int zipCode;

            /**
             * Obtiene el valor de la propiedad city.
             * 
             * @return
             *     possible object is
             *     {@link QuoteHotelRate.Hotel.Address.City }
             *     
             */
            public QuoteHotelRate.Hotel.Address.City getCity() {
                return city;
            }

            /**
             * Define el valor de la propiedad city.
             * 
             * @param value
             *     allowed object is
             *     {@link QuoteHotelRate.Hotel.Address.City }
             *     
             */
            public void setCity(QuoteHotelRate.Hotel.Address.City value) {
                this.city = value;
            }

            /**
             * Obtiene el valor de la propiedad country.
             * 
             * @return
             *     possible object is
             *     {@link QuoteHotelRate.Hotel.Address.Country }
             *     
             */
            public QuoteHotelRate.Hotel.Address.Country getCountry() {
                return country;
            }

            /**
             * Define el valor de la propiedad country.
             * 
             * @param value
             *     allowed object is
             *     {@link QuoteHotelRate.Hotel.Address.Country }
             *     
             */
            public void setCountry(QuoteHotelRate.Hotel.Address.Country value) {
                this.country = value;
            }

            /**
             * Obtiene el valor de la propiedad geoLocation.
             * 
             * @return
             *     possible object is
             *     {@link QuoteHotelRate.Hotel.Address.GeoLocation }
             *     
             */
            public QuoteHotelRate.Hotel.Address.GeoLocation getGeoLocation() {
                return geoLocation;
            }

            /**
             * Define el valor de la propiedad geoLocation.
             * 
             * @param value
             *     allowed object is
             *     {@link QuoteHotelRate.Hotel.Address.GeoLocation }
             *     
             */
            public void setGeoLocation(QuoteHotelRate.Hotel.Address.GeoLocation value) {
                this.geoLocation = value;
            }

            /**
             * Obtiene el valor de la propiedad neighborhood.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getNeighborhood() {
                return neighborhood;
            }

            /**
             * Define el valor de la propiedad neighborhood.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setNeighborhood(String value) {
                this.neighborhood = value;
            }

            /**
             * Obtiene el valor de la propiedad state.
             * 
             * @return
             *     possible object is
             *     {@link QuoteHotelRate.Hotel.Address.State }
             *     
             */
            public QuoteHotelRate.Hotel.Address.State getState() {
                return state;
            }

            /**
             * Define el valor de la propiedad state.
             * 
             * @param value
             *     allowed object is
             *     {@link QuoteHotelRate.Hotel.Address.State }
             *     
             */
            public void setState(QuoteHotelRate.Hotel.Address.State value) {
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
             */
            public int getZipCode() {
                return zipCode;
            }

            /**
             * Define el valor de la propiedad zipCode.
             * 
             */
            public void setZipCode(int value) {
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
             *         &lt;element name="Distance" type="{http://www.w3.org/2001/XMLSchema}int"/>
             *         &lt;element name="DistanceUnit" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="Latitude" type="{http://www.w3.org/2001/XMLSchema}double"/>
             *         &lt;element name="Longitude" type="{http://www.w3.org/2001/XMLSchema}double"/>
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
                protected int distance;
                @XmlElement(name = "DistanceUnit", required = true)
                protected String distanceUnit;
                @XmlElement(name = "Latitude")
                protected double latitude;
                @XmlElement(name = "Longitude")
                protected double longitude;

                /**
                 * Obtiene el valor de la propiedad distance.
                 * 
                 */
                public int getDistance() {
                    return distance;
                }

                /**
                 * Define el valor de la propiedad distance.
                 * 
                 */
                public void setDistance(int value) {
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
                public double getLatitude() {
                    return latitude;
                }

                /**
                 * Define el valor de la propiedad latitude.
                 * 
                 */
                public void setLatitude(double value) {
                    this.latitude = value;
                }

                /**
                 * Obtiene el valor de la propiedad longitude.
                 * 
                 */
                public double getLongitude() {
                    return longitude;
                }

                /**
                 * Define el valor de la propiedad longitude.
                 * 
                 */
                public void setLongitude(double value) {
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
         *         &lt;element name="DistanceTo" type="{http://www.w3.org/2001/XMLSchema}int"/>
         *         &lt;element name="MinutesTo" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
            "distanceTo",
            "minutesTo"
        })
        public static class AirportReference {

            @XmlElement(name = "DistanceTo")
            protected int distanceTo;
            @XmlElement(name = "MinutesTo")
            protected int minutesTo;

            /**
             * Obtiene el valor de la propiedad distanceTo.
             * 
             */
            public int getDistanceTo() {
                return distanceTo;
            }

            /**
             * Define el valor de la propiedad distanceTo.
             * 
             */
            public void setDistanceTo(int value) {
                this.distanceTo = value;
            }

            /**
             * Obtiene el valor de la propiedad minutesTo.
             * 
             */
            public int getMinutesTo() {
                return minutesTo;
            }

            /**
             * Define el valor de la propiedad minutesTo.
             * 
             */
            public void setMinutesTo(int value) {
                this.minutesTo = value;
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
         *         &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
         *         &lt;element name="Information" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
            "information",
            "status"
        })
        public static class Available {

            @XmlElement(name = "Id")
            protected int id;
            @XmlElement(name = "Information", required = true)
            protected String information;
            @XmlElement(name = "Status", required = true)
            protected String status;

            /**
             * Obtiene el valor de la propiedad id.
             * 
             */
            public int getId() {
                return id;
            }

            /**
             * Define el valor de la propiedad id.
             * 
             */
            public void setId(int value) {
                this.id = value;
            }

            /**
             * Obtiene el valor de la propiedad information.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getInformation() {
                return information;
            }

            /**
             * Define el valor de la propiedad information.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setInformation(String value) {
                this.information = value;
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
         *         &lt;element name="Telephones">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="Telephone" maxOccurs="unbounded" minOccurs="0">
         *                     &lt;complexType>
         *                       &lt;simpleContent>
         *                         &lt;extension base="&lt;http://www.w3.org/2001/XMLSchema>string">
         *                           &lt;attribute name="Id" type="{http://www.w3.org/2001/XMLSchema}int" />
         *                           &lt;attribute name="Number" type="{http://www.w3.org/2001/XMLSchema}string" />
         *                           &lt;attribute name="Type" type="{http://www.w3.org/2001/XMLSchema}int" />
         *                         &lt;/extension>
         *                       &lt;/simpleContent>
         *                     &lt;/complexType>
         *                   &lt;/element>
         *                 &lt;/sequence>
         *               &lt;/restriction>
         *             &lt;/complexContent>
         *           &lt;/complexType>
         *         &lt;/element>
         *       &lt;/sequence>
         *       &lt;attribute name="Age" type="{http://www.w3.org/2001/XMLSchema}int" />
         *       &lt;attribute name="Email" type="{http://www.w3.org/2001/XMLSchema}string" />
         *       &lt;attribute name="Id" type="{http://www.w3.org/2001/XMLSchema}int" />
         *     &lt;/restriction>
         *   &lt;/complexContent>
         * &lt;/complexType>
         * </pre>
         * 
         * 
         */
        @XmlAccessorType(XmlAccessType.FIELD)
        @XmlType(name = "", propOrder = {
            "telephones"
        })
        public static class Contact {

            @XmlElement(name = "Telephones", required = true)
            protected QuoteHotelRate.Hotel.Contact.Telephones telephones;
            @XmlAttribute(name = "Age")
            protected Integer age;
            @XmlAttribute(name = "Email")
            protected String email;
            @XmlAttribute(name = "Id")
            protected Integer id;

            /**
             * Obtiene el valor de la propiedad telephones.
             * 
             * @return
             *     possible object is
             *     {@link QuoteHotelRate.Hotel.Contact.Telephones }
             *     
             */
            public QuoteHotelRate.Hotel.Contact.Telephones getTelephones() {
                return telephones;
            }

            /**
             * Define el valor de la propiedad telephones.
             * 
             * @param value
             *     allowed object is
             *     {@link QuoteHotelRate.Hotel.Contact.Telephones }
             *     
             */
            public void setTelephones(QuoteHotelRate.Hotel.Contact.Telephones value) {
                this.telephones = value;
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

            /**
             * Obtiene el valor de la propiedad id.
             * 
             * @return
             *     possible object is
             *     {@link Integer }
             *     
             */
            public Integer getId() {
                return id;
            }

            /**
             * Define el valor de la propiedad id.
             * 
             * @param value
             *     allowed object is
             *     {@link Integer }
             *     
             */
            public void setId(Integer value) {
                this.id = value;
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
             *         &lt;element name="Telephone" maxOccurs="unbounded" minOccurs="0">
             *           &lt;complexType>
             *             &lt;simpleContent>
             *               &lt;extension base="&lt;http://www.w3.org/2001/XMLSchema>string">
             *                 &lt;attribute name="Id" type="{http://www.w3.org/2001/XMLSchema}int" />
             *                 &lt;attribute name="Number" type="{http://www.w3.org/2001/XMLSchema}string" />
             *                 &lt;attribute name="Type" type="{http://www.w3.org/2001/XMLSchema}int" />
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
                "telephone"
            })
            public static class Telephones {

                @XmlElement(name = "Telephone")
                protected List<QuoteHotelRate.Hotel.Contact.Telephones.Telephone> telephone;

                /**
                 * Gets the value of the telephone property.
                 * 
                 * <p>
                 * This accessor method returns a reference to the live list,
                 * not a snapshot. Therefore any modification you make to the
                 * returned list will be present inside the JAXB object.
                 * This is why there is not a <CODE>set</CODE> method for the telephone property.
                 * 
                 * <p>
                 * For example, to add a new item, do as follows:
                 * <pre>
                 *    getTelephone().add(newItem);
                 * </pre>
                 * 
                 * 
                 * <p>
                 * Objects of the following type(s) are allowed in the list
                 * {@link QuoteHotelRate.Hotel.Contact.Telephones.Telephone }
                 * 
                 * 
                 */
                public List<QuoteHotelRate.Hotel.Contact.Telephones.Telephone> getTelephone() {
                    if (telephone == null) {
                        telephone = new ArrayList<QuoteHotelRate.Hotel.Contact.Telephones.Telephone>();
                    }
                    return this.telephone;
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
                 *       &lt;attribute name="Id" type="{http://www.w3.org/2001/XMLSchema}int" />
                 *       &lt;attribute name="Number" type="{http://www.w3.org/2001/XMLSchema}string" />
                 *       &lt;attribute name="Type" type="{http://www.w3.org/2001/XMLSchema}int" />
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
                public static class Telephone {

                    @XmlValue
                    protected String value;
                    @XmlAttribute(name = "Id")
                    protected Integer id;
                    @XmlAttribute(name = "Number")
                    protected String number;
                    @XmlAttribute(name = "Type")
                    protected Integer type;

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
                     *     {@link Integer }
                     *     
                     */
                    public Integer getId() {
                        return id;
                    }

                    /**
                     * Define el valor de la propiedad id.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link Integer }
                     *     
                     */
                    public void setId(Integer value) {
                        this.id = value;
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

                    /**
                     * Obtiene el valor de la propiedad type.
                     * 
                     * @return
                     *     possible object is
                     *     {@link Integer }
                     *     
                     */
                    public Integer getType() {
                        return type;
                    }

                    /**
                     * Define el valor de la propiedad type.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link Integer }
                     *     
                     */
                    public void setType(Integer value) {
                        this.type = value;
                    }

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
         *       &lt;choice maxOccurs="unbounded" minOccurs="0">
         *         &lt;element name="Comfort">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="name" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="ExtraCharge" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="image" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="Order" type="{http://www.w3.org/2001/XMLSchema}int"/>
         *                 &lt;/sequence>
         *               &lt;/restriction>
         *             &lt;/complexContent>
         *           &lt;/complexType>
         *         &lt;/element>
         *       &lt;/choice>
         *     &lt;/restriction>
         *   &lt;/complexContent>
         * &lt;/complexType>
         * </pre>
         * 
         * 
         */
        @XmlAccessorType(XmlAccessType.FIELD)
        @XmlType(name = "", propOrder = {
            "comfort"
        })
        public static class Facilities {

            @XmlElement(name = "Comfort")
            protected List<QuoteHotelRate.Hotel.Facilities.Comfort> comfort;

            /**
             * Gets the value of the comfort property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the JAXB object.
             * This is why there is not a <CODE>set</CODE> method for the comfort property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getComfort().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link QuoteHotelRate.Hotel.Facilities.Comfort }
             * 
             * 
             */
            public List<QuoteHotelRate.Hotel.Facilities.Comfort> getComfort() {
                if (comfort == null) {
                    comfort = new ArrayList<QuoteHotelRate.Hotel.Facilities.Comfort>();
                }
                return this.comfort;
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
             *         &lt;element name="name" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="ExtraCharge" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="image" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="Order" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
                "extraCharge",
                "image",
                "order"
            })
            public static class Comfort {

                @XmlElement(name = "Id", required = true)
                protected String id;
                @XmlElement(required = true)
                protected String name;
                @XmlElement(name = "ExtraCharge", required = true)
                protected String extraCharge;
                @XmlElement(required = true)
                protected String image;
                @XmlElement(name = "Order")
                protected int order;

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
                 * Obtiene el valor de la propiedad extraCharge.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getExtraCharge() {
                    return extraCharge;
                }

                /**
                 * Define el valor de la propiedad extraCharge.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setExtraCharge(String value) {
                    this.extraCharge = value;
                }

                /**
                 * Obtiene el valor de la propiedad image.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getImage() {
                    return image;
                }

                /**
                 * Define el valor de la propiedad image.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setImage(String value) {
                    this.image = value;
                }

                /**
                 * Obtiene el valor de la propiedad order.
                 * 
                 */
                public int getOrder() {
                    return order;
                }

                /**
                 * Define el valor de la propiedad order.
                 * 
                 */
                public void setOrder(int value) {
                    this.order = value;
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
         *         &lt;element name="Image" maxOccurs="unbounded" minOccurs="0">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="Title" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="URL" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
            "image"
        })
        public static class Galleries {

            @XmlElement(name = "Image")
            protected List<QuoteHotelRate.Hotel.Galleries.Image> image;

            /**
             * Gets the value of the image property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the JAXB object.
             * This is why there is not a <CODE>set</CODE> method for the image property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getImage().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link QuoteHotelRate.Hotel.Galleries.Image }
             * 
             * 
             */
            public List<QuoteHotelRate.Hotel.Galleries.Image> getImage() {
                if (image == null) {
                    image = new ArrayList<QuoteHotelRate.Hotel.Galleries.Image>();
                }
                return this.image;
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
             *         &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="Title" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="URL" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
                "description",
                "title",
                "url",
                "groupId",
                "groupName"
            })
            public static class Image {

                @XmlElement(name = "Description", required = true)
                protected String description;
                @XmlElement(name = "Title", required = true)
                protected String title;
                @XmlElement(name = "URL", required = true)
                protected String url;
                @XmlElement(name = "GroupId", required = true)
                protected String groupId;
                @XmlElement(name = "GroupName", required = true)
                protected String groupName;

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
                 * Obtiene el valor de la propiedad title.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getTitle() {
                    return title;
                }

                /**
                 * Define el valor de la propiedad title.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setTitle(String value) {
                    this.title = value;
                }

                /**
                 * Obtiene el valor de la propiedad url.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getURL() {
                    return url;
                }

                /**
                 * Define el valor de la propiedad url.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setURL(String value) {
                    this.url = value;
                }

                /**
                 * Obtiene el valor de la propiedad groupId.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getGroupId() {
                    return groupId;
                }

                /**
                 * Define el valor de la propiedad groupId.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setGroupId(String value) {
                    this.groupId = value;
                }

                /**
                 * Obtiene el valor de la propiedad groupName.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getGroupName() {
                    return groupName;
                }

                /**
                 * Define el valor de la propiedad groupName.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setGroupName(String value) {
                    this.groupName = value;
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
         *         &lt;element name="Review">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="Rating" type="{http://www.w3.org/2001/XMLSchema}double"/>
         *                   &lt;element name="Source" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="Count" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
            "review"
        })
        public static class Reviews {

            @XmlElement(name = "Review", required = true)
            protected QuoteHotelRate.Hotel.Reviews.Review review;

            /**
             * Obtiene el valor de la propiedad review.
             * 
             * @return
             *     possible object is
             *     {@link QuoteHotelRate.Hotel.Reviews.Review }
             *     
             */
            public QuoteHotelRate.Hotel.Reviews.Review getReview() {
                return review;
            }

            /**
             * Define el valor de la propiedad review.
             * 
             * @param value
             *     allowed object is
             *     {@link QuoteHotelRate.Hotel.Reviews.Review }
             *     
             */
            public void setReview(QuoteHotelRate.Hotel.Reviews.Review value) {
                this.review = value;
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
             *         &lt;element name="Rating" type="{http://www.w3.org/2001/XMLSchema}double"/>
             *         &lt;element name="Source" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="Count" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
                "rating",
                "source",
                "count"
            })
            public static class Review {

                @XmlElement(name = "Rating")
                protected double rating;
                @XmlElement(name = "Source", required = true)
                protected String source;
                @XmlElement(name = "Count")
                protected int count;

                /**
                 * Obtiene el valor de la propiedad rating.
                 * 
                 */
                public double getRating() {
                    return rating;
                }

                /**
                 * Define el valor de la propiedad rating.
                 * 
                 */
                public void setRating(double value) {
                    this.rating = value;
                }

                /**
                 * Obtiene el valor de la propiedad source.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getSource() {
                    return source;
                }

                /**
                 * Define el valor de la propiedad source.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setSource(String value) {
                    this.source = value;
                }

                /**
                 * Obtiene el valor de la propiedad count.
                 * 
                 */
                public int getCount() {
                    return count;
                }

                /**
                 * Define el valor de la propiedad count.
                 * 
                 */
                public void setCount(int value) {
                    this.count = value;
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
         *         &lt;element name="Room" maxOccurs="unbounded" minOccurs="0">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="Bedding" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="AdultOnly" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="Adults" type="{http://www.w3.org/2001/XMLSchema}int"/>
         *                   &lt;element name="Children" type="{http://www.w3.org/2001/XMLSchema}int"/>
         *                   &lt;element name="ChildrenAgeFrom" type="{http://www.w3.org/2001/XMLSchema}int"/>
         *                   &lt;element name="ChildrenAgeTo" type="{http://www.w3.org/2001/XMLSchema}int"/>
         *                   &lt;element name="Extras" type="{http://www.w3.org/2001/XMLSchema}int"/>
         *                   &lt;element name="Services">
         *                     &lt;complexType>
         *                       &lt;complexContent>
         *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                           &lt;sequence>
         *                             &lt;element name="Service" maxOccurs="unbounded" minOccurs="0">
         *                               &lt;complexType>
         *                                 &lt;complexContent>
         *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                                     &lt;sequence>
         *                                       &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                       &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                       &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                       &lt;element name="ExtraCharge" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                       &lt;element name="Image" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                       &lt;element name="Order" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
         *                   &lt;element name="MealPlans">
         *                     &lt;complexType>
         *                       &lt;complexContent>
         *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                           &lt;sequence>
         *                             &lt;element name="MealPlan" maxOccurs="unbounded" minOccurs="0">
         *                               &lt;complexType>
         *                                 &lt;complexContent>
         *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                                     &lt;sequence>
         *                                       &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                       &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                       &lt;element name="AgencyPublic">
         *                                         &lt;complexType>
         *                                           &lt;complexContent>
         *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                                               &lt;sequence>
         *                                                 &lt;element name="AgencyPublic" type="{http://www.w3.org/2001/XMLSchema}double"/>
         *                                                 &lt;element name="GrossAgencyPublic" type="{http://www.w3.org/2001/XMLSchema}double"/>
         *                                               &lt;/sequence>
         *                                             &lt;/restriction>
         *                                           &lt;/complexContent>
         *                                         &lt;/complexType>
         *                                       &lt;/element>
         *                                       &lt;element name="Available">
         *                                         &lt;complexType>
         *                                           &lt;complexContent>
         *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                                               &lt;sequence>
         *                                                 &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
         *                                                 &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                               &lt;/sequence>
         *                                             &lt;/restriction>
         *                                           &lt;/complexContent>
         *                                         &lt;/complexType>
         *                                       &lt;/element>
         *                                       &lt;element name="AverageGrossNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
         *                                       &lt;element name="AverageGrossTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
         *                                       &lt;element name="AverageNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
         *                                       &lt;element name="AverageTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
         *                                       &lt;element name="DutyAmount" type="{http://www.w3.org/2001/XMLSchema}int"/>
         *                                       &lt;element name="GrossNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
         *                                       &lt;element name="GrossTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
         *                                       &lt;element name="Normal" type="{http://www.w3.org/2001/XMLSchema}double"/>
         *                                       &lt;element name="RateKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                       &lt;element name="RoomsCount" type="{http://www.w3.org/2001/XMLSchema}int"/>
         *                                       &lt;element name="Total" type="{http://www.w3.org/2001/XMLSchema}double"/>
         *                                       &lt;element name="MarketId" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                       &lt;element name="Contract" type="{http://www.w3.org/2001/XMLSchema}int"/>
         *                                       &lt;element name="Currency" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                       &lt;element name="NightsDetail">
         *                                         &lt;complexType>
         *                                           &lt;complexContent>
         *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                                               &lt;sequence>
         *                                                 &lt;element name="NightlyRate">
         *                                                   &lt;complexType>
         *                                                     &lt;complexContent>
         *                                                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                                                         &lt;sequence>
         *                                                           &lt;element name="Available" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                                           &lt;element name="Date" type="{http://www.w3.org/2001/XMLSchema}dateTime"/>
         *                                                           &lt;element name="GrossNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
         *                                                           &lt;element name="GrossTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
         *                                                           &lt;element name="Normal" type="{http://www.w3.org/2001/XMLSchema}double"/>
         *                                                           &lt;element name="PromoId" type="{http://www.w3.org/2001/XMLSchema}int"/>
         *                                                           &lt;element name="Total" type="{http://www.w3.org/2001/XMLSchema}double"/>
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
         *                                       &lt;element name="Promotions" minOccurs="0">
         *                                         &lt;complexType>
         *                                           &lt;complexContent>
         *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                                               &lt;sequence>
         *                                                 &lt;element name="Promotion">
         *                                                   &lt;complexType>
         *                                                     &lt;complexContent>
         *                                                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                                                         &lt;sequence>
         *                                                           &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
         *                                                           &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                                           &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                                           &lt;element name="Rate" type="{http://www.w3.org/2001/XMLSchema}int"/>
         *                                                           &lt;element name="Saving" type="{http://www.w3.org/2001/XMLSchema}double"/>
         *                                                           &lt;element name="PromotionTypeId" type="{http://www.w3.org/2001/XMLSchema}double"/>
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
         *                                       &lt;element name="RateDetails">
         *                                         &lt;complexType>
         *                                           &lt;complexContent>
         *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                                               &lt;sequence>
         *                                                 &lt;element name="RateDetail" maxOccurs="unbounded" minOccurs="0">
         *                                                   &lt;complexType>
         *                                                     &lt;complexContent>
         *                                                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                                                         &lt;sequence>
         *                                                           &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                                           &lt;element name="AgencyPublic">
         *                                                             &lt;complexType>
         *                                                               &lt;complexContent>
         *                                                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                                                                   &lt;sequence>
         *                                                                     &lt;element name="AgencyPublic" type="{http://www.w3.org/2001/XMLSchema}double"/>
         *                                                                     &lt;element name="GrossAgencyPublic" type="{http://www.w3.org/2001/XMLSchema}double"/>
         *                                                                   &lt;/sequence>
         *                                                                 &lt;/restriction>
         *                                                               &lt;/complexContent>
         *                                                             &lt;/complexType>
         *                                                           &lt;/element>
         *                                                           &lt;element name="Available">
         *                                                             &lt;complexType>
         *                                                               &lt;complexContent>
         *                                                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                                                                   &lt;sequence>
         *                                                                     &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
         *                                                                     &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                                                   &lt;/sequence>
         *                                                                 &lt;/restriction>
         *                                                               &lt;/complexContent>
         *                                                             &lt;/complexType>
         *                                                           &lt;/element>
         *                                                           &lt;element name="AverageGrossNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
         *                                                           &lt;element name="AverageGrossTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
         *                                                           &lt;element name="AverageNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
         *                                                           &lt;element name="AverageTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
         *                                                           &lt;element name="CancellationPolicy">
         *                                                             &lt;complexType>
         *                                                               &lt;complexContent>
         *                                                                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                                                                   &lt;sequence>
         *                                                                     &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
         *                                                                     &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                                                     &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}int"/>
         *                                                                     &lt;element name="DaysToApplyCancellation" type="{http://www.w3.org/2001/XMLSchema}int"/>
         *                                                                     &lt;element name="NightsPenalty" type="{http://www.w3.org/2001/XMLSchema}int"/>
         *                                                                   &lt;/sequence>
         *                                                                 &lt;/restriction>
         *                                                               &lt;/complexContent>
         *                                                             &lt;/complexType>
         *                                                           &lt;/element>
         *                                                           &lt;element name="DutyAmount" type="{http://www.w3.org/2001/XMLSchema}int"/>
         *                                                           &lt;element name="GrossNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
         *                                                           &lt;element name="GrossTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
         *                                                           &lt;element name="Normal" type="{http://www.w3.org/2001/XMLSchema}double"/>
         *                                                           &lt;element name="PaxCount" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                                           &lt;element name="RateKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                                                           &lt;element name="RoomsCount" type="{http://www.w3.org/2001/XMLSchema}int"/>
         *                                                           &lt;element name="Total" type="{http://www.w3.org/2001/XMLSchema}double"/>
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
         *                   &lt;element name="Image" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
            "room"
        })
        public static class Rooms {

            @XmlElement(name = "Room")
            protected List<QuoteHotelRate.Hotel.Rooms.Room> room;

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
             * {@link QuoteHotelRate.Hotel.Rooms.Room }
             * 
             * 
             */
            public List<QuoteHotelRate.Hotel.Rooms.Room> getRoom() {
                if (room == null) {
                    room = new ArrayList<QuoteHotelRate.Hotel.Rooms.Room>();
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
             *         &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="Bedding" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="AdultOnly" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="Adults" type="{http://www.w3.org/2001/XMLSchema}int"/>
             *         &lt;element name="Children" type="{http://www.w3.org/2001/XMLSchema}int"/>
             *         &lt;element name="ChildrenAgeFrom" type="{http://www.w3.org/2001/XMLSchema}int"/>
             *         &lt;element name="ChildrenAgeTo" type="{http://www.w3.org/2001/XMLSchema}int"/>
             *         &lt;element name="Extras" type="{http://www.w3.org/2001/XMLSchema}int"/>
             *         &lt;element name="Services">
             *           &lt;complexType>
             *             &lt;complexContent>
             *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                 &lt;sequence>
             *                   &lt;element name="Service" maxOccurs="unbounded" minOccurs="0">
             *                     &lt;complexType>
             *                       &lt;complexContent>
             *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                           &lt;sequence>
             *                             &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                             &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                             &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                             &lt;element name="ExtraCharge" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                             &lt;element name="Image" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                             &lt;element name="Order" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
             *         &lt;element name="MealPlans">
             *           &lt;complexType>
             *             &lt;complexContent>
             *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                 &lt;sequence>
             *                   &lt;element name="MealPlan" maxOccurs="unbounded" minOccurs="0">
             *                     &lt;complexType>
             *                       &lt;complexContent>
             *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                           &lt;sequence>
             *                             &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                             &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                             &lt;element name="AgencyPublic">
             *                               &lt;complexType>
             *                                 &lt;complexContent>
             *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                                     &lt;sequence>
             *                                       &lt;element name="AgencyPublic" type="{http://www.w3.org/2001/XMLSchema}double"/>
             *                                       &lt;element name="GrossAgencyPublic" type="{http://www.w3.org/2001/XMLSchema}double"/>
             *                                     &lt;/sequence>
             *                                   &lt;/restriction>
             *                                 &lt;/complexContent>
             *                               &lt;/complexType>
             *                             &lt;/element>
             *                             &lt;element name="Available">
             *                               &lt;complexType>
             *                                 &lt;complexContent>
             *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                                     &lt;sequence>
             *                                       &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
             *                                       &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                                     &lt;/sequence>
             *                                   &lt;/restriction>
             *                                 &lt;/complexContent>
             *                               &lt;/complexType>
             *                             &lt;/element>
             *                             &lt;element name="AverageGrossNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
             *                             &lt;element name="AverageGrossTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
             *                             &lt;element name="AverageNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
             *                             &lt;element name="AverageTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
             *                             &lt;element name="DutyAmount" type="{http://www.w3.org/2001/XMLSchema}int"/>
             *                             &lt;element name="GrossNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
             *                             &lt;element name="GrossTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
             *                             &lt;element name="Normal" type="{http://www.w3.org/2001/XMLSchema}double"/>
             *                             &lt;element name="RateKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                             &lt;element name="RoomsCount" type="{http://www.w3.org/2001/XMLSchema}int"/>
             *                             &lt;element name="Total" type="{http://www.w3.org/2001/XMLSchema}double"/>
             *                             &lt;element name="MarketId" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                             &lt;element name="Contract" type="{http://www.w3.org/2001/XMLSchema}int"/>
             *                             &lt;element name="Currency" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                             &lt;element name="NightsDetail">
             *                               &lt;complexType>
             *                                 &lt;complexContent>
             *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                                     &lt;sequence>
             *                                       &lt;element name="NightlyRate">
             *                                         &lt;complexType>
             *                                           &lt;complexContent>
             *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                                               &lt;sequence>
             *                                                 &lt;element name="Available" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                                                 &lt;element name="Date" type="{http://www.w3.org/2001/XMLSchema}dateTime"/>
             *                                                 &lt;element name="GrossNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
             *                                                 &lt;element name="GrossTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
             *                                                 &lt;element name="Normal" type="{http://www.w3.org/2001/XMLSchema}double"/>
             *                                                 &lt;element name="PromoId" type="{http://www.w3.org/2001/XMLSchema}int"/>
             *                                                 &lt;element name="Total" type="{http://www.w3.org/2001/XMLSchema}double"/>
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
             *                             &lt;element name="Promotions" minOccurs="0">
             *                               &lt;complexType>
             *                                 &lt;complexContent>
             *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                                     &lt;sequence>
             *                                       &lt;element name="Promotion">
             *                                         &lt;complexType>
             *                                           &lt;complexContent>
             *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                                               &lt;sequence>
             *                                                 &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
             *                                                 &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                                                 &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                                                 &lt;element name="Rate" type="{http://www.w3.org/2001/XMLSchema}int"/>
             *                                                 &lt;element name="Saving" type="{http://www.w3.org/2001/XMLSchema}double"/>
             *                                                 &lt;element name="PromotionTypeId" type="{http://www.w3.org/2001/XMLSchema}double"/>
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
             *                             &lt;element name="RateDetails">
             *                               &lt;complexType>
             *                                 &lt;complexContent>
             *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                                     &lt;sequence>
             *                                       &lt;element name="RateDetail" maxOccurs="unbounded" minOccurs="0">
             *                                         &lt;complexType>
             *                                           &lt;complexContent>
             *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                                               &lt;sequence>
             *                                                 &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                                                 &lt;element name="AgencyPublic">
             *                                                   &lt;complexType>
             *                                                     &lt;complexContent>
             *                                                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                                                         &lt;sequence>
             *                                                           &lt;element name="AgencyPublic" type="{http://www.w3.org/2001/XMLSchema}double"/>
             *                                                           &lt;element name="GrossAgencyPublic" type="{http://www.w3.org/2001/XMLSchema}double"/>
             *                                                         &lt;/sequence>
             *                                                       &lt;/restriction>
             *                                                     &lt;/complexContent>
             *                                                   &lt;/complexType>
             *                                                 &lt;/element>
             *                                                 &lt;element name="Available">
             *                                                   &lt;complexType>
             *                                                     &lt;complexContent>
             *                                                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                                                         &lt;sequence>
             *                                                           &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
             *                                                           &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                                                         &lt;/sequence>
             *                                                       &lt;/restriction>
             *                                                     &lt;/complexContent>
             *                                                   &lt;/complexType>
             *                                                 &lt;/element>
             *                                                 &lt;element name="AverageGrossNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
             *                                                 &lt;element name="AverageGrossTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
             *                                                 &lt;element name="AverageNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
             *                                                 &lt;element name="AverageTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
             *                                                 &lt;element name="CancellationPolicy">
             *                                                   &lt;complexType>
             *                                                     &lt;complexContent>
             *                                                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                                                         &lt;sequence>
             *                                                           &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
             *                                                           &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                                                           &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}int"/>
             *                                                           &lt;element name="DaysToApplyCancellation" type="{http://www.w3.org/2001/XMLSchema}int"/>
             *                                                           &lt;element name="NightsPenalty" type="{http://www.w3.org/2001/XMLSchema}int"/>
             *                                                         &lt;/sequence>
             *                                                       &lt;/restriction>
             *                                                     &lt;/complexContent>
             *                                                   &lt;/complexType>
             *                                                 &lt;/element>
             *                                                 &lt;element name="DutyAmount" type="{http://www.w3.org/2001/XMLSchema}int"/>
             *                                                 &lt;element name="GrossNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
             *                                                 &lt;element name="GrossTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
             *                                                 &lt;element name="Normal" type="{http://www.w3.org/2001/XMLSchema}double"/>
             *                                                 &lt;element name="PaxCount" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                                                 &lt;element name="RateKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                                                 &lt;element name="RoomsCount" type="{http://www.w3.org/2001/XMLSchema}int"/>
             *                                                 &lt;element name="Total" type="{http://www.w3.org/2001/XMLSchema}double"/>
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
             *         &lt;element name="Image" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
                "bedding",
                "adultOnly",
                "adults",
                "children",
                "childrenAgeFrom",
                "childrenAgeTo",
                "extras",
                "services",
                "mealPlans",
                "image"
            })
            public static class Room {

                @XmlElement(name = "Id", required = true)
                protected String id;
                @XmlElement(name = "Name", required = true)
                protected String name;
                @XmlElement(name = "Description", required = true)
                protected String description;
                @XmlElement(name = "Bedding", required = true)
                protected String bedding;
                @XmlElement(name = "AdultOnly", required = true)
                protected String adultOnly;
                @XmlElement(name = "Adults")
                protected int adults;
                @XmlElement(name = "Children")
                protected int children;
                @XmlElement(name = "ChildrenAgeFrom")
                protected int childrenAgeFrom;
                @XmlElement(name = "ChildrenAgeTo")
                protected int childrenAgeTo;
                @XmlElement(name = "Extras")
                protected int extras;
                @XmlElement(name = "Services", required = true)
                protected QuoteHotelRate.Hotel.Rooms.Room.Services services;
                @XmlElement(name = "MealPlans", required = true)
                protected QuoteHotelRate.Hotel.Rooms.Room.MealPlans mealPlans;
                @XmlElement(name = "Image", required = true)
                protected String image;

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
                 * Obtiene el valor de la propiedad bedding.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getBedding() {
                    return bedding;
                }

                /**
                 * Define el valor de la propiedad bedding.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setBedding(String value) {
                    this.bedding = value;
                }

                /**
                 * Obtiene el valor de la propiedad adultOnly.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getAdultOnly() {
                    return adultOnly;
                }

                /**
                 * Define el valor de la propiedad adultOnly.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setAdultOnly(String value) {
                    this.adultOnly = value;
                }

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
                 * Obtiene el valor de la propiedad childrenAgeFrom.
                 * 
                 */
                public int getChildrenAgeFrom() {
                    return childrenAgeFrom;
                }

                /**
                 * Define el valor de la propiedad childrenAgeFrom.
                 * 
                 */
                public void setChildrenAgeFrom(int value) {
                    this.childrenAgeFrom = value;
                }

                /**
                 * Obtiene el valor de la propiedad childrenAgeTo.
                 * 
                 */
                public int getChildrenAgeTo() {
                    return childrenAgeTo;
                }

                /**
                 * Define el valor de la propiedad childrenAgeTo.
                 * 
                 */
                public void setChildrenAgeTo(int value) {
                    this.childrenAgeTo = value;
                }

                /**
                 * Obtiene el valor de la propiedad extras.
                 * 
                 */
                public int getExtras() {
                    return extras;
                }

                /**
                 * Define el valor de la propiedad extras.
                 * 
                 */
                public void setExtras(int value) {
                    this.extras = value;
                }

                /**
                 * Obtiene el valor de la propiedad services.
                 * 
                 * @return
                 *     possible object is
                 *     {@link QuoteHotelRate.Hotel.Rooms.Room.Services }
                 *     
                 */
                public QuoteHotelRate.Hotel.Rooms.Room.Services getServices() {
                    return services;
                }

                /**
                 * Define el valor de la propiedad services.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link QuoteHotelRate.Hotel.Rooms.Room.Services }
                 *     
                 */
                public void setServices(QuoteHotelRate.Hotel.Rooms.Room.Services value) {
                    this.services = value;
                }

                /**
                 * Obtiene el valor de la propiedad mealPlans.
                 * 
                 * @return
                 *     possible object is
                 *     {@link QuoteHotelRate.Hotel.Rooms.Room.MealPlans }
                 *     
                 */
                public QuoteHotelRate.Hotel.Rooms.Room.MealPlans getMealPlans() {
                    return mealPlans;
                }

                /**
                 * Define el valor de la propiedad mealPlans.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link QuoteHotelRate.Hotel.Rooms.Room.MealPlans }
                 *     
                 */
                public void setMealPlans(QuoteHotelRate.Hotel.Rooms.Room.MealPlans value) {
                    this.mealPlans = value;
                }

                /**
                 * Obtiene el valor de la propiedad image.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getImage() {
                    return image;
                }

                /**
                 * Define el valor de la propiedad image.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setImage(String value) {
                    this.image = value;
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
                 *         &lt;element name="MealPlan" maxOccurs="unbounded" minOccurs="0">
                 *           &lt;complexType>
                 *             &lt;complexContent>
                 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                 *                 &lt;sequence>
                 *                   &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                   &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                   &lt;element name="AgencyPublic">
                 *                     &lt;complexType>
                 *                       &lt;complexContent>
                 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                 *                           &lt;sequence>
                 *                             &lt;element name="AgencyPublic" type="{http://www.w3.org/2001/XMLSchema}double"/>
                 *                             &lt;element name="GrossAgencyPublic" type="{http://www.w3.org/2001/XMLSchema}double"/>
                 *                           &lt;/sequence>
                 *                         &lt;/restriction>
                 *                       &lt;/complexContent>
                 *                     &lt;/complexType>
                 *                   &lt;/element>
                 *                   &lt;element name="Available">
                 *                     &lt;complexType>
                 *                       &lt;complexContent>
                 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                 *                           &lt;sequence>
                 *                             &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
                 *                             &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                           &lt;/sequence>
                 *                         &lt;/restriction>
                 *                       &lt;/complexContent>
                 *                     &lt;/complexType>
                 *                   &lt;/element>
                 *                   &lt;element name="AverageGrossNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                 *                   &lt;element name="AverageGrossTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                 *                   &lt;element name="AverageNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                 *                   &lt;element name="AverageTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                 *                   &lt;element name="DutyAmount" type="{http://www.w3.org/2001/XMLSchema}int"/>
                 *                   &lt;element name="GrossNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                 *                   &lt;element name="GrossTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                 *                   &lt;element name="Normal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                 *                   &lt;element name="RateKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                   &lt;element name="RoomsCount" type="{http://www.w3.org/2001/XMLSchema}int"/>
                 *                   &lt;element name="Total" type="{http://www.w3.org/2001/XMLSchema}double"/>
                 *                   &lt;element name="MarketId" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                   &lt;element name="Contract" type="{http://www.w3.org/2001/XMLSchema}int"/>
                 *                   &lt;element name="Currency" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                   &lt;element name="NightsDetail">
                 *                     &lt;complexType>
                 *                       &lt;complexContent>
                 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                 *                           &lt;sequence>
                 *                             &lt;element name="NightlyRate">
                 *                               &lt;complexType>
                 *                                 &lt;complexContent>
                 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                 *                                     &lt;sequence>
                 *                                       &lt;element name="Available" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                                       &lt;element name="Date" type="{http://www.w3.org/2001/XMLSchema}dateTime"/>
                 *                                       &lt;element name="GrossNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                 *                                       &lt;element name="GrossTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                 *                                       &lt;element name="Normal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                 *                                       &lt;element name="PromoId" type="{http://www.w3.org/2001/XMLSchema}int"/>
                 *                                       &lt;element name="Total" type="{http://www.w3.org/2001/XMLSchema}double"/>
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
                 *                   &lt;element name="Promotions" minOccurs="0">
                 *                     &lt;complexType>
                 *                       &lt;complexContent>
                 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                 *                           &lt;sequence>
                 *                             &lt;element name="Promotion">
                 *                               &lt;complexType>
                 *                                 &lt;complexContent>
                 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                 *                                     &lt;sequence>
                 *                                       &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
                 *                                       &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                                       &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                                       &lt;element name="Rate" type="{http://www.w3.org/2001/XMLSchema}int"/>
                 *                                       &lt;element name="Saving" type="{http://www.w3.org/2001/XMLSchema}double"/>
                 *                                       &lt;element name="PromotionTypeId" type="{http://www.w3.org/2001/XMLSchema}double"/>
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
                 *                   &lt;element name="RateDetails">
                 *                     &lt;complexType>
                 *                       &lt;complexContent>
                 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                 *                           &lt;sequence>
                 *                             &lt;element name="RateDetail" maxOccurs="unbounded" minOccurs="0">
                 *                               &lt;complexType>
                 *                                 &lt;complexContent>
                 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                 *                                     &lt;sequence>
                 *                                       &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                                       &lt;element name="AgencyPublic">
                 *                                         &lt;complexType>
                 *                                           &lt;complexContent>
                 *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                 *                                               &lt;sequence>
                 *                                                 &lt;element name="AgencyPublic" type="{http://www.w3.org/2001/XMLSchema}double"/>
                 *                                                 &lt;element name="GrossAgencyPublic" type="{http://www.w3.org/2001/XMLSchema}double"/>
                 *                                               &lt;/sequence>
                 *                                             &lt;/restriction>
                 *                                           &lt;/complexContent>
                 *                                         &lt;/complexType>
                 *                                       &lt;/element>
                 *                                       &lt;element name="Available">
                 *                                         &lt;complexType>
                 *                                           &lt;complexContent>
                 *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                 *                                               &lt;sequence>
                 *                                                 &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
                 *                                                 &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                                               &lt;/sequence>
                 *                                             &lt;/restriction>
                 *                                           &lt;/complexContent>
                 *                                         &lt;/complexType>
                 *                                       &lt;/element>
                 *                                       &lt;element name="AverageGrossNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                 *                                       &lt;element name="AverageGrossTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                 *                                       &lt;element name="AverageNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                 *                                       &lt;element name="AverageTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                 *                                       &lt;element name="CancellationPolicy">
                 *                                         &lt;complexType>
                 *                                           &lt;complexContent>
                 *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                 *                                               &lt;sequence>
                 *                                                 &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
                 *                                                 &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                                                 &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}int"/>
                 *                                                 &lt;element name="DaysToApplyCancellation" type="{http://www.w3.org/2001/XMLSchema}int"/>
                 *                                                 &lt;element name="NightsPenalty" type="{http://www.w3.org/2001/XMLSchema}int"/>
                 *                                               &lt;/sequence>
                 *                                             &lt;/restriction>
                 *                                           &lt;/complexContent>
                 *                                         &lt;/complexType>
                 *                                       &lt;/element>
                 *                                       &lt;element name="DutyAmount" type="{http://www.w3.org/2001/XMLSchema}int"/>
                 *                                       &lt;element name="GrossNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                 *                                       &lt;element name="GrossTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                 *                                       &lt;element name="Normal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                 *                                       &lt;element name="PaxCount" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                                       &lt;element name="RateKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                                       &lt;element name="RoomsCount" type="{http://www.w3.org/2001/XMLSchema}int"/>
                 *                                       &lt;element name="Total" type="{http://www.w3.org/2001/XMLSchema}double"/>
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
                    "mealPlan"
                })
                public static class MealPlans {

                    @XmlElement(name = "MealPlan")
                    protected List<QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan> mealPlan;

                    /**
                     * Gets the value of the mealPlan property.
                     * 
                     * <p>
                     * This accessor method returns a reference to the live list,
                     * not a snapshot. Therefore any modification you make to the
                     * returned list will be present inside the JAXB object.
                     * This is why there is not a <CODE>set</CODE> method for the mealPlan property.
                     * 
                     * <p>
                     * For example, to add a new item, do as follows:
                     * <pre>
                     *    getMealPlan().add(newItem);
                     * </pre>
                     * 
                     * 
                     * <p>
                     * Objects of the following type(s) are allowed in the list
                     * {@link QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan }
                     * 
                     * 
                     */
                    public List<QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan> getMealPlan() {
                        if (mealPlan == null) {
                            mealPlan = new ArrayList<QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan>();
                        }
                        return this.mealPlan;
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
                     *         &lt;element name="AgencyPublic">
                     *           &lt;complexType>
                     *             &lt;complexContent>
                     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                     *                 &lt;sequence>
                     *                   &lt;element name="AgencyPublic" type="{http://www.w3.org/2001/XMLSchema}double"/>
                     *                   &lt;element name="GrossAgencyPublic" type="{http://www.w3.org/2001/XMLSchema}double"/>
                     *                 &lt;/sequence>
                     *               &lt;/restriction>
                     *             &lt;/complexContent>
                     *           &lt;/complexType>
                     *         &lt;/element>
                     *         &lt;element name="Available">
                     *           &lt;complexType>
                     *             &lt;complexContent>
                     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                     *                 &lt;sequence>
                     *                   &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
                     *                   &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string"/>
                     *                 &lt;/sequence>
                     *               &lt;/restriction>
                     *             &lt;/complexContent>
                     *           &lt;/complexType>
                     *         &lt;/element>
                     *         &lt;element name="AverageGrossNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                     *         &lt;element name="AverageGrossTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                     *         &lt;element name="AverageNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                     *         &lt;element name="AverageTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                     *         &lt;element name="DutyAmount" type="{http://www.w3.org/2001/XMLSchema}int"/>
                     *         &lt;element name="GrossNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                     *         &lt;element name="GrossTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                     *         &lt;element name="Normal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                     *         &lt;element name="RateKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
                     *         &lt;element name="RoomsCount" type="{http://www.w3.org/2001/XMLSchema}int"/>
                     *         &lt;element name="Total" type="{http://www.w3.org/2001/XMLSchema}double"/>
                     *         &lt;element name="MarketId" type="{http://www.w3.org/2001/XMLSchema}string"/>
                     *         &lt;element name="Contract" type="{http://www.w3.org/2001/XMLSchema}int"/>
                     *         &lt;element name="Currency" type="{http://www.w3.org/2001/XMLSchema}string"/>
                     *         &lt;element name="NightsDetail">
                     *           &lt;complexType>
                     *             &lt;complexContent>
                     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                     *                 &lt;sequence>
                     *                   &lt;element name="NightlyRate">
                     *                     &lt;complexType>
                     *                       &lt;complexContent>
                     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                     *                           &lt;sequence>
                     *                             &lt;element name="Available" type="{http://www.w3.org/2001/XMLSchema}string"/>
                     *                             &lt;element name="Date" type="{http://www.w3.org/2001/XMLSchema}dateTime"/>
                     *                             &lt;element name="GrossNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                     *                             &lt;element name="GrossTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                     *                             &lt;element name="Normal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                     *                             &lt;element name="PromoId" type="{http://www.w3.org/2001/XMLSchema}int"/>
                     *                             &lt;element name="Total" type="{http://www.w3.org/2001/XMLSchema}double"/>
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
                     *         &lt;element name="Promotions" minOccurs="0">
                     *           &lt;complexType>
                     *             &lt;complexContent>
                     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                     *                 &lt;sequence>
                     *                   &lt;element name="Promotion">
                     *                     &lt;complexType>
                     *                       &lt;complexContent>
                     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                     *                           &lt;sequence>
                     *                             &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
                     *                             &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
                     *                             &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string"/>
                     *                             &lt;element name="Rate" type="{http://www.w3.org/2001/XMLSchema}int"/>
                     *                             &lt;element name="Saving" type="{http://www.w3.org/2001/XMLSchema}double"/>
                     *                             &lt;element name="PromotionTypeId" type="{http://www.w3.org/2001/XMLSchema}double"/>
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
                     *         &lt;element name="RateDetails">
                     *           &lt;complexType>
                     *             &lt;complexContent>
                     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                     *                 &lt;sequence>
                     *                   &lt;element name="RateDetail" maxOccurs="unbounded" minOccurs="0">
                     *                     &lt;complexType>
                     *                       &lt;complexContent>
                     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                     *                           &lt;sequence>
                     *                             &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
                     *                             &lt;element name="AgencyPublic">
                     *                               &lt;complexType>
                     *                                 &lt;complexContent>
                     *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                     *                                     &lt;sequence>
                     *                                       &lt;element name="AgencyPublic" type="{http://www.w3.org/2001/XMLSchema}double"/>
                     *                                       &lt;element name="GrossAgencyPublic" type="{http://www.w3.org/2001/XMLSchema}double"/>
                     *                                     &lt;/sequence>
                     *                                   &lt;/restriction>
                     *                                 &lt;/complexContent>
                     *                               &lt;/complexType>
                     *                             &lt;/element>
                     *                             &lt;element name="Available">
                     *                               &lt;complexType>
                     *                                 &lt;complexContent>
                     *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                     *                                     &lt;sequence>
                     *                                       &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
                     *                                       &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string"/>
                     *                                     &lt;/sequence>
                     *                                   &lt;/restriction>
                     *                                 &lt;/complexContent>
                     *                               &lt;/complexType>
                     *                             &lt;/element>
                     *                             &lt;element name="AverageGrossNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                     *                             &lt;element name="AverageGrossTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                     *                             &lt;element name="AverageNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                     *                             &lt;element name="AverageTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                     *                             &lt;element name="CancellationPolicy">
                     *                               &lt;complexType>
                     *                                 &lt;complexContent>
                     *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                     *                                     &lt;sequence>
                     *                                       &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
                     *                                       &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string"/>
                     *                                       &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}int"/>
                     *                                       &lt;element name="DaysToApplyCancellation" type="{http://www.w3.org/2001/XMLSchema}int"/>
                     *                                       &lt;element name="NightsPenalty" type="{http://www.w3.org/2001/XMLSchema}int"/>
                     *                                     &lt;/sequence>
                     *                                   &lt;/restriction>
                     *                                 &lt;/complexContent>
                     *                               &lt;/complexType>
                     *                             &lt;/element>
                     *                             &lt;element name="DutyAmount" type="{http://www.w3.org/2001/XMLSchema}int"/>
                     *                             &lt;element name="GrossNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                     *                             &lt;element name="GrossTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                     *                             &lt;element name="Normal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                     *                             &lt;element name="PaxCount" type="{http://www.w3.org/2001/XMLSchema}string"/>
                     *                             &lt;element name="RateKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
                     *                             &lt;element name="RoomsCount" type="{http://www.w3.org/2001/XMLSchema}int"/>
                     *                             &lt;element name="Total" type="{http://www.w3.org/2001/XMLSchema}double"/>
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
                        "agencyPublic",
                        "available",
                        "averageGrossNormal",
                        "averageGrossTotal",
                        "averageNormal",
                        "averageTotal",
                        "dutyAmount",
                        "grossNormal",
                        "grossTotal",
                        "normal",
                        "rateKey",
                        "roomsCount",
                        "total",
                        "marketId",
                        "contract",
                        "currency",
                        "nightsDetail",
                        "promotions",
                        "rateDetails"
                    })
                    public static class MealPlan {

                        @XmlElement(name = "Id", required = true)
                        protected String id;
                        @XmlElement(name = "Name", required = true)
                        protected String name;
                        @XmlElement(name = "AgencyPublic", required = true)
                        protected QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.AgencyPublic agencyPublic;
                        @XmlElement(name = "Available", required = true)
                        protected QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.Available available;
                        @XmlElement(name = "AverageGrossNormal")
                        protected double averageGrossNormal;
                        @XmlElement(name = "AverageGrossTotal")
                        protected double averageGrossTotal;
                        @XmlElement(name = "AverageNormal")
                        protected double averageNormal;
                        @XmlElement(name = "AverageTotal")
                        protected double averageTotal;
                        @XmlElement(name = "DutyAmount")
                        protected int dutyAmount;
                        @XmlElement(name = "GrossNormal")
                        protected double grossNormal;
                        @XmlElement(name = "GrossTotal")
                        protected double grossTotal;
                        @XmlElement(name = "Normal")
                        protected double normal;
                        @XmlElement(name = "RateKey", required = true)
                        protected String rateKey;
                        @XmlElement(name = "RoomsCount")
                        protected int roomsCount;
                        @XmlElement(name = "Total")
                        protected double total;
                        @XmlElement(name = "MarketId", required = true)
                        protected String marketId;
                        @XmlElement(name = "Contract")
                        protected int contract;
                        @XmlElement(name = "Currency", required = true)
                        protected String currency;
                        @XmlElement(name = "NightsDetail", required = true)
                        protected QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.NightsDetail nightsDetail;
                        @XmlElement(name = "Promotions")
                        protected QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.Promotions promotions;
                        @XmlElement(name = "RateDetails", required = true)
                        protected QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.RateDetails rateDetails;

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
                         * Obtiene el valor de la propiedad agencyPublic.
                         * 
                         * @return
                         *     possible object is
                         *     {@link QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.AgencyPublic }
                         *     
                         */
                        public QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.AgencyPublic getAgencyPublic() {
                            return agencyPublic;
                        }

                        /**
                         * Define el valor de la propiedad agencyPublic.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.AgencyPublic }
                         *     
                         */
                        public void setAgencyPublic(QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.AgencyPublic value) {
                            this.agencyPublic = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad available.
                         * 
                         * @return
                         *     possible object is
                         *     {@link QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.Available }
                         *     
                         */
                        public QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.Available getAvailable() {
                            return available;
                        }

                        /**
                         * Define el valor de la propiedad available.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.Available }
                         *     
                         */
                        public void setAvailable(QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.Available value) {
                            this.available = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad averageGrossNormal.
                         * 
                         */
                        public double getAverageGrossNormal() {
                            return averageGrossNormal;
                        }

                        /**
                         * Define el valor de la propiedad averageGrossNormal.
                         * 
                         */
                        public void setAverageGrossNormal(double value) {
                            this.averageGrossNormal = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad averageGrossTotal.
                         * 
                         */
                        public double getAverageGrossTotal() {
                            return averageGrossTotal;
                        }

                        /**
                         * Define el valor de la propiedad averageGrossTotal.
                         * 
                         */
                        public void setAverageGrossTotal(double value) {
                            this.averageGrossTotal = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad averageNormal.
                         * 
                         */
                        public double getAverageNormal() {
                            return averageNormal;
                        }

                        /**
                         * Define el valor de la propiedad averageNormal.
                         * 
                         */
                        public void setAverageNormal(double value) {
                            this.averageNormal = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad averageTotal.
                         * 
                         */
                        public double getAverageTotal() {
                            return averageTotal;
                        }

                        /**
                         * Define el valor de la propiedad averageTotal.
                         * 
                         */
                        public void setAverageTotal(double value) {
                            this.averageTotal = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad dutyAmount.
                         * 
                         */
                        public int getDutyAmount() {
                            return dutyAmount;
                        }

                        /**
                         * Define el valor de la propiedad dutyAmount.
                         * 
                         */
                        public void setDutyAmount(int value) {
                            this.dutyAmount = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad grossNormal.
                         * 
                         */
                        public double getGrossNormal() {
                            return grossNormal;
                        }

                        /**
                         * Define el valor de la propiedad grossNormal.
                         * 
                         */
                        public void setGrossNormal(double value) {
                            this.grossNormal = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad grossTotal.
                         * 
                         */
                        public double getGrossTotal() {
                            return grossTotal;
                        }

                        /**
                         * Define el valor de la propiedad grossTotal.
                         * 
                         */
                        public void setGrossTotal(double value) {
                            this.grossTotal = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad normal.
                         * 
                         */
                        public double getNormal() {
                            return normal;
                        }

                        /**
                         * Define el valor de la propiedad normal.
                         * 
                         */
                        public void setNormal(double value) {
                            this.normal = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad rateKey.
                         * 
                         * @return
                         *     possible object is
                         *     {@link String }
                         *     
                         */
                        public String getRateKey() {
                            return rateKey;
                        }

                        /**
                         * Define el valor de la propiedad rateKey.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link String }
                         *     
                         */
                        public void setRateKey(String value) {
                            this.rateKey = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad roomsCount.
                         * 
                         */
                        public int getRoomsCount() {
                            return roomsCount;
                        }

                        /**
                         * Define el valor de la propiedad roomsCount.
                         * 
                         */
                        public void setRoomsCount(int value) {
                            this.roomsCount = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad total.
                         * 
                         */
                        public double getTotal() {
                            return total;
                        }

                        /**
                         * Define el valor de la propiedad total.
                         * 
                         */
                        public void setTotal(double value) {
                            this.total = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad marketId.
                         * 
                         * @return
                         *     possible object is
                         *     {@link String }
                         *     
                         */
                        public String getMarketId() {
                            return marketId;
                        }

                        /**
                         * Define el valor de la propiedad marketId.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link String }
                         *     
                         */
                        public void setMarketId(String value) {
                            this.marketId = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad contract.
                         * 
                         */
                        public int getContract() {
                            return contract;
                        }

                        /**
                         * Define el valor de la propiedad contract.
                         * 
                         */
                        public void setContract(int value) {
                            this.contract = value;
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
                         * Obtiene el valor de la propiedad nightsDetail.
                         * 
                         * @return
                         *     possible object is
                         *     {@link QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.NightsDetail }
                         *     
                         */
                        public QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.NightsDetail getNightsDetail() {
                            return nightsDetail;
                        }

                        /**
                         * Define el valor de la propiedad nightsDetail.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.NightsDetail }
                         *     
                         */
                        public void setNightsDetail(QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.NightsDetail value) {
                            this.nightsDetail = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad promotions.
                         * 
                         * @return
                         *     possible object is
                         *     {@link QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.Promotions }
                         *     
                         */
                        public QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.Promotions getPromotions() {
                            return promotions;
                        }

                        /**
                         * Define el valor de la propiedad promotions.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.Promotions }
                         *     
                         */
                        public void setPromotions(QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.Promotions value) {
                            this.promotions = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad rateDetails.
                         * 
                         * @return
                         *     possible object is
                         *     {@link QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.RateDetails }
                         *     
                         */
                        public QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.RateDetails getRateDetails() {
                            return rateDetails;
                        }

                        /**
                         * Define el valor de la propiedad rateDetails.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.RateDetails }
                         *     
                         */
                        public void setRateDetails(QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.RateDetails value) {
                            this.rateDetails = value;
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
                         *         &lt;element name="AgencyPublic" type="{http://www.w3.org/2001/XMLSchema}double"/>
                         *         &lt;element name="GrossAgencyPublic" type="{http://www.w3.org/2001/XMLSchema}double"/>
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
                            "agencyPublic",
                            "grossAgencyPublic"
                        })
                        public static class AgencyPublic {

                            @XmlElement(name = "AgencyPublic")
                            protected double agencyPublic;
                            @XmlElement(name = "GrossAgencyPublic")
                            protected double grossAgencyPublic;

                            /**
                             * Obtiene el valor de la propiedad agencyPublic.
                             * 
                             */
                            public double getAgencyPublic() {
                                return agencyPublic;
                            }

                            /**
                             * Define el valor de la propiedad agencyPublic.
                             * 
                             */
                            public void setAgencyPublic(double value) {
                                this.agencyPublic = value;
                            }

                            /**
                             * Obtiene el valor de la propiedad grossAgencyPublic.
                             * 
                             */
                            public double getGrossAgencyPublic() {
                                return grossAgencyPublic;
                            }

                            /**
                             * Define el valor de la propiedad grossAgencyPublic.
                             * 
                             */
                            public void setGrossAgencyPublic(double value) {
                                this.grossAgencyPublic = value;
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
                         *         &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
                         *         &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
                            "status"
                        })
                        public static class Available {

                            @XmlElement(name = "Id")
                            protected int id;
                            @XmlElement(name = "Status", required = true)
                            protected String status;

                            /**
                             * Obtiene el valor de la propiedad id.
                             * 
                             */
                            public int getId() {
                                return id;
                            }

                            /**
                             * Define el valor de la propiedad id.
                             * 
                             */
                            public void setId(int value) {
                                this.id = value;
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
                         *         &lt;element name="NightlyRate">
                         *           &lt;complexType>
                         *             &lt;complexContent>
                         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                         *                 &lt;sequence>
                         *                   &lt;element name="Available" type="{http://www.w3.org/2001/XMLSchema}string"/>
                         *                   &lt;element name="Date" type="{http://www.w3.org/2001/XMLSchema}dateTime"/>
                         *                   &lt;element name="GrossNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                         *                   &lt;element name="GrossTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                         *                   &lt;element name="Normal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                         *                   &lt;element name="PromoId" type="{http://www.w3.org/2001/XMLSchema}int"/>
                         *                   &lt;element name="Total" type="{http://www.w3.org/2001/XMLSchema}double"/>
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
                            "nightlyRate"
                        })
                        public static class NightsDetail {

                            @XmlElement(name = "NightlyRate", required = true)
                            protected QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.NightsDetail.NightlyRate nightlyRate;

                            /**
                             * Obtiene el valor de la propiedad nightlyRate.
                             * 
                             * @return
                             *     possible object is
                             *     {@link QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.NightsDetail.NightlyRate }
                             *     
                             */
                            public QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.NightsDetail.NightlyRate getNightlyRate() {
                                return nightlyRate;
                            }

                            /**
                             * Define el valor de la propiedad nightlyRate.
                             * 
                             * @param value
                             *     allowed object is
                             *     {@link QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.NightsDetail.NightlyRate }
                             *     
                             */
                            public void setNightlyRate(QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.NightsDetail.NightlyRate value) {
                                this.nightlyRate = value;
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
                             *         &lt;element name="Available" type="{http://www.w3.org/2001/XMLSchema}string"/>
                             *         &lt;element name="Date" type="{http://www.w3.org/2001/XMLSchema}dateTime"/>
                             *         &lt;element name="GrossNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                             *         &lt;element name="GrossTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                             *         &lt;element name="Normal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                             *         &lt;element name="PromoId" type="{http://www.w3.org/2001/XMLSchema}int"/>
                             *         &lt;element name="Total" type="{http://www.w3.org/2001/XMLSchema}double"/>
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
                                "available",
                                "date",
                                "grossNormal",
                                "grossTotal",
                                "normal",
                                "promoId",
                                "total"
                            })
                            public static class NightlyRate {

                                @XmlElement(name = "Available", required = true)
                                protected String available;
                                @XmlElement(name = "Date", required = true)
                                @XmlSchemaType(name = "dateTime")
                                protected XMLGregorianCalendar date;
                                @XmlElement(name = "GrossNormal")
                                protected double grossNormal;
                                @XmlElement(name = "GrossTotal")
                                protected double grossTotal;
                                @XmlElement(name = "Normal")
                                protected double normal;
                                @XmlElement(name = "PromoId")
                                protected int promoId;
                                @XmlElement(name = "Total")
                                protected double total;

                                /**
                                 * Obtiene el valor de la propiedad available.
                                 * 
                                 * @return
                                 *     possible object is
                                 *     {@link String }
                                 *     
                                 */
                                public String getAvailable() {
                                    return available;
                                }

                                /**
                                 * Define el valor de la propiedad available.
                                 * 
                                 * @param value
                                 *     allowed object is
                                 *     {@link String }
                                 *     
                                 */
                                public void setAvailable(String value) {
                                    this.available = value;
                                }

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
                                public double getGrossNormal() {
                                    return grossNormal;
                                }

                                /**
                                 * Define el valor de la propiedad grossNormal.
                                 * 
                                 */
                                public void setGrossNormal(double value) {
                                    this.grossNormal = value;
                                }

                                /**
                                 * Obtiene el valor de la propiedad grossTotal.
                                 * 
                                 */
                                public double getGrossTotal() {
                                    return grossTotal;
                                }

                                /**
                                 * Define el valor de la propiedad grossTotal.
                                 * 
                                 */
                                public void setGrossTotal(double value) {
                                    this.grossTotal = value;
                                }

                                /**
                                 * Obtiene el valor de la propiedad normal.
                                 * 
                                 */
                                public double getNormal() {
                                    return normal;
                                }

                                /**
                                 * Define el valor de la propiedad normal.
                                 * 
                                 */
                                public void setNormal(double value) {
                                    this.normal = value;
                                }

                                /**
                                 * Obtiene el valor de la propiedad promoId.
                                 * 
                                 */
                                public int getPromoId() {
                                    return promoId;
                                }

                                /**
                                 * Define el valor de la propiedad promoId.
                                 * 
                                 */
                                public void setPromoId(int value) {
                                    this.promoId = value;
                                }

                                /**
                                 * Obtiene el valor de la propiedad total.
                                 * 
                                 */
                                public double getTotal() {
                                    return total;
                                }

                                /**
                                 * Define el valor de la propiedad total.
                                 * 
                                 */
                                public void setTotal(double value) {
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
                         *   &lt;complexContent>
                         *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                         *       &lt;sequence>
                         *         &lt;element name="Promotion">
                         *           &lt;complexType>
                         *             &lt;complexContent>
                         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                         *                 &lt;sequence>
                         *                   &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
                         *                   &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
                         *                   &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string"/>
                         *                   &lt;element name="Rate" type="{http://www.w3.org/2001/XMLSchema}int"/>
                         *                   &lt;element name="Saving" type="{http://www.w3.org/2001/XMLSchema}double"/>
                         *                   &lt;element name="PromotionTypeId" type="{http://www.w3.org/2001/XMLSchema}double"/>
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
                            "promotion"
                        })
                        public static class Promotions {

                            @XmlElement(name = "Promotion", required = true)
                            protected QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.Promotions.Promotion promotion;

                            /**
                             * Obtiene el valor de la propiedad promotion.
                             * 
                             * @return
                             *     possible object is
                             *     {@link QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.Promotions.Promotion }
                             *     
                             */
                            public QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.Promotions.Promotion getPromotion() {
                                return promotion;
                            }

                            /**
                             * Define el valor de la propiedad promotion.
                             * 
                             * @param value
                             *     allowed object is
                             *     {@link QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.Promotions.Promotion }
                             *     
                             */
                            public void setPromotion(QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.Promotions.Promotion value) {
                                this.promotion = value;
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
                             *         &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
                             *         &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
                             *         &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string"/>
                             *         &lt;element name="Rate" type="{http://www.w3.org/2001/XMLSchema}int"/>
                             *         &lt;element name="Saving" type="{http://www.w3.org/2001/XMLSchema}double"/>
                             *         &lt;element name="PromotionTypeId" type="{http://www.w3.org/2001/XMLSchema}double"/>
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
                                "rate",
                                "saving",
                                "promotionTypeId"
                            })
                            public static class Promotion {

                                @XmlElement(name = "Id")
                                protected int id;
                                @XmlElement(name = "Name", required = true)
                                protected String name;
                                @XmlElement(name = "Description", required = true)
                                protected String description;
                                @XmlElement(name = "Rate")
                                protected int rate;
                                @XmlElement(name = "Saving")
                                protected double saving;
                                @XmlElement(name = "PromotionTypeId")
                                protected String promotionTypeId;

                                /**
                                 * Obtiene el valor de la propiedad id.
                                 * 
                                 */
                                public int getId() {
                                    return id;
                                }

                                /**
                                 * Define el valor de la propiedad id.
                                 * 
                                 */
                                public void setId(int value) {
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
                                 * Obtiene el valor de la propiedad rate.
                                 * 
                                 */
                                public int getRate() {
                                    return rate;
                                }

                                /**
                                 * Define el valor de la propiedad rate.
                                 * 
                                 */
                                public void setRate(int value) {
                                    this.rate = value;
                                }

                                /**
                                 * Obtiene el valor de la propiedad saving.
                                 * 
                                 */
                                public double getSaving() {
                                    return saving;
                                }

                                /**
                                 * Define el valor de la propiedad saving.
                                 * 
                                 */
                                public void setSaving(double value) {
                                    this.saving = value;
                                }

                                /**
                                 * Obtiene el valor de la propiedad promotionTypeId.
                                 * 
                                 */
                                public String getPromotionTypeId() {
                                    return promotionTypeId;
                                }

                                /**
                                 * Define el valor de la propiedad promotionTypeId.
                                 * 
                                 */
                                public void setPromotionTypeId(String value) {
                                    this.promotionTypeId = value;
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
                         *         &lt;element name="RateDetail" maxOccurs="unbounded" minOccurs="0">
                         *           &lt;complexType>
                         *             &lt;complexContent>
                         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                         *                 &lt;sequence>
                         *                   &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
                         *                   &lt;element name="AgencyPublic">
                         *                     &lt;complexType>
                         *                       &lt;complexContent>
                         *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                         *                           &lt;sequence>
                         *                             &lt;element name="AgencyPublic" type="{http://www.w3.org/2001/XMLSchema}double"/>
                         *                             &lt;element name="GrossAgencyPublic" type="{http://www.w3.org/2001/XMLSchema}double"/>
                         *                           &lt;/sequence>
                         *                         &lt;/restriction>
                         *                       &lt;/complexContent>
                         *                     &lt;/complexType>
                         *                   &lt;/element>
                         *                   &lt;element name="Available">
                         *                     &lt;complexType>
                         *                       &lt;complexContent>
                         *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                         *                           &lt;sequence>
                         *                             &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
                         *                             &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string"/>
                         *                           &lt;/sequence>
                         *                         &lt;/restriction>
                         *                       &lt;/complexContent>
                         *                     &lt;/complexType>
                         *                   &lt;/element>
                         *                   &lt;element name="AverageGrossNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                         *                   &lt;element name="AverageGrossTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                         *                   &lt;element name="AverageNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                         *                   &lt;element name="AverageTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                         *                   &lt;element name="CancellationPolicy">
                         *                     &lt;complexType>
                         *                       &lt;complexContent>
                         *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                         *                           &lt;sequence>
                         *                             &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
                         *                             &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string"/>
                         *                             &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}int"/>
                         *                             &lt;element name="DaysToApplyCancellation" type="{http://www.w3.org/2001/XMLSchema}int"/>
                         *                             &lt;element name="NightsPenalty" type="{http://www.w3.org/2001/XMLSchema}int"/>
                         *                           &lt;/sequence>
                         *                         &lt;/restriction>
                         *                       &lt;/complexContent>
                         *                     &lt;/complexType>
                         *                   &lt;/element>
                         *                   &lt;element name="DutyAmount" type="{http://www.w3.org/2001/XMLSchema}int"/>
                         *                   &lt;element name="GrossNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                         *                   &lt;element name="GrossTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                         *                   &lt;element name="Normal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                         *                   &lt;element name="PaxCount" type="{http://www.w3.org/2001/XMLSchema}string"/>
                         *                   &lt;element name="RateKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
                         *                   &lt;element name="RoomsCount" type="{http://www.w3.org/2001/XMLSchema}int"/>
                         *                   &lt;element name="Total" type="{http://www.w3.org/2001/XMLSchema}double"/>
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
                            "rateDetail"
                        })
                        public static class RateDetails {

                            @XmlElement(name = "RateDetail")
                            protected List<QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.RateDetails.RateDetail> rateDetail;

                            /**
                             * Gets the value of the rateDetail property.
                             * 
                             * <p>
                             * This accessor method returns a reference to the live list,
                             * not a snapshot. Therefore any modification you make to the
                             * returned list will be present inside the JAXB object.
                             * This is why there is not a <CODE>set</CODE> method for the rateDetail property.
                             * 
                             * <p>
                             * For example, to add a new item, do as follows:
                             * <pre>
                             *    getRateDetail().add(newItem);
                             * </pre>
                             * 
                             * 
                             * <p>
                             * Objects of the following type(s) are allowed in the list
                             * {@link QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.RateDetails.RateDetail }
                             * 
                             * 
                             */
                            public List<QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.RateDetails.RateDetail> getRateDetail() {
                                if (rateDetail == null) {
                                    rateDetail = new ArrayList<QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.RateDetails.RateDetail>();
                                }
                                return this.rateDetail;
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
                             *         &lt;element name="AgencyPublic">
                             *           &lt;complexType>
                             *             &lt;complexContent>
                             *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                             *                 &lt;sequence>
                             *                   &lt;element name="AgencyPublic" type="{http://www.w3.org/2001/XMLSchema}double"/>
                             *                   &lt;element name="GrossAgencyPublic" type="{http://www.w3.org/2001/XMLSchema}double"/>
                             *                 &lt;/sequence>
                             *               &lt;/restriction>
                             *             &lt;/complexContent>
                             *           &lt;/complexType>
                             *         &lt;/element>
                             *         &lt;element name="Available">
                             *           &lt;complexType>
                             *             &lt;complexContent>
                             *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                             *                 &lt;sequence>
                             *                   &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
                             *                   &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string"/>
                             *                 &lt;/sequence>
                             *               &lt;/restriction>
                             *             &lt;/complexContent>
                             *           &lt;/complexType>
                             *         &lt;/element>
                             *         &lt;element name="AverageGrossNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                             *         &lt;element name="AverageGrossTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                             *         &lt;element name="AverageNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                             *         &lt;element name="AverageTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                             *         &lt;element name="CancellationPolicy">
                             *           &lt;complexType>
                             *             &lt;complexContent>
                             *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                             *                 &lt;sequence>
                             *                   &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
                             *                   &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string"/>
                             *                   &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}int"/>
                             *                   &lt;element name="DaysToApplyCancellation" type="{http://www.w3.org/2001/XMLSchema}int"/>
                             *                   &lt;element name="NightsPenalty" type="{http://www.w3.org/2001/XMLSchema}int"/>
                             *                 &lt;/sequence>
                             *               &lt;/restriction>
                             *             &lt;/complexContent>
                             *           &lt;/complexType>
                             *         &lt;/element>
                             *         &lt;element name="DutyAmount" type="{http://www.w3.org/2001/XMLSchema}int"/>
                             *         &lt;element name="GrossNormal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                             *         &lt;element name="GrossTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                             *         &lt;element name="Normal" type="{http://www.w3.org/2001/XMLSchema}double"/>
                             *         &lt;element name="PaxCount" type="{http://www.w3.org/2001/XMLSchema}string"/>
                             *         &lt;element name="RateKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
                             *         &lt;element name="RoomsCount" type="{http://www.w3.org/2001/XMLSchema}int"/>
                             *         &lt;element name="Total" type="{http://www.w3.org/2001/XMLSchema}double"/>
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
                                "agencyPublic",
                                "available",
                                "averageGrossNormal",
                                "averageGrossTotal",
                                "averageNormal",
                                "averageTotal",
                                "cancellationPolicy",
                                "dutyAmount",
                                "grossNormal",
                                "grossTotal",
                                "normal",
                                "paxCount",
                                "rateKey",
                                "roomsCount",
                                "total"
                            })
                            public static class RateDetail {

                                @XmlElement(name = "Id", required = true)
                                protected String id;
                                @XmlElement(name = "AgencyPublic", required = true)
                                protected QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.RateDetails.RateDetail.AgencyPublic agencyPublic;
                                @XmlElement(name = "Available", required = true)
                                protected QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.RateDetails.RateDetail.Available available;
                                @XmlElement(name = "AverageGrossNormal")
                                protected double averageGrossNormal;
                                @XmlElement(name = "AverageGrossTotal")
                                protected double averageGrossTotal;
                                @XmlElement(name = "AverageNormal")
                                protected double averageNormal;
                                @XmlElement(name = "AverageTotal")
                                protected double averageTotal;
                                @XmlElement(name = "CancellationPolicy", required = true)
                                protected QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.RateDetails.RateDetail.CancellationPolicy cancellationPolicy;
                                @XmlElement(name = "DutyAmount")
                                protected int dutyAmount;
                                @XmlElement(name = "GrossNormal")
                                protected double grossNormal;
                                @XmlElement(name = "GrossTotal")
                                protected double grossTotal;
                                @XmlElement(name = "Normal")
                                protected double normal;
                                @XmlElement(name = "PaxCount", required = true)
                                protected String paxCount;
                                @XmlElement(name = "RateKey", required = true)
                                protected String rateKey;
                                @XmlElement(name = "RoomsCount")
                                protected int roomsCount;
                                @XmlElement(name = "Total")
                                protected double total;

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
                                 * Obtiene el valor de la propiedad agencyPublic.
                                 * 
                                 * @return
                                 *     possible object is
                                 *     {@link QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.RateDetails.RateDetail.AgencyPublic }
                                 *     
                                 */
                                public QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.RateDetails.RateDetail.AgencyPublic getAgencyPublic() {
                                    return agencyPublic;
                                }

                                /**
                                 * Define el valor de la propiedad agencyPublic.
                                 * 
                                 * @param value
                                 *     allowed object is
                                 *     {@link QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.RateDetails.RateDetail.AgencyPublic }
                                 *     
                                 */
                                public void setAgencyPublic(QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.RateDetails.RateDetail.AgencyPublic value) {
                                    this.agencyPublic = value;
                                }

                                /**
                                 * Obtiene el valor de la propiedad available.
                                 * 
                                 * @return
                                 *     possible object is
                                 *     {@link QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.RateDetails.RateDetail.Available }
                                 *     
                                 */
                                public QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.RateDetails.RateDetail.Available getAvailable() {
                                    return available;
                                }

                                /**
                                 * Define el valor de la propiedad available.
                                 * 
                                 * @param value
                                 *     allowed object is
                                 *     {@link QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.RateDetails.RateDetail.Available }
                                 *     
                                 */
                                public void setAvailable(QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.RateDetails.RateDetail.Available value) {
                                    this.available = value;
                                }

                                /**
                                 * Obtiene el valor de la propiedad averageGrossNormal.
                                 * 
                                 */
                                public double getAverageGrossNormal() {
                                    return averageGrossNormal;
                                }

                                /**
                                 * Define el valor de la propiedad averageGrossNormal.
                                 * 
                                 */
                                public void setAverageGrossNormal(double value) {
                                    this.averageGrossNormal = value;
                                }

                                /**
                                 * Obtiene el valor de la propiedad averageGrossTotal.
                                 * 
                                 */
                                public double getAverageGrossTotal() {
                                    return averageGrossTotal;
                                }

                                /**
                                 * Define el valor de la propiedad averageGrossTotal.
                                 * 
                                 */
                                public void setAverageGrossTotal(double value) {
                                    this.averageGrossTotal = value;
                                }

                                /**
                                 * Obtiene el valor de la propiedad averageNormal.
                                 * 
                                 */
                                public double getAverageNormal() {
                                    return averageNormal;
                                }

                                /**
                                 * Define el valor de la propiedad averageNormal.
                                 * 
                                 */
                                public void setAverageNormal(double value) {
                                    this.averageNormal = value;
                                }

                                /**
                                 * Obtiene el valor de la propiedad averageTotal.
                                 * 
                                 */
                                public double getAverageTotal() {
                                    return averageTotal;
                                }

                                /**
                                 * Define el valor de la propiedad averageTotal.
                                 * 
                                 */
                                public void setAverageTotal(double value) {
                                    this.averageTotal = value;
                                }

                                /**
                                 * Obtiene el valor de la propiedad cancellationPolicy.
                                 * 
                                 * @return
                                 *     possible object is
                                 *     {@link QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.RateDetails.RateDetail.CancellationPolicy }
                                 *     
                                 */
                                public QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.RateDetails.RateDetail.CancellationPolicy getCancellationPolicy() {
                                    return cancellationPolicy;
                                }

                                /**
                                 * Define el valor de la propiedad cancellationPolicy.
                                 * 
                                 * @param value
                                 *     allowed object is
                                 *     {@link QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.RateDetails.RateDetail.CancellationPolicy }
                                 *     
                                 */
                                public void setCancellationPolicy(QuoteHotelRate.Hotel.Rooms.Room.MealPlans.MealPlan.RateDetails.RateDetail.CancellationPolicy value) {
                                    this.cancellationPolicy = value;
                                }

                                /**
                                 * Obtiene el valor de la propiedad dutyAmount.
                                 * 
                                 */
                                public int getDutyAmount() {
                                    return dutyAmount;
                                }

                                /**
                                 * Define el valor de la propiedad dutyAmount.
                                 * 
                                 */
                                public void setDutyAmount(int value) {
                                    this.dutyAmount = value;
                                }

                                /**
                                 * Obtiene el valor de la propiedad grossNormal.
                                 * 
                                 */
                                public double getGrossNormal() {
                                    return grossNormal;
                                }

                                /**
                                 * Define el valor de la propiedad grossNormal.
                                 * 
                                 */
                                public void setGrossNormal(double value) {
                                    this.grossNormal = value;
                                }

                                /**
                                 * Obtiene el valor de la propiedad grossTotal.
                                 * 
                                 */
                                public double getGrossTotal() {
                                    return grossTotal;
                                }

                                /**
                                 * Define el valor de la propiedad grossTotal.
                                 * 
                                 */
                                public void setGrossTotal(double value) {
                                    this.grossTotal = value;
                                }

                                /**
                                 * Obtiene el valor de la propiedad normal.
                                 * 
                                 */
                                public double getNormal() {
                                    return normal;
                                }

                                /**
                                 * Define el valor de la propiedad normal.
                                 * 
                                 */
                                public void setNormal(double value) {
                                    this.normal = value;
                                }

                                /**
                                 * Obtiene el valor de la propiedad paxCount.
                                 * 
                                 * @return
                                 *     possible object is
                                 *     {@link String }
                                 *     
                                 */
                                public String getPaxCount() {
                                    return paxCount;
                                }

                                /**
                                 * Define el valor de la propiedad paxCount.
                                 * 
                                 * @param value
                                 *     allowed object is
                                 *     {@link String }
                                 *     
                                 */
                                public void setPaxCount(String value) {
                                    this.paxCount = value;
                                }

                                /**
                                 * Obtiene el valor de la propiedad rateKey.
                                 * 
                                 * @return
                                 *     possible object is
                                 *     {@link String }
                                 *     
                                 */
                                public String getRateKey() {
                                    return rateKey;
                                }

                                /**
                                 * Define el valor de la propiedad rateKey.
                                 * 
                                 * @param value
                                 *     allowed object is
                                 *     {@link String }
                                 *     
                                 */
                                public void setRateKey(String value) {
                                    this.rateKey = value;
                                }

                                /**
                                 * Obtiene el valor de la propiedad roomsCount.
                                 * 
                                 */
                                public int getRoomsCount() {
                                    return roomsCount;
                                }

                                /**
                                 * Define el valor de la propiedad roomsCount.
                                 * 
                                 */
                                public void setRoomsCount(int value) {
                                    this.roomsCount = value;
                                }

                                /**
                                 * Obtiene el valor de la propiedad total.
                                 * 
                                 */
                                public double getTotal() {
                                    return total;
                                }

                                /**
                                 * Define el valor de la propiedad total.
                                 * 
                                 */
                                public void setTotal(double value) {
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
                                 *         &lt;element name="AgencyPublic" type="{http://www.w3.org/2001/XMLSchema}double"/>
                                 *         &lt;element name="GrossAgencyPublic" type="{http://www.w3.org/2001/XMLSchema}double"/>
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
                                    "agencyPublic",
                                    "grossAgencyPublic"
                                })
                                public static class AgencyPublic {

                                    @XmlElement(name = "AgencyPublic")
                                    protected double agencyPublic;
                                    @XmlElement(name = "GrossAgencyPublic")
                                    protected double grossAgencyPublic;

                                    /**
                                     * Obtiene el valor de la propiedad agencyPublic.
                                     * 
                                     */
                                    public double getAgencyPublic() {
                                        return agencyPublic;
                                    }

                                    /**
                                     * Define el valor de la propiedad agencyPublic.
                                     * 
                                     */
                                    public void setAgencyPublic(double value) {
                                        this.agencyPublic = value;
                                    }

                                    /**
                                     * Obtiene el valor de la propiedad grossAgencyPublic.
                                     * 
                                     */
                                    public double getGrossAgencyPublic() {
                                        return grossAgencyPublic;
                                    }

                                    /**
                                     * Define el valor de la propiedad grossAgencyPublic.
                                     * 
                                     */
                                    public void setGrossAgencyPublic(double value) {
                                        this.grossAgencyPublic = value;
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
                                 *         &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
                                 *         &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
                                    "status"
                                })
                                public static class Available {

                                    @XmlElement(name = "Id")
                                    protected int id;
                                    @XmlElement(name = "Status", required = true)
                                    protected String status;

                                    /**
                                     * Obtiene el valor de la propiedad id.
                                     * 
                                     */
                                    public int getId() {
                                        return id;
                                    }

                                    /**
                                     * Define el valor de la propiedad id.
                                     * 
                                     */
                                    public void setId(int value) {
                                        this.id = value;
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
                                 *         &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
                                 *         &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string"/>
                                 *         &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}int"/>
                                 *         &lt;element name="DaysToApplyCancellation" type="{http://www.w3.org/2001/XMLSchema}int"/>
                                 *         &lt;element name="NightsPenalty" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
                                    "description",
                                    "amount",
                                    "daysToApplyCancellation",
                                    "nightsPenalty"
                                })
                                public static class CancellationPolicy {

                                    @XmlElement(name = "Id")
                                    protected int id;
                                    @XmlElement(name = "Description", required = true)
                                    protected String description;
                                    @XmlElement(name = "Amount")
                                    protected double amount;
                                    @XmlElement(name = "DaysToApplyCancellation")
                                    protected int daysToApplyCancellation;
                                    @XmlElement(name = "NightsPenalty")
                                    protected int nightsPenalty;

                                    /**
                                     * Obtiene el valor de la propiedad id.
                                     * 
                                     */
                                    public int getId() {
                                        return id;
                                    }

                                    /**
                                     * Define el valor de la propiedad id.
                                     * 
                                     */
                                    public void setId(int value) {
                                        this.id = value;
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
                                     * Obtiene el valor de la propiedad amount.
                                     * 
                                     */
                                    public double getAmount() {
                                        return amount;
                                    }

                                    /**
                                     * Define el valor de la propiedad amount.
                                     * 
                                     */
                                    public void setAmount(double value) {
                                        this.amount = value;
                                    }

                                    /**
                                     * Obtiene el valor de la propiedad daysToApplyCancellation.
                                     * 
                                     */
                                    public int getDaysToApplyCancellation() {
                                        return daysToApplyCancellation;
                                    }

                                    /**
                                     * Define el valor de la propiedad daysToApplyCancellation.
                                     * 
                                     */
                                    public void setDaysToApplyCancellation(int value) {
                                        this.daysToApplyCancellation = value;
                                    }

                                    /**
                                     * Obtiene el valor de la propiedad nightsPenalty.
                                     * 
                                     */
                                    public int getNightsPenalty() {
                                        return nightsPenalty;
                                    }

                                    /**
                                     * Define el valor de la propiedad nightsPenalty.
                                     * 
                                     */
                                    public void setNightsPenalty(int value) {
                                        this.nightsPenalty = value;
                                    }

                                }

                            }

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
                 *         &lt;element name="Service" maxOccurs="unbounded" minOccurs="0">
                 *           &lt;complexType>
                 *             &lt;complexContent>
                 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
                 *                 &lt;sequence>
                 *                   &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                   &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                   &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                   &lt;element name="ExtraCharge" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                   &lt;element name="Image" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *                   &lt;element name="Order" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
                    "service"
                })
                public static class Services {

                    @XmlElement(name = "Service")
                    protected List<QuoteHotelRate.Hotel.Rooms.Room.Services.Service> service;

                    /**
                     * Gets the value of the service property.
                     * 
                     * <p>
                     * This accessor method returns a reference to the live list,
                     * not a snapshot. Therefore any modification you make to the
                     * returned list will be present inside the JAXB object.
                     * This is why there is not a <CODE>set</CODE> method for the service property.
                     * 
                     * <p>
                     * For example, to add a new item, do as follows:
                     * <pre>
                     *    getService().add(newItem);
                     * </pre>
                     * 
                     * 
                     * <p>
                     * Objects of the following type(s) are allowed in the list
                     * {@link QuoteHotelRate.Hotel.Rooms.Room.Services.Service }
                     * 
                     * 
                     */
                    public List<QuoteHotelRate.Hotel.Rooms.Room.Services.Service> getService() {
                        if (service == null) {
                            service = new ArrayList<QuoteHotelRate.Hotel.Rooms.Room.Services.Service>();
                        }
                        return this.service;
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
                     *         &lt;element name="ExtraCharge" type="{http://www.w3.org/2001/XMLSchema}string"/>
                     *         &lt;element name="Image" type="{http://www.w3.org/2001/XMLSchema}string"/>
                     *         &lt;element name="Order" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
                        "extraCharge",
                        "image",
                        "order"
                    })
                    public static class Service {

                        @XmlElement(name = "Id", required = true)
                        protected String id;
                        @XmlElement(name = "Name", required = true)
                        protected String name;
                        @XmlElement(name = "Description", required = true)
                        protected String description;
                        @XmlElement(name = "ExtraCharge", required = true)
                        protected String extraCharge;
                        @XmlElement(name = "Image", required = true)
                        protected String image;
                        @XmlElement(name = "Order")
                        protected int order;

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
                         * Obtiene el valor de la propiedad extraCharge.
                         * 
                         * @return
                         *     possible object is
                         *     {@link String }
                         *     
                         */
                        public String getExtraCharge() {
                            return extraCharge;
                        }

                        /**
                         * Define el valor de la propiedad extraCharge.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link String }
                         *     
                         */
                        public void setExtraCharge(String value) {
                            this.extraCharge = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad image.
                         * 
                         * @return
                         *     possible object is
                         *     {@link String }
                         *     
                         */
                        public String getImage() {
                            return image;
                        }

                        /**
                         * Define el valor de la propiedad image.
                         * 
                         * @param value
                         *     allowed object is
                         *     {@link String }
                         *     
                         */
                        public void setImage(String value) {
                            this.image = value;
                        }

                        /**
                         * Obtiene el valor de la propiedad order.
                         * 
                         */
                        public int getOrder() {
                            return order;
                        }

                        /**
                         * Define el valor de la propiedad order.
                         * 
                         */
                        public void setOrder(int value) {
                            this.order = value;
                        }

                    }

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
         *         &lt;element name="Service" maxOccurs="unbounded" minOccurs="0">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="ExtraCharge" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="Order" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
            "service"
        })
        public static class Services {

            @XmlElement(name = "Service")
            protected List<QuoteHotelRate.Hotel.Services.Service> service;

            /**
             * Gets the value of the service property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the JAXB object.
             * This is why there is not a <CODE>set</CODE> method for the service property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getService().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link QuoteHotelRate.Hotel.Services.Service }
             * 
             * 
             */
            public List<QuoteHotelRate.Hotel.Services.Service> getService() {
                if (service == null) {
                    service = new ArrayList<QuoteHotelRate.Hotel.Services.Service>();
                }
                return this.service;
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
             *         &lt;element name="ExtraCharge" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="Order" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
                "extraCharge",
                "order"
            })
            public static class Service {

                @XmlElement(name = "Id", required = true)
                protected String id;
                @XmlElement(name = "ExtraCharge", required = true)
                protected String extraCharge;
                @XmlElement(name = "Order")
                protected int order;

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
                 * Obtiene el valor de la propiedad extraCharge.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getExtraCharge() {
                    return extraCharge;
                }

                /**
                 * Define el valor de la propiedad extraCharge.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setExtraCharge(String value) {
                    this.extraCharge = value;
                }

                /**
                 * Obtiene el valor de la propiedad order.
                 * 
                 */
                public int getOrder() {
                    return order;
                }

                /**
                 * Define el valor de la propiedad order.
                 * 
                 */
                public void setOrder(int value) {
                    this.order = value;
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
         *         &lt;element name="Theme" maxOccurs="unbounded" minOccurs="0">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
            "theme"
        })
        public static class Themes {

            @XmlElement(name = "Theme")
            protected List<QuoteHotelRate.Hotel.Themes.Theme> theme;

            /**
             * Gets the value of the theme property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the JAXB object.
             * This is why there is not a <CODE>set</CODE> method for the theme property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getTheme().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link QuoteHotelRate.Hotel.Themes.Theme }
             * 
             * 
             */
            public List<QuoteHotelRate.Hotel.Themes.Theme> getTheme() {
                if (theme == null) {
                    theme = new ArrayList<QuoteHotelRate.Hotel.Themes.Theme>();
                }
                return this.theme;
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
                "id"
            })
            public static class Theme {

                @XmlElement(name = "Id", required = true)
                protected String id;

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

        }


		public String getAdditionalCharges() {
			return additionalCharges;
		}

		public void setAdditionalCharges(String additionalCharges) {
			this.additionalCharges = additionalCharges;
		}   
        
    }
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "id",
        "name",
        "description",
        "data"
    })
    public static class Error {
    	@XmlElement(name = "Id")
        protected int id;
        @XmlElement(name = "Name")
        protected String name;
        @XmlElement(name = "Description")
        protected String description;
        @XmlElement(name = "Data")
        protected String data;
        
		public int getId() {
			return id;
		}
		public void setId(int id) {
			this.id = id;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getDescription() {
			return description;
		}
		public void setDescription(String description) {
			this.description = description;
		}
		public String getData() {
			return data;
		}
		public void setData(String data) {
			this.data = data;
		}
    }

}
