#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jpackage org.allbinary.data.tree.dom.document
# jclass XmlDocumentHelper extends Object
# jfield XmlDocumentHelper logUtil INDENT_NUMBER indent ignoreDeclaration
global XmlDocumentHelper__sinit = 0:i64
global XmlDocumentHelper__sv_instance = 0:i64
# jsig XmlDocumentHelper__sget_instance -> i64
fn XmlDocumentHelper__sget_instance ()
    returning i64
    (XmlDocumentHelper__clinit)
    return (deref XmlDocumentHelper__sv_instance)
# jsig XmlDocumentHelper__sset_instance i64 -> i64
fn XmlDocumentHelper__sset_instance (v)
    returning i64
    let v = (jI v)
    (XmlDocumentHelper__clinit)
    XmlDocumentHelper__sv_instance = v
    return v
# jsig XmlDocumentHelper__clinit -> i64
fn XmlDocumentHelper__clinit ()
    returning i64
    if ((deref XmlDocumentHelper__sinit) != 0:i64)
        return 0:i64
    XmlDocumentHelper__sinit = 1:i64
    (Object__clinit)
    XmlDocumentHelper__sv_instance = (XmlDocumentHelper__new_0)
    return 0:i64
# jsig XmlDocumentHelper__initFields i64 -> i64
fn XmlDocumentHelper__initFields (this)
    returning i64
    let this = (jI this)
    (XmlDocumentHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (XmlDocumentHelper__uset_INDENT_NUMBER this (jr_str "indent-number"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig XmlDocumentHelper__s_getInstance_0 -> i64
fn XmlDocumentHelper__s_getInstance_0 ()
    returning i64
    (XmlDocumentHelper__clinit)
    return (XmlDocumentHelper__sget_instance)
# jsig XmlDocumentHelper__init_0 i64 -> i64
fn XmlDocumentHelper__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (XmlDocumentHelper__initFields this)
    (jm_init_2__hIZ this 4:i64 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig XmlDocumentHelper__new_0 -> i64
fn XmlDocumentHelper__new_0 ()
    returning i64
    (XmlDocumentHelper__clinit)
    local this : i64 = (jnew (deref jcid_XmlDocumentHelper) (deref jsize_XmlDocumentHelper))
    (XmlDocumentHelper__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig XmlDocumentHelper__m_init_2__pIZ i64 i64 i64 -> i64
fn XmlDocumentHelper__m_init_2__pIZ (this p_indent p_ignoreDeclaration)
    returning i64
    let this = (jI this)
    let p_indent = (jI p_indent)
    let p_ignoreDeclaration = (jI p_ignoreDeclaration)
    local l_indent : i64 = p_indent
    local l_ignoreDeclaration : i64 = p_ignoreDeclaration
    (XmlDocumentHelper__uset_indent this (deref l_indent))
    (XmlDocumentHelper__uset_ignoreDeclaration this (deref l_ignoreDeclaration))
    return 0:i64
# jsig XmlDocumentHelper__m_createTransformer_2__pIZ i64 i64 i64 -> i64
fn XmlDocumentHelper__m_createTransformer_2__pIZ (this p_indent p_ignoreDeclaration)
    returning i64
    let this = (jI this)
    let p_indent = (jI p_indent)
    let p_ignoreDeclaration = (jI p_ignoreDeclaration)
    local l_indent : i64 = p_indent
    local l_ignoreDeclaration : i64 = p_ignoreDeclaration
    local l_booleanFactory : i64 = (BooleanFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_transformerFactory : i64 = (jm_newTransformerFactory_0 (XslHelper__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        (jm_setAttribute_2__hSI (deref l_transformerFactory) (XmlDocumentHelper__uget_INDENT_NUMBER this) (deref l_indent))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_IllegalArgumentException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_transformer : i64 = (jm_newTransformer_0 (deref l_transformerFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setOutputProperty_2__hUS (deref l_transformer) (OutputKeys__sget_ENCODING) (jgetf_UTF_8 (CharacterSetData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setOutputProperty_2__hUU (deref l_transformer) (OutputKeys__sget_OMIT_XML_DECLARATION) (do (if (jt (deref l_ignoreDeclaration)) (jgetf_YES (deref l_booleanFactory))) (else (jgetf_NO (deref l_booleanFactory)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setOutputProperty_2__hSS (deref l_transformer) (OutputKeys__sget_INDENT) (jgetf_YES (deref l_booleanFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_transformer)
# jsig XmlDocumentHelper__m_createTransformer_0 i64 -> i64
fn XmlDocumentHelper__m_createTransformer_0 (this)
    returning i64
    let this = (jI this)
    local l_currentIndent : i64 = 0:i64
    local l_currentIgnoreDeclaration : i64 = 0:i64
    l_currentIndent = (XmlDocumentHelper__uget_indent this)
    l_currentIgnoreDeclaration = (XmlDocumentHelper__uget_ignoreDeclaration this)
    return (jm_createTransformer_2__hIZ this (deref l_currentIndent) (deref l_currentIgnoreDeclaration))
# jsig XmlDocumentHelper__m_format_1__pS i64 i64 -> i64
fn XmlDocumentHelper__m_format_1__pS (this p_xmlString)
    returning i64
    let this = (jI this)
    let p_xmlString = (jI p_xmlString)
    local l_xmlString : i64 = p_xmlString
    return (jm_formatWithTransformer_2__hSO this (deref l_xmlString) (jm_createTransformer_0 this))
# jsig XmlDocumentHelper__m_formatWithTransformer_2__pSO__xString_Transformer i64 i64 i64 -> i64
fn XmlDocumentHelper__m_formatWithTransformer_2__pSO__xString_Transformer (this p_xmlString p_transformer)
    returning i64
    let this = (jI this)
    let p_xmlString = (jI p_xmlString)
    let p_transformer = (jI p_transformer)
    local l_xmlString : i64 = p_xmlString
    local l_transformer : i64 = p_transformer
    local l_src : i64 = (InputSource__new_1 (StringReader__new_1 (deref l_xmlString)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_document : i64 = (jm_parse_1__hO__xInputSource (jm_newDocumentBuilder_0 (DocumentBuilderFactory__s_newInstance_0)) (deref l_src))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_out : i64 = (StringWriter__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_transform_2__hOO__xDOMSource_StreamResult (deref l_transformer) (DOMSource__new_1 (deref l_document)) (StreamResult__new_1 (deref l_out)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_out))
# jsig XmlDocumentHelper__s_toString_1__pO i64 -> i64
fn XmlDocumentHelper__s_toString_1__pO (p_document)
    returning i64
    let p_document = (jI p_document)
    (XmlDocumentHelper__clinit)
    local l_document : i64 = p_document
    loop ()
        local l_domSource : i64 = (DOMSource__new_1 (deref l_document))
        if ((deref jexc) != 0:i64)
            break;
        local l_byteArrayOutputStream : i64 = (ByteArrayOutputStream__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_streamResult : i64 = (StreamResult__new_1 (deref l_byteArrayOutputStream))
        if ((deref jexc) != 0:i64)
            break;
        local l_copyTransformerFactory : i64 = (jm_newTransformerFactory_0 (XslHelper__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_copyTransformer : i64 = (jm_newTransformer_0 (deref l_copyTransformerFactory))
        if ((deref jexc) != 0:i64)
            break;
        (jm_transform_2__hOO__xDOMSource_StreamResult (deref l_copyTransformer) (deref l_domSource) (deref l_streamResult))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_toString_0 (deref l_byteArrayOutputStream))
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

