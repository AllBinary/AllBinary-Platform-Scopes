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
# jpackage org.allbinary.business.user.modules.configuration
# jclass UserConfigurationInterfaceFactory extends Object
global UserConfigurationInterfaceFactory__sinit = 0:i64
global UserConfigurationInterfaceFactory__sv_configurationName = 0:i64
# jsig UserConfigurationInterfaceFactory__sget_configurationName -> i64
fn UserConfigurationInterfaceFactory__sget_configurationName ()
    returning i64
    (UserConfigurationInterfaceFactory__clinit)
    return (deref UserConfigurationInterfaceFactory__sv_configurationName)
# jsig UserConfigurationInterfaceFactory__sset_configurationName i64 -> i64
fn UserConfigurationInterfaceFactory__sset_configurationName (v)
    returning i64
    let v = (jI v)
    (UserConfigurationInterfaceFactory__clinit)
    UserConfigurationInterfaceFactory__sv_configurationName = v
    return v
# jsig UserConfigurationInterfaceFactory__clinit -> i64
fn UserConfigurationInterfaceFactory__clinit ()
    returning i64
    if ((deref UserConfigurationInterfaceFactory__sinit) != 0:i64)
        return 0:i64
    UserConfigurationInterfaceFactory__sinit = 1:i64
    (Object__clinit)
    UserConfigurationInterfaceFactory__sv_configurationName = (jr_str "DefaultUserConfiguration")
    return 0:i64
# jsig UserConfigurationInterfaceFactory__initFields i64 -> i64
fn UserConfigurationInterfaceFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig UserConfigurationInterfaceFactory__init_0 i64 -> i64
fn UserConfigurationInterfaceFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (UserConfigurationInterfaceFactory__initFields this)
    return 0:i64
# jsig UserConfigurationInterfaceFactory__new_0 -> i64
fn UserConfigurationInterfaceFactory__new_0 ()
    returning i64
    (UserConfigurationInterfaceFactory__clinit)
    local this : i64 = (jnew (deref jcid_UserConfigurationInterfaceFactory) (deref jsize_UserConfigurationInterfaceFactory))
    (UserConfigurationInterfaceFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig UserConfigurationInterfaceFactory__s_getInstance_1__pO__xDocument i64 -> i64
fn UserConfigurationInterfaceFactory__s_getInstance_1__pO__xDocument (p_document)
    returning i64
    let p_document = (jI p_document)
    (UserConfigurationInterfaceFactory__clinit)
    local l_document : i64 = p_document
    local l_configurationNode : i64 = (DomSearchHelper__s_getNode_2__hSU (UserConfigurationData__sget_NAME) (jm_getChildNodes_0 (deref l_document)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getUserConfigurationInterface_0 (UserConfigurationView__new_1 (deref l_configurationNode)))
# jsig UserConfigurationInterfaceFactory__s_getInstance_1__pO__xUserRole i64 -> i64
fn UserConfigurationInterfaceFactory__s_getInstance_1__pO__xUserRole (p_userRole)
    returning i64
    let p_userRole = (jI p_userRole)
    (UserConfigurationInterfaceFactory__clinit)
    local l_userRole : i64 = p_userRole
    local l_abPath : i64 = (AbPath__new_2 (jr_concat (URLGLOBALS__s_getMainPath_0) (jgetf_USERCONFIGURATIONPATH (FREEBLISKET_PATH_GLOBALS__s_getInstance_0))) (jr_concat (jr_concat (jr_concat (UserConfigurationInterfaceFactory__sget_configurationName) (jm_toString_0 (deref l_userRole))) (jgetf_EXTENSION_SEP (AbPathData__s_getInstance_0))) (UserConfigurationData__sget_UNCRYPTED_EXTENSION)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_documentString : i64 = (jm_get_1__hO__xAbPath (CryptFileReader__new_2 (UserConfigurationData__sget_UNCRYPTED_EXTENSION) (UserConfigurationData__sget_ENCRYPTED_EXTENSION)) (deref l_abPath))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_document : i64 = (DomDocumentHelper__s_create_1__hS (deref l_documentString))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (UserConfigurationInterfaceFactory__s_getInstance_1__hO__xDocument (deref l_document))
# jsig UserConfigurationInterfaceFactory__s_getInstance_0 -> i64
fn UserConfigurationInterfaceFactory__s_getInstance_0 ()
    returning i64
    (UserConfigurationInterfaceFactory__clinit)
    return (UserConfiguration__new_0)

