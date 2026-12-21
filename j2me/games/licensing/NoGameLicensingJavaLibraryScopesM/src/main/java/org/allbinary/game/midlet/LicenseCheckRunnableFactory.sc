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
# jclass LicenseCheckRunnableFactory extends Object
global LicenseCheckRunnableFactory__sinit = 0:i64
# jsig LicenseCheckRunnableFactory__clinit -> i64
fn LicenseCheckRunnableFactory__clinit ()
    returning i64
    if ((deref LicenseCheckRunnableFactory__sinit) != 0:i64)
        return 0:i64
    LicenseCheckRunnableFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig LicenseCheckRunnableFactory__initFields i64 -> i64
fn LicenseCheckRunnableFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LicenseCheckRunnableFactory__init_0 i64 -> i64
fn LicenseCheckRunnableFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LicenseCheckRunnableFactory__initFields this)
# jsig LicenseCheckRunnableFactory__new_0 -> i64
fn LicenseCheckRunnableFactory__new_0 ()
    returning i64
    (LicenseCheckRunnableFactory__clinit)
    local this : i64 = (jnew (deref jcid_LicenseCheckRunnableFactory) (deref jsize_LicenseCheckRunnableFactory))
    (LicenseCheckRunnableFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LicenseCheckRunnableFactory__m_getInstance_1__pO__xSpecialDemoGameMidlet i64 i64 -> i64
fn LicenseCheckRunnableFactory__m_getInstance_1__pO__xSpecialDemoGameMidlet (this p_specialDemoGameMidlet)
    returning i64
    let this = (jI this)
    let p_specialDemoGameMidlet = (jI p_specialDemoGameMidlet)
    local l_specialDemoGameMidlet : i64 = p_specialDemoGameMidlet
    return (NullABRunnable__s_getInstance_0)

