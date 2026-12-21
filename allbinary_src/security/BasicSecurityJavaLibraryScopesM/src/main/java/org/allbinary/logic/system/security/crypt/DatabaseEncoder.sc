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
# jpackage org.allbinary.logic.system.security.crypt
# jclass DatabaseEncoder extends Object
global DatabaseEncoder__sinit = 0:i64
# jsig DatabaseEncoder__clinit -> i64
fn DatabaseEncoder__clinit ()
    returning i64
    if ((deref DatabaseEncoder__sinit) != 0:i64)
        return 0:i64
    DatabaseEncoder__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig DatabaseEncoder__initFields i64 -> i64
fn DatabaseEncoder__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DatabaseEncoder__init_0 i64 -> i64
fn DatabaseEncoder__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DatabaseEncoder__initFields this)
    return 0:i64
# jsig DatabaseEncoder__new_0 -> i64
fn DatabaseEncoder__new_0 ()
    returning i64
    (DatabaseEncoder__clinit)
    local this : i64 = (jnew (deref jcid_DatabaseEncoder) (deref jsize_DatabaseEncoder))
    (DatabaseEncoder__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DatabaseEncoder__s_encode_1__pA i64 -> i64
fn DatabaseEncoder__s_encode_1__pA (p_value)
    returning i64
    let p_value = (jI p_value)
    (DatabaseEncoder__clinit)
    local l_value : i64 = p_value
    loop ()
        local l_array : i64 = (deref l_value)
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N69125 : bool = true
        loop ()
            if (not (deref jfirst_N69125))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N69125 = false
            if (not (jt (jb ((deref l_index) < (jr_alen (deref l_array))))))
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (Byte__new_1 (jr_aget (deref l_array) (deref l_index)))))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_index) < (ji ((jr_alen (deref l_array)) - 1:i64)))))
                (jm_append_1__hS (deref l_stringBuffer) (jgetf_SPACE (CommonSeps__s_getInstance_0)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (PreLogUtil__s_putOE_4__hSSSU (jgetf_EXCEPTION (deref l_commonStrings)) (jr_str "DatabaseEncoder") (jr_str "decode") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DatabaseEncoder__s_decode_1__pS i64 -> i64
fn DatabaseEncoder__s_decode_1__pS (p_value)
    returning i64
    let p_value = (jI p_value)
    (DatabaseEncoder__clinit)
    local l_value : i64 = p_value
    loop ()
        local l_tokenizer : i64 = (Tokenizer__new_1 (jgetf_SPACE (CommonSeps__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        local l_vector : i64 = (jm_getTokensFromString_2__hSO__xString_BasicArrayListD (deref l_tokenizer) (deref l_value) (BasicArrayListD__new_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jm_size_0 (deref l_vector))
        if ((deref jexc) != 0:i64)
            break;
        local l_decode : i64 = (jr_newArray (deref l_size))
        if ((deref jexc) != 0:i64)
            break;
        local l_byteOfData : i64 = 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N69908 : bool = true
        loop ()
            if (not (deref jfirst_N69908))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N69908 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            l_byteOfData = (jr_aget (jgetf_objectArray (deref l_vector)) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            (jr_aset (deref l_decode) (deref l_index) (Byte__s_parseByte_1__hS (deref l_byteOfData)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_decode)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (PreLogUtil__s_putSE_4__hSSSU (jgetf_EXCEPTION (deref l_commonStrings)) (jr_str "DatabaseEncoder") (jr_str "decode") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (jgetf_NULL_BYTE_ARRAY (NullUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

