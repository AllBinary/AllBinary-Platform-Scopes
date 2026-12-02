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
# jpackage org.allbinary.data.tables.log
# jclass LogTableEntityFactory extends Object
# jfield LogTableEntityFactory logUtil
global LogTableEntityFactory__sinit = 0:i64
global LogTableEntityFactory__sv_instance = 0:i64
# jsig LogTableEntityFactory__sget_instance -> i64
fn LogTableEntityFactory__sget_instance ()
    returning i64
    (LogTableEntityFactory__clinit)
    return (deref LogTableEntityFactory__sv_instance)
# jsig LogTableEntityFactory__sset_instance i64 -> i64
fn LogTableEntityFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (LogTableEntityFactory__clinit)
    LogTableEntityFactory__sv_instance = v
    return v
# jsig LogTableEntityFactory__clinit -> i64
fn LogTableEntityFactory__clinit ()
    returning i64
    if ((deref LogTableEntityFactory__sinit) != 0:i64)
        return 0:i64
    LogTableEntityFactory__sinit = 1:i64
    (Object__clinit)
    LogTableEntityFactory__sv_instance = (LogTableEntityFactory__new_0)
    return 0:i64
# jsig LogTableEntityFactory__initFields i64 -> i64
fn LogTableEntityFactory__initFields (this)
    returning i64
    let this = (jI this)
    (LogTableEntityFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LogTableEntityFactory__s_getInstance_0 -> i64
fn LogTableEntityFactory__s_getInstance_0 ()
    returning i64
    (LogTableEntityFactory__clinit)
    return (LogTableEntityFactory__sget_instance)
# jsig LogTableEntityFactory__init_0 i64 -> i64
fn LogTableEntityFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogTableEntityFactory__initFields this)
    return 0:i64
# jsig LogTableEntityFactory__new_0 -> i64
fn LogTableEntityFactory__new_0 ()
    returning i64
    (LogTableEntityFactory__clinit)
    local this : i64 = (jnew (deref jcid_LogTableEntityFactory) (deref jsize_LogTableEntityFactory))
    (LogTableEntityFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LogTableEntityFactory__m_getLogTableEntityInstance_0 i64 -> i64
fn LogTableEntityFactory__m_getLogTableEntityInstance_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (LogTableEntity__new_0)

