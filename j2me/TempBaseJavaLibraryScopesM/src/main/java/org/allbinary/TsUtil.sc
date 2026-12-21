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
# jpackage org.allbinary
# jclass TsUtil extends Object
global TsUtil__sinit = 0:i64
global TsUtil__sv_instance = 0:i64
# jsig TsUtil__sget_instance -> i64
fn TsUtil__sget_instance ()
    returning i64
    (TsUtil__clinit)
    return (deref TsUtil__sv_instance)
# jsig TsUtil__sset_instance i64 -> i64
fn TsUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (TsUtil__clinit)
    TsUtil__sv_instance = v
    return v
# jsig TsUtil__clinit -> i64
fn TsUtil__clinit ()
    returning i64
    if ((deref TsUtil__sinit) != 0:i64)
        return 0:i64
    TsUtil__sinit = 1:i64
    (Object__clinit)
    TsUtil__sv_instance = (TsUtil__new_0)
    return 0:i64
# jsig TsUtil__initFields i64 -> i64
fn TsUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TsUtil__init_0 i64 -> i64
fn TsUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TsUtil__initFields this)
# jsig TsUtil__new_0 -> i64
fn TsUtil__new_0 ()
    returning i64
    (TsUtil__clinit)
    local this : i64 = (jnew (deref jcid_TsUtil) (deref jsize_TsUtil))
    (TsUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TsUtil__s_getInstance_0 -> i64
fn TsUtil__s_getInstance_0 ()
    returning i64
    (TsUtil__clinit)
    return (TsUtil__sget_instance)
# jsig TsUtil__m_longBitsToDouble_1__pL i64 i64 -> i64
fn TsUtil__m_longBitsToDouble_1__pL (this p_bits)
    returning i64
    let this = (jI this)
    let p_bits = (jI p_bits)
    local l_bits : i64 = p_bits
    return (Double__s_longBitsToDouble_1__hL (deref l_bits))
# jsig TsUtil__m_intBitsToFloat_1__pI i64 i64 -> i64
fn TsUtil__m_intBitsToFloat_1__pI (this p_bits)
    returning i64
    let this = (jI this)
    let p_bits = (jI p_bits)
    local l_bits : i64 = p_bits
    return (Float__s_intBitsToFloat_1__hI (deref l_bits))
# jsig TsUtil__m_hashCode_1__pO__xAny i64 i64 -> i64
fn TsUtil__m_hashCode_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    return (jm_hashCode_0 (deref l_anyType))
# jsig TsUtil__m_waitFor_2__pOL__xAny_long i64 i64 i64 -> i64
fn TsUtil__m_waitFor_2__pOL__xAny_long (this p_any p_timeoutMillis)
    returning i64
    let this = (jI this)
    let p_any = (jI p_any)
    let p_timeoutMillis = (jI p_timeoutMillis)
    local l_any : i64 = p_any
    local l_timeoutMillis : i64 = p_timeoutMillis
    local l_anyType : i64 = (deref l_any)
    (jm_wait_1__hL (deref l_anyType) (deref l_timeoutMillis))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TsUtil__m_compareTo_2__pSS i64 i64 i64 -> i64
fn TsUtil__m_compareTo_2__pSS (this p_a p_b)
    returning i64
    let this = (jI this)
    let p_a = (jI p_a)
    let p_b = (jI p_b)
    local l_a : i64 = p_a
    local l_b : i64 = p_b
    return (jm_compareTo_1__hS (deref l_a) (deref l_b))

