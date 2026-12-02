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
# jpackage org.allbinary.logic.communication.smtp.configuration.server
# jclass EmailServerConfigurationMapping extends Object implements TableMappingInterface
# jfield EmailServerConfigurationMapping emailServerConfigurationInterface
global EmailServerConfigurationMapping__sinit = 0:i64
# jsig EmailServerConfigurationMapping__clinit -> i64
fn EmailServerConfigurationMapping__clinit ()
    returning i64
    if ((deref EmailServerConfigurationMapping__sinit) != 0:i64)
        return 0:i64
    EmailServerConfigurationMapping__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig EmailServerConfigurationMapping__initFields i64 -> i64
fn EmailServerConfigurationMapping__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig EmailServerConfigurationMapping__init_1 i64 i64 -> i64
fn EmailServerConfigurationMapping__init_1 (this p_emailServerConfigurationInterface)
    returning i64
    let this = (jI this)
    let p_emailServerConfigurationInterface = (jI p_emailServerConfigurationInterface)
    local l_emailServerConfigurationInterface : i64 = p_emailServerConfigurationInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EmailServerConfigurationMapping__initFields this)
    (EmailServerConfigurationMapping__uset_emailServerConfigurationInterface this (deref l_emailServerConfigurationInterface))
    return 0:i64
# jsig EmailServerConfigurationMapping__new_1 i64 -> i64
fn EmailServerConfigurationMapping__new_1 (p_emailServerConfigurationInterface)
    returning i64
    let p_emailServerConfigurationInterface = (jI p_emailServerConfigurationInterface)
    (EmailServerConfigurationMapping__clinit)
    local this : i64 = (jnew (deref jcid_EmailServerConfigurationMapping) (deref jsize_EmailServerConfigurationMapping))
    (EmailServerConfigurationMapping__init_1 (deref this) p_emailServerConfigurationInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig EmailServerConfigurationMapping__m_toHashMap_0 i64 -> i64
fn EmailServerConfigurationMapping__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (EmailServerConfigurationData__sget_SERVER) (jm_getSmtpServer_0 (EmailServerConfigurationMapping__uget_emailServerConfigurationInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (EmailServerConfigurationData__sget_ACCOUNT) (jm_getAccountName_0 (EmailServerConfigurationMapping__uget_emailServerConfigurationInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (EmailServerConfigurationData__sget_PASSWORD) (jm_getPassword_0 (EmailServerConfigurationMapping__uget_emailServerConfigurationInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)
# jsig EmailServerConfigurationMapping__m_getKey_0 i64 -> i64
fn EmailServerConfigurationMapping__m_getKey_0 (this)
    returning i64
    let this = (jI this)
    return (EmailServerConfigurationData__sget_NAME)
# jsig EmailServerConfigurationMapping__m_toVector_0 i64 -> i64
fn EmailServerConfigurationMapping__m_toVector_0 (this)
    returning i64
    let this = (jI this)
    local l_vector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_vector) (jm_getSmtpServer_0 (EmailServerConfigurationMapping__uget_emailServerConfigurationInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_vector)

