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
# jpackage org.allbinary
# jclass AndroidUtil extends Object
global AndroidUtil__sinit = 0:i64
global AndroidUtil__sv_NULL_ACTIVITY = 0:i64
# jsig AndroidUtil__sget_NULL_ACTIVITY -> i64
fn AndroidUtil__sget_NULL_ACTIVITY ()
    returning i64
    (AndroidUtil__clinit)
    return (deref AndroidUtil__sv_NULL_ACTIVITY)
# jsig AndroidUtil__sset_NULL_ACTIVITY i64 -> i64
fn AndroidUtil__sset_NULL_ACTIVITY (v)
    returning i64
    let v = (jI v)
    (AndroidUtil__clinit)
    AndroidUtil__sv_NULL_ACTIVITY = v
    return v
global AndroidUtil__sv_version = 0:i64
# jsig AndroidUtil__sget_version -> i64
fn AndroidUtil__sget_version ()
    returning i64
    (AndroidUtil__clinit)
    return (deref AndroidUtil__sv_version)
# jsig AndroidUtil__sset_version i64 -> i64
fn AndroidUtil__sset_version (v)
    returning i64
    let v = (jI v)
    (AndroidUtil__clinit)
    AndroidUtil__sv_version = v
    return v
# jsig AndroidUtil__clinit -> i64
fn AndroidUtil__clinit ()
    returning i64
    if ((deref AndroidUtil__sinit) != 0:i64)
        return 0:i64
    AndroidUtil__sinit = 1:i64
    (Object__clinit)
    AndroidUtil__sv_NULL_ACTIVITY = (Activity__new_0)
    AndroidUtil__sv_version = (Integer__s_parseInt_1__hU (jgetf_SDK (Build__sget_VERSION)))
    return 0:i64
# jsig AndroidUtil__initFields i64 -> i64
fn AndroidUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AndroidUtil__init_0 i64 -> i64
fn AndroidUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AndroidUtil__initFields this)
# jsig AndroidUtil__new_0 -> i64
fn AndroidUtil__new_0 ()
    returning i64
    (AndroidUtil__clinit)
    local this : i64 = (jnew (deref jcid_AndroidUtil) (deref jsize_AndroidUtil))
    (AndroidUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AndroidUtil__s_isMemoryRestrictive_0 -> i64
fn AndroidUtil__s_isMemoryRestrictive_0 ()
    returning i64
    (AndroidUtil__clinit)
    if (jt (jb ((AndroidUtil__sget_version) < 30:i64)))
        return 1:i64
    return 0:i64
# jsig AndroidUtil__s_isAndroid_0 -> i64
fn AndroidUtil__s_isAndroid_0 ()
    returning i64
    (AndroidUtil__clinit)
    return 1:i64

