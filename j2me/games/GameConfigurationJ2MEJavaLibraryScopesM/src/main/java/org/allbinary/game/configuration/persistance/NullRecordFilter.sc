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
# jclass NullRecordFilter extends Object implements RecordFilter
global NullRecordFilter__sinit = 0:i64
global NullRecordFilter__sv_NULL_RECORD_FILTER = 0:i64
# jsig NullRecordFilter__sget_NULL_RECORD_FILTER -> i64
fn NullRecordFilter__sget_NULL_RECORD_FILTER ()
    returning i64
    (NullRecordFilter__clinit)
    return (deref NullRecordFilter__sv_NULL_RECORD_FILTER)
# jsig NullRecordFilter__sset_NULL_RECORD_FILTER i64 -> i64
fn NullRecordFilter__sset_NULL_RECORD_FILTER (v)
    returning i64
    let v = (jI v)
    (NullRecordFilter__clinit)
    NullRecordFilter__sv_NULL_RECORD_FILTER = v
    return v
# jsig NullRecordFilter__clinit -> i64
fn NullRecordFilter__clinit ()
    returning i64
    if ((deref NullRecordFilter__sinit) != 0:i64)
        return 0:i64
    NullRecordFilter__sinit = 1:i64
    (Object__clinit)
    NullRecordFilter__sv_NULL_RECORD_FILTER = (NullRecordFilter__new_0)
    return 0:i64
# jsig NullRecordFilter__initFields i64 -> i64
fn NullRecordFilter__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullRecordFilter__init_0 i64 -> i64
fn NullRecordFilter__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullRecordFilter__initFields this)
# jsig NullRecordFilter__new_0 -> i64
fn NullRecordFilter__new_0 ()
    returning i64
    (NullRecordFilter__clinit)
    local this : i64 = (jnew (deref jcid_NullRecordFilter) (deref jsize_NullRecordFilter))
    (NullRecordFilter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullRecordFilter__m_matches_1__pA__xbyteA i64 i64 -> i64
fn NullRecordFilter__m_matches_1__pA__xbyteA (this p_candidate)
    returning i64
    let this = (jI this)
    let p_candidate = (jI p_candidate)
    local l_candidate : i64 = p_candidate
    return 1:i64

