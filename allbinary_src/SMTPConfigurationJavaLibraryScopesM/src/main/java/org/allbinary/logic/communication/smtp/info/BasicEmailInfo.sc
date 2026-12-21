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
# jclass BasicEmailInfo extends Object
# jfield BasicEmailInfo logUtil subject textBody emailServerConfigurationInterface
global BasicEmailInfo__sinit = 0:i64
# jsig BasicEmailInfo__clinit -> i64
fn BasicEmailInfo__clinit ()
    returning i64
    if ((deref BasicEmailInfo__sinit) != 0:i64)
        return 0:i64
    BasicEmailInfo__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasicEmailInfo__initFields i64 -> i64
fn BasicEmailInfo__initFields (this)
    returning i64
    let this = (jI this)
    (BasicEmailInfo__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicEmailInfo__init_2 i64 i64 i64 -> i64
fn BasicEmailInfo__init_2 (this p_subject p_textBody)
    returning i64
    let this = (jI this)
    let p_subject = (jI p_subject)
    let p_textBody = (jI p_textBody)
    local l_subject : i64 = p_subject
    local l_textBody : i64 = p_textBody
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicEmailInfo__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (BasicEmailInfo__uget_logUtil this) (jgetf_START (deref l_commonStrings)) this (jgetf_CONSTRUCTOR (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (BasicEmailInfo__uset_subject this (deref l_subject))
    (BasicEmailInfo__uset_textBody this (deref l_textBody))
    return 0:i64
# jsig BasicEmailInfo__new_2 i64 i64 -> i64
fn BasicEmailInfo__new_2 (p_subject p_textBody)
    returning i64
    let p_subject = (jI p_subject)
    let p_textBody = (jI p_textBody)
    (BasicEmailInfo__clinit)
    local this : i64 = (jnew (deref jcid_BasicEmailInfo) (deref jsize_BasicEmailInfo))
    (BasicEmailInfo__init_2 (deref this) p_subject p_textBody)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicEmailInfo__m_getSubject_0 i64 -> i64
fn BasicEmailInfo__m_getSubject_0 (this)
    returning i64
    let this = (jI this)
    return (BasicEmailInfo__uget_subject this)
# jsig BasicEmailInfo__m_getTextBody_0 i64 -> i64
fn BasicEmailInfo__m_getTextBody_0 (this)
    returning i64
    let this = (jI this)
    return (BasicEmailInfo__uget_textBody this)
# jsig BasicEmailInfo__m_getEmailServerConfigurationInterface_0 i64 -> i64
fn BasicEmailInfo__m_getEmailServerConfigurationInterface_0 (this)
    returning i64
    let this = (jI this)
    return (BasicEmailInfo__uget_emailServerConfigurationInterface this)
# jsig BasicEmailInfo__m_setEmailServerConfigurationInterface_1__pO__xEmailServerConfigurationInterface i64 i64 -> i64
fn BasicEmailInfo__m_setEmailServerConfigurationInterface_1__pO__xEmailServerConfigurationInterface (this p_emailServerConfigurationInterface)
    returning i64
    let this = (jI this)
    let p_emailServerConfigurationInterface = (jI p_emailServerConfigurationInterface)
    local l_emailServerConfigurationInterface : i64 = p_emailServerConfigurationInterface
    (BasicEmailInfo__uset_emailServerConfigurationInterface this (deref l_emailServerConfigurationInterface))
    return 0:i64
# jsig BasicEmailInfo__m_toString_0 i64 -> i64
fn BasicEmailInfo__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (jm_getEmailServerConfigurationInterface_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (CommonSeps__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Subject: \x0A"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getSubject_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "\x0AText Body: \x0A"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getTextBody_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))
# jsig BasicEmailInfo__m_init_0 i64 -> i64
fn BasicEmailInfo__m_init_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

