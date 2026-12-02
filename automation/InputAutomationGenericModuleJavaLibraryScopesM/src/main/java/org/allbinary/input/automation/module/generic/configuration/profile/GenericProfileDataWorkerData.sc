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
# jclass GenericProfileDataWorkerData extends Object
global GenericProfileDataWorkerData__sinit = 0:i64
global GenericProfileDataWorkerData__sv_NAME = 0:i64
# jsig GenericProfileDataWorkerData__sget_NAME -> i64
fn GenericProfileDataWorkerData__sget_NAME ()
    returning i64
    (GenericProfileDataWorkerData__clinit)
    return (deref GenericProfileDataWorkerData__sv_NAME)
# jsig GenericProfileDataWorkerData__sset_NAME i64 -> i64
fn GenericProfileDataWorkerData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (GenericProfileDataWorkerData__clinit)
    GenericProfileDataWorkerData__sv_NAME = v
    return v
# jsig GenericProfileDataWorkerData__clinit -> i64
fn GenericProfileDataWorkerData__clinit ()
    returning i64
    if ((deref GenericProfileDataWorkerData__sinit) != 0:i64)
        return 0:i64
    GenericProfileDataWorkerData__sinit = 1:i64
    (Object__clinit)
    GenericProfileDataWorkerData__sv_NAME = (jr_str "GENERIC_PROFILE_DATA_WORKER_NAME")
    return 0:i64
# jsig GenericProfileDataWorkerData__initFields i64 -> i64
fn GenericProfileDataWorkerData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GenericProfileDataWorkerData__init_0 i64 -> i64
fn GenericProfileDataWorkerData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericProfileDataWorkerData__initFields this)
    return 0:i64
# jsig GenericProfileDataWorkerData__new_0 -> i64
fn GenericProfileDataWorkerData__new_0 ()
    returning i64
    (GenericProfileDataWorkerData__clinit)
    local this : i64 = (jnew (deref jcid_GenericProfileDataWorkerData) (deref jsize_GenericProfileDataWorkerData))
    (GenericProfileDataWorkerData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

