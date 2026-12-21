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
# jpackage org.allbinary.input.automation.module
# jclass AbstractInputAutomationFactory extends InputAutomationModuleFactoryInterface
# jfield AbstractInputAutomationFactory name jPanel helpSet
global AbstractInputAutomationFactory__sinit = 0:i64
# jsig AbstractInputAutomationFactory__clinit -> i64
fn AbstractInputAutomationFactory__clinit ()
    returning i64
    if ((deref AbstractInputAutomationFactory__sinit) != 0:i64)
        return 0:i64
    AbstractInputAutomationFactory__sinit = 1:i64
    (InputAutomationModuleFactoryInterface__clinit)
    return 0:i64
# jsig AbstractInputAutomationFactory__initFields i64 -> i64
fn AbstractInputAutomationFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AbstractInputAutomationFactory__init_3 i64 i64 i64 i64 -> i64
fn AbstractInputAutomationFactory__init_3 (this p_name p_jPanel p_helpSet)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_jPanel = (jI p_jPanel)
    let p_helpSet = (jI p_helpSet)
    local l_name : i64 = p_name
    local l_jPanel : i64 = p_jPanel
    local l_helpSet : i64 = p_helpSet
    (InputAutomationModuleFactoryInterface__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbstractInputAutomationFactory__initFields this)
    (AbstractInputAutomationFactory__uset_name this (deref l_name))
    (AbstractInputAutomationFactory__uset_jPanel this (deref l_jPanel))
    (AbstractInputAutomationFactory__uset_helpSet this (deref l_helpSet))
    return 0:i64
# jsig AbstractInputAutomationFactory__new_3 i64 i64 i64 -> i64
fn AbstractInputAutomationFactory__new_3 (p_name p_jPanel p_helpSet)
    returning i64
    let p_name = (jI p_name)
    let p_jPanel = (jI p_jPanel)
    let p_helpSet = (jI p_helpSet)
    (AbstractInputAutomationFactory__clinit)
    local this : i64 = (jnew (deref jcid_AbstractInputAutomationFactory) (deref jsize_AbstractInputAutomationFactory))
    (AbstractInputAutomationFactory__init_3 (deref this) p_name p_jPanel p_helpSet)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbstractInputAutomationFactory__init_2 i64 i64 i64 -> i64
fn AbstractInputAutomationFactory__init_2 (this p_name p_jPanel)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_jPanel = (jI p_jPanel)
    local l_name : i64 = p_name
    local l_jPanel : i64 = p_jPanel
    (InputAutomationModuleFactoryInterface__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbstractInputAutomationFactory__initFields this)
    (AbstractInputAutomationFactory__uset_name this (deref l_name))
    (AbstractInputAutomationFactory__uset_jPanel this (deref l_jPanel))
    local l_url : i64 = (jm_getResource_1__hS (jr_classNameOf this) (jr_str "/help/Help.hs"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbstractInputAutomationFactory__uset_helpSet this (jm_getHelpSet_1__hO__xURL (JavaHelpUtil__s_getInstance_0) (deref l_url)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbstractInputAutomationFactory__new_2 i64 i64 -> i64
fn AbstractInputAutomationFactory__new_2 (p_name p_jPanel)
    returning i64
    let p_name = (jI p_name)
    let p_jPanel = (jI p_jPanel)
    (AbstractInputAutomationFactory__clinit)
    local this : i64 = (jnew (deref jcid_AbstractInputAutomationFactory) (deref jsize_AbstractInputAutomationFactory))
    (AbstractInputAutomationFactory__init_2 (deref this) p_name p_jPanel)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbstractInputAutomationFactory__m_getName_0 i64 -> i64
fn AbstractInputAutomationFactory__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (AbstractInputAutomationFactory__uget_name this)
# jsig AbstractInputAutomationFactory__m_getConfigurationJPanel_0 i64 -> i64
fn AbstractInputAutomationFactory__m_getConfigurationJPanel_0 (this)
    returning i64
    let this = (jI this)
    return (AbstractInputAutomationFactory__uget_jPanel this)
# jsig AbstractInputAutomationFactory__m_getHelpSet_0 i64 -> i64
fn AbstractInputAutomationFactory__m_getHelpSet_0 (this)
    returning i64
    let this = (jI this)
    return (AbstractInputAutomationFactory__uget_helpSet this)

