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
# jpackage org.allbinary.android
# jclass NullParcelable extends Object implements Parcelable
global NullParcelable__sinit = 0:i64
global NullParcelable__sv_NULL_PARCELABLE = 0:i64
# jsig NullParcelable__sget_NULL_PARCELABLE -> i64
fn NullParcelable__sget_NULL_PARCELABLE ()
    returning i64
    (NullParcelable__clinit)
    return (deref NullParcelable__sv_NULL_PARCELABLE)
# jsig NullParcelable__sset_NULL_PARCELABLE i64 -> i64
fn NullParcelable__sset_NULL_PARCELABLE (v)
    returning i64
    let v = (jI v)
    (NullParcelable__clinit)
    NullParcelable__sv_NULL_PARCELABLE = v
    return v
# jsig NullParcelable__clinit -> i64
fn NullParcelable__clinit ()
    returning i64
    if ((deref NullParcelable__sinit) != 0:i64)
        return 0:i64
    NullParcelable__sinit = 1:i64
    (Object__clinit)
    NullParcelable__sv_NULL_PARCELABLE = (NullParcelable__new_0)
    return 0:i64
# jsig NullParcelable__initFields i64 -> i64
fn NullParcelable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullParcelable__init_0 i64 -> i64
fn NullParcelable__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullParcelable__initFields this)
# jsig NullParcelable__new_0 -> i64
fn NullParcelable__new_0 ()
    returning i64
    (NullParcelable__clinit)
    local this : i64 = (jnew (deref jcid_NullParcelable) (deref jsize_NullParcelable))
    (NullParcelable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullParcelable__m_describeContents_0 i64 -> i64
fn NullParcelable__m_describeContents_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullParcelable__m_writeToParcel_2__pOI__xParcel_int i64 i64 i64 -> i64
fn NullParcelable__m_writeToParcel_2__pOI__xParcel_int (this p_dest p_flags)
    returning i64
    let this = (jI this)
    let p_dest = (jI p_dest)
    let p_flags = (jI p_flags)
    local l_dest : i64 = p_dest
    local l_flags : i64 = p_flags
    return 0:i64

