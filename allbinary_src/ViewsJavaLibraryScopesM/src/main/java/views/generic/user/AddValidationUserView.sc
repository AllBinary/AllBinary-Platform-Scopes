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
# jpackage views.generic.user
# jclass AddValidationUserView extends HttpStoreComponentView implements ValidationComponentInterface
# jfield AddValidationUserView logUtil user
global AddValidationUserView__sinit = 0:i64
# jsig AddValidationUserView__clinit -> i64
fn AddValidationUserView__clinit ()
    returning i64
    if ((deref AddValidationUserView__sinit) != 0:i64)
        return 0:i64
    AddValidationUserView__sinit = 1:i64
    (HttpStoreComponentView__clinit)
    return 0:i64
# jsig AddValidationUserView__initFields i64 -> i64
fn AddValidationUserView__initFields (this)
    returning i64
    let this = (jI this)
    (AddValidationUserView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AddValidationUserView__init_1 i64 i64 -> i64
fn AddValidationUserView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (HttpStoreComponentView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AddValidationUserView__initFields this)
    (AddValidationUserView__uset_user this (NewUserFactory__s_getInstance_1__hO__xTransformInfoInterface (deref l_transformInfoInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AddValidationUserView__new_1 i64 -> i64
fn AddValidationUserView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (AddValidationUserView__clinit)
    local this : i64 = (jnew (deref jcid_AddValidationUserView) (deref jsize_AddValidationUserView))
    (AddValidationUserView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AddValidationUserView__m_isValid_0 i64 -> i64
fn AddValidationUserView__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jb ((jm_getUser_1__hS (UserEntityFactory__s_getInstance_0) (jm_getUserName_0 (AddValidationUserView__uget_user this))) != 0:i64)))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (AddValidationUserView__uget_logUtil this) (jr_str "User already in existance.") this (jgetf_IS_VALID (AddValidationUserView__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return 0:i64
        if (jt (jb ((jm_isValid_0 (AddValidationUserView__uget_user this)) == 0:i64)))
            return 0:i64
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AddValidationUserView__uget_logUtil this) (jr_str "Failed to validate") this (jgetf_IS_VALID (AddValidationUserView__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AddValidationUserView__m_validationInfo_0 i64 -> i64
fn AddValidationUserView__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_getUser_1__hS (UserEntityFactory__s_getInstance_0) (jm_getUserName_0 (AddValidationUserView__uget_user this))) != 0:i64)))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (AddValidationUserView__uget_logUtil this) (jr_str "User already exists") this (jr_str "validationInfo()"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "The User Name you selected is already in use.<br/>  Please select another User Name.<br />"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jm_isValid_0 (AddValidationUserView__uget_user this)) == 0:i64)))
            (jm_append_1__hU (deref l_stringBuffer) (jm_validationInfo_0 (AddValidationUserView__uget_user this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (AddValidationUserView__uget_logUtil this) (jr_str "Failed to generate validation error info") this (jr_str "validationInfo()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Error Getting Validation Info")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AddValidationUserView__m_toValidationInfoDoc_0 i64 -> i64
fn AddValidationUserView__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AddValidationUserView__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn AddValidationUserView__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig AddValidationUserView__m_view_0 i64 -> i64
fn AddValidationUserView__m_view_0 (this)
    returning i64
    let this = (jI this)
    return (jm_view_1__hO (ValidationOnlyTempUtil__s_getInstance_0) this)
# jsig AddValidationUserView__m_getTransformInfoInterface_0 i64 -> i64
fn AddValidationUserView__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (HttpStoreComponentView__m_getTransformInfoInterface_0 this)

