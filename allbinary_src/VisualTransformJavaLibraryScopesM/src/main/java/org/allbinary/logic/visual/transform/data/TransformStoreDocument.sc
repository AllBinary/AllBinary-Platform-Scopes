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
# jclass TransformStoreDocument extends TransformHttpRequestDocument
# jfield TransformStoreDocument logUtil
global TransformStoreDocument__sinit = 0:i64
# jsig TransformStoreDocument__clinit -> i64
fn TransformStoreDocument__clinit ()
    returning i64
    if ((deref TransformStoreDocument__sinit) != 0:i64)
        return 0:i64
    TransformStoreDocument__sinit = 1:i64
    (TransformHttpRequestDocument__clinit)
    return 0:i64
# jsig TransformStoreDocument__initFields i64 -> i64
fn TransformStoreDocument__initFields (this)
    returning i64
    let this = (jI this)
    (TransformStoreDocument__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformStoreDocument__init_2 i64 i64 i64 -> i64
fn TransformStoreDocument__init_2 (this p_pageContext p_weblisketSession)
    returning i64
    let this = (jI this)
    let p_pageContext = (jI p_pageContext)
    let p_weblisketSession = (jI p_weblisketSession)
    local l_pageContext : i64 = p_pageContext
    local l_weblisketSession : i64 = p_weblisketSession
    (TransformHttpRequestDocument__init_2 this (deref l_pageContext) (deref l_weblisketSession))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformStoreDocument__initFields this)
    loop ()
        local l_storeName : i64 = (jm_getStoreName_0 (deref l_weblisketSession))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (TransformStoreDocument__uget_logUtil this) (jr_concat (jr_str "Using Session StoreName: ") (deref l_storeName)) this (jgetf_CONSTRUCTOR (TransformStoreDocument__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_appendChild_1__hU (jm_getBaseNode_0 this) (jm_toXmlNode_1__hU (StoreFrontViewFactory__s_getInstance_1__hS (deref l_storeName)) (jm_getDoc_0 this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (jm_getBaseNode_0 this) (jm_toXmlNode_1__hU (RequestParams__new_1 (jm_getRequest_0 (deref l_pageContext))) (jm_getDoc_0 this)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (TransformStoreDocument__uget_logUtil this) (jgetf_EXCEPTION (TransformStoreDocument__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (TransformStoreDocument__uget_commonStrings this)) (deref l_e))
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
# jsig TransformStoreDocument__new_2 i64 i64 -> i64
fn TransformStoreDocument__new_2 (p_pageContext p_weblisketSession)
    returning i64
    let p_pageContext = (jI p_pageContext)
    let p_weblisketSession = (jI p_weblisketSession)
    (TransformStoreDocument__clinit)
    local this : i64 = (jnew (deref jcid_TransformStoreDocument) (deref jsize_TransformStoreDocument))
    (TransformStoreDocument__init_2 (deref this) p_pageContext p_weblisketSession)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformStoreDocument__init_1 i64 i64 -> i64
fn TransformStoreDocument__init_1 (this p_searchRequest)
    returning i64
    let this = (jI this)
    let p_searchRequest = (jI p_searchRequest)
    local l_searchRequest : i64 = p_searchRequest
    (TransformHttpRequestDocument__init_1 this (deref l_searchRequest))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformStoreDocument__initFields this)
    loop ()
        (jm_appendChild_1__hU (jm_getBaseNode_0 this) (jm_toXmlNode_1__hU (StoreFrontViewFactory__s_getInstance_1__hS (jm_getName_0 (jm_getStoreFront_0 (deref l_searchRequest)))) (jm_getDoc_0 this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendChild_1__hU (jm_getBaseNode_0 this) (jm_getParamsNode_1__hU (jm_getParams_0 (deref l_searchRequest)) (jm_getDoc_0 this)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (TransformStoreDocument__uget_logUtil this) (jgetf_EXCEPTION (TransformStoreDocument__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (TransformStoreDocument__uget_commonStrings this)) (deref l_e))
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
# jsig TransformStoreDocument__new_1 i64 -> i64
fn TransformStoreDocument__new_1 (p_searchRequest)
    returning i64
    let p_searchRequest = (jI p_searchRequest)
    (TransformStoreDocument__clinit)
    local this : i64 = (jnew (deref jcid_TransformStoreDocument) (deref jsize_TransformStoreDocument))
    (TransformStoreDocument__init_1 (deref this) p_searchRequest)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

