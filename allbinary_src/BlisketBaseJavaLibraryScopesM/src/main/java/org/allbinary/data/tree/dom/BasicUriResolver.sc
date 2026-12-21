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
# jclass BasicUriResolver extends Object implements URIResolver
# jfield BasicUriResolver logUtil uriResolverStrings extension
global BasicUriResolver__sinit = 0:i64
# jsig BasicUriResolver__clinit -> i64
fn BasicUriResolver__clinit ()
    returning i64
    if ((deref BasicUriResolver__sinit) != 0:i64)
        return 0:i64
    BasicUriResolver__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasicUriResolver__initFields i64 -> i64
fn BasicUriResolver__initFields (this)
    returning i64
    let this = (jI this)
    (BasicUriResolver__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicUriResolver__uset_uriResolverStrings this (URIResolverStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicUriResolver__init_1 i64 i64 -> i64
fn BasicUriResolver__init_1 (this p_extension)
    returning i64
    let this = (jI this)
    let p_extension = (jI p_extension)
    local l_extension : i64 = p_extension
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicUriResolver__initFields this)
    (BasicUriResolver__uset_extension this (deref l_extension))
    return 0:i64
# jsig BasicUriResolver__new_1 i64 -> i64
fn BasicUriResolver__new_1 (p_extension)
    returning i64
    let p_extension = (jI p_extension)
    (BasicUriResolver__clinit)
    local this : i64 = (jnew (deref jcid_BasicUriResolver) (deref jsize_BasicUriResolver))
    (BasicUriResolver__init_1 (deref this) p_extension)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicUriResolver__m_getExtension_0 i64 -> i64
fn BasicUriResolver__m_getExtension_0 (this)
    returning i64
    let this = (jI this)
    return (BasicUriResolver__uget_extension this)
# jsig BasicUriResolver__m_resolve_2__pSS i64 i64 i64 -> i64
fn BasicUriResolver__m_resolve_2__pSS (this p_href p_base)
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
        (jm_append_1__hS (deref l_stringBuffer) (deref l_href))
        if ((deref jexc) != 0:i64)
            break;
        local l_abPath : i64 = (AbFilePath__new_1 (jm_toString_0 (deref l_stringBuffer)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_XMLLOGGING (LogConfigTypeFactory__s_getInstance_0))))
            (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_ATTEMPT (BasicUriResolver__uget_uriResolverStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (deref l_href))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_BASE (BasicUriResolver__uget_uriResolverStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (deref l_base))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_PATH (BasicUriResolver__uget_uriResolverStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (deref l_abPath)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_NOTE (BasicUriResolver__uget_uriResolverStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_XSLPATH (FREEBLISKET_PATH_GLOBALS__s_getInstance_0)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_URL_GLOBAL (BasicUriResolver__uget_uriResolverStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_REQUIRED_EXTENSION (BasicUriResolver__uget_uriResolverStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (BasicUriResolver__uget_extension this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (BasicUriResolver__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_RESOLVE (BasicUriResolver__uget_uriResolverStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (StreamSource__new_1 (jm_getInputStream_1__hO__xAbPath (CryptFileReader__new_2 (jgetf_UNCRYPTED_EXTENSION (TransformInfoTemplateData__s_getInstance_0)) (jgetf_ENCRYPTED_EXTENSION (TransformInfoTemplateData__s_getInstance_0))) (deref l_abPath)))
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
# jsig BasicUriResolver__m_toString_0 i64 -> i64
fn BasicUriResolver__m_toString_0 (this)
    returning i64
    let this = (jI this)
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
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_IMPORT_URL (BasicUriResolver__uget_uriResolverStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        return (jr_str "BasicUriResolver - Does not work without webapp path should be changed")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

