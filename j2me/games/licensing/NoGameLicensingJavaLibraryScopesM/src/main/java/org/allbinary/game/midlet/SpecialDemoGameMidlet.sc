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
# jpackage org.allbinary.game.midlet
# jclass SpecialDemoGameMidlet extends DemoGameMidlet
global SpecialDemoGameMidlet__sinit = 0:i64
# jsig SpecialDemoGameMidlet__clinit -> i64
fn SpecialDemoGameMidlet__clinit ()
    returning i64
    if ((deref SpecialDemoGameMidlet__sinit) != 0:i64)
        return 0:i64
    SpecialDemoGameMidlet__sinit = 1:i64
    (DemoGameMidlet__clinit)
    return 0:i64
# jsig SpecialDemoGameMidlet__initFields i64 -> i64
fn SpecialDemoGameMidlet__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SpecialDemoGameMidlet__init_4 i64 i64 i64 i64 i64 -> i64
fn SpecialDemoGameMidlet__init_4 (this p_clientInformationFactory p_licenseLoadingType p_demoSetupFactory p_licenseCheckRunnableFactory)
    returning i64
    let this = (jI this)
    let p_clientInformationFactory = (jI p_clientInformationFactory)
    let p_licenseLoadingType = (jI p_licenseLoadingType)
    let p_demoSetupFactory = (jI p_demoSetupFactory)
    let p_licenseCheckRunnableFactory = (jI p_licenseCheckRunnableFactory)
    local l_clientInformationFactory : i64 = p_clientInformationFactory
    local l_licenseLoadingType : i64 = p_licenseLoadingType
    local l_demoSetupFactory : i64 = p_demoSetupFactory
    local l_licenseCheckRunnableFactory : i64 = p_licenseCheckRunnableFactory
    (DemoGameMidlet__init_1 this (deref l_clientInformationFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpecialDemoGameMidlet__initFields this)
    return 0:i64
# jsig SpecialDemoGameMidlet__new_4 i64 i64 i64 i64 -> i64
fn SpecialDemoGameMidlet__new_4 (p_clientInformationFactory p_licenseLoadingType p_demoSetupFactory p_licenseCheckRunnableFactory)
    returning i64
    let p_clientInformationFactory = (jI p_clientInformationFactory)
    let p_licenseLoadingType = (jI p_licenseLoadingType)
    let p_demoSetupFactory = (jI p_demoSetupFactory)
    let p_licenseCheckRunnableFactory = (jI p_licenseCheckRunnableFactory)
    (SpecialDemoGameMidlet__clinit)
    local this : i64 = (jnew (deref jcid_SpecialDemoGameMidlet) (deref jsize_SpecialDemoGameMidlet))
    (SpecialDemoGameMidlet__init_4 (deref this) p_clientInformationFactory p_licenseLoadingType p_demoSetupFactory p_licenseCheckRunnableFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SpecialDemoGameMidlet__m_initView_0 i64 -> i64
fn SpecialDemoGameMidlet__m_initView_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SpecialDemoGameMidlet__m_preInit_0 i64 -> i64
fn SpecialDemoGameMidlet__m_preInit_0 (this)
    returning i64
    let this = (jI this)
    (jm_init_0 (LicenseServerInitFileUtil__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

