//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.2.8-b130911.1802 
// Visite <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2018.04.20 a las 01:04:03 PM CDT 
//


package com.contravel.globalizer.hotelbeds.ratecomments;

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
 *                 &lt;attribute name="processTime" type="{http://www.w3.org/2001/XMLSchema}int" />
 *                 &lt;attribute name="timestamp" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                 &lt;attribute name="requestHost" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                 &lt;attribute name="serverId" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                 &lt;attribute name="environment" type="{http://www.w3.org/2001/XMLSchema}string" />
 *                 &lt;attribute name="release" type="{http://www.w3.org/2001/XMLSchema}string" />
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="rateComments">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="rateComment" maxOccurs="unbounded">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="description" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                           &lt;/sequence>
 *                           &lt;attribute name="dateEnd" type="{http://www.w3.org/2001/XMLSchema}date" />
 *                           &lt;attribute name="dateStart" type="{http://www.w3.org/2001/XMLSchema}date" />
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
 *       &lt;attribute name="date" type="{http://www.w3.org/2001/XMLSchema}date" />
 *       &lt;attribute name="incoming" type="{http://www.w3.org/2001/XMLSchema}int" />
 *       &lt;attribute name="code" type="{http://www.w3.org/2001/XMLSchema}int" />
 *       &lt;attribute name="hotel" type="{http://www.w3.org/2001/XMLSchema}int" />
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
    "rateComments"
})
@XmlRootElement(name = "rateCommentDetailsRS")
public class RateCommentDetailsRS {

    @XmlElement(required = true)
    protected RateCommentDetailsRS.AuditData auditData;
    @XmlElement(required = true)
    protected RateCommentDetailsRS.RateComments rateComments;
    @XmlAttribute(name = "date")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar date;
    @XmlAttribute(name = "incoming")
    protected Integer incoming;
    @XmlAttribute(name = "code")
    protected Integer code;
    @XmlAttribute(name = "hotel")
    protected Integer hotel;

    /**
     * Obtiene el valor de la propiedad auditData.
     * 
     * @return
     *     possible object is
     *     {@link RateCommentDetailsRS.AuditData }
     *     
     */
    public RateCommentDetailsRS.AuditData getAuditData() {
        return auditData;
    }

    /**
     * Define el valor de la propiedad auditData.
     * 
     * @param value
     *     allowed object is
     *     {@link RateCommentDetailsRS.AuditData }
     *     
     */
    public void setAuditData(RateCommentDetailsRS.AuditData value) {
        this.auditData = value;
    }

    /**
     * Obtiene el valor de la propiedad rateComments.
     * 
     * @return
     *     possible object is
     *     {@link RateCommentDetailsRS.RateComments }
     *     
     */
    public RateCommentDetailsRS.RateComments getRateComments() {
        return rateComments;
    }

    /**
     * Define el valor de la propiedad rateComments.
     * 
     * @param value
     *     allowed object is
     *     {@link RateCommentDetailsRS.RateComments }
     *     
     */
    public void setRateComments(RateCommentDetailsRS.RateComments value) {
        this.rateComments = value;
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
     * Obtiene el valor de la propiedad incoming.
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getIncoming() {
        return incoming;
    }

    /**
     * Define el valor de la propiedad incoming.
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setIncoming(Integer value) {
        this.incoming = value;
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
     * Obtiene el valor de la propiedad hotel.
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getHotel() {
        return hotel;
    }

    /**
     * Define el valor de la propiedad hotel.
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setHotel(Integer value) {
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
     *       &lt;attribute name="processTime" type="{http://www.w3.org/2001/XMLSchema}int" />
     *       &lt;attribute name="timestamp" type="{http://www.w3.org/2001/XMLSchema}string" />
     *       &lt;attribute name="requestHost" type="{http://www.w3.org/2001/XMLSchema}string" />
     *       &lt;attribute name="serverId" type="{http://www.w3.org/2001/XMLSchema}string" />
     *       &lt;attribute name="environment" type="{http://www.w3.org/2001/XMLSchema}string" />
     *       &lt;attribute name="release" type="{http://www.w3.org/2001/XMLSchema}string" />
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
        protected Integer processTime;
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

        /**
         * Obtiene el valor de la propiedad processTime.
         * 
         * @return
         *     possible object is
         *     {@link Integer }
         *     
         */
        public Integer getProcessTime() {
            return processTime;
        }

        /**
         * Define el valor de la propiedad processTime.
         * 
         * @param value
         *     allowed object is
         *     {@link Integer }
         *     
         */
        public void setProcessTime(Integer value) {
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
     *         &lt;element name="rateComment" maxOccurs="unbounded">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="description" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                 &lt;/sequence>
     *                 &lt;attribute name="dateEnd" type="{http://www.w3.org/2001/XMLSchema}date" />
     *                 &lt;attribute name="dateStart" type="{http://www.w3.org/2001/XMLSchema}date" />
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
        "rateComment"
    })
    public static class RateComments {

        @XmlElement(required = true)
        protected List<RateCommentDetailsRS.RateComments.RateComment> rateComment;

        /**
         * Gets the value of the rateComment property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the rateComment property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getRateComment().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link RateCommentDetailsRS.RateComments.RateComment }
         * 
         * 
         */
        public List<RateCommentDetailsRS.RateComments.RateComment> getRateComment() {
            if (rateComment == null) {
                rateComment = new ArrayList<RateCommentDetailsRS.RateComments.RateComment>();
            }
            return this.rateComment;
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
         *         &lt;element name="description" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *       &lt;/sequence>
         *       &lt;attribute name="dateEnd" type="{http://www.w3.org/2001/XMLSchema}date" />
         *       &lt;attribute name="dateStart" type="{http://www.w3.org/2001/XMLSchema}date" />
         *     &lt;/restriction>
         *   &lt;/complexContent>
         * &lt;/complexType>
         * </pre>
         * 
         * 
         */
        @XmlAccessorType(XmlAccessType.FIELD)
        @XmlType(name = "", propOrder = {
            "description"
        })
        public static class RateComment {

            @XmlElement(required = true)
            protected String description;
            @XmlAttribute(name = "dateEnd")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar dateEnd;
            @XmlAttribute(name = "dateStart")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar dateStart;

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
             * Obtiene el valor de la propiedad dateEnd.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getDateEnd() {
                return dateEnd;
            }

            /**
             * Define el valor de la propiedad dateEnd.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setDateEnd(XMLGregorianCalendar value) {
                this.dateEnd = value;
            }

            /**
             * Obtiene el valor de la propiedad dateStart.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getDateStart() {
                return dateStart;
            }

            /**
             * Define el valor de la propiedad dateStart.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setDateStart(XMLGregorianCalendar value) {
                this.dateStart = value;
            }

        }

    }

}
