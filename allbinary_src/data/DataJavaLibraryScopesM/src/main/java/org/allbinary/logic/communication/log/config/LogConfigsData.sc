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
# jpackage org.allbinary.logic.communication.log.config
# jclass LogConfigsData extends Object
# jfield LogConfigsData NAME
global LogConfigsData__sinit = 0:i64
global LogConfigsData__sv_instance = 0:i64
# jsig LogConfigsData__sget_instance -> i64
fn LogConfigsData__sget_instance ()
    returning i64
    (LogConfigsData__clinit)
    return (deref LogConfigsData__sv_instance)
# jsig LogConfigsData__sset_instance i64 -> i64
fn LogConfigsData__sset_instance (v)
    returning i64
    let v = (jI v)
    (LogConfigsData__clinit)
    LogConfigsData__sv_instance = v
    return v
# jsig LogConfigsData__clinit -> i64
fn LogConfigsData__clinit ()
    returning i64
    if ((deref LogConfigsData__sinit) != 0:i64)
        return 0:i64
    LogConfigsData__sinit = 1:i64
    (Object__clinit)
    LogConfigsData__sv_instance = (LogConfigsData__new_0)
    return 0:i64
# jsig LogConfigsData__initFields i64 -> i64
fn LogConfigsData__initFields (this)
    returning i64
    let this = (jI this)
    (LogConfigsData__uset_NAME this (jr_str "LOG_CONFIGS_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LogConfigsData__init_0 i64 -> i64
fn LogConfigsData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LogConfigsData__initFields this)
# jsig LogConfigsData__new_0 -> i64
fn LogConfigsData__new_0 ()
    returning i64
    (LogConfigsData__clinit)
    local this : i64 = (jnew (deref jcid_LogConfigsData) (deref jsize_LogConfigsData))
    (LogConfigsData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LogConfigsData__s_getInstance_0 -> i64
fn LogConfigsData__s_getInstance_0 ()
    returning i64
    (LogConfigsData__clinit)
    return (LogConfigsData__sget_instance)

