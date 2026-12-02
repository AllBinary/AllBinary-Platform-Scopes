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
# jclass FtpConfiguration extends Object implements FtpConfigurationInterface
# jfield FtpConfiguration ftpServer ftpPath ftpUserName ftpPassword
global FtpConfiguration__sinit = 0:i64
# jsig FtpConfiguration__clinit -> i64
fn FtpConfiguration__clinit ()
    returning i64
    if ((deref FtpConfiguration__sinit) != 0:i64)
        return 0:i64
    FtpConfiguration__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig FtpConfiguration__initFields i64 -> i64
fn FtpConfiguration__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig FtpConfiguration__init_0 i64 -> i64
fn FtpConfiguration__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FtpConfiguration__initFields this)
    return 0:i64
# jsig FtpConfiguration__new_0 -> i64
fn FtpConfiguration__new_0 ()
    returning i64
    (FtpConfiguration__clinit)
    local this : i64 = (jnew (deref jcid_FtpConfiguration) (deref jsize_FtpConfiguration))
    (FtpConfiguration__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FtpConfiguration__init_1 i64 i64 -> i64
fn FtpConfiguration__init_1 (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FtpConfiguration__initFields this)
    (FtpConfiguration__uset_ftpServer this (jm_get_1__hS (deref l_hashMap) (FtpConfigurationData__sget_SERVER)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FtpConfiguration__uset_ftpPath this (jm_get_1__hS (deref l_hashMap) (FtpConfigurationData__sget_PATH)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FtpConfiguration__uset_ftpUserName this (jm_get_1__hS (deref l_hashMap) (FtpConfigurationData__sget_USERNAME)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FtpConfiguration__uset_ftpPassword this (jm_get_1__hS (deref l_hashMap) (FtpConfigurationData__sget_PASSWORD)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FtpConfiguration__new_1 i64 -> i64
fn FtpConfiguration__new_1 (p_hashMap)
    returning i64
    let p_hashMap = (jI p_hashMap)
    (FtpConfiguration__clinit)
    local this : i64 = (jnew (deref jcid_FtpConfiguration) (deref jsize_FtpConfiguration))
    (FtpConfiguration__init_1 (deref this) p_hashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FtpConfiguration__m_getServer_0 i64 -> i64
fn FtpConfiguration__m_getServer_0 (this)
    returning i64
    let this = (jI this)
    return (FtpConfiguration__uget_ftpServer this)
# jsig FtpConfiguration__m_getPath_0 i64 -> i64
fn FtpConfiguration__m_getPath_0 (this)
    returning i64
    let this = (jI this)
    return (FtpConfiguration__uget_ftpPath this)
# jsig FtpConfiguration__m_getUserName_0 i64 -> i64
fn FtpConfiguration__m_getUserName_0 (this)
    returning i64
    let this = (jI this)
    return (FtpConfiguration__uget_ftpUserName this)
# jsig FtpConfiguration__m_getPassword_0 i64 -> i64
fn FtpConfiguration__m_getPassword_0 (this)
    returning i64
    let this = (jI this)
    return (FtpConfiguration__uget_ftpPassword this)
# jsig FtpConfiguration__m_setServer_1__pS i64 i64 -> i64
fn FtpConfiguration__m_setServer_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (FtpConfiguration__uset_ftpServer this (deref l_value))
    return 0:i64
# jsig FtpConfiguration__m_setPath_1__pS i64 i64 -> i64
fn FtpConfiguration__m_setPath_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (FtpConfiguration__uset_ftpPath this (deref l_value))
    return 0:i64
# jsig FtpConfiguration__m_setUserName_1__pS i64 i64 -> i64
fn FtpConfiguration__m_setUserName_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (FtpConfiguration__uset_ftpUserName this (deref l_value))
    return 0:i64
# jsig FtpConfiguration__m_setPassword_1__pS i64 i64 -> i64
fn FtpConfiguration__m_setPassword_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (FtpConfiguration__uset_ftpPassword this (deref l_value))
    return 0:i64

