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
# jpackage org.allbinary.logic.communication.smtp.configuration.user.event
# jclass UserEmailEventsConfigurationMapping extends Object implements TableMappingInterface
# jfield UserEmailEventsConfigurationMapping userEmailEventsConfigurationInterface
global UserEmailEventsConfigurationMapping__sinit = 0:i64
# jsig UserEmailEventsConfigurationMapping__clinit -> i64
fn UserEmailEventsConfigurationMapping__clinit ()
    returning i64
    if ((deref UserEmailEventsConfigurationMapping__sinit) != 0:i64)
        return 0:i64
    UserEmailEventsConfigurationMapping__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig UserEmailEventsConfigurationMapping__initFields i64 -> i64
fn UserEmailEventsConfigurationMapping__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UserEmailEventsConfigurationMapping__init_1 i64 i64 -> i64
fn UserEmailEventsConfigurationMapping__init_1 (this p_userEmailEventsConfigurationInterface)
    returning i64
    let this = (jI this)
    let p_userEmailEventsConfigurationInterface = (jI p_userEmailEventsConfigurationInterface)
    local l_userEmailEventsConfigurationInterface : i64 = p_userEmailEventsConfigurationInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserEmailEventsConfigurationMapping__initFields this)
    (UserEmailEventsConfigurationMapping__uset_userEmailEventsConfigurationInterface this (deref l_userEmailEventsConfigurationInterface))
    return 0:i64
# jsig UserEmailEventsConfigurationMapping__new_1 i64 -> i64
fn UserEmailEventsConfigurationMapping__new_1 (p_userEmailEventsConfigurationInterface)
    returning i64
    let p_userEmailEventsConfigurationInterface = (jI p_userEmailEventsConfigurationInterface)
    (UserEmailEventsConfigurationMapping__clinit)
    local this : i64 = (jnew (deref jcid_UserEmailEventsConfigurationMapping) (deref jsize_UserEmailEventsConfigurationMapping))
    (UserEmailEventsConfigurationMapping__init_1 (deref this) p_userEmailEventsConfigurationInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UserEmailEventsConfigurationMapping__m_toHashMap_0 i64 -> i64
fn UserEmailEventsConfigurationMapping__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)
# jsig UserEmailEventsConfigurationMapping__m_getKey_0 i64 -> i64
fn UserEmailEventsConfigurationMapping__m_getKey_0 (this)
    returning i64
    let this = (jI this)
    return (UserEmailEventsConfigurationData__sget_NAME)
# jsig UserEmailEventsConfigurationMapping__m_toVector_0 i64 -> i64
fn UserEmailEventsConfigurationMapping__m_toVector_0 (this)
    returning i64
    let this = (jI this)
    local l_vector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_vector)

