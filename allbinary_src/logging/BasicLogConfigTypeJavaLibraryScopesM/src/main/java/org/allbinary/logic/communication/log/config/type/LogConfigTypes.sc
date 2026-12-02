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
# jclass LogConfigTypes extends Object
global LogConfigTypes__sinit = 0:i64
global LogConfigTypes__sv_LOGGING = 0:i64
# jsig LogConfigTypes__sget_LOGGING -> i64
fn LogConfigTypes__sget_LOGGING ()
    returning i64
    (LogConfigTypes__clinit)
    return (deref LogConfigTypes__sv_LOGGING)
# jsig LogConfigTypes__sset_LOGGING i64 -> i64
fn LogConfigTypes__sset_LOGGING (v)
    returning i64
    let v = (jI v)
    (LogConfigTypes__clinit)
    LogConfigTypes__sv_LOGGING = v
    return v
# jsig LogConfigTypes__clinit -> i64
fn LogConfigTypes__clinit ()
    returning i64
    if ((deref LogConfigTypes__sinit) != 0:i64)
        return 0:i64
    LogConfigTypes__sinit = 1:i64
    (Object__clinit)
    LogConfigTypes__sv_LOGGING = (BasicArrayListD__new_0)
    return 0:i64
# jsig LogConfigTypes__initFields i64 -> i64
fn LogConfigTypes__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LogConfigTypes__init_0 i64 -> i64
fn LogConfigTypes__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogConfigTypes__initFields this)
    return 0:i64
# jsig LogConfigTypes__new_0 -> i64
fn LogConfigTypes__new_0 ()
    returning i64
    (LogConfigTypes__clinit)
    local this : i64 = (jnew (deref jcid_LogConfigTypes) (deref jsize_LogConfigTypes))
    (LogConfigTypes__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

