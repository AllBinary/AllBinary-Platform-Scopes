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
# jclass DeleteValidationUserView extends UserView implements ValidationComponentInterface
# jfield DeleteValidationUserView logUtil userName
global DeleteValidationUserView__sinit = 0:i64
# jsig DeleteValidationUserView__clinit -> i64
fn DeleteValidationUserView__clinit ()
    returning i64
    if ((deref DeleteValidationUserView__sinit) != 0:i64)
        return 0:i64
    DeleteValidationUserView__sinit = 1:i64
    (UserView__clinit)
    return 0:i64
# jsig DeleteValidationUserView__initFields i64 -> i64
fn DeleteValidationUserView__initFields (this)
    returning i64
    let this = (jI this)
    (DeleteValidationUserView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DeleteValidationUserView__init_1 i64 i64 -> i64
fn DeleteValidationUserView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (UserView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DeleteValidationUserView__initFields this)
    local l_httpServletRequest : i64 = (jm_getRequest_0 (jm_getPageContext_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashMap : i64 = (jm_toHashMap_0 (RequestParams__new_1 (deref l_httpServletRequest)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DeleteValidationUserView__uset_userName this (jm_get_0 (UserName__new_1 (deref l_hashMap))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (DeleteValidationUserView__uget_logUtil this) (jr_concat (jr_str "User Name: ") (DeleteValidationUserView__uget_userName this)) this (jgetf_CONSTRUCTOR (DeleteValidationUserView__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig DeleteValidationUserView__new_1 i64 -> i64
fn DeleteValidationUserView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (DeleteValidationUserView__clinit)
    local this : i64 = (jnew (deref jcid_DeleteValidationUserView) (deref jsize_DeleteValidationUserView))
    (DeleteValidationUserView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DeleteValidationUserView__m_isValid_0 i64 -> i64
fn DeleteValidationUserView__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jb ((jm_isValid_1__hS (UserName__s_getInstance_0) (DeleteValidationUserView__uget_userName this)) == 1:i64)))
            (DeleteValidationUserView__uset_user this (jm_getUser_1__hS (UserEntityFactory__s_getInstance_0) (DeleteValidationUserView__uget_userName this)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((DeleteValidationUserView__uget_user this) == 0:i64)))
                return 0:i64
            _;
        else
            return 0:i64
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (DeleteValidationUserView__uget_logUtil this) (jr_str "Failed to validate form") this (jgetf_IS_VALID (DeleteValidationUserView__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DeleteValidationUserView__m_validationInfo_0 i64 -> i64
fn DeleteValidationUserView__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_isValid_1__hS (UserName__s_getInstance_0) (DeleteValidationUserView__uget_userName this)) == 1:i64)))
            (DeleteValidationUserView__uset_user this (jm_getUser_1__hS (UserEntityFactory__s_getInstance_0) (DeleteValidationUserView__uget_userName this)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((DeleteValidationUserView__uget_user this) == 0:i64)))
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "User does not exist.<br />"))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        else
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "User Name is not valid.<br />"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (DeleteValidationUserView__uget_logUtil this) (jr_str "Failed to generate validation error info") this (jr_str "validationInfo()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Error Validating Form")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DeleteValidationUserView__m_toValidationInfoDoc_0 i64 -> i64
fn DeleteValidationUserView__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DeleteValidationUserView__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn DeleteValidationUserView__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig DeleteValidationUserView__m_getTransformInfoInterface_0 i64 -> i64
fn DeleteValidationUserView__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (UserView__m_getTransformInfoInterface_0 this)

