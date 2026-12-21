#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jpackage org.allbinary.logic.system.security.crypt.jcehelper
# jclass NoCrypt extends Object implements CryptInterface
global NoCrypt__sinit = 0:i64
# jsig NoCrypt__clinit -> i64
fn NoCrypt__clinit ()
    returning i64
    if ((deref NoCrypt__sinit) != 0:i64)
        return 0:i64
    NoCrypt__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig NoCrypt__initFields i64 -> i64
fn NoCrypt__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NoCrypt__init_0 i64 -> i64
fn NoCrypt__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NoCrypt__initFields this)
# jsig NoCrypt__new_0 -> i64
fn NoCrypt__new_0 ()
    returning i64
    (NoCrypt__clinit)
    local this : i64 = (jnew (deref jcid_NoCrypt) (deref jsize_NoCrypt))
    (NoCrypt__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NoCrypt__m_encrypt_1__pA__xbyteA i64 i64 -> i64
fn NoCrypt__m_encrypt_1__pA__xbyteA (this p_array)
    returning i64
    let this = (jI this)
    let p_array = (jI p_array)
    local l_array : i64 = p_array
    return (deref l_array)
# jsig NoCrypt__m_decrypt_1__pA__xbyteA i64 i64 -> i64
fn NoCrypt__m_decrypt_1__pA__xbyteA (this p_array)
    returning i64
    let this = (jI this)
    let p_array = (jI p_array)
    local l_array : i64 = p_array
    return (deref l_array)

