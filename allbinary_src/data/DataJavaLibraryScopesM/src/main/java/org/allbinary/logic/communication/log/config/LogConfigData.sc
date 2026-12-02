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
# jclass LogConfigData extends Object
# jfield LogConfigData NAME DESCRIPTION FILE
global LogConfigData__sinit = 0:i64
global LogConfigData__sv_instance = 0:i64
# jsig LogConfigData__sget_instance -> i64
fn LogConfigData__sget_instance ()
    returning i64
    (LogConfigData__clinit)
    return (deref LogConfigData__sv_instance)
# jsig LogConfigData__sset_instance i64 -> i64
fn LogConfigData__sset_instance (v)
    returning i64
    let v = (jI v)
    (LogConfigData__clinit)
    LogConfigData__sv_instance = v
    return v
# jsig LogConfigData__clinit -> i64
fn LogConfigData__clinit ()
    returning i64
    if ((deref LogConfigData__sinit) != 0:i64)
        return 0:i64
    LogConfigData__sinit = 1:i64
    (Object__clinit)
    LogConfigData__sv_instance = (LogConfigData__new_0)
    return 0:i64
# jsig LogConfigData__initFields i64 -> i64
fn LogConfigData__initFields (this)
    returning i64
    let this = (jI this)
    (LogConfigData__uset_NAME this (jr_str "LOG_CONFIG_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogConfigData__uset_DESCRIPTION this (jr_str "LOG_CONFIG_DESCRIPTION"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogConfigData__uset_FILE this (jr_str "LOG_CONFIG_FILE"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LogConfigData__s_getInstance_0 -> i64
fn LogConfigData__s_getInstance_0 ()
    returning i64
    (LogConfigData__clinit)
    return (LogConfigData__sget_instance)
# jsig LogConfigData__init_0 i64 -> i64
fn LogConfigData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogConfigData__initFields this)
    return 0:i64
# jsig LogConfigData__new_0 -> i64
fn LogConfigData__new_0 ()
    returning i64
    (LogConfigData__clinit)
    local this : i64 = (jnew (deref jcid_LogConfigData) (deref jsize_LogConfigData))
    (LogConfigData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

