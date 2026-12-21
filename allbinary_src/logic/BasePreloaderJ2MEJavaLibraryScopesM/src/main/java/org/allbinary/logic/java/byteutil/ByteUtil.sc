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
# jpackage org.allbinary.logic.java.byteutil
# jclass ByteUtil extends Object
global ByteUtil__sinit = 0:i64
global ByteUtil__sv_instance = 0:i64
# jsig ByteUtil__sget_instance -> i64
fn ByteUtil__sget_instance ()
    returning i64
    (ByteUtil__clinit)
    return (deref ByteUtil__sv_instance)
# jsig ByteUtil__sset_instance i64 -> i64
fn ByteUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (ByteUtil__clinit)
    ByteUtil__sv_instance = v
    return v
# jsig ByteUtil__clinit -> i64
fn ByteUtil__clinit ()
    returning i64
    if ((deref ByteUtil__sinit) != 0:i64)
        return 0:i64
    ByteUtil__sinit = 1:i64
    (Object__clinit)
    ByteUtil__sv_instance = (ByteUtil__new_0)
    return 0:i64
# jsig ByteUtil__initFields i64 -> i64
fn ByteUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ByteUtil__s_getInstance_0 -> i64
fn ByteUtil__s_getInstance_0 ()
    returning i64
    (ByteUtil__clinit)
    return (ByteUtil__sget_instance)
# jsig ByteUtil__init_0 i64 -> i64
fn ByteUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ByteUtil__initFields this)
    return 0:i64
# jsig ByteUtil__new_0 -> i64
fn ByteUtil__new_0 ()
    returning i64
    (ByteUtil__clinit)
    local this : i64 = (jnew (deref jcid_ByteUtil) (deref jsize_ByteUtil))
    (ByteUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ByteUtil__m_xor_2__pAI__xbyteA_byte i64 i64 i64 -> i64
fn ByteUtil__m_xor_2__pAI__xbyteA_byte (this p_array p_mask)
    returning i64
    let this = (jI this)
    let p_array = (jI p_array)
    let p_mask = (jI p_mask)
    local l_array : i64 = p_array
    local l_mask : i64 = p_mask
    local l_bytes : i64 = (jr_newArray (jr_alen (deref l_array)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_array))
    local l_index : i64 = 0:i64
    local l_currentByte : i64 = 0:i64
    loop ()
        if (jt (jb ((deref l_index) < (deref l_size))))
            l_currentByte = (jr_aget (deref l_array) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            (jr_aset (deref l_bytes) (deref l_index) (jr_i8 ((deref l_currentByte) ^ (deref l_mask))))
            if ((deref jexc) != 0:i64)
                break;
            l_index = (ji ((deref l_index) + 1:i64))
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_bytes)
# jsig ByteUtil__m_not_1__pA__xbyteA i64 i64 -> i64
fn ByteUtil__m_not_1__pA__xbyteA (this p_array)
    returning i64
    let this = (jI this)
    let p_array = (jI p_array)
    local l_array : i64 = p_array
    local l_bytes : i64 = (jr_newArray (jr_alen (deref l_array)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_array))
    local l_index : i64 = 0:i64
    loop ()
        if (jt (jb ((deref l_index) < (deref l_size))))
            (jr_aset (deref l_bytes) (deref l_index) (jr_i8 (~ (jr_aget (deref l_array) (deref l_index)))))
            if ((deref jexc) != 0:i64)
                break;
            l_index = (ji ((deref l_index) + 1:i64))
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_bytes)
# jsig ByteUtil__m_xorByte_2__pAI__xbyteA_int i64 i64 i64 -> i64
fn ByteUtil__m_xorByte_2__pAI__xbyteA_int (this p_array p_index)
    returning i64
    let this = (jI this)
    let p_array = (jI p_array)
    let p_index = (jI p_index)
    local l_array : i64 = p_array
    local l_index : i64 = p_index
    local l_mask : i64 = 0:i64
    if (jt (jb ((deref l_index) == 0:i64)))
        l_mask = 1:i64
        _;
    if (jt (jb ((deref l_index) == 1:i64)))
        l_mask = 2:i64
        _;
    if (jt (jb ((deref l_index) == 2:i64)))
        l_mask = 4:i64
        _;
    if (jt (jb ((deref l_index) == 3:i64)))
        l_mask = 8:i64
        _;
    if (jt (jb ((deref l_index) == 4:i64)))
        l_mask = 16:i64
        _;
    if (jt (jb ((deref l_index) == 5:i64)))
        l_mask = 32:i64
        _;
    if (jt (jb ((deref l_index) == 6:i64)))
        l_mask = 64:i64
        _;
    if (jt (jb ((deref l_index) == 7:i64)))
        l_mask = (jr_i8 -127:i64)
        _;
    return (jm_xor_2__hAI__xbyteA_byte this (deref l_array) (deref l_mask))
# jsig ByteUtil__m_compare_2__pAA__xbyteA_byteA i64 i64 i64 -> i64
fn ByteUtil__m_compare_2__pAA__xbyteA_byteA (this p_newByteArray p_oldByteArray)
    returning i64
    let this = (jI this)
    let p_newByteArray = (jI p_newByteArray)
    let p_oldByteArray = (jI p_oldByteArray)
    local l_newByteArray : i64 = p_newByteArray
    local l_oldByteArray : i64 = p_oldByteArray
    if (jt (jb ((jr_alen (deref l_newByteArray)) != (jr_alen (deref l_oldByteArray)))))
        return 0:i64
    else
        _;
    local l_size : i64 = (jr_alen (deref l_newByteArray))
    local l_index : i64 = 0:i64
    local jfirst_N67088 : bool = true
    loop ()
        if (not (deref jfirst_N67088))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N67088 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        if (jt (jb ((jr_aget (deref l_newByteArray) (deref l_index)) != (jr_aget (deref l_oldByteArray) (deref l_index)))))
            return 0:i64
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 1:i64
# jsig ByteUtil__m_compareWithStats_4__pAIAA__xbyteA_int_byteA_intA i64 i64 i64 i64 i64 -> i64
fn ByteUtil__m_compareWithStats_4__pAIAA__xbyteA_int_byteA_intA (this p_newByteArray p_newSize p_oldByteArray p_stats)
    returning i64
    let this = (jI this)
    let p_newByteArray = (jI p_newByteArray)
    let p_newSize = (jI p_newSize)
    let p_oldByteArray = (jI p_oldByteArray)
    let p_stats = (jI p_stats)
    local l_newByteArray : i64 = p_newByteArray
    local l_newSize : i64 = p_newSize
    local l_oldByteArray : i64 = p_oldByteArray
    local l_stats : i64 = p_stats
    if (jt (jb ((deref l_newSize) != (jr_alen (deref l_oldByteArray)))))
        (jr_aset (deref l_stats) 0:i64 -1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (deref l_stats) 2:i64 (deref l_newSize))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jr_aset (deref l_stats) 3:i64 (jr_alen (deref l_oldByteArray)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 0:i64
    else
        (jr_aset (deref l_stats) 0:i64 (deref l_newSize))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jr_aset (deref l_stats) 1:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (deref l_newSize)
    local l_index : i64 = 0:i64
    local jfirst_N67576 : bool = true
    loop ()
        if (not (deref jfirst_N67576))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N67576 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        if (jt (jb ((jr_aget (deref l_newByteArray) (deref l_index)) != (jr_aget (deref l_oldByteArray) (deref l_index)))))
            return 0:i64
        (jr_aset (deref l_stats) 1:i64 (ji ((jr_aget (deref l_stats) 1:i64) + 1:i64)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 1:i64

