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
# jclass FtpConfigurationView extends Object implements DomNodeInterface
# jfield FtpConfigurationView ftpConfigurationInterface
global FtpConfigurationView__sinit = 0:i64
# jsig FtpConfigurationView__clinit -> i64
fn FtpConfigurationView__clinit ()
    returning i64
    if ((deref FtpConfigurationView__sinit) != 0:i64)
        return 0:i64
    FtpConfigurationView__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig FtpConfigurationView__initFields i64 -> i64
fn FtpConfigurationView__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig FtpConfigurationView__init_1 i64 i64 -> i64
fn FtpConfigurationView__init_1 (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FtpConfigurationView__initFields this)
    (jm_setFtpConfigurationInterface_1__hO__xFtpConfigurationInterface this (FtpConfiguration__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_chileNodeList : i64 = (jm_getChildNodes_0 (deref l_node))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_server : i64 = (DomNodeHelper__s_getTextNodeValue_2__hSO__xString_NodeList (FtpConfigurationData__sget_SERVER) (deref l_chileNodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setServer_1__hS (jm_getFtpConfigurationInterface_0 this) (deref l_server))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_userName : i64 = (DomNodeHelper__s_getTextNodeValue_2__hSO__xString_NodeList (FtpConfigurationData__sget_USERNAME) (deref l_chileNodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setUserName_1__hS (jm_getFtpConfigurationInterface_0 this) (deref l_userName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_password : i64 = (DomNodeHelper__s_getTextNodeValue_2__hSO__xString_NodeList (FtpConfigurationData__sget_PASSWORD) (deref l_chileNodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPassword_1__hS (jm_getFtpConfigurationInterface_0 this) (deref l_password))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_path : i64 = (DomNodeHelper__s_getTextNodeValue_2__hSO__xString_NodeList (FtpConfigurationData__sget_PATH) (deref l_chileNodeList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPath_1__hS (jm_getFtpConfigurationInterface_0 this) (deref l_path))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FtpConfigurationView__new_1 i64 -> i64
fn FtpConfigurationView__new_1 (p_node)
    returning i64
    let p_node = (jI p_node)
    (FtpConfigurationView__clinit)
    local this : i64 = (jnew (deref jcid_FtpConfigurationView) (deref jsize_FtpConfigurationView))
    (FtpConfigurationView__init_1 (deref this) p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FtpConfigurationView__init_b_1 i64 i64 -> i64
fn FtpConfigurationView__init_b_1 (this p_ftpConfigurationInterface)
    returning i64
    let this = (jI this)
    let p_ftpConfigurationInterface = (jI p_ftpConfigurationInterface)
    local l_ftpConfigurationInterface : i64 = p_ftpConfigurationInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FtpConfigurationView__initFields this)
    (jm_setFtpConfigurationInterface_1__hO__xFtpConfigurationInterface this (deref l_ftpConfigurationInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FtpConfigurationView__new_b_1 i64 -> i64
fn FtpConfigurationView__new_b_1 (p_ftpConfigurationInterface)
    returning i64
    let p_ftpConfigurationInterface = (jI p_ftpConfigurationInterface)
    (FtpConfigurationView__clinit)
    local this : i64 = (jnew (deref jcid_FtpConfigurationView) (deref jsize_FtpConfigurationView))
    (FtpConfigurationView__init_b_1 (deref this) p_ftpConfigurationInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FtpConfigurationView__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn FtpConfigurationView__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_ftpConfigurationMapping : i64 = (FtpConfigurationMapping__new_1 (jm_getFtpConfigurationInterface_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashMap : i64 = (jm_toHashMap_0 (deref l_ftpConfigurationMapping))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_node : i64 = (ModDomHelper__s_createNameValueNodes_3__hOSO__xDocument_String_HashMap (deref l_document) (FtpConfigurationData__sget_NAME) (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)
# jsig FtpConfigurationView__m_getFtpConfigurationInterface_0 i64 -> i64
fn FtpConfigurationView__m_getFtpConfigurationInterface_0 (this)
    returning i64
    let this = (jI this)
    return (FtpConfigurationView__uget_ftpConfigurationInterface this)
# jsig FtpConfigurationView__m_setFtpConfigurationInterface_1__pO__xFtpConfigurationInterface i64 i64 -> i64
fn FtpConfigurationView__m_setFtpConfigurationInterface_1__pO__xFtpConfigurationInterface (this p_ftpConfigurationInterface)
    returning i64
    let this = (jI this)
    let p_ftpConfigurationInterface = (jI p_ftpConfigurationInterface)
    local l_ftpConfigurationInterface : i64 = p_ftpConfigurationInterface
    (FtpConfigurationView__uset_ftpConfigurationInterface this (deref l_ftpConfigurationInterface))
    return 0:i64

