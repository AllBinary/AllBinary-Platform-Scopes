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
# jpackage views.business.context
# jclass HttpContextView extends HttpComponentView
# jfield HttpContextView logUtil commonStrings
global HttpContextView__sinit = 0:i64
# jsig HttpContextView__clinit -> i64
fn HttpContextView__clinit ()
    returning i64
    if ((deref HttpContextView__sinit) != 0:i64)
        return 0:i64
    HttpContextView__sinit = 1:i64
    (HttpComponentView__clinit)
    return 0:i64
# jsig HttpContextView__initFields i64 -> i64
fn HttpContextView__initFields (this)
    returning i64
    let this = (jI this)
    (HttpContextView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HttpContextView__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HttpContextView__init_1 i64 i64 -> i64
fn HttpContextView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (HttpComponentView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HttpContextView__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (HttpContextView__uget_logUtil this) (jr_concat (jr_str "View Name: ") (jm_getName_0 (deref l_transformInfoInterface))) this (jgetf_CONSTRUCTOR (HttpContextView__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_setTransformDocumentInterface_1__hU this (TransformHttpRequestDocumentFactory__s_getInstance_2__hUU (jm_getPageContext_0 this) (jm_getWeblisketSession_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HttpContextView__new_1 i64 -> i64
fn HttpContextView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (HttpContextView__clinit)
    local this : i64 = (jnew (deref jcid_HttpContextView) (deref jsize_HttpContextView))
    (HttpContextView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HttpContextView__m_view_0 i64 -> i64
fn HttpContextView__m_view_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_toXmlDoc_0 this)
        if ((deref jexc) != 0:i64)
            break;
        local l_success : i64 = (XmlDocumentHelper__s_toString_1__hU (jm_getDoc_0 this))
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_translate_1__hS (ContextTransformer__new_2 (HttpContextView__uget_abeClientInformation this) (jm_getTransformInfoInterface_0 this)) (deref l_success))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_result)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (HttpContextView__uget_logUtil this) (jgetf_EXCEPTION (HttpContextView__uget_commonStrings this)) this (jr_str "view") (deref l_e))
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

