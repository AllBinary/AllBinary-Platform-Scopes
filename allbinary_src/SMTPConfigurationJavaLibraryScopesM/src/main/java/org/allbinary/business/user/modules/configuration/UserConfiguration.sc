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
# jpackage org.allbinary.business.user.modules.configuration
# jclass UserConfiguration extends Object implements UserConfigurationInterface
# jfield UserConfiguration userEmailConfigurationInterface timeCreated timeLastModified
global UserConfiguration__sinit = 0:i64
# jsig UserConfiguration__clinit -> i64
fn UserConfiguration__clinit ()
    returning i64
    if ((deref UserConfiguration__sinit) != 0:i64)
        return 0:i64
    UserConfiguration__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig UserConfiguration__initFields i64 -> i64
fn UserConfiguration__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UserConfiguration__init_0 i64 -> i64
fn UserConfiguration__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserConfiguration__initFields this)
    (UserConfiguration__uset_userEmailConfigurationInterface this (UserEmailConfiguration__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserConfiguration__uset_timeCreated this (TimeCreated__new_1 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserConfiguration__uset_timeLastModified this (TimeLastModified__new_1 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserConfiguration__new_0 -> i64
fn UserConfiguration__new_0 ()
    returning i64
    (UserConfiguration__clinit)
    local this : i64 = (jnew (deref jcid_UserConfiguration) (deref jsize_UserConfiguration))
    (UserConfiguration__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UserConfiguration__init_1 i64 i64 -> i64
fn UserConfiguration__init_1 (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserConfiguration__initFields this)
    (UserConfiguration__uset_userEmailConfigurationInterface this (UserEmailConfiguration__new_1 (deref l_hashMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserConfiguration__uset_timeCreated this (TimeCreated__new_1 (jm_get_1__hS (deref l_hashMap) (jgetf_TIMECREATED (EntryData__s_getInstance_0)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserConfiguration__uset_timeLastModified this (TimeLastModified__new_1 (jm_get_1__hS (deref l_hashMap) (jgetf_LASTMODIFIED (EntryData__s_getInstance_0)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig UserConfiguration__new_1 i64 -> i64
fn UserConfiguration__new_1 (p_hashMap)
    returning i64
    let p_hashMap = (jI p_hashMap)
    (UserConfiguration__clinit)
    local this : i64 = (jnew (deref jcid_UserConfiguration) (deref jsize_UserConfiguration))
    (UserConfiguration__init_1 (deref this) p_hashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UserConfiguration__m_getUserEmailConfigurationInterface_0 i64 -> i64
fn UserConfiguration__m_getUserEmailConfigurationInterface_0 (this)
    returning i64
    let this = (jI this)
    return (UserConfiguration__uget_userEmailConfigurationInterface this)
# jsig UserConfiguration__m_setUserEmailConfigurationInterface_1__pO__xUserEmailConfigurationInterface i64 i64 -> i64
fn UserConfiguration__m_setUserEmailConfigurationInterface_1__pO__xUserEmailConfigurationInterface (this p_userEmailConfigurationInterface)
    returning i64
    let this = (jI this)
    let p_userEmailConfigurationInterface = (jI p_userEmailConfigurationInterface)
    local l_userEmailConfigurationInterface : i64 = p_userEmailConfigurationInterface
    (UserConfiguration__uset_userEmailConfigurationInterface this (deref l_userEmailConfigurationInterface))
    return 0:i64
# jsig UserConfiguration__m_getTimeCreated_0 i64 -> i64
fn UserConfiguration__m_getTimeCreated_0 (this)
    returning i64
    let this = (jI this)
    return (UserConfiguration__uget_timeCreated this)
# jsig UserConfiguration__m_getTimeLastModified_0 i64 -> i64
fn UserConfiguration__m_getTimeLastModified_0 (this)
    returning i64
    let this = (jI this)
    return (UserConfiguration__uget_timeLastModified this)
# jsig UserConfiguration__m_setTimeCreated_1__pO__xTimeCreated i64 i64 -> i64
fn UserConfiguration__m_setTimeCreated_1__pO__xTimeCreated (this p_timeCreated)
    returning i64
    let this = (jI this)
    let p_timeCreated = (jI p_timeCreated)
    local l_timeCreated : i64 = p_timeCreated
    (UserConfiguration__uset_timeCreated this (deref l_timeCreated))
    return 0:i64
# jsig UserConfiguration__m_setTimeLastModified_1__pO__xTimeLastModified i64 i64 -> i64
fn UserConfiguration__m_setTimeLastModified_1__pO__xTimeLastModified (this p_timeLastModified)
    returning i64
    let this = (jI this)
    let p_timeLastModified = (jI p_timeLastModified)
    local l_timeLastModified : i64 = p_timeLastModified
    (UserConfiguration__uset_timeLastModified this (deref l_timeLastModified))
    return 0:i64

