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
# jclass ContextUriResolver extends Object implements URIResolver
# jfield ContextUriResolver logUtil uriResolverStrings basicURIResolver
global ContextUriResolver__sinit = 0:i64
# jsig ContextUriResolver__clinit -> i64
fn ContextUriResolver__clinit ()
    returning i64
    if ((deref ContextUriResolver__sinit) != 0:i64)
        return 0:i64
    ContextUriResolver__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ContextUriResolver__initFields i64 -> i64
fn ContextUriResolver__initFields (this)
    returning i64
    let this = (jI this)
    (ContextUriResolver__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ContextUriResolver__uset_uriResolverStrings this (URIResolverStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ContextUriResolver__init_1 i64 i64 -> i64
fn ContextUriResolver__init_1 (this p_basicURIResolver)
    returning i64
    let this = (jI this)
    let p_basicURIResolver = (jI p_basicURIResolver)
    local l_basicURIResolver : i64 = p_basicURIResolver
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ContextUriResolver__initFields this)
    (ContextUriResolver__uset_basicURIResolver this (deref l_basicURIResolver))
    return 0:i64
# jsig ContextUriResolver__new_1 i64 -> i64
fn ContextUriResolver__new_1 (p_basicURIResolver)
    returning i64
    let p_basicURIResolver = (jI p_basicURIResolver)
    (ContextUriResolver__clinit)
    local this : i64 = (jnew (deref jcid_ContextUriResolver) (deref jsize_ContextUriResolver))
    (ContextUriResolver__init_1 (deref this) p_basicURIResolver)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ContextUriResolver__m_resolve_2__pSS i64 i64 i64 -> i64
fn ContextUriResolver__m_resolve_2__pSS (this p_href p_base)
    returning i64
    let this = (jI this)
    let p_href = (jI p_href)
    let p_base = (jI p_base)
    local l_href : i64 = p_href
    local l_base : i64 = p_base
    loop ()
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (URLGLOBALS__s_getMainPath_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_XSLPATH (FREEBLISKET_PATH_GLOBALS__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_INSTALLPATH (FREEBLISKET_PATH_GLOBALS__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_SEPARATOR (AbPathData__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_href))
        if ((deref jexc) != 0:i64)
            break;
        local l_fileAbPath : i64 = (AbFilePath__new_1 (jm_toString_0 (deref l_stringBuffer)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_XMLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_ATTEMPT (ContextUriResolver__uget_uriResolverStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (deref l_href))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_BASE (ContextUriResolver__uget_uriResolverStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (deref l_base))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_PATH (ContextUriResolver__uget_uriResolverStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (deref l_fileAbPath)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_NOTE (ContextUriResolver__uget_uriResolverStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_XSLPATH (FREEBLISKET_PATH_GLOBALS__s_getInstance_0)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_URL_GLOBAL (ContextUriResolver__uget_uriResolverStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_REQUIRED_EXTENSION (ContextUriResolver__uget_uriResolverStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_getExtension_0 (ContextUriResolver__uget_basicURIResolver this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (ContextUriResolver__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_RESOLVE (ContextUriResolver__uget_uriResolverStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (StreamSource__new_1 (jm_getInputStream_1__hO__xAbPath (CryptFileReader__new_2 (jgetf_UNCRYPTED_EXTENSION (TransformInfoTemplateData__s_getInstance_0)) (jgetf_ENCRYPTED_EXTENSION (TransformInfoTemplateData__s_getInstance_0))) (deref l_fileAbPath)))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_TransformerException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (jthrow (TransformerException__new_1 (deref l_e)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ContextUriResolver__m_toString_0 i64 -> i64
fn ContextUriResolver__m_toString_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (jr_concat (jr_concat (URLGLOBALS__s_getMainPath_0) (jgetf_INSTALLPATH (FREEBLISKET_PATH_GLOBALS__s_getInstance_0))) (jgetf_IMPORT_URL (ContextUriResolver__uget_uriResolverStrings this)))

