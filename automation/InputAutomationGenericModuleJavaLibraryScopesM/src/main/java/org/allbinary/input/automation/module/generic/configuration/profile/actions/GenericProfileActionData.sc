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
# jpackage org.allbinary.input.automation.module.generic.configuration.profile.actions
# jclass GenericProfileActionData extends Object
global GenericProfileActionData__sinit = 0:i64
global GenericProfileActionData__sv_NAME = 0:i64
# jsig GenericProfileActionData__sget_NAME -> i64
fn GenericProfileActionData__sget_NAME ()
    returning i64
    (GenericProfileActionData__clinit)
    return (deref GenericProfileActionData__sv_NAME)
# jsig GenericProfileActionData__sset_NAME i64 -> i64
fn GenericProfileActionData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (GenericProfileActionData__clinit)
    GenericProfileActionData__sv_NAME = v
    return v
global GenericProfileActionData__sv_SCRIPT = 0:i64
# jsig GenericProfileActionData__sget_SCRIPT -> i64
fn GenericProfileActionData__sget_SCRIPT ()
    returning i64
    (GenericProfileActionData__clinit)
    return (deref GenericProfileActionData__sv_SCRIPT)
# jsig GenericProfileActionData__sset_SCRIPT i64 -> i64
fn GenericProfileActionData__sset_SCRIPT (v)
    returning i64
    let v = (jI v)
    (GenericProfileActionData__clinit)
    GenericProfileActionData__sv_SCRIPT = v
    return v
# jsig GenericProfileActionData__clinit -> i64
fn GenericProfileActionData__clinit ()
    returning i64
    if ((deref GenericProfileActionData__sinit) != 0:i64)
        return 0:i64
    GenericProfileActionData__sinit = 1:i64
    (Object__clinit)
    GenericProfileActionData__sv_NAME = (jr_str "GENERIC_CONFIGURATION_PROFILE_ACTION_NAME")
    GenericProfileActionData__sv_SCRIPT = (jr_str "GENERIC_CONFIGURATION_PROFILE_ACTION_SCRIPT")
    return 0:i64
# jsig GenericProfileActionData__initFields i64 -> i64
fn GenericProfileActionData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GenericProfileActionData__init_0 i64 -> i64
fn GenericProfileActionData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionData__initFields this)
    return 0:i64
# jsig GenericProfileActionData__new_0 -> i64
fn GenericProfileActionData__new_0 ()
    returning i64
    (GenericProfileActionData__clinit)
    local this : i64 = (jnew (deref jcid_GenericProfileActionData) (deref jsize_GenericProfileActionData))
    (GenericProfileActionData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

