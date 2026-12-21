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
# jpackage org.allbinary.logic.system.security
# jclass AbCryptUtil extends Object
# jfield AbCryptUtil streamUtil
global AbCryptUtil__sinit = 0:i64
global AbCryptUtil__sv_instance = 0:i64
# jsig AbCryptUtil__sget_instance -> i64
fn AbCryptUtil__sget_instance ()
    returning i64
    (AbCryptUtil__clinit)
    return (deref AbCryptUtil__sv_instance)
# jsig AbCryptUtil__sset_instance i64 -> i64
fn AbCryptUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (AbCryptUtil__clinit)
    AbCryptUtil__sv_instance = v
    return v
# jsig AbCryptUtil__clinit -> i64
fn AbCryptUtil__clinit ()
    returning i64
    if ((deref AbCryptUtil__sinit) != 0:i64)
        return 0:i64
    AbCryptUtil__sinit = 1:i64
    (Object__clinit)
    AbCryptUtil__sv_instance = (AbCryptUtil__new_0)
    return 0:i64
# jsig AbCryptUtil__initFields i64 -> i64
fn AbCryptUtil__initFields (this)
    returning i64
    let this = (jI this)
    (AbCryptUtil__uset_streamUtil this (StreamUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AbCryptUtil__s_getInstance_0 -> i64
fn AbCryptUtil__s_getInstance_0 ()
    returning i64
    (AbCryptUtil__clinit)
    return (AbCryptUtil__sget_instance)
# jsig AbCryptUtil__init_0 i64 -> i64
fn AbCryptUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbCryptUtil__initFields this)
    return 0:i64
# jsig AbCryptUtil__new_0 -> i64
fn AbCryptUtil__new_0 ()
    returning i64
    (AbCryptUtil__clinit)
    local this : i64 = (jnew (deref jcid_AbCryptUtil) (deref jsize_AbCryptUtil))
    (AbCryptUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbCryptUtil__m_decrypt_2__pOS__xInputStream_String i64 i64 i64 -> i64
fn AbCryptUtil__m_decrypt_2__pOS__xInputStream_String (this p_inputStream p_key)
    returning i64
    let this = (jI this)
    let p_inputStream = (jI p_inputStream)
    let p_key = (jI p_key)
    local l_inputStream : i64 = p_inputStream
    local l_key : i64 = p_key
    local l_outputStream : i64 = 0:i64
    loop ()
        l_outputStream = (jm_get_3__hOOA__xInputStream_ByteArrayOutputStream_byteA (AbCryptUtil__uget_streamUtil this) (deref l_inputStream) (ByteArrayOutputStream__new_0) (jr_newArray 16384:i64))
        if ((deref jexc) != 0:i64)
            break;
        local l_abCrypt : i64 = (AbCrypt__new_1 (jgetf_DESEDE (KeySpecFactory__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_init_1__hS (deref l_abCrypt) (deref l_key))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_decrypt_1__hU (deref l_abCrypt) (jm_toByteArray_0 (deref l_outputStream)))
    local jsave_N68465 : i64 = (deref jexc)
    jexc = 0:i64
    (jm_close_1__hO__xByteArrayOutputStream (AbCryptUtil__uget_streamUtil this) (deref l_outputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_close_1__hO__xInputStream (AbCryptUtil__uget_streamUtil this) (deref l_inputStream))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N68465)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

