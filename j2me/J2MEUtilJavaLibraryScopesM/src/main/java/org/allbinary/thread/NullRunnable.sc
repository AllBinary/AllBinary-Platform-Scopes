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
# jpackage org.allbinary.thread
# jclass NullRunnable extends ARunnable
global NullRunnable__sinit = 0:i64
global NullRunnable__sv_instance = 0:i64
# jsig NullRunnable__sget_instance -> i64
fn NullRunnable__sget_instance ()
    returning i64
    (NullRunnable__clinit)
    return (deref NullRunnable__sv_instance)
# jsig NullRunnable__sset_instance i64 -> i64
fn NullRunnable__sset_instance (v)
    returning i64
    let v = (jI v)
    (NullRunnable__clinit)
    NullRunnable__sv_instance = v
    return v
# jsig NullRunnable__clinit -> i64
fn NullRunnable__clinit ()
    returning i64
    if ((deref NullRunnable__sinit) != 0:i64)
        return 0:i64
    NullRunnable__sinit = 1:i64
    (ARunnable__clinit)
    NullRunnable__sv_instance = (NullRunnable__new_0)
    return 0:i64
# jsig NullRunnable__initFields i64 -> i64
fn NullRunnable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullRunnable__s_getInstance_0 -> i64
fn NullRunnable__s_getInstance_0 ()
    returning i64
    (NullRunnable__clinit)
    return (NullRunnable__sget_instance)
# jsig NullRunnable__init_0 i64 -> i64
fn NullRunnable__init_0 (this)
    returning i64
    let this = (jI this)
    (ARunnable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NullRunnable__initFields this)
    return 0:i64
# jsig NullRunnable__new_0 -> i64
fn NullRunnable__new_0 ()
    returning i64
    (NullRunnable__clinit)
    local this : i64 = (jnew (deref jcid_NullRunnable) (deref jsize_NullRunnable))
    (NullRunnable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

