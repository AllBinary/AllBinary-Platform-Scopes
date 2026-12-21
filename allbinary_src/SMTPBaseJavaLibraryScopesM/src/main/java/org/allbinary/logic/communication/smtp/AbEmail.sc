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
# jclass AbEmail extends Object implements EmailInterface
# jfield AbEmail email
global AbEmail__sinit = 0:i64
# jsig AbEmail__clinit -> i64
fn AbEmail__clinit ()
    returning i64
    if ((deref AbEmail__sinit) != 0:i64)
        return 0:i64
    AbEmail__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AbEmail__initFields i64 -> i64
fn AbEmail__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AbEmail__init_7 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn AbEmail__init_7 (this p_server p_from p_to p_subject p_textBody p_htmlAttachment p_contentBase)
    returning i64
    let this = (jI this)
    let p_server = (jI p_server)
    let p_from = (jI p_from)
    let p_to = (jI p_to)
    let p_subject = (jI p_subject)
    let p_textBody = (jI p_textBody)
    let p_htmlAttachment = (jI p_htmlAttachment)
    let p_contentBase = (jI p_contentBase)
    local l_server : i64 = p_server
    local l_from : i64 = p_from
    local l_to : i64 = p_to
    local l_subject : i64 = p_subject
    local l_textBody : i64 = p_textBody
    local l_htmlAttachment : i64 = p_htmlAttachment
    local l_contentBase : i64 = p_contentBase
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbEmail__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGINGERROR (LogConfigTypeFactory__s_getInstance_0))))
        (AbEmail__uset_email this (Email__new_8 (deref l_from) (deref l_to) (deref l_subject) (deref l_server) (deref l_textBody) (deref l_htmlAttachment) (deref l_contentBase) 1:i64))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (AbEmail__uset_email this (Email__new_7 (deref l_from) (deref l_to) (deref l_subject) (deref l_server) (deref l_textBody) (deref l_htmlAttachment) (deref l_contentBase)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AbEmail__new_7 i64 i64 i64 i64 i64 i64 i64 -> i64
fn AbEmail__new_7 (p_server p_from p_to p_subject p_textBody p_htmlAttachment p_contentBase)
    returning i64
    let p_server = (jI p_server)
    let p_from = (jI p_from)
    let p_to = (jI p_to)
    let p_subject = (jI p_subject)
    let p_textBody = (jI p_textBody)
    let p_htmlAttachment = (jI p_htmlAttachment)
    let p_contentBase = (jI p_contentBase)
    (AbEmail__clinit)
    local this : i64 = (jnew (deref jcid_AbEmail) (deref jsize_AbEmail))
    (AbEmail__init_7 (deref this) p_server p_from p_to p_subject p_textBody p_htmlAttachment p_contentBase)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbEmail__m_getMimeMessage_0 i64 -> i64
fn AbEmail__m_getMimeMessage_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getMimeMessage_0 (AbEmail__uget_email this))
# jsig AbEmail__m_getDebugInfo_0 i64 -> i64
fn AbEmail__m_getDebugInfo_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getDebugInfo_0 (AbEmail__uget_email this))
# jsig AbEmail__m_log_0 i64 -> i64
fn AbEmail__m_log_0 (this)
    returning i64
    let this = (jI this)
    return (jm_log_0 (AbEmail__uget_email this))
# jsig AbEmail__m_toHashMap_0 i64 -> i64
fn AbEmail__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toHashMap_0 (AbEmail__uget_email this))
# jsig AbEmail__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn AbEmail__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return (jm_toXmlNode_1__hO__xDocument (AbEmail__uget_email this) (deref l_document))
# jsig AbEmail__m_getEmail_0 i64 -> i64
fn AbEmail__m_getEmail_0 (this)
    returning i64
    let this = (jI this)
    return (AbEmail__uget_email this)
# jsig AbEmail__m_toXmlDoc_0 i64 -> i64
fn AbEmail__m_toXmlDoc_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toXmlDoc_0 (AbEmail__uget_email this))

