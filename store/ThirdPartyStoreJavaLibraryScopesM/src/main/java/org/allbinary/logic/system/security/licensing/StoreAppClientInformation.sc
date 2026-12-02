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
# jpackage org.allbinary.logic.system.security.licensing
# jclass StoreAppClientInformation extends AbeClientInformation implements LongArrayIdentifierInterface
# jfield StoreAppClientInformation longArrayIdentifier
global StoreAppClientInformation__sinit = 0:i64
# jsig StoreAppClientInformation__clinit -> i64
fn StoreAppClientInformation__clinit ()
    returning i64
    if ((deref StoreAppClientInformation__sinit) != 0:i64)
        return 0:i64
    StoreAppClientInformation__sinit = 1:i64
    (AbeClientInformation__clinit)
    return 0:i64
# jsig StoreAppClientInformation__initFields i64 -> i64
fn StoreAppClientInformation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig StoreAppClientInformation__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn StoreAppClientInformation__init_5 (this p_name p_version p_specialName p_shortName p_longArrayIdentifier)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_version = (jI p_version)
    let p_specialName = (jI p_specialName)
    let p_shortName = (jI p_shortName)
    let p_longArrayIdentifier = (jI p_longArrayIdentifier)
    local l_name : i64 = p_name
    local l_version : i64 = p_version
    local l_specialName : i64 = p_specialName
    local l_shortName : i64 = p_shortName
    local l_longArrayIdentifier : i64 = p_longArrayIdentifier
    (AbeClientInformation__init_4 this (deref l_name) (deref l_version) (deref l_specialName) (deref l_shortName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreAppClientInformation__initFields this)
    (StoreAppClientInformation__uset_longArrayIdentifier this (deref l_longArrayIdentifier))
    return 0:i64
# jsig StoreAppClientInformation__new_5 i64 i64 i64 i64 i64 -> i64
fn StoreAppClientInformation__new_5 (p_name p_version p_specialName p_shortName p_longArrayIdentifier)
    returning i64
    let p_name = (jI p_name)
    let p_version = (jI p_version)
    let p_specialName = (jI p_specialName)
    let p_shortName = (jI p_shortName)
    let p_longArrayIdentifier = (jI p_longArrayIdentifier)
    (StoreAppClientInformation__clinit)
    local this : i64 = (jnew (deref jcid_StoreAppClientInformation) (deref jsize_StoreAppClientInformation))
    (StoreAppClientInformation__init_5 (deref this) p_name p_version p_specialName p_shortName p_longArrayIdentifier)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreAppClientInformation__m_getLongArrayIdentifier_0 i64 -> i64
fn StoreAppClientInformation__m_getLongArrayIdentifier_0 (this)
    returning i64
    let this = (jI this)
    return (StoreAppClientInformation__uget_longArrayIdentifier this)

