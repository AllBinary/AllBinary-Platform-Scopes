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
# jpackage org.allbinary.business.user.role
# jclass BasicUserRole extends Object implements Serializable
# jfield BasicUserRole m_int_RoleId role displayValue sessionTimeout sessionInactivityTimeout
global BasicUserRole__sinit = 0:i64
# jsig BasicUserRole__clinit -> i64
fn BasicUserRole__clinit ()
    returning i64
    if ((deref BasicUserRole__sinit) != 0:i64)
        return 0:i64
    BasicUserRole__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasicUserRole__initFields i64 -> i64
fn BasicUserRole__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicUserRole__init_4 i64 i64 i64 i64 i64 -> i64
fn BasicUserRole__init_4 (this p_aRole p_a_int_RoleId p_aSessionTimeout p_aSessionInactivityTimeout)
    returning i64
    let this = (jI this)
    let p_aRole = (jI p_aRole)
    let p_a_int_RoleId = (jI p_a_int_RoleId)
    let p_aSessionTimeout = (jI p_aSessionTimeout)
    let p_aSessionInactivityTimeout = (jI p_aSessionInactivityTimeout)
    local l_aRole : i64 = p_aRole
    local l_a_int_RoleId : i64 = p_a_int_RoleId
    local l_aSessionTimeout : i64 = p_aSessionTimeout
    local l_aSessionInactivityTimeout : i64 = p_aSessionInactivityTimeout
    (BasicUserRole__init_5 this (deref l_aRole) (deref l_aRole) (deref l_a_int_RoleId) (deref l_aSessionTimeout) (deref l_aSessionInactivityTimeout))
    return 0:i64
# jsig BasicUserRole__new_4 i64 i64 i64 i64 -> i64
fn BasicUserRole__new_4 (p_aRole p_a_int_RoleId p_aSessionTimeout p_aSessionInactivityTimeout)
    returning i64
    let p_aRole = (jI p_aRole)
    let p_a_int_RoleId = (jI p_a_int_RoleId)
    let p_aSessionTimeout = (jI p_aSessionTimeout)
    let p_aSessionInactivityTimeout = (jI p_aSessionInactivityTimeout)
    (BasicUserRole__clinit)
    local this : i64 = (jnew (deref jcid_BasicUserRole) (deref jsize_BasicUserRole))
    (BasicUserRole__init_4 (deref this) p_aRole p_a_int_RoleId p_aSessionTimeout p_aSessionInactivityTimeout)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicUserRole__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn BasicUserRole__init_5 (this p_aRole p_aDisplayValue p_a_int_RoleId p_aSessionTimeout p_aSessionInactivityTimeout)
    returning i64
    let this = (jI this)
    let p_aRole = (jI p_aRole)
    let p_aDisplayValue = (jI p_aDisplayValue)
    let p_a_int_RoleId = (jI p_a_int_RoleId)
    let p_aSessionTimeout = (jI p_aSessionTimeout)
    let p_aSessionInactivityTimeout = (jI p_aSessionInactivityTimeout)
    local l_aRole : i64 = p_aRole
    local l_aDisplayValue : i64 = p_aDisplayValue
    local l_a_int_RoleId : i64 = p_a_int_RoleId
    local l_aSessionTimeout : i64 = p_aSessionTimeout
    local l_aSessionInactivityTimeout : i64 = p_aSessionInactivityTimeout
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicUserRole__initFields this)
    (BasicUserRole__uset_m_int_RoleId this (deref l_a_int_RoleId))
    (BasicUserRole__uset_role this (deref l_aRole))
    (BasicUserRole__uset_displayValue this (deref l_aDisplayValue))
    (BasicUserRole__uset_sessionTimeout this (deref l_aSessionTimeout))
    (BasicUserRole__uset_sessionInactivityTimeout this (deref l_aSessionInactivityTimeout))
    (jm_add_1__hO (jgetf_roleVector (BasicUserRoles__s_getInstance_0)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicUserRole__new_5 i64 i64 i64 i64 i64 -> i64
fn BasicUserRole__new_5 (p_aRole p_aDisplayValue p_a_int_RoleId p_aSessionTimeout p_aSessionInactivityTimeout)
    returning i64
    let p_aRole = (jI p_aRole)
    let p_aDisplayValue = (jI p_aDisplayValue)
    let p_a_int_RoleId = (jI p_a_int_RoleId)
    let p_aSessionTimeout = (jI p_aSessionTimeout)
    let p_aSessionInactivityTimeout = (jI p_aSessionInactivityTimeout)
    (BasicUserRole__clinit)
    local this : i64 = (jnew (deref jcid_BasicUserRole) (deref jsize_BasicUserRole))
    (BasicUserRole__init_5 (deref this) p_aRole p_aDisplayValue p_a_int_RoleId p_aSessionTimeout p_aSessionInactivityTimeout)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicUserRole__m_getRoleId_0 i64 -> i64
fn BasicUserRole__m_getRoleId_0 (this)
    returning i64
    let this = (jI this)
    return (BasicUserRole__uget_m_int_RoleId this)
# jsig BasicUserRole__m_getRole_0 i64 -> i64
fn BasicUserRole__m_getRole_0 (this)
    returning i64
    let this = (jI this)
    return (BasicUserRole__uget_role this)
# jsig BasicUserRole__m_getSessionTimeout_0 i64 -> i64
fn BasicUserRole__m_getSessionTimeout_0 (this)
    returning i64
    let this = (jI this)
    return (BasicUserRole__uget_sessionTimeout this)
# jsig BasicUserRole__m_getSessionInactivityTimeout_0 i64 -> i64
fn BasicUserRole__m_getSessionInactivityTimeout_0 (this)
    returning i64
    let this = (jI this)
    return (BasicUserRole__uget_sessionInactivityTimeout this)
# jsig BasicUserRole__m_equals_1__pO__xBasicUserRole i64 i64 -> i64
fn BasicUserRole__m_equals_1__pO__xBasicUserRole (this p_basicUserRole)
    returning i64
    let this = (jI this)
    let p_basicUserRole = (jI p_basicUserRole)
    local l_basicUserRole : i64 = p_basicUserRole
    if (jt (jb ((jm_getRoleId_0 this) == (jm_getRoleId_0 (deref l_basicUserRole)))))
        return 1:i64
    return 0:i64
# jsig BasicUserRole__m_toString_0 i64 -> i64
fn BasicUserRole__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getRole_0 this)

