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
# jclass NullOutputStream extends OutputStream
global NullOutputStream__sinit = 0:i64
global NullOutputStream__sv_NULL_OUTPUT_STREAM = 0:i64
# jsig NullOutputStream__sget_NULL_OUTPUT_STREAM -> i64
fn NullOutputStream__sget_NULL_OUTPUT_STREAM ()
    returning i64
    (NullOutputStream__clinit)
    return (deref NullOutputStream__sv_NULL_OUTPUT_STREAM)
# jsig NullOutputStream__sset_NULL_OUTPUT_STREAM i64 -> i64
fn NullOutputStream__sset_NULL_OUTPUT_STREAM (v)
    returning i64
    let v = (jI v)
    (NullOutputStream__clinit)
    NullOutputStream__sv_NULL_OUTPUT_STREAM = v
    return v
# jsig NullOutputStream__clinit -> i64
fn NullOutputStream__clinit ()
    returning i64
    if ((deref NullOutputStream__sinit) != 0:i64)
        return 0:i64
    NullOutputStream__sinit = 1:i64
    (OutputStream__clinit)
    NullOutputStream__sv_NULL_OUTPUT_STREAM = (NullOutputStream__new_0)
    return 0:i64
# jsig NullOutputStream__initFields i64 -> i64
fn NullOutputStream__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullOutputStream__init_0 i64 -> i64
fn NullOutputStream__init_0 (this)
    returning i64
    let this = (jI this)
    (OutputStream__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullOutputStream__initFields this)
# jsig NullOutputStream__new_0 -> i64
fn NullOutputStream__new_0 ()
    returning i64
    (NullOutputStream__clinit)
    local this : i64 = (jnew (deref jcid_NullOutputStream) (deref jsize_NullOutputStream))
    (NullOutputStream__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullOutputStream__m_write_1__pI i64 i64 -> i64
fn NullOutputStream__m_write_1__pI (this p_b)
    returning i64
    let this = (jI this)
    let p_b = (jI p_b)
    local l_b : i64 = p_b
    return 0:i64
# jsig NullOutputStream__m_write_3__pAII__xbyteA_int_int i64 i64 i64 i64 -> i64
fn NullOutputStream__m_write_3__pAII__xbyteA_int_int (this p_b p_off p_len)
    returning i64
    let this = (jI this)
    let p_b = (jI p_b)
    let p_off = (jI p_off)
    let p_len = (jI p_len)
    local l_b : i64 = p_b
    local l_off : i64 = p_off
    local l_len : i64 = p_len
    return 0:i64
# jsig NullOutputStream__m_close_0 i64 -> i64
fn NullOutputStream__m_close_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

