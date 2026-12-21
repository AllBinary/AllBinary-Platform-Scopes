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
# jclass NullReader extends Reader
global NullReader__sinit = 0:i64
global NullReader__sv_NULL_READER = 0:i64
# jsig NullReader__sget_NULL_READER -> i64
fn NullReader__sget_NULL_READER ()
    returning i64
    (NullReader__clinit)
    return (deref NullReader__sv_NULL_READER)
# jsig NullReader__sset_NULL_READER i64 -> i64
fn NullReader__sset_NULL_READER (v)
    returning i64
    let v = (jI v)
    (NullReader__clinit)
    NullReader__sv_NULL_READER = v
    return v
# jsig NullReader__clinit -> i64
fn NullReader__clinit ()
    returning i64
    if ((deref NullReader__sinit) != 0:i64)
        return 0:i64
    NullReader__sinit = 1:i64
    (Reader__clinit)
    NullReader__sv_NULL_READER = (NullReader__new_0)
    return 0:i64
# jsig NullReader__initFields i64 -> i64
fn NullReader__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullReader__init_0 i64 -> i64
fn NullReader__init_0 (this)
    returning i64
    let this = (jI this)
    (Reader__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullReader__initFields this)
# jsig NullReader__new_0 -> i64
fn NullReader__new_0 ()
    returning i64
    (NullReader__clinit)
    local this : i64 = (jnew (deref jcid_NullReader) (deref jsize_NullReader))
    (NullReader__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullReader__m_read_0 i64 -> i64
fn NullReader__m_read_0 (this)
    returning i64
    let this = (jI this)
    return -1:i64
# jsig NullReader__m_read_3__pAII__xcharA_int_int i64 i64 i64 i64 -> i64
fn NullReader__m_read_3__pAII__xcharA_int_int (this p_cbuf p_off p_len)
    returning i64
    let this = (jI this)
    let p_cbuf = (jI p_cbuf)
    let p_off = (jI p_off)
    let p_len = (jI p_len)
    local l_cbuf : i64 = p_cbuf
    local l_off : i64 = p_off
    local l_len : i64 = p_len
    return -1:i64
# jsig NullReader__m_ready_0 i64 -> i64
fn NullReader__m_ready_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullReader__m_skip_1__pL i64 i64 -> i64
fn NullReader__m_skip_1__pL (this p_n)
    returning i64
    let this = (jI this)
    let p_n = (jI p_n)
    local l_n : i64 = p_n
    return 0:i64
# jsig NullReader__m_close_0 i64 -> i64
fn NullReader__m_close_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

