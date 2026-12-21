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
# jclass StoreEmailInfo extends BasicEmailInfo
# jfield StoreEmailInfo logUtil storeFrontInterface
global StoreEmailInfo__sinit = 0:i64
# jsig StoreEmailInfo__clinit -> i64
fn StoreEmailInfo__clinit ()
    returning i64
    if ((deref StoreEmailInfo__sinit) != 0:i64)
        return 0:i64
    StoreEmailInfo__sinit = 1:i64
    (BasicEmailInfo__clinit)
    return 0:i64
# jsig StoreEmailInfo__initFields i64 -> i64
fn StoreEmailInfo__initFields (this)
    returning i64
    let this = (jI this)
    (StoreEmailInfo__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreEmailInfo__init_3 i64 i64 i64 i64 -> i64
fn StoreEmailInfo__init_3 (this p_storeFrontInterface p_subject p_textBody)
    returning i64
    let this = (jI this)
    let p_storeFrontInterface = (jI p_storeFrontInterface)
    let p_subject = (jI p_subject)
    let p_textBody = (jI p_textBody)
    local l_storeFrontInterface : i64 = p_storeFrontInterface
    local l_subject : i64 = p_subject
    local l_textBody : i64 = p_textBody
    (BasicEmailInfo__init_2 this (deref l_subject) (deref l_textBody))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreEmailInfo__initFields this)
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_EMAILLOGGING (LogConfigTypeFactory__s_getInstance_0))))
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (StoreEmailInfo__uget_logUtil this) (jgetf_START (deref l_commonStrings)) this (jgetf_CONSTRUCTOR (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (StoreEmailInfo__uset_storeFrontInterface this (deref l_storeFrontInterface))
    (jm_init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreEmailInfo__new_3 i64 i64 i64 -> i64
fn StoreEmailInfo__new_3 (p_storeFrontInterface p_subject p_textBody)
    returning i64
    let p_storeFrontInterface = (jI p_storeFrontInterface)
    let p_subject = (jI p_subject)
    let p_textBody = (jI p_textBody)
    (StoreEmailInfo__clinit)
    local this : i64 = (jnew (deref jcid_StoreEmailInfo) (deref jsize_StoreEmailInfo))
    (StoreEmailInfo__init_3 (deref this) p_storeFrontInterface p_subject p_textBody)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreEmailInfo__m_init_0 i64 -> i64
fn StoreEmailInfo__m_init_0 (this)
    returning i64
    let this = (jI this)
    local l_contextConfigurationInterface : i64 = (jm_getContextConfigurationInterface_0 (StoreEmailInfo__uget_storeFrontInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_emailServerConfigurationInterface : i64 = (jm_getEmailServerConfigurationInterface_0 (deref l_contextConfigurationInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setEmailServerConfigurationInterface_1__hO__xEmailServerConfigurationInterface this (deref l_emailServerConfigurationInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

