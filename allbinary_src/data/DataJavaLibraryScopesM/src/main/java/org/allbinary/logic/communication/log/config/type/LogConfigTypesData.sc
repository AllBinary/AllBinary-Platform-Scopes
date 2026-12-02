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
# jclass LogConfigTypesData extends Object
# jfield LogConfigTypesData NAME DESCRIPTION
global LogConfigTypesData__sinit = 0:i64
global LogConfigTypesData__sv_instance = 0:i64
# jsig LogConfigTypesData__sget_instance -> i64
fn LogConfigTypesData__sget_instance ()
    returning i64
    (LogConfigTypesData__clinit)
    return (deref LogConfigTypesData__sv_instance)
# jsig LogConfigTypesData__sset_instance i64 -> i64
fn LogConfigTypesData__sset_instance (v)
    returning i64
    let v = (jI v)
    (LogConfigTypesData__clinit)
    LogConfigTypesData__sv_instance = v
    return v
# jsig LogConfigTypesData__clinit -> i64
fn LogConfigTypesData__clinit ()
    returning i64
    if ((deref LogConfigTypesData__sinit) != 0:i64)
        return 0:i64
    LogConfigTypesData__sinit = 1:i64
    (Object__clinit)
    LogConfigTypesData__sv_instance = (LogConfigTypesData__new_0)
    return 0:i64
# jsig LogConfigTypesData__initFields i64 -> i64
fn LogConfigTypesData__initFields (this)
    returning i64
    let this = (jI this)
    (LogConfigTypesData__uset_NAME this (jr_str "LOG_CONFIG_TYPES_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogConfigTypesData__uset_DESCRIPTION this (jr_str "LOG_CONFIG_TYPES_DESCRIPTION"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LogConfigTypesData__init_0 i64 -> i64
fn LogConfigTypesData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LogConfigTypesData__initFields this)
# jsig LogConfigTypesData__new_0 -> i64
fn LogConfigTypesData__new_0 ()
    returning i64
    (LogConfigTypesData__clinit)
    local this : i64 = (jnew (deref jcid_LogConfigTypesData) (deref jsize_LogConfigTypesData))
    (LogConfigTypesData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LogConfigTypesData__s_getInstance_0 -> i64
fn LogConfigTypesData__s_getInstance_0 ()
    returning i64
    (LogConfigTypesData__clinit)
    return (LogConfigTypesData__sget_instance)

