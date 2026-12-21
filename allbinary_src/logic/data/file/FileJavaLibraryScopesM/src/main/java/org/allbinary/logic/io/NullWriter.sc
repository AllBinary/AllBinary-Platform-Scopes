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
# jclass NullWriter extends Writer
global NullWriter__sinit = 0:i64
global NullWriter__sv_NULL_WRITER = 0:i64
# jsig NullWriter__sget_NULL_WRITER -> i64
fn NullWriter__sget_NULL_WRITER ()
    returning i64
    (NullWriter__clinit)
    return (deref NullWriter__sv_NULL_WRITER)
# jsig NullWriter__sset_NULL_WRITER i64 -> i64
fn NullWriter__sset_NULL_WRITER (v)
    returning i64
    let v = (jI v)
    (NullWriter__clinit)
    NullWriter__sv_NULL_WRITER = v
    return v
# jsig NullWriter__clinit -> i64
fn NullWriter__clinit ()
    returning i64
    if ((deref NullWriter__sinit) != 0:i64)
        return 0:i64
    NullWriter__sinit = 1:i64
    (Writer__clinit)
    NullWriter__sv_NULL_WRITER = (NullWriter__new_0)
    return 0:i64
# jsig NullWriter__initFields i64 -> i64
fn NullWriter__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullWriter__init_0 i64 -> i64
fn NullWriter__init_0 (this)
    returning i64
    let this = (jI this)
    (Writer__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullWriter__initFields this)
# jsig NullWriter__new_0 -> i64
fn NullWriter__new_0 ()
    returning i64
    (NullWriter__clinit)
    local this : i64 = (jnew (deref jcid_NullWriter) (deref jsize_NullWriter))
    (NullWriter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullWriter__m_write_1__pI i64 i64 -> i64
fn NullWriter__m_write_1__pI (this p_c)
    returning i64
    let this = (jI this)
    let p_c = (jI p_c)
    local l_c : i64 = p_c
    return 0:i64
# jsig NullWriter__m_write_3__pAII__xcharA_int_int i64 i64 i64 i64 -> i64
fn NullWriter__m_write_3__pAII__xcharA_int_int (this p_cbuf p_off p_len)
    returning i64
    let this = (jI this)
    let p_cbuf = (jI p_cbuf)
    let p_off = (jI p_off)
    let p_len = (jI p_len)
    local l_cbuf : i64 = p_cbuf
    local l_off : i64 = p_off
    local l_len : i64 = p_len
    return 0:i64
# jsig NullWriter__m_write_1__pS i64 i64 -> i64
fn NullWriter__m_write_1__pS (this p_str)
    returning i64
    let this = (jI this)
    let p_str = (jI p_str)
    local l_str : i64 = p_str
    return 0:i64
# jsig NullWriter__m_write_3__pSII i64 i64 i64 i64 -> i64
fn NullWriter__m_write_3__pSII (this p_str p_off p_len)
    returning i64
    let this = (jI this)
    let p_str = (jI p_str)
    let p_off = (jI p_off)
    let p_len = (jI p_len)
    local l_str : i64 = p_str
    local l_off : i64 = p_off
    local l_len : i64 = p_len
    return 0:i64
# jsig NullWriter__m_flush_0 i64 -> i64
fn NullWriter__m_flush_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullWriter__m_close_0 i64 -> i64
fn NullWriter__m_close_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

