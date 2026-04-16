//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.2.8-b130911.1802 
// Visite <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2017.06.12 a las 06:50:12 PM CDT 
//


package com.geo.geoservice;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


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
 *         &lt;element name="geoplugin_request" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="geoplugin_status" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="geoplugin_credit" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="geoplugin_city" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="geoplugin_region" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="geoplugin_areaCode" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="geoplugin_dmaCode" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="geoplugin_countryCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="geoplugin_countryName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="geoplugin_continentCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="geoplugin_latitude" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *         &lt;element name="geoplugin_longitude" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *         &lt;element name="geoplugin_regionCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="geoplugin_regionName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="geoplugin_currencyCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="geoplugin_currencySymbol" type="{http://www.w3.org/2001/XMLSchema}anyType"/>
 *         &lt;element name="geoplugin_currencySymbol_UTF8" type="{http://www.w3.org/2001/XMLSchema}anyType"/>
 *         &lt;element name="geoplugin_currencyConverter" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
    "geopluginRequest",
    "geopluginStatus",
    "geopluginCredit",
    "geopluginCity",
    "geopluginRegion",
    "geopluginAreaCode",
    "geopluginDmaCode",
    "geopluginCountryCode",
    "geopluginCountryName",
    "geopluginContinentCode",
    "geopluginLatitude",
    "geopluginLongitude",
    "geopluginRegionCode",
    "geopluginRegionName",
    "geopluginCurrencyCode",
    "geopluginCurrencySymbol",
    "geopluginCurrencySymbolUTF8",
    "geopluginCurrencyConverter"
})
@XmlRootElement(name = "geoPlugin")
public class GeoPlugin {

    @XmlElement(name = "geoplugin_request", required = true)
    protected String geopluginRequest;
    @XmlElement(name = "geoplugin_status")
    protected int geopluginStatus;
    @XmlElement(name = "geoplugin_credit", required = true)
    protected String geopluginCredit;
    @XmlElement(name = "geoplugin_city", required = true)
    protected String geopluginCity;
    @XmlElement(name = "geoplugin_region", required = true)
    protected String geopluginRegion;
    @XmlElement(name = "geoplugin_areaCode")
    protected int geopluginAreaCode;
    @XmlElement(name = "geoplugin_dmaCode")
    protected int geopluginDmaCode;
    @XmlElement(name = "geoplugin_countryCode", required = true)
    protected String geopluginCountryCode;
    @XmlElement(name = "geoplugin_countryName", required = true)
    protected String geopluginCountryName;
    @XmlElement(name = "geoplugin_continentCode", required = true)
    protected String geopluginContinentCode;
    @XmlElement(name = "geoplugin_latitude")
    protected double geopluginLatitude;
    @XmlElement(name = "geoplugin_longitude")
    protected double geopluginLongitude;
    @XmlElement(name = "geoplugin_regionCode", required = true)
    protected String geopluginRegionCode;
    @XmlElement(name = "geoplugin_regionName", required = true)
    protected String geopluginRegionName;
    @XmlElement(name = "geoplugin_currencyCode", required = true)
    protected String geopluginCurrencyCode;
    @XmlElement(name = "geoplugin_currencySymbol", required = true)
    protected Object geopluginCurrencySymbol;
    @XmlElement(name = "geoplugin_currencySymbol_UTF8", required = true)
    protected Object geopluginCurrencySymbolUTF8;
    @XmlElement(name = "geoplugin_currencyConverter", required = true)
    protected String geopluginCurrencyConverter;

    /**
     * Obtiene el valor de la propiedad geopluginRequest.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGeopluginRequest() {
        return geopluginRequest;
    }

    /**
     * Define el valor de la propiedad geopluginRequest.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGeopluginRequest(String value) {
        this.geopluginRequest = value;
    }

    /**
     * Obtiene el valor de la propiedad geopluginStatus.
     * 
     */
    public int getGeopluginStatus() {
        return geopluginStatus;
    }

    /**
     * Define el valor de la propiedad geopluginStatus.
     * 
     */
    public void setGeopluginStatus(int value) {
        this.geopluginStatus = value;
    }

    /**
     * Obtiene el valor de la propiedad geopluginCredit.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGeopluginCredit() {
        return geopluginCredit;
    }

    /**
     * Define el valor de la propiedad geopluginCredit.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGeopluginCredit(String value) {
        this.geopluginCredit = value;
    }

    /**
     * Obtiene el valor de la propiedad geopluginCity.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGeopluginCity() {
        return geopluginCity;
    }

    /**
     * Define el valor de la propiedad geopluginCity.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGeopluginCity(String value) {
        this.geopluginCity = value;
    }

    /**
     * Obtiene el valor de la propiedad geopluginRegion.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGeopluginRegion() {
        return geopluginRegion;
    }

    /**
     * Define el valor de la propiedad geopluginRegion.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGeopluginRegion(String value) {
        this.geopluginRegion = value;
    }

    /**
     * Obtiene el valor de la propiedad geopluginAreaCode.
     * 
     */
    public int getGeopluginAreaCode() {
        return geopluginAreaCode;
    }

    /**
     * Define el valor de la propiedad geopluginAreaCode.
     * 
     */
    public void setGeopluginAreaCode(int value) {
        this.geopluginAreaCode = value;
    }

    /**
     * Obtiene el valor de la propiedad geopluginDmaCode.
     * 
     */
    public int getGeopluginDmaCode() {
        return geopluginDmaCode;
    }

    /**
     * Define el valor de la propiedad geopluginDmaCode.
     * 
     */
    public void setGeopluginDmaCode(int value) {
        this.geopluginDmaCode = value;
    }

    /**
     * Obtiene el valor de la propiedad geopluginCountryCode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGeopluginCountryCode() {
        return geopluginCountryCode;
    }

    /**
     * Define el valor de la propiedad geopluginCountryCode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGeopluginCountryCode(String value) {
        this.geopluginCountryCode = value;
    }

    /**
     * Obtiene el valor de la propiedad geopluginCountryName.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGeopluginCountryName() {
        return geopluginCountryName;
    }

    /**
     * Define el valor de la propiedad geopluginCountryName.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGeopluginCountryName(String value) {
        this.geopluginCountryName = value;
    }

    /**
     * Obtiene el valor de la propiedad geopluginContinentCode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGeopluginContinentCode() {
        return geopluginContinentCode;
    }

    /**
     * Define el valor de la propiedad geopluginContinentCode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGeopluginContinentCode(String value) {
        this.geopluginContinentCode = value;
    }

    /**
     * Obtiene el valor de la propiedad geopluginLatitude.
     * 
     */
    public double getGeopluginLatitude() {
        return geopluginLatitude;
    }

    /**
     * Define el valor de la propiedad geopluginLatitude.
     * 
     */
    public void setGeopluginLatitude(double value) {
        this.geopluginLatitude = value;
    }

    /**
     * Obtiene el valor de la propiedad geopluginLongitude.
     * 
     */
    public double getGeopluginLongitude() {
        return geopluginLongitude;
    }

    /**
     * Define el valor de la propiedad geopluginLongitude.
     * 
     */
    public void setGeopluginLongitude(double value) {
        this.geopluginLongitude = value;
    }

    /**
     * Obtiene el valor de la propiedad geopluginRegionCode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGeopluginRegionCode() {
        return geopluginRegionCode;
    }

    /**
     * Define el valor de la propiedad geopluginRegionCode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGeopluginRegionCode(String value) {
        this.geopluginRegionCode = value;
    }

    /**
     * Obtiene el valor de la propiedad geopluginRegionName.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGeopluginRegionName() {
        return geopluginRegionName;
    }

    /**
     * Define el valor de la propiedad geopluginRegionName.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGeopluginRegionName(String value) {
        this.geopluginRegionName = value;
    }

    /**
     * Obtiene el valor de la propiedad geopluginCurrencyCode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGeopluginCurrencyCode() {
        return geopluginCurrencyCode;
    }

    /**
     * Define el valor de la propiedad geopluginCurrencyCode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGeopluginCurrencyCode(String value) {
        this.geopluginCurrencyCode = value;
    }

    /**
     * Obtiene el valor de la propiedad geopluginCurrencySymbol.
     * 
     * @return
     *     possible object is
     *     {@link Object }
     *     
     */
    public Object getGeopluginCurrencySymbol() {
        return geopluginCurrencySymbol;
    }

    /**
     * Define el valor de la propiedad geopluginCurrencySymbol.
     * 
     * @param value
     *     allowed object is
     *     {@link Object }
     *     
     */
    public void setGeopluginCurrencySymbol(Object value) {
        this.geopluginCurrencySymbol = value;
    }

    /**
     * Obtiene el valor de la propiedad geopluginCurrencySymbolUTF8.
     * 
     * @return
     *     possible object is
     *     {@link Object }
     *     
     */
    public Object getGeopluginCurrencySymbolUTF8() {
        return geopluginCurrencySymbolUTF8;
    }

    /**
     * Define el valor de la propiedad geopluginCurrencySymbolUTF8.
     * 
     * @param value
     *     allowed object is
     *     {@link Object }
     *     
     */
    public void setGeopluginCurrencySymbolUTF8(Object value) {
        this.geopluginCurrencySymbolUTF8 = value;
    }

    /**
     * Obtiene el valor de la propiedad geopluginCurrencyConverter.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGeopluginCurrencyConverter() {
        return geopluginCurrencyConverter;
    }

    /**
     * Define el valor de la propiedad geopluginCurrencyConverter.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGeopluginCurrencyConverter(String value) {
        this.geopluginCurrencyConverter = value;
    }

}
