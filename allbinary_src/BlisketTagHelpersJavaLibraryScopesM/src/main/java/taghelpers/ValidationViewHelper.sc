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
# jpackage taghelpers
# jclass ValidationViewHelper extends ViewHelper implements ValidationComponentInterface
# jfield ValidationViewHelper logUtil viewInterface
global ValidationViewHelper__sinit = 0:i64
# jsig ValidationViewHelper__clinit -> i64
fn ValidationViewHelper__clinit ()
    returning i64
    if ((deref ValidationViewHelper__sinit) != 0:i64)
        return 0:i64
    ValidationViewHelper__sinit = 1:i64
    (ViewHelper__clinit)
    return 0:i64
# jsig ValidationViewHelper__initFields i64 -> i64
fn ValidationViewHelper__initFields (this)
    returning i64
    let this = (jI this)
    (ValidationViewHelper__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ValidationViewHelper__init_2 i64 i64 i64 -> i64
fn ValidationViewHelper__init_2 (this p_hashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    local l_hashMap : i64 = p_hashMap
    local l_pageContext : i64 = p_pageContext
    (ViewHelper__init_2 this (deref l_hashMap) (deref l_pageContext))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ValidationViewHelper__initFields this)
    (ValidationViewHelper__uset_viewInterface this (jm_getViewObject_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPER (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (ValidationViewHelper__uget_logUtil this) (jgetf_START (ValidationViewHelper__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (ValidationViewHelper__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ValidationViewHelper__new_2 i64 i64 -> i64
fn ValidationViewHelper__new_2 (p_hashMap p_pageContext)
    returning i64
    let p_hashMap = (jI p_hashMap)
    let p_pageContext = (jI p_pageContext)
    (ValidationViewHelper__clinit)
    local this : i64 = (jnew (deref jcid_ValidationViewHelper) (deref jsize_ValidationViewHelper))
    (ValidationViewHelper__init_2 (deref this) p_hashMap p_pageContext)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ValidationViewHelper__m_isValid_0 i64 -> i64
fn ValidationViewHelper__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_TAGHELPER (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (ValidationViewHelper__uget_logUtil this) (jr_str "Started") this (jgetf_IS_VALID (ValidationViewHelper__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (jm_isValid_0 (ValidationViewHelper__uget_viewInterface this))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (ValidationViewHelper__uget_logUtil this) (jgetf_EXCEPTION (ValidationViewHelper__uget_commonStrings this)) this (jgetf_IS_VALID (ValidationViewHelper__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ValidationViewHelper__m_validationInfo_0 i64 -> i64
fn ValidationViewHelper__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (jm_validationInfo_0 (ValidationViewHelper__uget_viewInterface this))
# jsig ValidationViewHelper__m_toValidationInfoDoc_0 i64 -> i64
fn ValidationViewHelper__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (jm_toValidationInfoDoc_0 (ValidationViewHelper__uget_viewInterface this))
# jsig ValidationViewHelper__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn ValidationViewHelper__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    loop ()
        return (jm_toValidationInfoNode_1__hO__xDocument (ValidationViewHelper__uget_viewInterface this) (deref l_document))

