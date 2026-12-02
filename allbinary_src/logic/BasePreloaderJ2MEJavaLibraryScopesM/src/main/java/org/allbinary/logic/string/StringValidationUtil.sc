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
# jpackage org.allbinary.logic.string
# jclass StringValidationUtil extends Object
# jfield StringValidationUtil stringUtil tsUtil
global StringValidationUtil__sinit = 0:i64
global StringValidationUtil__sv_instance = 0:i64
# jsig StringValidationUtil__sget_instance -> i64
fn StringValidationUtil__sget_instance ()
    returning i64
    (StringValidationUtil__clinit)
    return (deref StringValidationUtil__sv_instance)
# jsig StringValidationUtil__sset_instance i64 -> i64
fn StringValidationUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (StringValidationUtil__clinit)
    StringValidationUtil__sv_instance = v
    return v
# jsig StringValidationUtil__clinit -> i64
fn StringValidationUtil__clinit ()
    returning i64
    if ((deref StringValidationUtil__sinit) != 0:i64)
        return 0:i64
    StringValidationUtil__sinit = 1:i64
    (Object__clinit)
    StringValidationUtil__sv_instance = (StringValidationUtil__new_0)
    return 0:i64
# jsig StringValidationUtil__initFields i64 -> i64
fn StringValidationUtil__initFields (this)
    returning i64
    let this = (jI this)
    (StringValidationUtil__uset_stringUtil this (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StringValidationUtil__uset_tsUtil this (TsUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StringValidationUtil__s_getInstance_0 -> i64
fn StringValidationUtil__s_getInstance_0 ()
    returning i64
    (StringValidationUtil__clinit)
    return (StringValidationUtil__sget_instance)
# jsig StringValidationUtil__init_0 i64 -> i64
fn StringValidationUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StringValidationUtil__initFields this)
    return 0:i64
# jsig StringValidationUtil__new_0 -> i64
fn StringValidationUtil__new_0 ()
    returning i64
    (StringValidationUtil__clinit)
    local this : i64 = (jnew (deref jcid_StringValidationUtil) (deref jsize_StringValidationUtil))
    (StringValidationUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StringValidationUtil__m_containsSpaces_1__pS i64 i64 -> i64
fn StringValidationUtil__m_containsSpaces_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    if (jt (jb ((String__m_indexOfChar_1 (deref l_value) 32:i64) >= 0:i64)))
        return 1:i64
    return 0:i64
# jsig StringValidationUtil__m_isNumber_1__pS i64 i64 -> i64
fn StringValidationUtil__m_isNumber_1__pS (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    local l_numberOfDecimalPoints : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N66526 : bool = true
    loop ()
        if (not (deref jfirst_N66526))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N66526 = false
        if (not (jt (jb ((deref l_index) < (jm_length_0 (deref l_value))))))
            break;
        local l_digit : i64 = (jm_charAt_1__hI (deref l_value) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jnot (jm_isNumberFromChar_1__hC this (deref l_digit)))) and (jt (jb ((deref l_digit) != 46:i64))))))
            return 0:i64
        if (jt (jb ((deref l_digit) == 46:i64)))
            l_numberOfDecimalPoints = (ji ((deref l_numberOfDecimalPoints) + 1:i64))
            if (jt (jb ((deref l_numberOfDecimalPoints) > 1:i64)))
                return 0:i64
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 1:i64
# jsig StringValidationUtil__m_isNumberFromChar_1__pC i64 i64 -> i64
fn StringValidationUtil__m_isNumberFromChar_1__pC (this p_digit)
    returning i64
    let this = (jI this)
    let p_digit = (jI p_digit)
    local l_digit : i64 = p_digit
    if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((deref l_digit) != 48:i64))) and (jt (jb ((deref l_digit) != 49:i64)))))) and (jt (jb ((deref l_digit) != 50:i64)))))) and (jt (jb ((deref l_digit) != 51:i64)))))) and (jt (jb ((deref l_digit) != 52:i64)))))) and (jt (jb ((deref l_digit) != 53:i64)))))) and (jt (jb ((deref l_digit) != 54:i64)))))) and (jt (jb ((deref l_digit) != 55:i64)))))) and (jt (jb ((deref l_digit) != 56:i64)))))) and (jt (jb ((deref l_digit) != 57:i64))))))
        return 0:i64
    return 1:i64
# jsig StringValidationUtil__m_isValidRequired_3__pSII i64 i64 i64 i64 -> i64
fn StringValidationUtil__m_isValidRequired_3__pSII (this p_value p_min p_max)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    let p_min = (jI p_min)
    let p_max = (jI p_max)
    local l_value : i64 = p_value
    local l_min : i64 = p_min
    local l_max : i64 = p_max
    if (jt (jb ((jt (jb ((jm_length_0 (deref l_value)) < (deref l_min)))) or (jt (jb ((jm_length_0 (deref l_value)) > (deref l_max)))))))
        return 0:i64
    return 1:i64
# jsig StringValidationUtil__m_isValidRequiredNumber_3__pSII i64 i64 i64 i64 -> i64
fn StringValidationUtil__m_isValidRequiredNumber_3__pSII (this p_value p_min p_max)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    let p_min = (jI p_min)
    let p_max = (jI p_max)
    local l_value : i64 = p_value
    local l_min : i64 = p_min
    local l_max : i64 = p_max
    if (jt (jb ((jt (jb ((jt (jm_isEmpty_1__hS this (deref l_value))) or (jt (jb ((jm_length_0 (deref l_value)) < (deref l_min))))))) or (jt (jb ((jm_length_0 (deref l_value)) > (deref l_max)))))))
        return 0:i64
    if (jt (jnot (jm_isNumber_1__hS this (deref l_value))))
        return 0:i64
    return 1:i64
# jsig StringValidationUtil__m_isValidNotRequired_3__pSII i64 i64 i64 i64 -> i64
fn StringValidationUtil__m_isValidNotRequired_3__pSII (this p_value p_min p_max)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    let p_min = (jI p_min)
    let p_max = (jI p_max)
    local l_value : i64 = p_value
    local l_min : i64 = p_min
    local l_max : i64 = p_max
    if (jt (jb ((jm_length_0 (deref l_value)) > 0:i64)))
        if (jt (jb ((jt (jb ((jm_length_0 (deref l_value)) < (deref l_min)))) or (jt (jb ((jm_length_0 (deref l_value)) > (deref l_max)))))))
            return 0:i64
        _;
    return 1:i64
# jsig StringValidationUtil__m_isValidNotRequiredNumber_3__pSII i64 i64 i64 i64 -> i64
fn StringValidationUtil__m_isValidNotRequiredNumber_3__pSII (this p_value p_min p_max)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    let p_min = (jI p_min)
    let p_max = (jI p_max)
    local l_value : i64 = p_value
    local l_min : i64 = p_min
    local l_max : i64 = p_max
    if (jt (jb ((jm_length_0 (deref l_value)) > 0:i64)))
        if (jt (jb ((jt (jb ((jt (jb ((jm_compareTo_2__hSS (StringValidationUtil__uget_tsUtil this) (deref l_value) (jgetf_NULL_STRING (StringValidationUtil__uget_stringUtil this))) == 0:i64))) or (jt (jb ((jm_length_0 (deref l_value)) < (deref l_min))))))) or (jt (jb ((jm_length_0 (deref l_value)) > (deref l_max)))))))
            return 0:i64
        if (jt (jnot (jm_isNumber_1__hS this (deref l_value))))
            return 0:i64
        _;
    return 1:i64
# jsig StringValidationUtil__m_isEmpty_1__pS i64 i64 -> i64
fn StringValidationUtil__m_isEmpty_1__pS (this p_string)
    returning i64
    let this = (jI this)
    let p_string = (jI p_string)
    local l_string : i64 = p_string
    if (jt (jb ((jt (jb ((jm_compareTo_2__hSS (StringValidationUtil__uget_tsUtil this) (deref l_string) (jgetf_NULL_STRING (StringValidationUtil__uget_stringUtil this))) != 0:i64))) and (jt (jb ((jm_compareTo_2__hSS (StringValidationUtil__uget_tsUtil this) (deref l_string) (jgetf_EMPTY_STRING (StringValidationUtil__uget_stringUtil this))) != 0:i64))))))
        return 0:i64
    else
        return 1:i64

