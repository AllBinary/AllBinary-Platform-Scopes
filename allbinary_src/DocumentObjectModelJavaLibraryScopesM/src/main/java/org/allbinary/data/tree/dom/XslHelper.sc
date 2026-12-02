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
    return 0:i64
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
# jsig XslHelper__m_translate_3__pOOO i64 i64 i64 i64 -> i64
fn XslHelper__m_translate_3__pOOO (this p_xsltStreamSource p_xmlStreamSource p_streamResult)
    returning i64
    let this = (jI this)
    let p_xsltStreamSource = (jI p_xsltStreamSource)
    let p_xmlStreamSource = (jI p_xmlStreamSource)
    let p_streamResult = (jI p_streamResult)
    local l_xsltStreamSource : i64 = p_xsltStreamSource
    local l_xmlStreamSource : i64 = p_xmlStreamSource
    local l_streamResult : i64 = p_streamResult
    loop ()
        local l_transformerFactory : i64 = (TransformerFactory__s_newInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_transformer : i64 = (jm_newTransformer_1__hO (deref l_transformerFactory) (deref l_xsltStreamSource))
        if ((deref jexc) != 0:i64)
            break;
        (jm_transform_2__hOO (deref l_transformer) (deref l_xmlStreamSource) (deref l_streamResult))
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
# jsig XslHelper__m_translate_4__pOOOO i64 i64 i64 i64 i64 -> i64
fn XslHelper__m_translate_4__pOOOO (this p_resolver p_xsltStreamSource p_xmlStreamSource p_streamResult)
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
        local l_tFactory : i64 = (TransformerFactory__s_newInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_setURIResolver_1__hO (deref l_tFactory) (deref l_resolver))
        if ((deref jexc) != 0:i64)
            break;
        local l_transformer : i64 = (jm_newTransformer_1__hO (deref l_tFactory) (deref l_xsltStreamSource))
        if ((deref jexc) != 0:i64)
            break;
        (jm_transform_2__hOO (deref l_transformer) (deref l_xmlStreamSource) (deref l_streamResult))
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
# jsig XslHelper__m_translateTemplate_2__pOO i64 i64 i64 -> i64
fn XslHelper__m_translateTemplate_2__pOO (this p_templates p_xmlStreamSource)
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
        (jm_transform_2__hOO (jm_newTransformer_0 (deref l_templates)) (deref l_xmlStreamSource) (deref l_streamResult))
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
# jsig XslHelper__m_translate_2__pOO i64 i64 i64 -> i64
fn XslHelper__m_translate_2__pOO (this p_xsltStreamSource p_xmlDocument)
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
        return (jm_toString_0 (jm_translate_3__hOOO this (deref l_xsltStreamSource) (StreamSource__new_1 (StringBufferInputStream__new_1 (XmlDocumentHelper__s_toString_1__hO (deref l_xmlDocument)))) (StreamResult__new_1 (deref l_outputStream))))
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
# jsig XslHelper__m_translate_2__pOO i64 i64 i64 -> i64
fn XslHelper__m_translate_2__pOO (this p_xsltStreamSource p_xmlStreamSource)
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
        return (jm_toString_0 (jm_translate_3__hOOO this (deref l_xsltStreamSource) (deref l_xmlStreamSource) (StreamResult__new_1 (deref l_outputStream))))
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
# jsig XslHelper__m_translate_3__pOOO i64 i64 i64 i64 -> i64
fn XslHelper__m_translate_3__pOOO (this p_resolver p_xsltStreamSource p_xmlStreamSource)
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
        return (jm_toString_0 (jm_translate_4__hOOOO this (deref l_resolver) (deref l_xsltStreamSource) (deref l_xmlStreamSource) (StreamResult__new_1 (deref l_outputStream))))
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
# jsig XslHelper__m_export_3__pOSO i64 i64 i64 i64 -> i64
fn XslHelper__m_export_3__pOSO (this p_outputFile p_xsltFilePath p_xmlDocument)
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
        (jm_translate_3__hOOO this (StreamSource__new_1 (deref l_xsltFilePath)) (StreamSource__new_1 (StringBufferInputStream__new_1 (XmlDocumentHelper__s_toString_1__hO (deref l_xmlDocument)))) (StreamResult__new_1 (deref l_outputFile)))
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

