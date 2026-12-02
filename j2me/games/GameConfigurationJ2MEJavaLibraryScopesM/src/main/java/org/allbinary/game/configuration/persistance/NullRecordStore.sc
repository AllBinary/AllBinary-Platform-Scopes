#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jpackage org.allbinary.game.configuration.persistance
# jclass NullRecordStore extends RecordStore
global NullRecordStore__sinit = 0:i64
global NullRecordStore__sv_NULL_RECORD_STORE = 0:i64
# jsig NullRecordStore__sget_NULL_RECORD_STORE -> i64
fn NullRecordStore__sget_NULL_RECORD_STORE ()
    returning i64
    (NullRecordStore__clinit)
    return (deref NullRecordStore__sv_NULL_RECORD_STORE)
# jsig NullRecordStore__sset_NULL_RECORD_STORE i64 -> i64
fn NullRecordStore__sset_NULL_RECORD_STORE (v)
    returning i64
    let v = (jI v)
    (NullRecordStore__clinit)
    NullRecordStore__sv_NULL_RECORD_STORE = v
    return v
# jsig NullRecordStore__clinit -> i64
fn NullRecordStore__clinit ()
    returning i64
    if ((deref NullRecordStore__sinit) != 0:i64)
        return 0:i64
    NullRecordStore__sinit = 1:i64
    (RecordStore__clinit)
    NullRecordStore__sv_NULL_RECORD_STORE = (NullRecordStore__new_0)
    return 0:i64
# jsig NullRecordStore__initFields i64 -> i64
fn NullRecordStore__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullRecordStore__init_0 i64 -> i64
fn NullRecordStore__init_0 (this)
    returning i64
    let this = (jI this)
    (RecordStore__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullRecordStore__initFields this)
# jsig NullRecordStore__new_0 -> i64
fn NullRecordStore__new_0 ()
    returning i64
    (NullRecordStore__clinit)
    local this : i64 = (jnew (deref jcid_NullRecordStore) (deref jsize_NullRecordStore))
    (NullRecordStore__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

