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
# jpackage org.allbinary.logic.java.bool
# jclass BooleanUtil extends Object
# jfield BooleanUtil tsUtil
global BooleanUtil__sinit = 0:i64
global BooleanUtil__sv_instance = 0:i64
# jsig BooleanUtil__sget_instance -> i64
fn BooleanUtil__sget_instance ()
    returning i64
    (BooleanUtil__clinit)
    return (deref BooleanUtil__sv_instance)
# jsig BooleanUtil__sset_instance i64 -> i64
fn BooleanUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (BooleanUtil__clinit)
    BooleanUtil__sv_instance = v
    return v
# jsig BooleanUtil__clinit -> i64
fn BooleanUtil__clinit ()
    returning i64
    if ((deref BooleanUtil__sinit) != 0:i64)
        return 0:i64
    BooleanUtil__sinit = 1:i64
    (Object__clinit)
    BooleanUtil__sv_instance = (BooleanUtil__new_0)
    return 0:i64
# jsig BooleanUtil__initFields i64 -> i64
fn BooleanUtil__initFields (this)
    returning i64
    let this = (jI this)
    (BooleanUtil__uset_tsUtil this (TsUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BooleanUtil__s_getInstance_0 -> i64
fn BooleanUtil__s_getInstance_0 ()
    returning i64
    (BooleanUtil__clinit)
    return (BooleanUtil__sget_instance)
# jsig BooleanUtil__init_0 i64 -> i64
fn BooleanUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BooleanUtil__initFields this)
    return 0:i64
# jsig BooleanUtil__new_0 -> i64
fn BooleanUtil__new_0 ()
    returning i64
    (BooleanUtil__clinit)
    local this : i64 = (jnew (deref jcid_BooleanUtil) (deref jsize_BooleanUtil))
    (BooleanUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BooleanUtil__m_getFromString_1__pS i64 i64 -> i64
fn BooleanUtil__m_getFromString_1__pS (this p_booleanString)
    returning i64
    let this = (jI this)
    let p_booleanString = (jI p_booleanString)
    local l_booleanString : i64 = p_booleanString
    local l_stringValidationUtil : i64 = (StringValidationUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_booleanFactory : i64 = (BooleanFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isEmpty_1__hS (deref l_stringValidationUtil) (deref l_booleanString)))
        return 0:i64
    local l_booleanStringLowerCase : i64 = (jm_toLowerCase_0 (deref l_booleanString))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_compareTo_2__hSS (BooleanUtil__uget_tsUtil this) (deref l_booleanStringLowerCase) (jgetf_TRUE_STRING (deref l_booleanFactory))) == 0:i64)))
        return 1:i64
    else
        if (jt (jb ((jm_compareTo_2__hSS (BooleanUtil__uget_tsUtil this) (deref l_booleanStringLowerCase) (jgetf_FALSE_STRING (deref l_booleanFactory))) == 0:i64)))
            return 0:i64
        else
            (jthrow (Exception__new_1 (jr_str "Invalid booleanString - Must be true or false")))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig BooleanUtil__m_isStringBoolean_1__pS i64 i64 -> i64
fn BooleanUtil__m_isStringBoolean_1__pS (this p_booleanString)
    returning i64
    let this = (jI this)
    let p_booleanString = (jI p_booleanString)
    local l_booleanString : i64 = p_booleanString
    local l_booleanFactory : i64 = (BooleanFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_booleanStringLowerCase : i64 = (jm_toLowerCase_0 (deref l_booleanString))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jm_compareTo_1__hS (deref l_booleanStringLowerCase) (jgetf_TRUE_STRING (deref l_booleanFactory))) == 0:i64))) or (jt (jb ((jm_compareTo_1__hS (deref l_booleanStringLowerCase) (jgetf_FALSE_STRING (deref l_booleanFactory))) == 0:i64))))))
        return 1:i64
    return 0:i64
# jsig BooleanUtil__m_toStringFromBooleanArray_1__pA__xbooleanA i64 i64 -> i64
fn BooleanUtil__m_toStringFromBooleanArray_1__pA__xbooleanA (this p_booleanArray)
    returning i64
    let this = (jI this)
    let p_booleanArray = (jI p_booleanArray)
    local l_booleanArray : i64 = p_booleanArray
    local l_stringMaker : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_booleanArray))
    local l_index : i64 = 0:i64
    local jfirst_N67537 : bool = true
    loop ()
        if (not (deref jfirst_N67537))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N67537 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jm_appendboolean_1__hZ (deref l_stringMaker) (jr_aget (deref l_booleanArray) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringMaker))

