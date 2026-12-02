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
# jpackage org.allbinary.input.automation.module.game.test
# jclass TestModuleFactory extends AbstractInputAutomationFactory
# jfield TestModuleFactory blankModuleConfigurationJPanel
global TestModuleFactory__sinit = 0:i64
global TestModuleFactory__sv_NAME = 0:i64
# jsig TestModuleFactory__sget_NAME -> i64
fn TestModuleFactory__sget_NAME ()
    returning i64
    (TestModuleFactory__clinit)
    return (deref TestModuleFactory__sv_NAME)
# jsig TestModuleFactory__sset_NAME i64 -> i64
fn TestModuleFactory__sset_NAME (v)
    returning i64
    let v = (jI v)
    (TestModuleFactory__clinit)
    TestModuleFactory__sv_NAME = v
    return v
# jsig TestModuleFactory__clinit -> i64
fn TestModuleFactory__clinit ()
    returning i64
    if ((deref TestModuleFactory__sinit) != 0:i64)
        return 0:i64
    TestModuleFactory__sinit = 1:i64
    (AbstractInputAutomationFactory__clinit)
    TestModuleFactory__sv_NAME = (jr_concat (jr_str "Test New Game") (InputAutomationModuleData__sget_MODULE_NAME_END))
    return 0:i64
# jsig TestModuleFactory__initFields i64 -> i64
fn TestModuleFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TestModuleFactory__init_0 i64 -> i64
fn TestModuleFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (AbstractInputAutomationFactory__init_2 this (TestModuleFactory__uget_NAME this) (BlankModuleConfigurationJPanel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TestModuleFactory__initFields this)
    return 0:i64
# jsig TestModuleFactory__new_0 -> i64
fn TestModuleFactory__new_0 ()
    returning i64
    (TestModuleFactory__clinit)
    local this : i64 = (jnew (deref jcid_TestModuleFactory) (deref jsize_TestModuleFactory))
    (TestModuleFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TestModuleFactory__m_getName_0 i64 -> i64
fn TestModuleFactory__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (TestModuleFactory__sget_NAME)
# jsig TestModuleFactory__m_getConfigurationJPanel_0 i64 -> i64
fn TestModuleFactory__m_getConfigurationJPanel_0 (this)
    returning i64
    let this = (jI this)
    return (TestModuleFactory__uget_blankModuleConfigurationJPanel this)
# jsig TestModuleFactory__m_getInstance_0 i64 -> i64
fn TestModuleFactory__m_getInstance_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

