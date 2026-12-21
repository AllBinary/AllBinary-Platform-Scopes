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
# jclass StringUtil extends Object
# jfield StringUtil INIT_STRING NULL_STRING EMPTY_STRING ONE_EMPTY_STRING_ARRAY ONE_EMPTY_STRING_ARRAY_OF_ARRAYS stringArray
global StringUtil__sinit = 0:i64
global StringUtil__sv_instance = 0:i64
# jsig StringUtil__sget_instance -> i64
fn StringUtil__sget_instance ()
    returning i64
    (StringUtil__clinit)
    return (deref StringUtil__sv_instance)
# jsig StringUtil__sset_instance i64 -> i64
fn StringUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (StringUtil__clinit)
    StringUtil__sv_instance = v
    return v
# jsig StringUtil__clinit -> i64
fn StringUtil__clinit ()
    returning i64
    if ((deref StringUtil__sinit) != 0:i64)
        return 0:i64
    StringUtil__sinit = 1:i64
    (Object__clinit)
    StringUtil__sv_instance = (StringUtil__new_0)
    return 0:i64
# jsig StringUtil__initFields i64 -> i64
fn StringUtil__initFields (this)
    returning i64
    let this = (jI this)
    (StringUtil__uset_INIT_STRING this (jr_newString1 (jr_str "")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StringUtil__uset_NULL_STRING this (jr_str "null"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StringUtil__uset_EMPTY_STRING this (jr_str ""))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StringUtil__uset_ONE_EMPTY_STRING_ARRAY this (do (let ja1 = (jr_newArray 1:i64)) (jr_aput ja1 0:i64 (StringUtil__uget_EMPTY_STRING this)) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StringUtil__uset_ONE_EMPTY_STRING_ARRAY_OF_ARRAYS this (jr_newArray2 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StringUtil__uset_stringArray this (jr_newArray 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StringUtil__s_getInstance_0 -> i64
fn StringUtil__s_getInstance_0 ()
    returning i64
    (StringUtil__clinit)
    return (StringUtil__sget_instance)
# jsig StringUtil__init_0 i64 -> i64
fn StringUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StringUtil__initFields this)
    return 0:i64
# jsig StringUtil__new_0 -> i64
fn StringUtil__new_0 ()
    returning i64
    (StringUtil__clinit)
    local this : i64 = (jnew (deref jcid_StringUtil) (deref jsize_StringUtil))
    (StringUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StringUtil__m_getNonNull_1__pS i64 i64 -> i64
fn StringUtil__m_getNonNull_1__pS (this p_string)
    returning i64
    let this = (jI this)
    let p_string = (jI p_string)
    local l_string : i64 = p_string
    return (deref l_string)
# jsig StringUtil__m_getArrayInstance_0 i64 -> i64
fn StringUtil__m_getArrayInstance_0 (this)
    returning i64
    let this = (jI this)
    return (StringUtil__uget_stringArray this)
# jsig StringUtil__m_count_2__pSC i64 i64 i64 -> i64
fn StringUtil__m_count_2__pSC (this p_string p_aChar)
    returning i64
    let this = (jI this)
    let p_string = (jI p_string)
    let p_aChar = (jI p_aChar)
    local l_string : i64 = p_string
    local l_aChar : i64 = p_aChar
    local l_count : i64 = 0:i64
    local l_size : i64 = (jm_length_0 (deref l_string))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N66891 : bool = true
    loop ()
        if (not (deref jfirst_N66891))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N66891 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        if (jt (jb ((jm_charAt_1__hI (deref l_string) (deref l_index)) == (deref l_aChar))))
            l_count = (ji ((deref l_count) + 1:i64))
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_count)
# jsig StringUtil__m_toString_1__pO__xAny i64 i64 -> i64
fn StringUtil__m_toString_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    if (jt (jb ((deref l_anyType) != 0:i64)))
        return (jm_toString_0 (deref l_anyType))
    else
        return (StringUtil__uget_NULL_STRING this)

