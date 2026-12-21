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
# jclass NullRecordComparator extends Object implements RecordComparator
global NullRecordComparator__sinit = 0:i64
global NullRecordComparator__sv_NULL_RECORD_COMPARATOR = 0:i64
# jsig NullRecordComparator__sget_NULL_RECORD_COMPARATOR -> i64
fn NullRecordComparator__sget_NULL_RECORD_COMPARATOR ()
    returning i64
    (NullRecordComparator__clinit)
    return (deref NullRecordComparator__sv_NULL_RECORD_COMPARATOR)
# jsig NullRecordComparator__sset_NULL_RECORD_COMPARATOR i64 -> i64
fn NullRecordComparator__sset_NULL_RECORD_COMPARATOR (v)
    returning i64
    let v = (jI v)
    (NullRecordComparator__clinit)
    NullRecordComparator__sv_NULL_RECORD_COMPARATOR = v
    return v
# jsig NullRecordComparator__clinit -> i64
fn NullRecordComparator__clinit ()
    returning i64
    if ((deref NullRecordComparator__sinit) != 0:i64)
        return 0:i64
    NullRecordComparator__sinit = 1:i64
    (Object__clinit)
    NullRecordComparator__sv_NULL_RECORD_COMPARATOR = (NullRecordComparator__new_0)
    return 0:i64
# jsig NullRecordComparator__initFields i64 -> i64
fn NullRecordComparator__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullRecordComparator__init_0 i64 -> i64
fn NullRecordComparator__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullRecordComparator__initFields this)
# jsig NullRecordComparator__new_0 -> i64
fn NullRecordComparator__new_0 ()
    returning i64
    (NullRecordComparator__clinit)
    local this : i64 = (jnew (deref jcid_NullRecordComparator) (deref jsize_NullRecordComparator))
    (NullRecordComparator__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullRecordComparator__m_compare_2__pAA__xbyteA_byteA i64 i64 i64 -> i64
fn NullRecordComparator__m_compare_2__pAA__xbyteA_byteA (this p_rec1 p_rec2)
    returning i64
    let this = (jI this)
    let p_rec1 = (jI p_rec1)
    let p_rec2 = (jI p_rec2)
    local l_rec1 : i64 = p_rec1
    local l_rec2 : i64 = p_rec2
    return 0:i64

