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
# jpackage org.allbinary.logic.string.tokens
# jclass Tokenizer extends Object
# jfield Tokenizer sep endSep
global Tokenizer__sinit = 0:i64
# jsig Tokenizer__clinit -> i64
fn Tokenizer__clinit ()
    returning i64
    if ((deref Tokenizer__sinit) != 0:i64)
        return 0:i64
    Tokenizer__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Tokenizer__initFields i64 -> i64
fn Tokenizer__initFields (this)
    returning i64
    let this = (jI this)
    (Tokenizer__uset_endSep this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Tokenizer__init_1 i64 i64 -> i64
fn Tokenizer__init_1 (this p_sep)
    returning i64
    let this = (jI this)
    let p_sep = (jI p_sep)
    local l_sep : i64 = p_sep
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Tokenizer__initFields this)
    if (jt (jb ((jm_compareTo_2__hSS (TsUtil__s_getInstance_0) (deref l_sep) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))) == 0:i64)))
        (jthrow (Exception__new_1 (jr_str "Sep provided is not valid")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (Tokenizer__uset_sep this (deref l_sep))
    return 0:i64
# jsig Tokenizer__new_1 i64 -> i64
fn Tokenizer__new_1 (p_sep)
    returning i64
    let p_sep = (jI p_sep)
    (Tokenizer__clinit)
    local this : i64 = (jnew (deref jcid_Tokenizer) (deref jsize_Tokenizer))
    (Tokenizer__init_1 (deref this) p_sep)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Tokenizer__m_setSep_1__pS i64 i64 -> i64
fn Tokenizer__m_setSep_1__pS (this p_sep)
    returning i64
    let this = (jI this)
    let p_sep = (jI p_sep)
    local l_sep : i64 = p_sep
    (Tokenizer__uset_sep this (deref l_sep))
    return 0:i64
# jsig Tokenizer__m_setEndSep_1__pS i64 i64 -> i64
fn Tokenizer__m_setEndSep_1__pS (this p_endSep)
    returning i64
    let this = (jI this)
    let p_endSep = (jI p_endSep)
    local l_endSep : i64 = p_endSep
    (Tokenizer__uset_endSep this (deref l_endSep))
    return 0:i64
# jsig Tokenizer__m_getInsideSep_1__pS i64 i64 -> i64
fn Tokenizer__m_getInsideSep_1__pS (this p_string)
    returning i64
    let this = (jI this)
    let p_string = (jI p_string)
    local l_string : i64 = p_string
    local l_tokenList : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local l_size : i64 = (jm_length_0 (deref l_string))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        if (jt (jb ((deref l_index) < (deref l_size))))
            l_index = (jm_indexOf_2__hSI (deref l_string) (Tokenizer__uget_sep this) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_index) != -1:i64)))
                local l_end : i64 = (jm_indexOf_2__hSI (deref l_string) (Tokenizer__uget_endSep this) (ji ((deref l_index) + (jm_length_0 (Tokenizer__uget_sep this)))))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((deref l_end) != -1:i64)))
                    (jm_add_1__hS (deref l_tokenList) (jm_substring_2__hII (deref l_string) (ji ((deref l_index) + (jm_length_0 (Tokenizer__uget_sep this)))) (ji ((deref l_end) - (ji ((jm_length_0 (Tokenizer__uget_endSep this)) - 1:i64))))))
                    if ((deref jexc) != 0:i64)
                        break;
                    l_index = (ji ((deref l_end) + (jm_length_0 (Tokenizer__uget_endSep this))))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    _;
                _;
            else
                break;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_tokenList)
# jsig Tokenizer__m_getTokensFromString_2__pSO__xString_BasicArrayList i64 i64 i64 -> i64
fn Tokenizer__m_getTokensFromString_2__pSO__xString_BasicArrayList (this p_string p_tokenVector)
    returning i64
    let this = (jI this)
    let p_string = (jI p_string)
    let p_tokenVector = (jI p_tokenVector)
    local l_string : i64 = p_string
    local l_tokenVector : i64 = p_tokenVector
    local l_index : i64 = 0:i64
    local l_end : i64 = 0:i64
    loop ()
        if (jt (jb ((deref l_index) < (jm_length_0 (deref l_string)))))
            l_end = (jm_indexOf_2__hSI (deref l_string) (Tokenizer__uget_sep this) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_end) != -1:i64)))
                (jm_add_1__hS (deref l_tokenVector) (jm_substring_2__hII (deref l_string) (deref l_index) (deref l_end)))
                if ((deref jexc) != 0:i64)
                    break;
                l_index = (ji ((deref l_end) + (jm_length_0 (Tokenizer__uget_sep this))))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                (jm_add_1__hS (deref l_tokenVector) (jm_substring_2__hII (deref l_string) (deref l_index) (jm_length_0 (deref l_string))))
                if ((deref jexc) != 0:i64)
                    break;
                break;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_tokenVector)
# jsig Tokenizer__m_getTokens_1__pO__xBasicArrayList i64 i64 -> i64
fn Tokenizer__m_getTokens_1__pO__xBasicArrayList (this p_stringVector)
    returning i64
    let this = (jI this)
    let p_stringVector = (jI p_stringVector)
    local l_stringVector : i64 = p_stringVector
    local l_tokenHashtable : i64 = (jm_createHashtable_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_string : i64 = (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_end : i64 = 0:i64
    local l_size : i64 = (jm_size_0 (deref l_stringVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N70873 : bool = true
    loop ()
        if (not (deref jfirst_N70873))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70873 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_string = (jr_aget (jgetf_objectArray (deref l_stringVector)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_end = (jm_indexOf_1__hS (deref l_string) (Tokenizer__uget_sep this))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_end) >= 0:i64)))
            (jm_put_2__hSS (deref l_tokenHashtable) (jm_substring_2__hII (deref l_string) 0:i64 (deref l_end)) (jm_substring_2__hII (deref l_string) (ji ((deref l_end) + 1:i64)) (jm_length_0 (deref l_string))))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_tokenHashtable)

