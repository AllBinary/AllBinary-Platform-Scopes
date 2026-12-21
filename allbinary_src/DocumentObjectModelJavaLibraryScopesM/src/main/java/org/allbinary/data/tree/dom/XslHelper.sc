#
# *
# * AllBinary Open License Version 1
# * Copyright (c) 2011 AllBinary
# * 
# * By agreeing to this license you and any business entity you represent are
# * legally bound to the AllBinary Open License Version 1 legal agreement.
# * 
# * You may obtain the AllBinary Open License Version 1 legal agreement from
# * AllBinary or the root directory of AllBinary's AllBinary Platform repository.
# * 
# * Created By: Travis Berthelot
# *   
# 
# Generated Code Do Not Modify
# jpackage org.allbinary.data.tree.dom
# jclass XslHelper extends Object
# jfield XslHelper processor
global XslHelper__sinit = 0:i64
global XslHelper__sv_instance = 0:i64
# jsig XslHelper__sget_instance -> i64
fn XslHelper__sget_instance ()
    returning i64
    (XslHelper__clinit)
    return (deref XslHelper__sv_instance)
# jsig XslHelper__sset_instance i64 -> i64
fn XslHelper__sset_instance (v)
    returning i64
    let v = (jI v)
    (XslHelper__clinit)
    XslHelper__sv_instance = v
    return v
# jsig XslHelper__clinit -> i64
fn XslHelper__clinit ()
    returning i64
    if ((deref XslHelper__sinit) != 0:i64)
        return 0:i64
    XslHelper__sinit = 1:i64
    (Object__clinit)
    XslHelper__sv_instance = (XslHelper__new_0)
    return 0:i64
# jsig XslHelper__initFields i64 -> i64
fn XslHelper__initFields (this)
    returning i64
    let this = (jI this)
    (XslHelper__uset_processor this (XslHelper_Processor__sget_JAXP))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig XslHelper__m_getProcessor_0 i64 -> i64
fn XslHelper__m_getProcessor_0 (this)
    returning i64
    let this = (jI this)
    return (XslHelper__uget_processor this)
# jsig XslHelper__m_setProcessor_1__pO__xXslHelper_Processor i64 i64 -> i64
fn XslHelper__m_setProcessor_1__pO__xXslHelper_Processor (this p_processor)
    returning i64
    let this = (jI this)
    let p_processor = (jI p_processor)
    local l_processor : i64 = p_processor
    (XslHelper__uset_processor this (Objects__s_requireNonNull_1__hO__xXslHelper_Processor (deref l_processor)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig XslHelper__m_newTransformerFactory_0 i64 -> i64
fn XslHelper__m_newTransformerFactory_0 (this)
    returning i64
    let this = (jI this)
    return (jm_newTransformerFactory_0 (XslHelper__uget_processor this))
# jsig XslHelper__s_getInstance_0 -> i64
fn XslHelper__s_getInstance_0 ()
    returning i64
    (XslHelper__clinit)
    return (XslHelper__sget_instance)
# jsig XslHelper__init_0 i64 -> i64
fn XslHelper__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (XslHelper__initFields this)
    return 0:i64
# jsig XslHelper__new_0 -> i64
fn XslHelper__new_0 ()
    returning i64
    (XslHelper__clinit)
    local this : i64 = (jnew (deref jcid_XslHelper) (deref jsize_XslHelper))
    (XslHelper__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig XslHelper__m_translate_3__pOOO__xStreamSource_StreamSource_StreamResult i64 i64 i64 i64 -> i64
fn XslHelper__m_translate_3__pOOO__xStreamSource_StreamSource_StreamResult (this p_xsltStreamSource p_xmlStreamSource p_streamResult)
    returning i64
    let this = (jI this)
    let p_xsltStreamSource = (jI p_xsltStreamSource)
    let p_xmlStreamSource = (jI p_xmlStreamSource)
    let p_streamResult = (jI p_streamResult)
    local l_xsltStreamSource : i64 = p_xsltStreamSource
    local l_xmlStreamSource : i64 = p_xmlStreamSource
    local l_streamResult : i64 = p_streamResult
    loop ()
        local l_transformerFactory : i64 = (jm_newTransformerFactory_0 this)
        if ((deref jexc) != 0:i64)
            break;
        local l_transformer : i64 = (jm_newTransformer_1__hO__xStreamSource (deref l_transformerFactory) (deref l_xsltStreamSource))
        if ((deref jexc) != 0:i64)
            break;
        (jm_transform_2__hOO__xStreamSource_StreamResult (deref l_transformer) (deref l_xmlStreamSource) (deref l_streamResult))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_getOutputStream_0 (deref l_streamResult))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig XslHelper__m_translate_4__pOOOO__xURIResolver_StreamSource_StreamSource_StreamResult i64 i64 i64 i64 i64 -> i64
fn XslHelper__m_translate_4__pOOOO__xURIResolver_StreamSource_StreamSource_StreamResult (this p_resolver p_xsltStreamSource p_xmlStreamSource p_streamResult)
    returning i64
    let this = (jI this)
    let p_resolver = (jI p_resolver)
    let p_xsltStreamSource = (jI p_xsltStreamSource)
    let p_xmlStreamSource = (jI p_xmlStreamSource)
    let p_streamResult = (jI p_streamResult)
    local l_resolver : i64 = p_resolver
    local l_xsltStreamSource : i64 = p_xsltStreamSource
    local l_xmlStreamSource : i64 = p_xmlStreamSource
    local l_streamResult : i64 = p_streamResult
    loop ()
        local l_tFactory : i64 = (jm_newTransformerFactory_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (jm_setURIResolver_1__hO__xURIResolver (deref l_tFactory) (deref l_resolver))
        if ((deref jexc) != 0:i64)
            break;
        local l_transformer : i64 = (jm_newTransformer_1__hO__xStreamSource (deref l_tFactory) (deref l_xsltStreamSource))
        if ((deref jexc) != 0:i64)
            break;
        (jm_transform_2__hOO__xStreamSource_StreamResult (deref l_transformer) (deref l_xmlStreamSource) (deref l_streamResult))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_getOutputStream_0 (deref l_streamResult))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig XslHelper__m_translateTemplate_2__pOO__xTemplates_StreamSource i64 i64 i64 -> i64
fn XslHelper__m_translateTemplate_2__pOO__xTemplates_StreamSource (this p_templates p_xmlStreamSource)
    returning i64
    let this = (jI this)
    let p_templates = (jI p_templates)
    let p_xmlStreamSource = (jI p_xmlStreamSource)
    local l_templates : i64 = p_templates
    local l_xmlStreamSource : i64 = p_xmlStreamSource
    loop ()
        local l_outputStream : i64 = (ByteArrayOutputStream__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_streamResult : i64 = (StreamResult__new_1 (deref l_outputStream))
        if ((deref jexc) != 0:i64)
            break;
        (jm_transform_2__hOO__xStreamSource_StreamResult (jm_newTransformer_0 (deref l_templates)) (deref l_xmlStreamSource) (deref l_streamResult))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_toString_0 (jm_getOutputStream_0 (deref l_streamResult)))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig XslHelper__m_translate_2__pOO__xStreamSource_Document i64 i64 i64 -> i64
fn XslHelper__m_translate_2__pOO__xStreamSource_Document (this p_xsltStreamSource p_xmlDocument)
    returning i64
    let this = (jI this)
    let p_xsltStreamSource = (jI p_xsltStreamSource)
    let p_xmlDocument = (jI p_xmlDocument)
    local l_xsltStreamSource : i64 = p_xsltStreamSource
    local l_xmlDocument : i64 = p_xmlDocument
    loop ()
        local l_outputStream : i64 = (ByteArrayOutputStream__new_0)
        if ((deref jexc) != 0:i64)
            break;
        return (jm_toString_0 (jm_translate_3__hOOO__xStreamSource_StreamSource_StreamResult this (deref l_xsltStreamSource) (StreamSource__new_1 (StringBufferInputStream__new_1 (XmlDocumentHelper__s_toString_1__hO__xDocument (deref l_xmlDocument)))) (StreamResult__new_1 (deref l_outputStream))))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig XslHelper__m_translate_2__pOO__xStreamSource_StreamSource i64 i64 i64 -> i64
fn XslHelper__m_translate_2__pOO__xStreamSource_StreamSource (this p_xsltStreamSource p_xmlStreamSource)
    returning i64
    let this = (jI this)
    let p_xsltStreamSource = (jI p_xsltStreamSource)
    let p_xmlStreamSource = (jI p_xmlStreamSource)
    local l_xsltStreamSource : i64 = p_xsltStreamSource
    local l_xmlStreamSource : i64 = p_xmlStreamSource
    loop ()
        local l_outputStream : i64 = (ByteArrayOutputStream__new_0)
        if ((deref jexc) != 0:i64)
            break;
        return (jm_toString_0 (jm_translate_3__hOOO__xStreamSource_StreamSource_StreamResult this (deref l_xsltStreamSource) (deref l_xmlStreamSource) (StreamResult__new_1 (deref l_outputStream))))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig XslHelper__m_translate_3__pOOO__xURIResolver_StreamSource_StreamSource i64 i64 i64 i64 -> i64
fn XslHelper__m_translate_3__pOOO__xURIResolver_StreamSource_StreamSource (this p_resolver p_xsltStreamSource p_xmlStreamSource)
    returning i64
    let this = (jI this)
    let p_resolver = (jI p_resolver)
    let p_xsltStreamSource = (jI p_xsltStreamSource)
    let p_xmlStreamSource = (jI p_xmlStreamSource)
    local l_resolver : i64 = p_resolver
    local l_xsltStreamSource : i64 = p_xsltStreamSource
    local l_xmlStreamSource : i64 = p_xmlStreamSource
    loop ()
        local l_outputStream : i64 = (ByteArrayOutputStream__new_0)
        if ((deref jexc) != 0:i64)
            break;
        return (jm_toString_0 (jm_translate_4__hOOOO__xURIResolver_StreamSource_StreamSource_StreamResult this (deref l_resolver) (deref l_xsltStreamSource) (deref l_xmlStreamSource) (StreamResult__new_1 (deref l_outputStream))))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig XslHelper__m_export_3__pOSO__xFile_String_Document i64 i64 i64 i64 -> i64
fn XslHelper__m_export_3__pOSO__xFile_String_Document (this p_outputFile p_xsltFilePath p_xmlDocument)
    returning i64
    let this = (jI this)
    let p_outputFile = (jI p_outputFile)
    let p_xsltFilePath = (jI p_xsltFilePath)
    let p_xmlDocument = (jI p_xmlDocument)
    local l_outputFile : i64 = p_outputFile
    local l_xsltFilePath : i64 = p_xsltFilePath
    local l_xmlDocument : i64 = p_xmlDocument
    loop ()
        (jm_createNewFile_0 (deref l_outputFile))
        if ((deref jexc) != 0:i64)
            break;
        (jm_translate_3__hOOO__xStreamSource_StreamSource_StreamResult this (StreamSource__new_1 (deref l_xsltFilePath)) (StreamSource__new_1 (StringBufferInputStream__new_1 (XmlDocumentHelper__s_toString_1__hO__xDocument (deref l_xmlDocument)))) (StreamResult__new_1 (deref l_outputFile)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass XslHelper_Processor extends Object
# jfield XslHelper_Processor name factory
# jouter XslHelper_Processor XslHelper
global XslHelper_Processor__sinit = 0:i64
global XslHelper_Processor__sv_QUIXSLT_FACTORY_PROPERTY = 0:i64
# jsig XslHelper_Processor__sget_QUIXSLT_FACTORY_PROPERTY -> i64
fn XslHelper_Processor__sget_QUIXSLT_FACTORY_PROPERTY ()
    returning i64
    (XslHelper_Processor__clinit)
    return (deref XslHelper_Processor__sv_QUIXSLT_FACTORY_PROPERTY)
# jsig XslHelper_Processor__sset_QUIXSLT_FACTORY_PROPERTY i64 -> i64
fn XslHelper_Processor__sset_QUIXSLT_FACTORY_PROPERTY (v)
    returning i64
    let v = (jI v)
    (XslHelper_Processor__clinit)
    XslHelper_Processor__sv_QUIXSLT_FACTORY_PROPERTY = v
    return v
global XslHelper_Processor__sv_GAE = 0:i64
# jsig XslHelper_Processor__sget_GAE -> i64
fn XslHelper_Processor__sget_GAE ()
    returning i64
    (XslHelper_Processor__clinit)
    return (deref XslHelper_Processor__sv_GAE)
# jsig XslHelper_Processor__sset_GAE i64 -> i64
fn XslHelper_Processor__sset_GAE (v)
    returning i64
    let v = (jI v)
    (XslHelper_Processor__clinit)
    XslHelper_Processor__sv_GAE = v
    return v
global XslHelper_Processor__sv_JAXP = 0:i64
# jsig XslHelper_Processor__sget_JAXP -> i64
fn XslHelper_Processor__sget_JAXP ()
    returning i64
    (XslHelper_Processor__clinit)
    return (deref XslHelper_Processor__sv_JAXP)
# jsig XslHelper_Processor__sset_JAXP i64 -> i64
fn XslHelper_Processor__sset_JAXP (v)
    returning i64
    let v = (jI v)
    (XslHelper_Processor__clinit)
    XslHelper_Processor__sv_JAXP = v
    return v
global XslHelper_Processor__sv_JDK_XSLTC = 0:i64
# jsig XslHelper_Processor__sget_JDK_XSLTC -> i64
fn XslHelper_Processor__sget_JDK_XSLTC ()
    returning i64
    (XslHelper_Processor__clinit)
    return (deref XslHelper_Processor__sv_JDK_XSLTC)
# jsig XslHelper_Processor__sset_JDK_XSLTC i64 -> i64
fn XslHelper_Processor__sset_JDK_XSLTC (v)
    returning i64
    let v = (jI v)
    (XslHelper_Processor__clinit)
    XslHelper_Processor__sv_JDK_XSLTC = v
    return v
global XslHelper_Processor__sv_SAXON = 0:i64
# jsig XslHelper_Processor__sget_SAXON -> i64
fn XslHelper_Processor__sget_SAXON ()
    returning i64
    (XslHelper_Processor__clinit)
    return (deref XslHelper_Processor__sv_SAXON)
# jsig XslHelper_Processor__sset_SAXON i64 -> i64
fn XslHelper_Processor__sset_SAXON (v)
    returning i64
    let v = (jI v)
    (XslHelper_Processor__clinit)
    XslHelper_Processor__sv_SAXON = v
    return v
global XslHelper_Processor__sv_XALAN = 0:i64
# jsig XslHelper_Processor__sget_XALAN -> i64
fn XslHelper_Processor__sget_XALAN ()
    returning i64
    (XslHelper_Processor__clinit)
    return (deref XslHelper_Processor__sv_XALAN)
# jsig XslHelper_Processor__sset_XALAN i64 -> i64
fn XslHelper_Processor__sset_XALAN (v)
    returning i64
    let v = (jI v)
    (XslHelper_Processor__clinit)
    XslHelper_Processor__sv_XALAN = v
    return v
global XslHelper_Processor__sv_QUIXSLT = 0:i64
# jsig XslHelper_Processor__sget_QUIXSLT -> i64
fn XslHelper_Processor__sget_QUIXSLT ()
    returning i64
    (XslHelper_Processor__clinit)
    return (deref XslHelper_Processor__sv_QUIXSLT)
# jsig XslHelper_Processor__sset_QUIXSLT i64 -> i64
fn XslHelper_Processor__sset_QUIXSLT (v)
    returning i64
    let v = (jI v)
    (XslHelper_Processor__clinit)
    XslHelper_Processor__sv_QUIXSLT = v
    return v
# jsig XslHelper_Processor__clinit -> i64
fn XslHelper_Processor__clinit ()
    returning i64
    if ((deref XslHelper_Processor__sinit) != 0:i64)
        return 0:i64
    XslHelper_Processor__sinit = 1:i64
    (Object__clinit)
    XslHelper_Processor__sv_QUIXSLT_FACTORY_PROPERTY = (jr_str "allbinary.xslt.quixslt.factory")
    XslHelper_Processor__sv_GAE = (XslHelper_Processor__s_named_2__hSS (jr_str "GAE") (jr_str "org.apache.xalan.processor.TransformerFactoryImpl"))
    XslHelper_Processor__sv_JAXP = (XslHelper_Processor__new_2 (jr_str "JAXP") jr_unsupported_0)
    XslHelper_Processor__sv_JDK_XSLTC = (XslHelper_Processor__s_named_2__hSS (jr_str "JDK_XSLTC") (jr_str "com.sun.org.apache.xalan.internal.xsltc.trax.TransformerFactoryImpl"))
    XslHelper_Processor__sv_SAXON = (XslHelper_Processor__s_named_2__hSS (jr_str "SAXON") (jr_str "net.sf.saxon.TransformerFactoryImpl"))
    XslHelper_Processor__sv_XALAN = (XslHelper_Processor__s_named_2__hSS (jr_str "XALAN") (jr_str "org.apache.xalan.xsltc.trax.TransformerFactoryImpl"))
    XslHelper_Processor__sv_QUIXSLT = (XslHelper_Processor__new_2 (jr_str "QUIXSLT") jr_unsupported_0)
    return 0:i64
# jsig XslHelper_Processor__initFields i64 -> i64
fn XslHelper_Processor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig XslHelper_Processor__init_2 i64 i64 i64 -> i64
fn XslHelper_Processor__init_2 (this p_name p_factory)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_factory = (jI p_factory)
    local l_name : i64 = p_name
    local l_factory : i64 = p_factory
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (XslHelper_Processor__initFields this)
    (XslHelper_Processor__uset_name this (deref l_name))
    (XslHelper_Processor__uset_factory this (deref l_factory))
    return 0:i64
# jsig XslHelper_Processor__new_2 i64 i64 -> i64
fn XslHelper_Processor__new_2 (p_name p_factory)
    returning i64
    let p_name = (jI p_name)
    let p_factory = (jI p_factory)
    (XslHelper_Processor__clinit)
    local this : i64 = (jnew (deref jcid_XslHelper_Processor) (deref jsize_XslHelper_Processor))
    (XslHelper_Processor__init_2 (deref this) p_name p_factory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig XslHelper_Processor__s_named_2__pSS i64 i64 -> i64
fn XslHelper_Processor__s_named_2__pSS (p_name p_factoryClass)
    returning i64
    let p_name = (jI p_name)
    let p_factoryClass = (jI p_factoryClass)
    (XslHelper_Processor__clinit)
    local l_name : i64 = p_name
    local l_factoryClass : i64 = p_factoryClass
    return (XslHelper_Processor__new_2 (deref l_name) jr_unsupported_0)
# jsig XslHelper_Processor__s_loadFactory_1__pS i64 -> i64
fn XslHelper_Processor__s_loadFactory_1__pS (p_factoryClass)
    returning i64
    let p_factoryClass = (jI p_factoryClass)
    (XslHelper_Processor__clinit)
    local l_factoryClass : i64 = p_factoryClass
    return (TransformerFactory__s_newInstance_2__hSU (deref l_factoryClass) (jm_getContextClassLoader_0 (Thread__s_currentThread_0)))
# jsig XslHelper_Processor__s_newQuiXsltFactory_0 -> i64
fn XslHelper_Processor__s_newQuiXsltFactory_0 ()
    returning i64
    (XslHelper_Processor__clinit)
    local l_factoryClass : i64 = (jm_trim_0 (System__s_getProperty_2__hSS (XslHelper_Processor__uget_QUIXSLT_FACTORY_PROPERTY 0:i64) (jr_str "")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isEmpty_0 (deref l_factoryClass)))
        (jthrow (TransformerFactoryConfigurationError__new_1 (jr_concat (jr_concat (jr_str "QuiXSLT requires a JAXP adapter on the classpath. Set ") (XslHelper_Processor__uget_QUIXSLT_FACTORY_PROPERTY 0:i64)) (jr_str " to its TransformerFactory class name."))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (XslHelper_Processor__s_loadFactory_1__hS (deref l_factoryClass))
# jsig XslHelper_Processor__m_newTransformerFactory_0 i64 -> i64
fn XslHelper_Processor__m_newTransformerFactory_0 (this)
    returning i64
    let this = (jI this)
    return (jm_get_0 (XslHelper_Processor__uget_factory this))
# jsig XslHelper_Processor__m_toString_0 i64 -> i64
fn XslHelper_Processor__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (XslHelper_Processor__uget_name this)
# jclass TemplatesCache extends Object
# jfield TemplatesCache resolver processor templates
# jouter TemplatesCache XslHelper
global TemplatesCache__sinit = 0:i64
# jsig TemplatesCache__clinit -> i64
fn TemplatesCache__clinit ()
    returning i64
    if ((deref TemplatesCache__sinit) != 0:i64)
        return 0:i64
    TemplatesCache__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TemplatesCache__initFields i64 -> i64
fn TemplatesCache__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TemplatesCache__init_1 i64 i64 -> i64
fn TemplatesCache__init_1 (this p_resolver)
    returning i64
    let this = (jI this)
    let p_resolver = (jI p_resolver)
    local l_resolver : i64 = p_resolver
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TemplatesCache__initFields this)
    (TemplatesCache__uset_resolver this (deref l_resolver))
    return 0:i64
# jsig TemplatesCache__new_1 i64 -> i64
fn TemplatesCache__new_1 (p_resolver)
    returning i64
    let p_resolver = (jI p_resolver)
    (TemplatesCache__clinit)
    local this : i64 = (jnew (deref jcid_TemplatesCache) (deref jsize_TemplatesCache))
    (TemplatesCache__init_1 (deref this) p_resolver)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TemplatesCache__m_get_1__pO__xCallable i64 i64 -> i64
fn TemplatesCache__m_get_1__pO__xCallable (this p_stylesheet)
    returning i64
    let this = (jI this)
    let p_stylesheet = (jI p_stylesheet)
    local l_stylesheet : i64 = p_stylesheet
    local l_selected : i64 = (jm_getProcessor_0 (XslHelper__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((TemplatesCache__uget_templates this) == 0:i64))) or (jt (jb ((TemplatesCache__uget_processor this) != (deref l_selected)))))))
        local l_factory : i64 = (jm_newTransformerFactory_0 (deref l_selected))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setURIResolver_1__hO (deref l_factory) (TemplatesCache__uget_resolver this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (TemplatesCache__uset_templates this (jm_newTemplates_1__hU (deref l_factory) (jm_call_0 (deref l_stylesheet))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (TemplatesCache__uset_processor this (deref l_selected))
        _;
    return (TemplatesCache__uget_templates this)

