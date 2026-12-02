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
# jpackage org.allbinary.logic.io
# jclass NullCloseable extends Object implements Closeable
global NullCloseable__sinit = 0:i64
global NullCloseable__sv_NULL_CLOSEABLE = 0:i64
# jsig NullCloseable__sget_NULL_CLOSEABLE -> i64
fn NullCloseable__sget_NULL_CLOSEABLE ()
    returning i64
    (NullCloseable__clinit)
    return (deref NullCloseable__sv_NULL_CLOSEABLE)
# jsig NullCloseable__sset_NULL_CLOSEABLE i64 -> i64
fn NullCloseable__sset_NULL_CLOSEABLE (v)
    returning i64
    let v = (jI v)
    (NullCloseable__clinit)
    NullCloseable__sv_NULL_CLOSEABLE = v
    return v
# jsig NullCloseable__clinit -> i64
fn NullCloseable__clinit ()
    returning i64
    if ((deref NullCloseable__sinit) != 0:i64)
        return 0:i64
    NullCloseable__sinit = 1:i64
    (Object__clinit)
    NullCloseable__sv_NULL_CLOSEABLE = (NullCloseable__new_0)
    return 0:i64
# jsig NullCloseable__initFields i64 -> i64
fn NullCloseable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullCloseable__init_0 i64 -> i64
fn NullCloseable__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullCloseable__initFields this)
# jsig NullCloseable__new_0 -> i64
fn NullCloseable__new_0 ()
    returning i64
    (NullCloseable__clinit)
    local this : i64 = (jnew (deref jcid_NullCloseable) (deref jsize_NullCloseable))
    (NullCloseable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullCloseable__m_close_0 i64 -> i64
fn NullCloseable__m_close_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

