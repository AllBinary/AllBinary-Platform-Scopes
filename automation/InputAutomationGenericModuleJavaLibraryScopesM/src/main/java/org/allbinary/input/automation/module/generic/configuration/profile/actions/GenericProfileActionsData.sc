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
# jclass GenericProfileActionsData extends Object
global GenericProfileActionsData__sinit = 0:i64
global GenericProfileActionsData__sv_NAME = 0:i64
# jsig GenericProfileActionsData__sget_NAME -> i64
fn GenericProfileActionsData__sget_NAME ()
    returning i64
    (GenericProfileActionsData__clinit)
    return (deref GenericProfileActionsData__sv_NAME)
# jsig GenericProfileActionsData__sset_NAME i64 -> i64
fn GenericProfileActionsData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (GenericProfileActionsData__clinit)
    GenericProfileActionsData__sv_NAME = v
    return v
# jsig GenericProfileActionsData__clinit -> i64
fn GenericProfileActionsData__clinit ()
    returning i64
    if ((deref GenericProfileActionsData__sinit) != 0:i64)
        return 0:i64
    GenericProfileActionsData__sinit = 1:i64
    (Object__clinit)
    GenericProfileActionsData__sv_NAME = (jr_str "GENERIC_CONFIGURATION_PROFILE_ACTIONS_NAME")
    return 0:i64
# jsig GenericProfileActionsData__initFields i64 -> i64
fn GenericProfileActionsData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GenericProfileActionsData__init_0 i64 -> i64
fn GenericProfileActionsData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileActionsData__initFields this)
    return 0:i64
# jsig GenericProfileActionsData__new_0 -> i64
fn GenericProfileActionsData__new_0 ()
    returning i64
    (GenericProfileActionsData__clinit)
    local this : i64 = (jnew (deref jcid_GenericProfileActionsData) (deref jsize_GenericProfileActionsData))
    (GenericProfileActionsData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

