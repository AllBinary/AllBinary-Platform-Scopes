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
# jpackage org.allbinary.logic.visual.transform
# jclass AbTransformer extends Object implements BasicTransformerInterface
# jfield AbTransformer logUtil commonStrings transformInfoInterface inputStream uriResolver
global AbTransformer__sinit = 0:i64
# jsig AbTransformer__clinit -> i64
fn AbTransformer__clinit ()
    returning i64
    if ((deref AbTransformer__sinit) != 0:i64)
        return 0:i64
    AbTransformer__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AbTransformer__initFields i64 -> i64
fn AbTransformer__initFields (this)
    returning i64
    let this = (jI this)
    (AbTransformer__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbTransformer__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbTransformer__init_1 i64 i64 -> i64
fn AbTransformer__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbTransformer__initFields this)
    (AbTransformer__uset_transformInfoInterface this (deref l_transformInfoInterface))
    return 0:i64
# jsig AbTransformer__new_1 i64 -> i64
fn AbTransformer__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (AbTransformer__clinit)
    local this : i64 = (jnew (deref jcid_AbTransformer) (deref jsize_AbTransformer))
    (AbTransformer__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbTransformer__m_getTransformInfoInterface_0 i64 -> i64
fn AbTransformer__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (AbTransformer__uget_transformInfoInterface this)
# jsig AbTransformer__m_setInputStream_1__pO__xInputStream i64 i64 -> i64
fn AbTransformer__m_setInputStream_1__pO__xInputStream (this p_inputStream)
    returning i64
    let this = (jI this)
    let p_inputStream = (jI p_inputStream)
    local l_inputStream : i64 = p_inputStream
    (AbTransformer__uset_inputStream this (deref l_inputStream))
    return 0:i64
# jsig AbTransformer__m_setURIResolver_1__pO__xURIResolver i64 i64 -> i64
fn AbTransformer__m_setURIResolver_1__pO__xURIResolver (this p_uriResolver)
    returning i64
    let this = (jI this)
    let p_uriResolver = (jI p_uriResolver)
    local l_uriResolver : i64 = p_uriResolver
    (AbTransformer__uset_uriResolver this (deref l_uriResolver))
    return 0:i64
# jsig AbTransformer__m_getInputStream_0 i64 -> i64
fn AbTransformer__m_getInputStream_0 (this)
    returning i64
    let this = (jI this)
    return (AbTransformer__uget_inputStream this)
# jsig AbTransformer__m_getURIResolver_0 i64 -> i64
fn AbTransformer__m_getURIResolver_0 (this)
    returning i64
    let this = (jI this)
    return (AbTransformer__uget_uriResolver this)
# jsig AbTransformer__m_getStreamSource_0 i64 -> i64
fn AbTransformer__m_getStreamSource_0 (this)
    returning i64
    let this = (jI this)
    return (StreamSource__new_1 (jm_getInputStream_0 this))
# jsig AbTransformer__m_translate_1__pS i64 i64 -> i64
fn AbTransformer__m_translate_1__pS (this p_xmlDocumentStr)
    returning i64
    let this = (jI this)
    let p_xmlDocumentStr = (jI p_xmlDocumentStr)
    local l_xmlDocumentStr : i64 = p_xmlDocumentStr
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_XMLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AbTransformer__uget_logUtil this) (jr_concat (jr_str "xml: \x0A") (deref l_xmlDocumentStr)) this (jr_str "translate(String xmlDocumentStr)"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jm_getURIResolver_0 this) == 0:i64)))
            (jthrow (Exception__new_1 (jr_str "No URIResolver")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_result : i64 = (jm_translate_3__hOOO (XslHelper__s_getInstance_0) (jm_getURIResolver_0 this) (StreamSource__new_1 (jm_getInputStream_0 this)) (StreamSource__new_1 (StringBufferInputStream__new_1 (deref l_xmlDocumentStr))))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_XSLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (AbTransformer__uget_logUtil this) (jr_concat (jr_str "translated xml: ") (deref l_result)) this (jr_str "translate(String xmlDocumentStr)"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_transformInfoObjectConfigGeneratorInterface : i64 = (jm_getInstance_1__hO (TransformInfoObjectConfigGeneratorFactory__s_getInstance_0) (jm_getTransformInfoInterface_0 this))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_process_1__hS (deref l_transformInfoObjectConfigGeneratorInterface) (deref l_result))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AbTransformer__uget_logUtil this) (jm_log_0 (AbTransformer__uget_transformInfoInterface this)) this (jr_str "translate(document)") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

