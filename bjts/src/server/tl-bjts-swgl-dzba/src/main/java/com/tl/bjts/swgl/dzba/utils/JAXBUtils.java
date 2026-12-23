package com.tl.bjts.swgl.dzba.utils;

import com.sun.xml.internal.bind.marshaller.CharacterEscapeHandler;
import org.w3c.dom.Node;
import org.xml.sax.InputSource;
import org.xml.sax.XMLReader;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;
import javax.xml.parsers.SAXParserFactory;
import javax.xml.stream.XMLOutputFactory;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;
import javax.xml.transform.Source;
import javax.xml.transform.sax.SAXSource;
import java.io.*;

/**
 * 说明：${DESCRIPTION}
 * 作者：王兆阳
 * 日期：2018-03-22
 **/

public class JAXBUtils {

        @SuppressWarnings("unused")
        private static final JAXBContext getJAXBContext(Class<?> c){
            JAXBContext jaxbContext=null;
            try {
                jaxbContext = JAXBContext.newInstance(c);
            } catch (JAXBException e) {
                e.printStackTrace();
            }
            return jaxbContext;
        }



        /**
         * 将报文节点反序列化为实体类
         * @param obj
         * @param xml
         * @return
         */
        public static final Object stringXmlToModel(Object obj,String xml){
            StringReader sr = new StringReader(xml);
            InputSource is = new InputSource(sr);
            JAXBContext jaxbContext = getJAXBContext(obj.getClass());
            try {
                //得到反序列化实例Unmarshaller
                Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
                obj= unmarshaller.unmarshal(is);
            } catch (JAXBException e) {
                e.printStackTrace();
            }

            return obj;
        }

        /**
         * 将实体类转序列化为对应String类型xml节点
         * @param obj
         * @return
         */
        public static final String modelToStringXML(Object obj){
            Marshaller marshaller = getMarshaller(obj.getClass());

            ByteArrayOutputStream baos = null;
            try {
                baos = new ByteArrayOutputStream();
                XMLOutputFactory xmlOutputFactory = XMLOutputFactory.newFactory();
                XMLStreamWriter xmlStreamWriter = xmlOutputFactory.createXMLStreamWriter(baos, (String) marshaller.getProperty(Marshaller.JAXB_ENCODING));
                xmlStreamWriter.writeStartDocument("gb2312", "1.0");
                marshaller.marshal(obj, xmlStreamWriter);
                xmlStreamWriter.writeEndDocument();
                xmlStreamWriter.close();
                return baos.toString("gb2312");
            } catch (JAXBException e) {
                e.printStackTrace();
            }catch (XMLStreamException e){
                e.printStackTrace();
            }catch (UnsupportedEncodingException e){
                e.printStackTrace();
            }
            return baos.toString();

        }



        /**
         * 将实体类转序列化为对应node节点
         * @param obj   实体类
         * @param node  创建的新节点
         * @return
         */
        public static final Node modelToNode(Object obj,Node node){
            Marshaller marshaller = getMarshaller(obj.getClass());
            try {
                marshaller.marshal(obj, node);
            } catch (JAXBException e) {
                e.printStackTrace();
            }

            return node;
        }

        private static Marshaller getMarshaller(Class<?> c){
            JAXBContext jaxbContext = getJAXBContext(c);
            Marshaller marshaller = null;
            try {
                marshaller = jaxbContext.createMarshaller();
//                marshaller.setProperty(Marshaller.JAXB_ENCODING, "gb2312");
                marshaller.setProperty(Marshaller.JAXB_ENCODING, "gb2312");
                marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
                marshaller.setProperty(Marshaller.JAXB_FRAGMENT, true);
                marshaller.setListener(new MarshallerListener());

                marshaller.setProperty("com.sun.xml.internal.bind.marshaller.CharacterEscapeHandler",
                        new CharacterEscapeHandler() {
                            @Override
                            public void escape(char[] ch, int start,int length, boolean isAttVal,
                                               Writer writer) throws IOException {
                                writer.write(ch, start, length);
                            }
                        });
            } catch (JAXBException e) {
                e.printStackTrace();
            }
            return marshaller;
        }


    /**
     * 将报文节点反序列化为实体类,忽略namespace
     * @param obj
     * @param xml
     * @return
     */
    public static final Object stringXmlToModelIgnoreNS(Object obj,String xml){
        StringReader sr = new StringReader(xml);
        JAXBContext jaxbContext = getJAXBContext(obj.getClass());
        try {
            SAXParserFactory sax = SAXParserFactory.newInstance();
            sax.setNamespaceAware(false);
            XMLReader xmlReader = sax.newSAXParser().getXMLReader();
            Source source = new SAXSource(xmlReader, new InputSource(sr));

            //得到反序列化实例Unmarshaller
            Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
            obj= unmarshaller.unmarshal(source);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return obj;
    }
}
