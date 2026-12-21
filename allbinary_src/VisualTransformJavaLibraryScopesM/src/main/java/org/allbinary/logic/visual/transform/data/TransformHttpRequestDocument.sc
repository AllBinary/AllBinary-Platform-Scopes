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
# jpackage org.allbinary.logic.visual.transform.data
# jclass TransformHttpRequestDocument extends Object implements TransformDocumentInterface
# jfield TransformHttpRequestDocument logUtil commonStrings baseNode document
global TransformHttpRequestDocument__sinit = 0:i64
global TransformHttpRequestDocument__sv_language = 0:i64
# jsig TransformHttpRequestDocument__sget_language -> i64
fn TransformHttpRequestDocument__sget_language ()
    returning i64
    (TransformHttpRequestDocument__clinit)
    return (deref TransformHttpRequestDocument__sv_language)
# jsig TransformHttpRequestDocument__sset_language i64 -> i64
fn TransformHttpRequestDocument__sset_language (v)
    returning i64
    let v = (jI v)
    (TransformHttpRequestDocument__clinit)
    TransformHttpRequestDocument__sv_language = v
    return v
global TransformHttpRequestDocument__sv_local = 0:i64
# jsig TransformHttpRequestDocument__sget_local -> i64
fn TransformHttpRequestDocument__sget_local ()
    returning i64
    (TransformHttpRequestDocument__clinit)
    return (deref TransformHttpRequestDocument__sv_local)
# jsig TransformHttpRequestDocument__sset_local i64 -> i64
fn TransformHttpRequestDocument__sset_local (v)
    returning i64
    let v = (jI v)
    (TransformHttpRequestDocument__clinit)
    TransformHttpRequestDocument__sv_local = v
    return v
# jsig TransformHttpRequestDocument__clinit -> i64
fn TransformHttpRequestDocument__clinit ()
    returning i64
    if ((deref TransformHttpRequestDocument__sinit) != 0:i64)
        return 0:i64
    TransformHttpRequestDocument__sinit = 1:i64
    (Object__clinit)
    TransformHttpRequestDocument__sv_language = (jr_str "en")
    TransformHttpRequestDocument__sv_local = (jr_str "US")
    return 0:i64
# jsig TransformHttpRequestDocument__initFields i64 -> i64
fn TransformHttpRequestDocument__initFields (this)
    returning i64
    let this = (jI this)
    (TransformHttpRequestDocument__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformHttpRequestDocument__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformHttpRequestDocument__init_2 i64 i64 i64 -> i64
fn TransformHttpRequestDocument__init_2 (this p_pageContext p_weblisketSession)
    returning i64
    let this = (jI this)
    let p_pageContext = (jI p_pageContext)
    let p_weblisketSession = (jI p_weblisketSession)
    local l_pageContext : i64 = p_pageContext
    local l_weblisketSession : i64 = p_weblisketSession
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformHttpRequestDocument__initFields this)
    loop ()
        local l_contentType : i64 = (jm_get_1__hO__xHttpServletRequest (AcceptableResponseGenerator__s_getInstance_0) (jm_getRequest_0 (deref l_pageContext)))
        if ((deref jexc) != 0:i64)
            break;
        (TransformHttpRequestDocument__uset_document this (DomDocumentHelper__s_create_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_contentTypeNode : i64 = (jm_createElement_1__hS (TransformHttpRequestDocument__uget_document this) (deref l_contentType))
        if ((deref jexc) != 0:i64)
            break;
        local l_languageTypeNode : i64 = (jm_createElement_1__hS (TransformHttpRequestDocument__uget_document this) (TransformHttpRequestDocument__uget_language this))
        if ((deref jexc) != 0:i64)
            break;
        local l_localTypeNode : i64 = (jm_createElement_1__hS (TransformHttpRequestDocument__uget_document this) (TransformHttpRequestDocument__uget_local this))
        if ((deref jexc) != 0:i64)
            break;
        (TransformHttpRequestDocument__uset_baseNode this (deref l_localTypeNode))
        (jm_appendChild_1__hO__xNode (deref l_languageTypeNode) (deref l_localTypeNode))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hO__xNode (deref l_contentTypeNode) (deref l_languageTypeNode))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hO__xNode (TransformHttpRequestDocument__uget_document this) (deref l_contentTypeNode))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hOOS (TransformHttpRequestDocument__uget_logUtil this) (jm_log_0 this) this (jgetf_CONSTRUCTOR (TransformHttpRequestDocument__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (TransformHttpRequestDocument__uget_logUtil this) (jgetf_EXCEPTION (TransformHttpRequestDocument__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (TransformHttpRequestDocument__uget_commonStrings this)) (deref l_e))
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
# jsig TransformHttpRequestDocument__new_2 i64 i64 -> i64
fn TransformHttpRequestDocument__new_2 (p_pageContext p_weblisketSession)
    returning i64
    let p_pageContext = (jI p_pageContext)
    let p_weblisketSession = (jI p_weblisketSession)
    (TransformHttpRequestDocument__clinit)
    local this : i64 = (jnew (deref jcid_TransformHttpRequestDocument) (deref jsize_TransformHttpRequestDocument))
    (TransformHttpRequestDocument__init_2 (deref this) p_pageContext p_weblisketSession)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformHttpRequestDocument__init_1 i64 i64 -> i64
fn TransformHttpRequestDocument__init_1 (this p_searchRequest)
    returning i64
    let this = (jI this)
    let p_searchRequest = (jI p_searchRequest)
    local l_searchRequest : i64 = p_searchRequest
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformHttpRequestDocument__initFields this)
    loop ()
        local l_contentType : i64 = (jm_getContentType_0 (deref l_searchRequest))
        if ((deref jexc) != 0:i64)
            break;
        (TransformHttpRequestDocument__uset_document this (DomDocumentHelper__s_create_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_contentTypeNode : i64 = (jm_createElement_1__hS (TransformHttpRequestDocument__uget_document this) (deref l_contentType))
        if ((deref jexc) != 0:i64)
            break;
        local l_languageTypeNode : i64 = (jm_createElement_1__hS (TransformHttpRequestDocument__uget_document this) (TransformHttpRequestDocument__uget_language this))
        if ((deref jexc) != 0:i64)
            break;
        local l_localTypeNode : i64 = (jm_createElement_1__hS (TransformHttpRequestDocument__uget_document this) (TransformHttpRequestDocument__uget_local this))
        if ((deref jexc) != 0:i64)
            break;
        (TransformHttpRequestDocument__uset_baseNode this (deref l_localTypeNode))
        (jm_appendChild_1__hO__xNode (deref l_languageTypeNode) (deref l_localTypeNode))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hO__xNode (deref l_contentTypeNode) (deref l_languageTypeNode))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hO__xNode (TransformHttpRequestDocument__uget_document this) (deref l_contentTypeNode))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (TransformHttpRequestDocument__uget_logUtil this) (jgetf_EXCEPTION (TransformHttpRequestDocument__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (TransformHttpRequestDocument__uget_commonStrings this)) (deref l_e))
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
# jsig TransformHttpRequestDocument__new_1 i64 -> i64
fn TransformHttpRequestDocument__new_1 (p_searchRequest)
    returning i64
    let p_searchRequest = (jI p_searchRequest)
    (TransformHttpRequestDocument__clinit)
    local this : i64 = (jnew (deref jcid_TransformHttpRequestDocument) (deref jsize_TransformHttpRequestDocument))
    (TransformHttpRequestDocument__init_1 (deref this) p_searchRequest)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformHttpRequestDocument__m_getBaseNode_0 i64 -> i64
fn TransformHttpRequestDocument__m_getBaseNode_0 (this)
    returning i64
    let this = (jI this)
    return (TransformHttpRequestDocument__uget_baseNode this)
# jsig TransformHttpRequestDocument__m_getDoc_0 i64 -> i64
fn TransformHttpRequestDocument__m_getDoc_0 (this)
    returning i64
    let this = (jI this)
    return (TransformHttpRequestDocument__uget_document this)
# jsig TransformHttpRequestDocument__m_log_0 i64 -> i64
fn TransformHttpRequestDocument__m_log_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((TransformHttpRequestDocument__uget_baseNode this) != 0:i64)))
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "BaseNode: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hU (deref l_stringBuffer) (jm_getNodeName_0 (TransformHttpRequestDocument__uget_baseNode this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Log-Error: BaseNode is Null"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0ADocument: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (XmlDocumentHelper__s_toString_1__hO (TransformHttpRequestDocument__uget_document this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

