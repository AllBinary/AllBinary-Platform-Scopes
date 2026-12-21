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
# jpackage views.admin.storefront
# jclass AddValidationStoreFrontView extends HttpContextView implements ValidationComponentInterface
# jfield AddValidationStoreFrontView logUtil newStoreFrontInterface
global AddValidationStoreFrontView__sinit = 0:i64
# jsig AddValidationStoreFrontView__clinit -> i64
fn AddValidationStoreFrontView__clinit ()
    returning i64
    if ((deref AddValidationStoreFrontView__sinit) != 0:i64)
        return 0:i64
    AddValidationStoreFrontView__sinit = 1:i64
    (HttpContextView__clinit)
    return 0:i64
# jsig AddValidationStoreFrontView__initFields i64 -> i64
fn AddValidationStoreFrontView__initFields (this)
    returning i64
    let this = (jI this)
    (AddValidationStoreFrontView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AddValidationStoreFrontView__init_1 i64 i64 -> i64
fn AddValidationStoreFrontView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (HttpContextView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AddValidationStoreFrontView__initFields this)
    (AddValidationStoreFrontView__uset_newStoreFrontInterface this (StoreFront__new_1 (jm_getRequest_0 (jm_getPageContext_0 this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getName_0 (AddValidationStoreFrontView__uget_newStoreFrontInterface this)) == 0:i64)))
        (jm_setName_1__hS (AddValidationStoreFrontView__uget_newStoreFrontInterface this) (jm_getStoreName_0 (jm_getWeblisketSession_0 this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AddValidationStoreFrontView__new_1 i64 -> i64
fn AddValidationStoreFrontView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (AddValidationStoreFrontView__clinit)
    local this : i64 = (jnew (deref jcid_AddValidationStoreFrontView) (deref jsize_AddValidationStoreFrontView))
    (AddValidationStoreFrontView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AddValidationStoreFrontView__m_isValid_0 i64 -> i64
fn AddValidationStoreFrontView__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_valid : i64 = 1:i64
        if (jt (jb ((jm_isValid_0 (AddValidationStoreFrontView__uget_newStoreFrontInterface this)) == 0:i64)))
            l_valid = 0:i64
            _;
        if (jt (jb ((StoreFrontFactory__s_getInstance_1__hS (jm_getName_0 (AddValidationStoreFrontView__uget_newStoreFrontInterface this))) != 0:i64)))
            l_valid = 0:i64
            _;
        if (jt (jm_isFile_0 (AbFile__s_createAbFileFromAbPath_1__hO__xAbPath (AbPath__new_2 (jm_getStoreViewsPath_0 this) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))))))
            l_valid = 0:i64
            _;
        return (deref l_valid)
# jsig AddValidationStoreFrontView__m_getStoreViewsPath_0 i64 -> i64
fn AddValidationStoreFrontView__m_getStoreViewsPath_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (URLGLOBALS__s_getMainPath_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_XSLPATH (FREEBLISKET_PATH_GLOBALS__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (AddValidationStoreFrontView__uget_newStoreFrontInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig AddValidationStoreFrontView__m_validationInfo_0 i64 -> i64
fn AddValidationStoreFrontView__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_isValid_0 (AddValidationStoreFrontView__uget_newStoreFrontInterface this)) == 0:i64)))
            (jm_append_1__hU (deref l_stringBuffer) (jm_validationInfo_0 (AddValidationStoreFrontView__uget_newStoreFrontInterface this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((StoreFrontFactory__s_getInstance_1__hS (jm_getName_0 (AddValidationStoreFrontView__uget_newStoreFrontInterface this))) != 0:i64)))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Store name already used<br/>"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jm_isFile_0 (AbFile__s_createAbFileFromAbPath_1__hO__xAbPath (AbPath__new_2 (jm_getStoreViewsPath_0 this) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Store name clashes with template name<br/>"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AddValidationStoreFrontView__uget_logUtil this) (jr_str "Failed to generate validation error info") this (jr_str "validationInfo()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Error Validating Form")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AddValidationStoreFrontView__m_toValidationInfoDoc_0 i64 -> i64
fn AddValidationStoreFrontView__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AddValidationStoreFrontView__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn AddValidationStoreFrontView__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig AddValidationStoreFrontView__m_view_0 i64 -> i64
fn AddValidationStoreFrontView__m_view_0 (this)
    returning i64
    let this = (jI this)
    return (jm_view_1__hO (ValidationOnlyTempUtil__s_getInstance_0) this)
# jsig AddValidationStoreFrontView__m_getTransformInfoInterface_0 i64 -> i64
fn AddValidationStoreFrontView__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (HttpContextView__m_getTransformInfoInterface_0 this)

