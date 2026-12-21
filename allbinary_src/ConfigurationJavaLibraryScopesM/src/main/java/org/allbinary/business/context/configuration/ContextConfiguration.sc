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
# jpackage org.allbinary.business.context.configuration
# jclass ContextConfiguration extends Object implements ContextConfigurationInterface
# jfield ContextConfiguration logUtil commonStrings emailServerConfigurationInterface
global ContextConfiguration__sinit = 0:i64
# jsig ContextConfiguration__clinit -> i64
fn ContextConfiguration__clinit ()
    returning i64
    if ((deref ContextConfiguration__sinit) != 0:i64)
        return 0:i64
    ContextConfiguration__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ContextConfiguration__initFields i64 -> i64
fn ContextConfiguration__initFields (this)
    returning i64
    let this = (jI this)
    (ContextConfiguration__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ContextConfiguration__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ContextConfiguration__init_0 i64 -> i64
fn ContextConfiguration__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ContextConfiguration__initFields this)
    (jm_putF_3__hSOS (ContextConfiguration__uget_logUtil this) (jgetf_START (ContextConfiguration__uget_commonStrings this)) this (jr_str "ContextConfiguration"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setEmailServerConfigurationInterface_1__hO__xEmailServerConfigurationInterface this (EmailServerConfiguration__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ContextConfiguration__new_0 -> i64
fn ContextConfiguration__new_0 ()
    returning i64
    (ContextConfiguration__clinit)
    local this : i64 = (jnew (deref jcid_ContextConfiguration) (deref jsize_ContextConfiguration))
    (ContextConfiguration__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ContextConfiguration__init_1 i64 i64 -> i64
fn ContextConfiguration__init_1 (this p_hashMap)
    returning i64
    let this = (jI this)
    let p_hashMap = (jI p_hashMap)
    local l_hashMap : i64 = p_hashMap
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ContextConfiguration__initFields this)
    (jm_putF_3__hSOS (ContextConfiguration__uget_logUtil this) (jgetf_START (ContextConfiguration__uget_commonStrings this)) this (jr_str "ContextConfiguration(HashMap)"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setEmailServerConfigurationInterface_1__hO__xEmailServerConfigurationInterface this (EmailServerConfiguration__new_1 (deref l_hashMap)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ContextConfiguration__new_1 i64 -> i64
fn ContextConfiguration__new_1 (p_hashMap)
    returning i64
    let p_hashMap = (jI p_hashMap)
    (ContextConfiguration__clinit)
    local this : i64 = (jnew (deref jcid_ContextConfiguration) (deref jsize_ContextConfiguration))
    (ContextConfiguration__init_1 (deref this) p_hashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ContextConfiguration__m_getEmailServerConfigurationInterface_0 i64 -> i64
fn ContextConfiguration__m_getEmailServerConfigurationInterface_0 (this)
    returning i64
    let this = (jI this)
    return (ContextConfiguration__uget_emailServerConfigurationInterface this)
# jsig ContextConfiguration__m_setEmailServerConfigurationInterface_1__pO__xEmailServerConfigurationInterface i64 i64 -> i64
fn ContextConfiguration__m_setEmailServerConfigurationInterface_1__pO__xEmailServerConfigurationInterface (this p_emailServerConfigurationInterface)
    returning i64
    let this = (jI this)
    let p_emailServerConfigurationInterface = (jI p_emailServerConfigurationInterface)
    local l_emailServerConfigurationInterface : i64 = p_emailServerConfigurationInterface
    (ContextConfiguration__uset_emailServerConfigurationInterface this (deref l_emailServerConfigurationInterface))
    return 0:i64

