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
# jpackage org.allbinary.logic.communication.smtp.configuration.user
# jclass UserEmailConfigurationMapping extends Object implements TableMappingInterface
# jfield UserEmailConfigurationMapping userEmailConfigurationInterface
global UserEmailConfigurationMapping__sinit = 0:i64
# jsig UserEmailConfigurationMapping__clinit -> i64
fn UserEmailConfigurationMapping__clinit ()
    returning i64
    if ((deref UserEmailConfigurationMapping__sinit) != 0:i64)
        return 0:i64
    UserEmailConfigurationMapping__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig UserEmailConfigurationMapping__initFields i64 -> i64
fn UserEmailConfigurationMapping__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UserEmailConfigurationMapping__init_1 i64 i64 -> i64
fn UserEmailConfigurationMapping__init_1 (this p_userEmailConfigurationInterface)
    returning i64
    let this = (jI this)
    let p_userEmailConfigurationInterface = (jI p_userEmailConfigurationInterface)
    local l_userEmailConfigurationInterface : i64 = p_userEmailConfigurationInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserEmailConfigurationMapping__initFields this)
    (UserEmailConfigurationMapping__uset_userEmailConfigurationInterface this (deref l_userEmailConfigurationInterface))
    return 0:i64
# jsig UserEmailConfigurationMapping__new_1 i64 -> i64
fn UserEmailConfigurationMapping__new_1 (p_userEmailConfigurationInterface)
    returning i64
    let p_userEmailConfigurationInterface = (jI p_userEmailConfigurationInterface)
    (UserEmailConfigurationMapping__clinit)
    local this : i64 = (jnew (deref jcid_UserEmailConfigurationMapping) (deref jsize_UserEmailConfigurationMapping))
    (UserEmailConfigurationMapping__init_1 (deref this) p_userEmailConfigurationInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UserEmailConfigurationMapping__m_toHashMap_0 i64 -> i64
fn UserEmailConfigurationMapping__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)
# jsig UserEmailConfigurationMapping__m_getKey_0 i64 -> i64
fn UserEmailConfigurationMapping__m_getKey_0 (this)
    returning i64
    let this = (jI this)
    return (UserEmailConfigurationData__sget_NAME)
# jsig UserEmailConfigurationMapping__m_toVector_0 i64 -> i64
fn UserEmailConfigurationMapping__m_toVector_0 (this)
    returning i64
    let this = (jI this)
    local l_vector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_vector)

