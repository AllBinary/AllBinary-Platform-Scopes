#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2002 AllBinary 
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
# jpackage org.allbinary.logic.control.crypt.jcehelper
# jclass AbCrypt extends Object
global AbCrypt__sinit = 0:i64
# jsig AbCrypt__clinit -> i64
fn AbCrypt__clinit ()
    returning i64
    if ((deref AbCrypt__sinit) != 0:i64)
        return 0:i64
    AbCrypt__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AbCrypt__initFields i64 -> i64
fn AbCrypt__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AbCrypt__init_2 i64 i64 i64 -> i64
fn AbCrypt__init_2 (this p_algorithm p_key)
    returning i64
    let this = (jI this)
    let p_algorithm = (jI p_algorithm)
    let p_key = (jI p_key)
    local l_algorithm : i64 = p_algorithm
    local l_key : i64 = p_key
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbCrypt__initFields this)
    return 0:i64
# jsig AbCrypt__new_2 i64 i64 -> i64
fn AbCrypt__new_2 (p_algorithm p_key)
    returning i64
    let p_algorithm = (jI p_algorithm)
    let p_key = (jI p_key)
    (AbCrypt__clinit)
    local this : i64 = (jnew (deref jcid_AbCrypt) (deref jsize_AbCrypt))
    (AbCrypt__init_2 (deref this) p_algorithm p_key)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AbCrypt__m_encrypt_1__pA__xbyteA i64 i64 -> i64
fn AbCrypt__m_encrypt_1__pA__xbyteA (this p_array)
    returning i64
    let this = (jI this)
    let p_array = (jI p_array)
    local l_array : i64 = p_array
    return 0:i64
# jsig AbCrypt__m_decrypt_1__pA__xbyteA i64 i64 -> i64
fn AbCrypt__m_decrypt_1__pA__xbyteA (this p_array)
    returning i64
    let this = (jI this)
    let p_array = (jI p_array)
    local l_array : i64 = p_array
    return 0:i64
# jsig AbCrypt__m_mutilate_1__pA__xbyteA i64 i64 -> i64
fn AbCrypt__m_mutilate_1__pA__xbyteA (this p_array)
    returning i64
    let this = (jI this)
    let p_array = (jI p_array)
    local l_array : i64 = p_array
    return 0:i64

