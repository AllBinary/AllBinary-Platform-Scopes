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
# jpackage org.allbinary.logic.communication.smtp.info
# jclass EmailInfo extends Object
# jfield EmailInfo logUtil basicEmailInfo htmlAttachment contentBase
global EmailInfo__sinit = 0:i64
# jsig EmailInfo__clinit -> i64
fn EmailInfo__clinit ()
    returning i64
    if ((deref EmailInfo__sinit) != 0:i64)
        return 0:i64
    EmailInfo__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig EmailInfo__initFields i64 -> i64
fn EmailInfo__initFields (this)
    returning i64
    let this = (jI this)
    (EmailInfo__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig EmailInfo__init_1 i64 i64 -> i64
fn EmailInfo__init_1 (this p_basicEmailInfo)
    returning i64
    let this = (jI this)
    let p_basicEmailInfo = (jI p_basicEmailInfo)
    local l_basicEmailInfo : i64 = p_basicEmailInfo
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EmailInfo__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (EmailInfo__uget_logUtil this) (jgetf_START (deref l_commonStrings)) this (jgetf_CONSTRUCTOR (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_init_3__hONN this (deref l_basicEmailInfo) 0:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig EmailInfo__new_1 i64 -> i64
fn EmailInfo__new_1 (p_basicEmailInfo)
    returning i64
    let p_basicEmailInfo = (jI p_basicEmailInfo)
    (EmailInfo__clinit)
    local this : i64 = (jnew (deref jcid_EmailInfo) (deref jsize_EmailInfo))
    (EmailInfo__init_1 (deref this) p_basicEmailInfo)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig EmailInfo__init_3 i64 i64 i64 i64 -> i64
fn EmailInfo__init_3 (this p_basicEmailInfo p_htmlAttachment p_contentBase)
    returning i64
    let this = (jI this)
    let p_basicEmailInfo = (jI p_basicEmailInfo)
    let p_htmlAttachment = (jI p_htmlAttachment)
    let p_contentBase = (jI p_contentBase)
    local l_basicEmailInfo : i64 = p_basicEmailInfo
    local l_htmlAttachment : i64 = p_htmlAttachment
    local l_contentBase : i64 = p_contentBase
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EmailInfo__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (EmailInfo__uget_logUtil this) (jgetf_START (deref l_commonStrings)) this (jgetf_CONSTRUCTOR (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_init_3__hONN this (deref l_basicEmailInfo) 0:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig EmailInfo__new_3 i64 i64 i64 -> i64
fn EmailInfo__new_3 (p_basicEmailInfo p_htmlAttachment p_contentBase)
    returning i64
    let p_basicEmailInfo = (jI p_basicEmailInfo)
    let p_htmlAttachment = (jI p_htmlAttachment)
    let p_contentBase = (jI p_contentBase)
    (EmailInfo__clinit)
    local this : i64 = (jnew (deref jcid_EmailInfo) (deref jsize_EmailInfo))
    (EmailInfo__init_3 (deref this) p_basicEmailInfo p_htmlAttachment p_contentBase)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig EmailInfo__m_init_3__pOSS__xBasicEmailInfo_String_String i64 i64 i64 i64 -> i64
fn EmailInfo__m_init_3__pOSS__xBasicEmailInfo_String_String (this p_basicEmailInfo p_htmlAttachment p_contentBase)
    returning i64
    let this = (jI this)
    let p_basicEmailInfo = (jI p_basicEmailInfo)
    let p_htmlAttachment = (jI p_htmlAttachment)
    let p_contentBase = (jI p_contentBase)
    local l_basicEmailInfo : i64 = p_basicEmailInfo
    local l_htmlAttachment : i64 = p_htmlAttachment
    local l_contentBase : i64 = p_contentBase
    (EmailInfo__uset_basicEmailInfo this (deref l_basicEmailInfo))
    (EmailInfo__uset_htmlAttachment this (deref l_htmlAttachment))
    (EmailInfo__uset_contentBase this (deref l_contentBase))
    return 0:i64
# jsig EmailInfo__m_getBasicEmailInfo_0 i64 -> i64
fn EmailInfo__m_getBasicEmailInfo_0 (this)
    returning i64
    let this = (jI this)
    return (EmailInfo__uget_basicEmailInfo this)
# jsig EmailInfo__m_getHtmlAttachment_0 i64 -> i64
fn EmailInfo__m_getHtmlAttachment_0 (this)
    returning i64
    let this = (jI this)
    return (EmailInfo__uget_htmlAttachment this)
# jsig EmailInfo__m_getContentBase_0 i64 -> i64
fn EmailInfo__m_getContentBase_0 (this)
    returning i64
    let this = (jI this)
    return (EmailInfo__uget_contentBase this)
# jsig EmailInfo__m_toString_0 i64 -> i64
fn EmailInfo__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jr_concat (jr_str "Email Info: \x0A ") (jm_toString_0 (jm_getBasicEmailInfo_0 this)))

