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
# jpackage org.allbinary.business.init.db
# jclass InitDbHelperFactory extends Object
global InitDbHelperFactory__sinit = 0:i64
global InitDbHelperFactory__sv_CLASSNAME = 0:i64
# jsig InitDbHelperFactory__sget_CLASSNAME -> i64
fn InitDbHelperFactory__sget_CLASSNAME ()
    returning i64
    (InitDbHelperFactory__clinit)
    return (deref InitDbHelperFactory__sv_CLASSNAME)
# jsig InitDbHelperFactory__sset_CLASSNAME i64 -> i64
fn InitDbHelperFactory__sset_CLASSNAME (v)
    returning i64
    let v = (jI v)
    (InitDbHelperFactory__clinit)
    InitDbHelperFactory__sv_CLASSNAME = v
    return v
# jsig InitDbHelperFactory__clinit -> i64
fn InitDbHelperFactory__clinit ()
    returning i64
    if ((deref InitDbHelperFactory__sinit) != 0:i64)
        return 0:i64
    InitDbHelperFactory__sinit = 1:i64
    (Object__clinit)
    InitDbHelperFactory__sv_CLASSNAME = (jr_str "org.allbinary.business.installer.InitDbCrypted")
    return 0:i64
# jsig InitDbHelperFactory__initFields i64 -> i64
fn InitDbHelperFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig InitDbHelperFactory__init_0 i64 -> i64
fn InitDbHelperFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InitDbHelperFactory__initFields this)
    return 0:i64
# jsig InitDbHelperFactory__new_0 -> i64
fn InitDbHelperFactory__new_0 ()
    returning i64
    (InitDbHelperFactory__clinit)
    local this : i64 = (jnew (deref jcid_InitDbHelperFactory) (deref jsize_InitDbHelperFactory))
    (InitDbHelperFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InitDbHelperFactory__s_getInstance_2__pOO i64 i64 -> i64
fn InitDbHelperFactory__s_getInstance_2__pOO (p_abeClientInformation p_databaseConnectionInfoInterface)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_databaseConnectionInfoInterface = (jI p_databaseConnectionInfoInterface)
    (InitDbHelperFactory__clinit)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_databaseConnectionInfoInterface : i64 = p_databaseConnectionInfoInterface
    local l_params : i64 = (jr_newArray 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_classes : i64 = (jr_newArray 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_classes) 0:i64 (jr_str "DatabaseConnectionInfoInterface"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (deref l_params) 0:i64 (deref l_databaseConnectionInfoInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_anyType : i64 = (jm_getInstance_4__hOSAA__xAbeClientInformationInterface_String_ClassA_AnyA (AbeFactory__s_getInstance_0) (deref l_abeClientInformation) (InitDbHelperFactory__uget_CLASSNAME 0:i64) (deref l_classes) (deref l_params))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_anyType)
# jsig InitDbHelperFactory__s_getInstance_1__pO i64 -> i64
fn InitDbHelperFactory__s_getInstance_1__pO (p_abeClientInformation)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    (InitDbHelperFactory__clinit)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_anyType : i64 = (jm_getInstance_4__hOSNN (AbeFactory__s_getInstance_0) (deref l_abeClientInformation) (InitDbHelperFactory__uget_CLASSNAME 0:i64) 0:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_anyType)

