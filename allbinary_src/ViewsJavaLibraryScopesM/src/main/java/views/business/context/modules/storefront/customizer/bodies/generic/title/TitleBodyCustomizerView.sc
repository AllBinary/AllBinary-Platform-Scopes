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
# jpackage views.business.context.modules.storefront.customizer.bodies.generic.title
# jclass TitleBodyCustomizerView extends HttpStoreComponentView implements DomNodeInterface
# jfield TitleBodyCustomizerView logUtil titleBody
global TitleBodyCustomizerView__sinit = 0:i64
global TitleBodyCustomizerView__sv_NAME = 0:i64
# jsig TitleBodyCustomizerView__sget_NAME -> i64
fn TitleBodyCustomizerView__sget_NAME ()
    returning i64
    (TitleBodyCustomizerView__clinit)
    return (deref TitleBodyCustomizerView__sv_NAME)
# jsig TitleBodyCustomizerView__sset_NAME i64 -> i64
fn TitleBodyCustomizerView__sset_NAME (v)
    returning i64
    let v = (jI v)
    (TitleBodyCustomizerView__clinit)
    TitleBodyCustomizerView__sv_NAME = v
    return v
# jsig TitleBodyCustomizerView__clinit -> i64
fn TitleBodyCustomizerView__clinit ()
    returning i64
    if ((deref TitleBodyCustomizerView__sinit) != 0:i64)
        return 0:i64
    TitleBodyCustomizerView__sinit = 1:i64
    (HttpStoreComponentView__clinit)
    TitleBodyCustomizerView__sv_NAME = (jr_str "None")
    return 0:i64
# jsig TitleBodyCustomizerView__initFields i64 -> i64
fn TitleBodyCustomizerView__initFields (this)
    returning i64
    let this = (jI this)
    (TitleBodyCustomizerView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TitleBodyCustomizerView__init_1 i64 i64 -> i64
fn TitleBodyCustomizerView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (HttpStoreComponentView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TitleBodyCustomizerView__initFields this)
    return 0:i64
# jsig TitleBodyCustomizerView__new_1 i64 -> i64
fn TitleBodyCustomizerView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (TitleBodyCustomizerView__clinit)
    local this : i64 = (jnew (deref jcid_TitleBodyCustomizerView) (deref jsize_TitleBodyCustomizerView))
    (TitleBodyCustomizerView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TitleBodyCustomizerView__m_addDomNodeInterfaces_0 i64 -> i64
fn TitleBodyCustomizerView__m_addDomNodeInterfaces_0 (this)
    returning i64
    let this = (jI this)
    (jm_addDomNodeInterface_1__hO__xDomNodeInterface this (TitleBodyCustomizerView__uget_titleBody this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addDomNodeInterface_1__hO__xDomNodeInterface this this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TitleBodyCustomizerView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn TitleBodyCustomizerView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_pageName : i64 = (jm_getPageNameHack_2__hSS (TransformTemplateCustomizerUtil__s_getInstance_0) (jm_getName_0 (jm_getTransformInfoInterface_0 this)) (jm_getStoreName_0 (jm_getWeblisketSession_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isEmpty_1__hS (StringValidationUtil__s_getInstance_0) (deref l_pageName)))
        l_pageName = (TitleBodyCustomizerView__sget_NAME)
        _;
    return (ModDomHelper__s_createNameValueNodes_3__hOSS__xDocument_String_String (deref l_document) (jgetf_NAME (PageData__s_getInstance_0)) (deref l_pageName))
# jsig TitleBodyCustomizerView__m_view_0 i64 -> i64
fn TitleBodyCustomizerView__m_view_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_success : i64 = (XmlDocumentHelper__s_toString_1__hU (jm_getDoc_0 this))
        if ((deref jexc) != 0:i64)
            break;
        local l_result : i64 = (jm_translate_1__hS (StoreTransformer__new_2 (TitleBodyCustomizerView__uget_abeClientInformation this) (jm_getTransformInfoInterface_0 this)) (deref l_success))
        if ((deref jexc) != 0:i64)
            break;
        return (StringEscapeUtils__s_unescapeHtml3_1__hS (deref l_result))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPERERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (TitleBodyCustomizerView__uget_logUtil this) (jgetf_EXCEPTION (TitleBodyCustomizerView__uget_commonStrings this)) this (jr_str "view()") (deref l_e))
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

