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
# jpackage org.allbinary.business.time
# jclass TimeData extends Object
# jfield TimeData NAME START END
global TimeData__sinit = 0:i64
global TimeData__sv_instance = 0:i64
# jsig TimeData__sget_instance -> i64
fn TimeData__sget_instance ()
    returning i64
    (TimeData__clinit)
    return (deref TimeData__sv_instance)
# jsig TimeData__sset_instance i64 -> i64
fn TimeData__sset_instance (v)
    returning i64
    let v = (jI v)
    (TimeData__clinit)
    TimeData__sv_instance = v
    return v
# jsig TimeData__clinit -> i64
fn TimeData__clinit ()
    returning i64
    if ((deref TimeData__sinit) != 0:i64)
        return 0:i64
    TimeData__sinit = 1:i64
    (Object__clinit)
    TimeData__sv_instance = (TimeData__new_0)
    return 0:i64
# jsig TimeData__initFields i64 -> i64
fn TimeData__initFields (this)
    returning i64
    let this = (jI this)
    (TimeData__uset_NAME this (jr_str "TIME_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeData__uset_START this (jr_str "TIME_START"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeData__uset_END this (jr_str "TIME_END"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TimeData__s_getInstance_0 -> i64
fn TimeData__s_getInstance_0 ()
    returning i64
    (TimeData__clinit)
    return (TimeData__sget_instance)
# jsig TimeData__init_0 i64 -> i64
fn TimeData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TimeData__initFields this)
    return 0:i64
# jsig TimeData__new_0 -> i64
fn TimeData__new_0 ()
    returning i64
    (TimeData__clinit)
    local this : i64 = (jnew (deref jcid_TimeData) (deref jsize_TimeData))
    (TimeData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

