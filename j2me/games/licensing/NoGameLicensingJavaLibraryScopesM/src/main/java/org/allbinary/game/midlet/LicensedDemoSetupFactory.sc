#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jpackage org.allbinary.game.midlet
# jclass LicensedDemoSetupFactory extends Object
global LicensedDemoSetupFactory__sinit = 0:i64
# jsig LicensedDemoSetupFactory__clinit -> i64
fn LicensedDemoSetupFactory__clinit ()
    returning i64
    if ((deref LicensedDemoSetupFactory__sinit) != 0:i64)
        return 0:i64
    LicensedDemoSetupFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig LicensedDemoSetupFactory__initFields i64 -> i64
fn LicensedDemoSetupFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LicensedDemoSetupFactory__init_0 i64 -> i64
fn LicensedDemoSetupFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LicensedDemoSetupFactory__initFields this)
# jsig LicensedDemoSetupFactory__new_0 -> i64
fn LicensedDemoSetupFactory__new_0 ()
    returning i64
    (LicensedDemoSetupFactory__clinit)
    local this : i64 = (jnew (deref jcid_LicensedDemoSetupFactory) (deref jsize_LicensedDemoSetupFactory))
    (LicensedDemoSetupFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LicensedDemoSetupFactory__m_getInstance_0 i64 -> i64
fn LicensedDemoSetupFactory__m_getInstance_0 (this)
    returning i64
    let this = (jI this)
    return (DemoSetup__new_0)

