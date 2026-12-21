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
# jclass UpdateValidationUserView extends HttpStoreComponentView implements ValidationComponentInterface
# jfield UpdateValidationUserView logUtil user
global UpdateValidationUserView__sinit = 0:i64
# jsig UpdateValidationUserView__clinit -> i64
fn UpdateValidationUserView__clinit ()
    returning i64
    if ((deref UpdateValidationUserView__sinit) != 0:i64)
        return 0:i64
    UpdateValidationUserView__sinit = 1:i64
    (HttpStoreComponentView__clinit)
    return 0:i64
# jsig UpdateValidationUserView__initFields i64 -> i64
fn UpdateValidationUserView__initFields (this)
    returning i64
    let this = (jI this)
    (UpdateValidationUserView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UpdateValidationUserView__init_1 i64 i64 -> i64
fn UpdateValidationUserView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (HttpStoreComponentView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UpdateValidationUserView__initFields this)
    (UpdateValidationUserView__uset_user this (NewUserFactory__s_getInstance_1__hO__xTransformInfoInterface (deref l_transformInfoInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UpdateValidationUserView__new_1 i64 -> i64
fn UpdateValidationUserView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (UpdateValidationUserView__clinit)
    local this : i64 = (jnew (deref jcid_UpdateValidationUserView) (deref jsize_UpdateValidationUserView))
    (UpdateValidationUserView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UpdateValidationUserView__m_isValid_0 i64 -> i64
fn UpdateValidationUserView__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jb ((jm_getUser_1__hS (UserEntityFactory__s_getInstance_0) (jm_getUserName_0 (UpdateValidationUserView__uget_user this))) == 0:i64)))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (UpdateValidationUserView__uget_logUtil this) (jr_str "User does not exist") this (jgetf_IS_VALID (UpdateValidationUserView__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            return 0:i64
        if (jt (jb ((jm_isValid_0 (UpdateValidationUserView__uget_user this)) == 0:i64)))
            return 0:i64
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (UpdateValidationUserView__uget_logUtil this) (jr_str "Failed to validate") this (jgetf_IS_VALID (UpdateValidationUserView__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UpdateValidationUserView__m_validationInfo_0 i64 -> i64
fn UpdateValidationUserView__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_getUser_1__hS (UserEntityFactory__s_getInstance_0) (jm_getUserName_0 (UpdateValidationUserView__uget_user this))) == 0:i64)))
            if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
                (jm_putF_3__hSOS (UpdateValidationUserView__uget_logUtil this) (jr_str "User does not exist") this (jr_str "validationInfo()"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Unable to update user that does not exist.<br />"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jm_isValid_0 (UpdateValidationUserView__uget_user this)) == 0:i64)))
            (jm_append_1__hU (deref l_stringBuffer) (jm_validationInfo_0 (UpdateValidationUserView__uget_user this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (UpdateValidationUserView__uget_logUtil this) (jr_str "Failed to generate validation error info") this (jr_str "validationInfo()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Error Getting Validation Info")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UpdateValidationUserView__m_toValidationInfoDoc_0 i64 -> i64
fn UpdateValidationUserView__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UpdateValidationUserView__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn UpdateValidationUserView__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig UpdateValidationUserView__m_view_0 i64 -> i64
fn UpdateValidationUserView__m_view_0 (this)
    returning i64
    let this = (jI this)
    return (jm_view_1__hO (ValidationOnlyTempUtil__s_getInstance_0) this)
# jsig UpdateValidationUserView__m_getTransformInfoInterface_0 i64 -> i64
fn UpdateValidationUserView__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (HttpStoreComponentView__m_getTransformInfoInterface_0 this)

