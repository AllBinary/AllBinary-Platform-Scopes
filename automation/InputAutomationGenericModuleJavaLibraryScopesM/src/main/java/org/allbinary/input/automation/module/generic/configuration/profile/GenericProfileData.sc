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
# jclass GenericProfileData extends Object
global GenericProfileData__sinit = 0:i64
global GenericProfileData__sv_NAME = 0:i64
# jsig GenericProfileData__sget_NAME -> i64
fn GenericProfileData__sget_NAME ()
    returning i64
    (GenericProfileData__clinit)
    return (deref GenericProfileData__sv_NAME)
# jsig GenericProfileData__sset_NAME i64 -> i64
fn GenericProfileData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (GenericProfileData__clinit)
    GenericProfileData__sv_NAME = v
    return v
# jsig GenericProfileData__clinit -> i64
fn GenericProfileData__clinit ()
    returning i64
    if ((deref GenericProfileData__sinit) != 0:i64)
        return 0:i64
    GenericProfileData__sinit = 1:i64
    (Object__clinit)
    GenericProfileData__sv_NAME = (jr_str "GENERIC_PROFILE_NAME")
    return 0:i64
# jsig GenericProfileData__initFields i64 -> i64
fn GenericProfileData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GenericProfileData__init_0 i64 -> i64
fn GenericProfileData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileData__initFields this)
    return 0:i64
# jsig GenericProfileData__new_0 -> i64
fn GenericProfileData__new_0 ()
    returning i64
    (GenericProfileData__clinit)
    local this : i64 = (jnew (deref jcid_GenericProfileData) (deref jsize_GenericProfileData))
    (GenericProfileData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

