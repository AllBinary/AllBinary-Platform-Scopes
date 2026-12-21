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
# jpackage org.allbinary.logic.communication.smtp.configuration.user.event
# jclass UserEmailEventListenerFactory extends Object
global UserEmailEventListenerFactory__sinit = 0:i64
# jsig UserEmailEventListenerFactory__clinit -> i64
fn UserEmailEventListenerFactory__clinit ()
    returning i64
    if ((deref UserEmailEventListenerFactory__sinit) != 0:i64)
        return 0:i64
    UserEmailEventListenerFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig UserEmailEventListenerFactory__initFields i64 -> i64
fn UserEmailEventListenerFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UserEmailEventListenerFactory__init_0 i64 -> i64
fn UserEmailEventListenerFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserEmailEventListenerFactory__initFields this)
    return 0:i64
# jsig UserEmailEventListenerFactory__new_0 -> i64
fn UserEmailEventListenerFactory__new_0 ()
    returning i64
    (UserEmailEventListenerFactory__clinit)
    local this : i64 = (jnew (deref jcid_UserEmailEventListenerFactory) (deref jsize_UserEmailEventListenerFactory))
    (UserEmailEventListenerFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UserEmailEventListenerFactory__s_getInstance_3__pOOO i64 i64 i64 -> i64
fn UserEmailEventListenerFactory__s_getInstance_3__pOOO (p_abeClientInformation p_userEmailEventConfigurationInterface p_userInterface)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_userEmailEventConfigurationInterface = (jI p_userEmailEventConfigurationInterface)
    let p_userInterface = (jI p_userInterface)
    (UserEmailEventListenerFactory__clinit)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_userEmailEventConfigurationInterface : i64 = p_userEmailEventConfigurationInterface
    local l_userInterface : i64 = p_userInterface
    local l_params : i64 = (jr_newArray 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_classes : i64 = (jr_newArray 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_classes) 0:i64 (jr_str "UserInterface"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_params) 0:i64 (deref l_userInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getInstance_4__hOSAA__xAbeClientInformationInterface_String_ClassA_AnyA (AbeFactory__s_getInstance_0) (deref l_abeClientInformation) (jm_getEventListenerClassPath_0 (deref l_userEmailEventConfigurationInterface)) (deref l_classes) (deref l_params))

