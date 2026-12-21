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
# jpackage org.allbinary.data
# jclass CamelCaseUtil extends Object
# jfield CamelCaseUtil commonSeps
global CamelCaseUtil__sinit = 0:i64
global CamelCaseUtil__sv_instance = 0:i64
# jsig CamelCaseUtil__sget_instance -> i64
fn CamelCaseUtil__sget_instance ()
    returning i64
    (CamelCaseUtil__clinit)
    return (deref CamelCaseUtil__sv_instance)
# jsig CamelCaseUtil__sset_instance i64 -> i64
fn CamelCaseUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (CamelCaseUtil__clinit)
    CamelCaseUtil__sv_instance = v
    return v
# jsig CamelCaseUtil__clinit -> i64
fn CamelCaseUtil__clinit ()
    returning i64
    if ((deref CamelCaseUtil__sinit) != 0:i64)
        return 0:i64
    CamelCaseUtil__sinit = 1:i64
    (Object__clinit)
    CamelCaseUtil__sv_instance = (CamelCaseUtil__new_0)
    return 0:i64
# jsig CamelCaseUtil__initFields i64 -> i64
fn CamelCaseUtil__initFields (this)
    returning i64
    let this = (jI this)
    (CamelCaseUtil__uset_commonSeps this (CommonSeps__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CamelCaseUtil__init_0 i64 -> i64
fn CamelCaseUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CamelCaseUtil__initFields this)
# jsig CamelCaseUtil__new_0 -> i64
fn CamelCaseUtil__new_0 ()
    returning i64
    (CamelCaseUtil__clinit)
    local this : i64 = (jnew (deref jcid_CamelCaseUtil) (deref jsize_CamelCaseUtil))
    (CamelCaseUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CamelCaseUtil__s_getInstance_0 -> i64
fn CamelCaseUtil__s_getInstance_0 ()
    returning i64
    (CamelCaseUtil__clinit)
    return (CamelCaseUtil__sget_instance)
# jsig CamelCaseUtil__m_getAsCamelCase_2__pSO__xString_StringMaker i64 i64 i64 -> i64
fn CamelCaseUtil__m_getAsCamelCase_2__pSO__xString_StringMaker (this p_string p_stringBuilder)
    returning i64
    let this = (jI this)
    let p_string = (jI p_string)
    let p_stringBuilder = (jI p_stringBuilder)
    local l_string : i64 = p_string
    local l_stringBuilder : i64 = p_stringBuilder
    local l_stringValidationUtil : i64 = (StringValidationUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_delete_2__hII (deref l_stringBuilder) 0:i64 (jm_length_0 (deref l_stringBuilder)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_list : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_tokenizer : i64 = (Tokenizer__new_1 (jgetf_UNDERSCORE (CamelCaseUtil__uget_commonSeps this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_getTokensFromString_2__hSO__xString_BasicArrayList (deref l_tokenizer) (deref l_string) (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_word : i64 = 0:i64
    local l_i : i64 = 0:i64
    local jfirst_N69269 : bool = true
    loop ()
        if (not (deref jfirst_N69269))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N69269 = false
        if (not (jt (jb ((deref l_i) < (deref l_size)))))
            break;
        l_word = (jm_get_1__hI (deref l_list) (deref l_i))
        if ((deref jexc) != 0:i64)
            break;
        l_word = (do (if (jt (jm_isEmpty_1__hS (deref l_stringValidationUtil) (deref l_word))) (deref l_word)) (else (jm_toString_0 (jm_append_1__hS (jm_appendchar_1__hS (StringMaker__new_0) (Character__s_toUpperCase_1__hC (jm_charAt_1__hI (deref l_word) 0:i64))) (jm_toLowerCase_0 (jm_substring_1__hI (deref l_word) 1:i64))))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuilder) (deref l_word))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuilder))

