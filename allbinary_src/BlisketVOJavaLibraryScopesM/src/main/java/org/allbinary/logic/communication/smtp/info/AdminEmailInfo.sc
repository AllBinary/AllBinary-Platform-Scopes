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
# jclass AdminEmailInfo extends BasicEmailInfo
# jfield AdminEmailInfo logUtil
global AdminEmailInfo__sinit = 0:i64
# jsig AdminEmailInfo__clinit -> i64
fn AdminEmailInfo__clinit ()
    returning i64
    if ((deref AdminEmailInfo__sinit) != 0:i64)
        return 0:i64
    AdminEmailInfo__sinit = 1:i64
    (BasicEmailInfo__clinit)
    return 0:i64
# jsig AdminEmailInfo__initFields i64 -> i64
fn AdminEmailInfo__initFields (this)
    returning i64
    let this = (jI this)
    (AdminEmailInfo__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdminEmailInfo__init_2 i64 i64 i64 -> i64
fn AdminEmailInfo__init_2 (this p_subject p_textBody)
    returning i64
    let this = (jI this)
    let p_subject = (jI p_subject)
    let p_textBody = (jI p_textBody)
    local l_subject : i64 = p_subject
    local l_textBody : i64 = p_textBody
    (BasicEmailInfo__init_2 this (deref l_subject) (deref l_textBody))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AdminEmailInfo__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (AdminEmailInfo__uget_logUtil this) (jgetf_START (deref l_commonStrings)) this (jgetf_CONSTRUCTOR (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AdminEmailInfo__new_2 i64 i64 -> i64
fn AdminEmailInfo__new_2 (p_subject p_textBody)
    returning i64
    let p_subject = (jI p_subject)
    let p_textBody = (jI p_textBody)
    (AdminEmailInfo__clinit)
    local this : i64 = (jnew (deref jcid_AdminEmailInfo) (deref jsize_AdminEmailInfo))
    (AdminEmailInfo__init_2 (deref this) p_subject p_textBody)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AdminEmailInfo__m_init_0 i64 -> i64
fn AdminEmailInfo__m_init_0 (this)
    returning i64
    let this = (jI this)
    local l_adminConfigurationInterface : i64 = (AdminConfiguration__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_contextConfigurationInterface : i64 = (jm_getContextConfigurationInterface_0 (deref l_adminConfigurationInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_emailServerConfigurationInterface : i64 = (jm_getEmailServerConfigurationInterface_0 (deref l_contextConfigurationInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setEmailServerConfigurationInterface_1__hO__xEmailServerConfigurationInterface this (deref l_emailServerConfigurationInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

