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
# jclass UserEmailEventConfigurationMapping extends Object implements TableMappingInterface
# jfield UserEmailEventConfigurationMapping userEmailEventConfigurationInterface
global UserEmailEventConfigurationMapping__sinit = 0:i64
# jsig UserEmailEventConfigurationMapping__clinit -> i64
fn UserEmailEventConfigurationMapping__clinit ()
    returning i64
    if ((deref UserEmailEventConfigurationMapping__sinit) != 0:i64)
        return 0:i64
    UserEmailEventConfigurationMapping__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig UserEmailEventConfigurationMapping__initFields i64 -> i64
fn UserEmailEventConfigurationMapping__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UserEmailEventConfigurationMapping__init_1 i64 i64 -> i64
fn UserEmailEventConfigurationMapping__init_1 (this p_userEmailEventConfigurationInterface)
    returning i64
    let this = (jI this)
    let p_userEmailEventConfigurationInterface = (jI p_userEmailEventConfigurationInterface)
    local l_userEmailEventConfigurationInterface : i64 = p_userEmailEventConfigurationInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserEmailEventConfigurationMapping__initFields this)
    (UserEmailEventConfigurationMapping__uset_userEmailEventConfigurationInterface this (deref l_userEmailEventConfigurationInterface))
    return 0:i64
# jsig UserEmailEventConfigurationMapping__new_1 i64 -> i64
fn UserEmailEventConfigurationMapping__new_1 (p_userEmailEventConfigurationInterface)
    returning i64
    let p_userEmailEventConfigurationInterface = (jI p_userEmailEventConfigurationInterface)
    (UserEmailEventConfigurationMapping__clinit)
    local this : i64 = (jnew (deref jcid_UserEmailEventConfigurationMapping) (deref jsize_UserEmailEventConfigurationMapping))
    (UserEmailEventConfigurationMapping__init_1 (deref this) p_userEmailEventConfigurationInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UserEmailEventConfigurationMapping__m_toHashMap_0 i64 -> i64
fn UserEmailEventConfigurationMapping__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (UserEmailEventConfigurationData__sget_NAME) (jm_getName_0 (UserEmailEventConfigurationMapping__uget_userEmailEventConfigurationInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (UserEmailEventConfigurationData__sget_LISTENER_CLASSPATH) (jm_getEventListenerClassPath_0 (UserEmailEventConfigurationMapping__uget_userEmailEventConfigurationInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)
# jsig UserEmailEventConfigurationMapping__m_getKey_0 i64 -> i64
fn UserEmailEventConfigurationMapping__m_getKey_0 (this)
    returning i64
    let this = (jI this)
    return (UserEmailEventConfigurationData__sget_NAME)
# jsig UserEmailEventConfigurationMapping__m_toVector_0 i64 -> i64
fn UserEmailEventConfigurationMapping__m_toVector_0 (this)
    returning i64
    let this = (jI this)
    local l_vector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_vector) (jm_getName_0 (UserEmailEventConfigurationMapping__uget_userEmailEventConfigurationInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_vector) (jm_getEventListenerClassPath_0 (UserEmailEventConfigurationMapping__uget_userEmailEventConfigurationInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_vector)

