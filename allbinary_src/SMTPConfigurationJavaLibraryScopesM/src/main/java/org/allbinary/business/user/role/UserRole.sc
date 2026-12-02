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
# jclass UserRole extends Object implements Serializable
# jfield UserRole basicUserRole userFactoryInterface
global UserRole__sinit = 0:i64
# jsig UserRole__clinit -> i64
fn UserRole__clinit ()
    returning i64
    if ((deref UserRole__sinit) != 0:i64)
        return 0:i64
    UserRole__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig UserRole__initFields i64 -> i64
fn UserRole__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UserRole__init_2 i64 i64 i64 -> i64
fn UserRole__init_2 (this p_aBasicUserRole p_aUserFactoryInterface)
    returning i64
    let this = (jI this)
    let p_aBasicUserRole = (jI p_aBasicUserRole)
    let p_aUserFactoryInterface = (jI p_aUserFactoryInterface)
    local l_aBasicUserRole : i64 = p_aBasicUserRole
    local l_aUserFactoryInterface : i64 = p_aUserFactoryInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserRole__initFields this)
    (UserRole__uset_basicUserRole this (deref l_aBasicUserRole))
    (UserRole__uset_userFactoryInterface this (deref l_aUserFactoryInterface))
    return 0:i64
# jsig UserRole__new_2 i64 i64 -> i64
fn UserRole__new_2 (p_aBasicUserRole p_aUserFactoryInterface)
    returning i64
    let p_aBasicUserRole = (jI p_aBasicUserRole)
    let p_aUserFactoryInterface = (jI p_aUserFactoryInterface)
    (UserRole__clinit)
    local this : i64 = (jnew (deref jcid_UserRole) (deref jsize_UserRole))
    (UserRole__init_2 (deref this) p_aBasicUserRole p_aUserFactoryInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UserRole__m_toString_0 i64 -> i64
fn UserRole__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (UserRole__uget_basicUserRole this))
# jsig UserRole__m_getBasicUserRole_0 i64 -> i64
fn UserRole__m_getBasicUserRole_0 (this)
    returning i64
    let this = (jI this)
    return (UserRole__uget_basicUserRole this)
# jsig UserRole__m_getUserFactory_0 i64 -> i64
fn UserRole__m_getUserFactory_0 (this)
    returning i64
    let this = (jI this)
    return (UserRole__uget_userFactoryInterface this)
# jsig UserRole__m_getSessionTimeout_0 i64 -> i64
fn UserRole__m_getSessionTimeout_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getSessionTimeout_0 (UserRole__uget_basicUserRole this))
# jsig UserRole__m_getSessionInactivityTimeout_0 i64 -> i64
fn UserRole__m_getSessionInactivityTimeout_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getSessionInactivityTimeout_0 (UserRole__uget_basicUserRole this))

