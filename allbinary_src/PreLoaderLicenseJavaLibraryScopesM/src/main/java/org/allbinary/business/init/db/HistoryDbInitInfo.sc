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
# jclass HistoryDbInitInfo extends DbInitInfo
global HistoryDbInitInfo__sinit = 0:i64
global HistoryDbInitInfo__sv_INITFILE = 0:i64
# jsig HistoryDbInitInfo__sget_INITFILE -> i64
fn HistoryDbInitInfo__sget_INITFILE ()
    returning i64
    (HistoryDbInitInfo__clinit)
    return (deref HistoryDbInitInfo__sv_INITFILE)
# jsig HistoryDbInitInfo__sset_INITFILE i64 -> i64
fn HistoryDbInitInfo__sset_INITFILE (v)
    returning i64
    let v = (jI v)
    (HistoryDbInitInfo__clinit)
    HistoryDbInitInfo__sv_INITFILE = v
    return v
# jsig HistoryDbInitInfo__clinit -> i64
fn HistoryDbInitInfo__clinit ()
    returning i64
    if ((deref HistoryDbInitInfo__sinit) != 0:i64)
        return 0:i64
    HistoryDbInitInfo__sinit = 1:i64
    (DbInitInfo__clinit)
    HistoryDbInitInfo__sv_INITFILE = (jr_str "historydbinitdata.dat")
    return 0:i64
# jsig HistoryDbInitInfo__initFields i64 -> i64
fn HistoryDbInitInfo__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig HistoryDbInitInfo__init_0 i64 -> i64
fn HistoryDbInitInfo__init_0 (this)
    returning i64
    let this = (jI this)
    (DbInitInfo__init_2 this (HistoryDbInitInfo__uget_INITFILE this) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HistoryDbInitInfo__initFields this)
    return 0:i64
# jsig HistoryDbInitInfo__new_0 -> i64
fn HistoryDbInitInfo__new_0 ()
    returning i64
    (HistoryDbInitInfo__clinit)
    local this : i64 = (jnew (deref jcid_HistoryDbInitInfo) (deref jsize_HistoryDbInitInfo))
    (HistoryDbInitInfo__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HistoryDbInitInfo__init_1 i64 i64 -> i64
fn HistoryDbInitInfo__init_1 (this p_read)
    returning i64
    let this = (jI this)
    let p_read = (jI p_read)
    local l_read : i64 = p_read
    (DbInitInfo__init_2 this (HistoryDbInitInfo__uget_INITFILE this) (deref l_read))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HistoryDbInitInfo__initFields this)
    return 0:i64
# jsig HistoryDbInitInfo__new_1 i64 -> i64
fn HistoryDbInitInfo__new_1 (p_read)
    returning i64
    let p_read = (jI p_read)
    (HistoryDbInitInfo__clinit)
    local this : i64 = (jnew (deref jcid_HistoryDbInitInfo) (deref jsize_HistoryDbInitInfo))
    (HistoryDbInitInfo__init_1 (deref this) p_read)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

