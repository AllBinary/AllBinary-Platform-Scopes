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
# jpackage org.allbinary.business.entry
# jclass EntryData extends Object
# jfield EntryData ID ENCRYPTION TIMECREATED LASTMODIFIED DEFAULT SPECIAL ENABLE YES NO
global EntryData__sinit = 0:i64
global EntryData__sv_instance = 0:i64
# jsig EntryData__sget_instance -> i64
fn EntryData__sget_instance ()
    returning i64
    (EntryData__clinit)
    return (deref EntryData__sv_instance)
# jsig EntryData__sset_instance i64 -> i64
fn EntryData__sset_instance (v)
    returning i64
    let v = (jI v)
    (EntryData__clinit)
    EntryData__sv_instance = v
    return v
# jsig EntryData__clinit -> i64
fn EntryData__clinit ()
    returning i64
    if ((deref EntryData__sinit) != 0:i64)
        return 0:i64
    EntryData__sinit = 1:i64
    (Object__clinit)
    EntryData__sv_instance = (EntryData__new_0)
    return 0:i64
# jsig EntryData__initFields i64 -> i64
fn EntryData__initFields (this)
    returning i64
    let this = (jI this)
    (EntryData__uset_ID this (jr_str "ENTRY_ID"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EntryData__uset_ENCRYPTION this (jr_str "ENTRY_ENCRYPTION"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EntryData__uset_TIMECREATED this (jr_str "ENTRY_TIMECREATED"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EntryData__uset_LASTMODIFIED this (jr_str "ENTRY_LASTMODIFIED"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EntryData__uset_DEFAULT this (jr_str "ENTRY_DEFAULT"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EntryData__uset_SPECIAL this (jr_str "ENTRY_SPECIAL"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EntryData__uset_ENABLE this (jr_str "ENTRY_ENABLE"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EntryData__uset_YES this (jr_str "Yes"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EntryData__uset_NO this (jr_str "No"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig EntryData__s_getInstance_0 -> i64
fn EntryData__s_getInstance_0 ()
    returning i64
    (EntryData__clinit)
    return (EntryData__sget_instance)
# jsig EntryData__init_0 i64 -> i64
fn EntryData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (EntryData__initFields this)
    return 0:i64
# jsig EntryData__new_0 -> i64
fn EntryData__new_0 ()
    returning i64
    (EntryData__clinit)
    local this : i64 = (jnew (deref jcid_EntryData) (deref jsize_EntryData))
    (EntryData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

