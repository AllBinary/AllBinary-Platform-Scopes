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
# jpackage org.allbinary.logic.communication.log.config.type
# jclass LogConfigTypeData extends Object
# jfield LogConfigTypeData NAME DESCRIPTION
global LogConfigTypeData__sinit = 0:i64
global LogConfigTypeData__sv_instance = 0:i64
# jsig LogConfigTypeData__sget_instance -> i64
fn LogConfigTypeData__sget_instance ()
    returning i64
    (LogConfigTypeData__clinit)
    return (deref LogConfigTypeData__sv_instance)
# jsig LogConfigTypeData__sset_instance i64 -> i64
fn LogConfigTypeData__sset_instance (v)
    returning i64
    let v = (jI v)
    (LogConfigTypeData__clinit)
    LogConfigTypeData__sv_instance = v
    return v
# jsig LogConfigTypeData__clinit -> i64
fn LogConfigTypeData__clinit ()
    returning i64
    if ((deref LogConfigTypeData__sinit) != 0:i64)
        return 0:i64
    LogConfigTypeData__sinit = 1:i64
    (Object__clinit)
    LogConfigTypeData__sv_instance = (LogConfigTypeData__new_0)
    return 0:i64
# jsig LogConfigTypeData__initFields i64 -> i64
fn LogConfigTypeData__initFields (this)
    returning i64
    let this = (jI this)
    (LogConfigTypeData__uset_NAME this (jr_str "LOG_CONFIG_TYPE_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogConfigTypeData__uset_DESCRIPTION this (jr_str "LOG_CONFIG_TYPE_DESCRIPTION"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LogConfigTypeData__s_getInstance_0 -> i64
fn LogConfigTypeData__s_getInstance_0 ()
    returning i64
    (LogConfigTypeData__clinit)
    return (LogConfigTypeData__sget_instance)
# jsig LogConfigTypeData__init_0 i64 -> i64
fn LogConfigTypeData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogConfigTypeData__initFields this)
    return 0:i64
# jsig LogConfigTypeData__new_0 -> i64
fn LogConfigTypeData__new_0 ()
    returning i64
    (LogConfigTypeData__clinit)
    local this : i64 = (jnew (deref jcid_LogConfigTypeData) (deref jsize_LogConfigTypeData))
    (LogConfigTypeData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

