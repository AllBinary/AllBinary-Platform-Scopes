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
# jpackage org.allbinary.logic.communication.smtp
# jclass BasicEmail extends Object implements EmailInterface
# jfield BasicEmail email
global BasicEmail__sinit = 0:i64
# jsig BasicEmail__clinit -> i64
fn BasicEmail__clinit ()
    returning i64
    if ((deref BasicEmail__sinit) != 0:i64)
        return 0:i64
    BasicEmail__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasicEmail__initFields i64 -> i64
fn BasicEmail__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicEmail__init_2 i64 i64 i64 -> i64
fn BasicEmail__init_2 (this p_emailInfo p_to)
    returning i64
    let this = (jI this)
    let p_emailInfo = (jI p_emailInfo)
    let p_to = (jI p_to)
    local l_emailInfo : i64 = p_emailInfo
    local l_to : i64 = p_to
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicEmail__initFields this)
    local l_basicEmailInfo : i64 = (jm_getBasicEmailInfo_0 (deref l_emailInfo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicEmail__uset_email this (AbEmail__new_7 (jm_getSmtpServer_0 (jm_getEmailServerConfigurationInterface_0 (deref l_basicEmailInfo))) (jm_getAccountName_0 (jm_getEmailServerConfigurationInterface_0 (deref l_basicEmailInfo))) (deref l_to) (jm_getSubject_0 (deref l_basicEmailInfo)) (jm_getTextBody_0 (deref l_basicEmailInfo)) (jm_getHtmlAttachment_0 (deref l_emailInfo)) (jm_getContentBase_0 (deref l_emailInfo))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicEmail__new_2 i64 i64 -> i64
fn BasicEmail__new_2 (p_emailInfo p_to)
    returning i64
    let p_emailInfo = (jI p_emailInfo)
    let p_to = (jI p_to)
    (BasicEmail__clinit)
    local this : i64 = (jnew (deref jcid_BasicEmail) (deref jsize_BasicEmail))
    (BasicEmail__init_2 (deref this) p_emailInfo p_to)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicEmail__m_getEmail_0 i64 -> i64
fn BasicEmail__m_getEmail_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getEmail_0 (BasicEmail__uget_email this))
# jsig BasicEmail__m_getMimeMessage_0 i64 -> i64
fn BasicEmail__m_getMimeMessage_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getMimeMessage_0 (BasicEmail__uget_email this))
# jsig BasicEmail__m_getDebugInfo_0 i64 -> i64
fn BasicEmail__m_getDebugInfo_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getDebugInfo_0 (BasicEmail__uget_email this))
# jsig BasicEmail__m_log_0 i64 -> i64
fn BasicEmail__m_log_0 (this)
    returning i64
    let this = (jI this)
    return (jm_log_0 (BasicEmail__uget_email this))
# jsig BasicEmail__m_toHashMap_0 i64 -> i64
fn BasicEmail__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toHashMap_0 (BasicEmail__uget_email this))
# jsig BasicEmail__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn BasicEmail__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return (jm_toXmlNode_1__hO__xDocument (BasicEmail__uget_email this) (deref l_document))
# jsig BasicEmail__m_toXmlDoc_0 i64 -> i64
fn BasicEmail__m_toXmlDoc_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toXmlDoc_0 (BasicEmail__uget_email this))

