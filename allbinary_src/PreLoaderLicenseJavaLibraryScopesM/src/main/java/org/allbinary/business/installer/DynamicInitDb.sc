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
# jpackage org.allbinary.business.installer
# jclass DynamicInitDb extends InitDb
global DynamicInitDb__sinit = 0:i64
# jsig DynamicInitDb__clinit -> i64
fn DynamicInitDb__clinit ()
    returning i64
    if ((deref DynamicInitDb__sinit) != 0:i64)
        return 0:i64
    DynamicInitDb__sinit = 1:i64
    (InitDb__clinit)
    return 0:i64
# jsig DynamicInitDb__initFields i64 -> i64
fn DynamicInitDb__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DynamicInitDb__init_1 i64 i64 -> i64
fn DynamicInitDb__init_1 (this p_abeClientInformation)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    local l_abeClientInformation : i64 = p_abeClientInformation
    (InitDb__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DynamicInitDb__initFields this)
    (jm_setHelper_1__hU this (InitDbHelperFactory__s_getInstance_1__hO__xAbeClientInformationInterface (deref l_abeClientInformation)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DynamicInitDb__new_1 i64 -> i64
fn DynamicInitDb__new_1 (p_abeClientInformation)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    (DynamicInitDb__clinit)
    local this : i64 = (jnew (deref jcid_DynamicInitDb) (deref jsize_DynamicInitDb))
    (DynamicInitDb__init_1 (deref this) p_abeClientInformation)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DynamicInitDb__init_2 i64 i64 i64 -> i64
fn DynamicInitDb__init_2 (this p_abeClientInformation p_databaseConnectionInfoInterface)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_databaseConnectionInfoInterface = (jI p_databaseConnectionInfoInterface)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_databaseConnectionInfoInterface : i64 = p_databaseConnectionInfoInterface
    (InitDb__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DynamicInitDb__initFields this)
    (jm_setHelper_1__hU this (InitDbHelperFactory__s_getInstance_2__hOO__xAbeClientInformationInterface_DatabaseConnectionInfoInterface (deref l_abeClientInformation) (deref l_databaseConnectionInfoInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DynamicInitDb__new_2 i64 i64 -> i64
fn DynamicInitDb__new_2 (p_abeClientInformation p_databaseConnectionInfoInterface)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_databaseConnectionInfoInterface = (jI p_databaseConnectionInfoInterface)
    (DynamicInitDb__clinit)
    local this : i64 = (jnew (deref jcid_DynamicInitDb) (deref jsize_DynamicInitDb))
    (DynamicInitDb__init_2 (deref this) p_abeClientInformation p_databaseConnectionInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

