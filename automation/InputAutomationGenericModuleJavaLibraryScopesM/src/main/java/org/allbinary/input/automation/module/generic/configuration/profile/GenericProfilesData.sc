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
# jpackage org.allbinary.input.automation.module.generic.configuration.profile
# jclass GenericProfilesData extends Object
global GenericProfilesData__sinit = 0:i64
global GenericProfilesData__sv_NAME = 0:i64
# jsig GenericProfilesData__sget_NAME -> i64
fn GenericProfilesData__sget_NAME ()
    returning i64
    (GenericProfilesData__clinit)
    return (deref GenericProfilesData__sv_NAME)
# jsig GenericProfilesData__sset_NAME i64 -> i64
fn GenericProfilesData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (GenericProfilesData__clinit)
    GenericProfilesData__sv_NAME = v
    return v
# jsig GenericProfilesData__clinit -> i64
fn GenericProfilesData__clinit ()
    returning i64
    if ((deref GenericProfilesData__sinit) != 0:i64)
        return 0:i64
    GenericProfilesData__sinit = 1:i64
    (Object__clinit)
    GenericProfilesData__sv_NAME = (jr_str "GENERIC_PROFILES_NAME")
    return 0:i64
# jsig GenericProfilesData__initFields i64 -> i64
fn GenericProfilesData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GenericProfilesData__init_0 i64 -> i64
fn GenericProfilesData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfilesData__initFields this)
    return 0:i64
# jsig GenericProfilesData__new_0 -> i64
fn GenericProfilesData__new_0 ()
    returning i64
    (GenericProfilesData__clinit)
    local this : i64 = (jnew (deref jcid_GenericProfilesData) (deref jsize_GenericProfilesData))
    (GenericProfilesData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

