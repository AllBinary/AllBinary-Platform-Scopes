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
# jpackage org.allbinary.logic.communication.ftp.configuration
# jclass FtpConfigurationMapping extends Object implements TableMappingInterface
# jfield FtpConfigurationMapping ftpConfigurationInterface
global FtpConfigurationMapping__sinit = 0:i64
# jsig FtpConfigurationMapping__clinit -> i64
fn FtpConfigurationMapping__clinit ()
    returning i64
    if ((deref FtpConfigurationMapping__sinit) != 0:i64)
        return 0:i64
    FtpConfigurationMapping__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig FtpConfigurationMapping__initFields i64 -> i64
fn FtpConfigurationMapping__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig FtpConfigurationMapping__init_1 i64 i64 -> i64
fn FtpConfigurationMapping__init_1 (this p_ftpConfigurationInterface)
    returning i64
    let this = (jI this)
    let p_ftpConfigurationInterface = (jI p_ftpConfigurationInterface)
    local l_ftpConfigurationInterface : i64 = p_ftpConfigurationInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FtpConfigurationMapping__initFields this)
    (FtpConfigurationMapping__uset_ftpConfigurationInterface this (deref l_ftpConfigurationInterface))
    return 0:i64
# jsig FtpConfigurationMapping__new_1 i64 -> i64
fn FtpConfigurationMapping__new_1 (p_ftpConfigurationInterface)
    returning i64
    let p_ftpConfigurationInterface = (jI p_ftpConfigurationInterface)
    (FtpConfigurationMapping__clinit)
    local this : i64 = (jnew (deref jcid_FtpConfigurationMapping) (deref jsize_FtpConfigurationMapping))
    (FtpConfigurationMapping__init_1 (deref this) p_ftpConfigurationInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FtpConfigurationMapping__m_toHashMap_0 i64 -> i64
fn FtpConfigurationMapping__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (FtpConfigurationData__sget_SERVER) (jm_getServer_0 (FtpConfigurationMapping__uget_ftpConfigurationInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (FtpConfigurationData__sget_USERNAME) (jm_getUserName_0 (FtpConfigurationMapping__uget_ftpConfigurationInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (FtpConfigurationData__sget_PASSWORD) (jm_getPassword_0 (FtpConfigurationMapping__uget_ftpConfigurationInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (FtpConfigurationData__sget_PATH) (jm_getPath_0 (FtpConfigurationMapping__uget_ftpConfigurationInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)
# jsig FtpConfigurationMapping__m_getKey_0 i64 -> i64
fn FtpConfigurationMapping__m_getKey_0 (this)
    returning i64
    let this = (jI this)
    return (FtpConfigurationData__sget_NAME)
# jsig FtpConfigurationMapping__m_toVector_0 i64 -> i64
fn FtpConfigurationMapping__m_toVector_0 (this)
    returning i64
    let this = (jI this)
    local l_vector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_vector) (jm_getServer_0 (FtpConfigurationMapping__uget_ftpConfigurationInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_vector) (jm_getUserName_0 (FtpConfigurationMapping__uget_ftpConfigurationInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_vector) (jm_getPassword_0 (FtpConfigurationMapping__uget_ftpConfigurationInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_vector) (jm_getPath_0 (FtpConfigurationMapping__uget_ftpConfigurationInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_vector)

