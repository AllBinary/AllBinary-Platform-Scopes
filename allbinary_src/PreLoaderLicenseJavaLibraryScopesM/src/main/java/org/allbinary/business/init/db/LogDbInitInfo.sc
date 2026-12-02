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
# jpackage org.allbinary.business.init.db
# jclass LogDbInitInfo extends DbInitInfo
global LogDbInitInfo__sinit = 0:i64
global LogDbInitInfo__sv_INITFILE = 0:i64
# jsig LogDbInitInfo__sget_INITFILE -> i64
fn LogDbInitInfo__sget_INITFILE ()
    returning i64
    (LogDbInitInfo__clinit)
    return (deref LogDbInitInfo__sv_INITFILE)
# jsig LogDbInitInfo__sset_INITFILE i64 -> i64
fn LogDbInitInfo__sset_INITFILE (v)
    returning i64
    let v = (jI v)
    (LogDbInitInfo__clinit)
    LogDbInitInfo__sv_INITFILE = v
    return v
# jsig LogDbInitInfo__clinit -> i64
fn LogDbInitInfo__clinit ()
    returning i64
    if ((deref LogDbInitInfo__sinit) != 0:i64)
        return 0:i64
    LogDbInitInfo__sinit = 1:i64
    (DbInitInfo__clinit)
    LogDbInitInfo__sv_INITFILE = (jr_str "logdbinitdata.dat")
    return 0:i64
# jsig LogDbInitInfo__initFields i64 -> i64
fn LogDbInitInfo__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LogDbInitInfo__init_0 i64 -> i64
fn LogDbInitInfo__init_0 (this)
    returning i64
    let this = (jI this)
    (DbInitInfo__init_2 this (LogDbInitInfo__uget_INITFILE this) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogDbInitInfo__initFields this)
    return 0:i64
# jsig LogDbInitInfo__new_0 -> i64
fn LogDbInitInfo__new_0 ()
    returning i64
    (LogDbInitInfo__clinit)
    local this : i64 = (jnew (deref jcid_LogDbInitInfo) (deref jsize_LogDbInitInfo))
    (LogDbInitInfo__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LogDbInitInfo__init_1 i64 i64 -> i64
fn LogDbInitInfo__init_1 (this p_read)
    returning i64
    let this = (jI this)
    let p_read = (jI p_read)
    local l_read : i64 = p_read
    (DbInitInfo__init_2 this (LogDbInitInfo__uget_INITFILE this) (deref l_read))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogDbInitInfo__initFields this)
    return 0:i64
# jsig LogDbInitInfo__new_1 i64 -> i64
fn LogDbInitInfo__new_1 (p_read)
    returning i64
    let p_read = (jI p_read)
    (LogDbInitInfo__clinit)
    local this : i64 = (jnew (deref jcid_LogDbInitInfo) (deref jsize_LogDbInitInfo))
    (LogDbInitInfo__init_1 (deref this) p_read)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

