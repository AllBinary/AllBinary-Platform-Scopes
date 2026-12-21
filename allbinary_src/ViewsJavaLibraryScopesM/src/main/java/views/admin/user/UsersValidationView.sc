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
# jpackage views.admin.user
# jclass UsersValidationView extends UsersView implements ValidationComponentInterface
# jfield UsersValidationView logUtil
global UsersValidationView__sinit = 0:i64
# jsig UsersValidationView__clinit -> i64
fn UsersValidationView__clinit ()
    returning i64
    if ((deref UsersValidationView__sinit) != 0:i64)
        return 0:i64
    UsersValidationView__sinit = 1:i64
    (UsersView__clinit)
    return 0:i64
# jsig UsersValidationView__initFields i64 -> i64
fn UsersValidationView__initFields (this)
    returning i64
    let this = (jI this)
    (UsersValidationView__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UsersValidationView__init_1 i64 i64 -> i64
fn UsersValidationView__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (UsersView__init_1 this (deref l_transformInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UsersValidationView__initFields this)
    local l_httpTransformInfoInterface : i64 = (jm_getTransformInfoInterface_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_role : i64 = (jm_get_1__hS (jm_getPropertiesHashMap_0 (deref l_httpTransformInfoInterface)) (jm_toString_0 (UserRoleData__sget_NAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_userRole : i64 = (UserRoleB__s_getRole_1__hS (deref l_role))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UsersValidationView__uset_userVector this (jm_getUsersWithRole_1__hO__xUserRole (UserEntityFactory__s_getInstance_0) (deref l_userRole)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UsersValidationView__new_1 i64 -> i64
fn UsersValidationView__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (UsersValidationView__clinit)
    local this : i64 = (jnew (deref jcid_UsersValidationView) (deref jsize_UsersValidationView))
    (UsersValidationView__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UsersValidationView__m_isValid_0 i64 -> i64
fn UsersValidationView__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jb ((jm_size_0 (UsersValidationView__uget_userVector this)) > 0:i64)))
            return 1:i64
        else
            return 0:i64
# jsig UsersValidationView__m_validationInfo_0 i64 -> i64
fn UsersValidationView__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (jr_str "No Users")
# jsig UsersValidationView__m_toValidationInfoDoc_0 i64 -> i64
fn UsersValidationView__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UsersValidationView__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn UsersValidationView__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig UsersValidationView__m_getTransformInfoInterface_0 i64 -> i64
fn UsersValidationView__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (UsersView__m_getTransformInfoInterface_0 this)

