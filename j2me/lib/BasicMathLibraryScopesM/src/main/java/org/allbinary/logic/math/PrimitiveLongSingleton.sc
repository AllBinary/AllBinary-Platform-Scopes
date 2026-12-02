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
# jpackage org.allbinary.logic.math
# jclass PrimitiveLongSingleton extends Object
# jfield PrimitiveLongSingleton UNK NUMBER_ARRAY NUMBER_CHAR_ARRAY NUMBER_CHAR_ARRAYS ZERO
global PrimitiveLongSingleton__sinit = 0:i64
global PrimitiveLongSingleton__sv_instance = 0:i64
# jsig PrimitiveLongSingleton__sget_instance -> i64
fn PrimitiveLongSingleton__sget_instance ()
    returning i64
    (PrimitiveLongSingleton__clinit)
    return (deref PrimitiveLongSingleton__sv_instance)
# jsig PrimitiveLongSingleton__sset_instance i64 -> i64
fn PrimitiveLongSingleton__sset_instance (v)
    returning i64
    let v = (jI v)
    (PrimitiveLongSingleton__clinit)
    PrimitiveLongSingleton__sv_instance = v
    return v
# jsig PrimitiveLongSingleton__clinit -> i64
fn PrimitiveLongSingleton__clinit ()
    returning i64
    if ((deref PrimitiveLongSingleton__sinit) != 0:i64)
        return 0:i64
    PrimitiveLongSingleton__sinit = 1:i64
    (Object__clinit)
    PrimitiveLongSingleton__sv_instance = (PrimitiveLongSingleton__new_0)
    return 0:i64
# jsig PrimitiveLongSingleton__initFields i64 -> i64
fn PrimitiveLongSingleton__initFields (this)
    returning i64
    let this = (jI this)
    (PrimitiveLongSingleton__uset_UNK this (do (let ja1 = (jr_newArray 3:i64)) (jr_aput ja1 0:i64 85:i64) (jr_aput ja1 1:i64 110:i64) (jr_aput ja1 2:i64 107:i64) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PrimitiveLongSingleton__uset_NUMBER_ARRAY this (do (let ja2 = (jr_newArray 10:i64)) (jr_aput ja2 0:i64 0:i64) (jr_aput ja2 1:i64 1:i64) (jr_aput ja2 2:i64 2:i64) (jr_aput ja2 3:i64 3:i64) (jr_aput ja2 4:i64 4:i64) (jr_aput ja2 5:i64 5:i64) (jr_aput ja2 6:i64 6:i64) (jr_aput ja2 7:i64 7:i64) (jr_aput ja2 8:i64 8:i64) (jr_aput ja2 9:i64 9:i64) ja2))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PrimitiveLongSingleton__uset_NUMBER_CHAR_ARRAY this (do (let ja3 = (jr_newArray 10:i64)) (jr_aput ja3 0:i64 48:i64) (jr_aput ja3 1:i64 49:i64) (jr_aput ja3 2:i64 50:i64) (jr_aput ja3 3:i64 51:i64) (jr_aput ja3 4:i64 52:i64) (jr_aput ja3 5:i64 53:i64) (jr_aput ja3 6:i64 54:i64) (jr_aput ja3 7:i64 55:i64) (jr_aput ja3 8:i64 56:i64) (jr_aput ja3 9:i64 57:i64) ja3))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PrimitiveLongSingleton__uset_NUMBER_CHAR_ARRAYS this (do (let ja14 = (jr_newArray 10:i64)) (jr_aput ja14 0:i64 (do (let ja4 = (jr_newArray 1:i64)) (jr_aput ja4 0:i64 48:i64) ja4)) (jr_aput ja14 1:i64 (do (let ja5 = (jr_newArray 1:i64)) (jr_aput ja5 0:i64 49:i64) ja5)) (jr_aput ja14 2:i64 (do (let ja6 = (jr_newArray 1:i64)) (jr_aput ja6 0:i64 50:i64) ja6)) (jr_aput ja14 3:i64 (do (let ja7 = (jr_newArray 1:i64)) (jr_aput ja7 0:i64 51:i64) ja7)) (jr_aput ja14 4:i64 (do (let ja8 = (jr_newArray 1:i64)) (jr_aput ja8 0:i64 52:i64) ja8)) (jr_aput ja14 5:i64 (do (let ja9 = (jr_newArray 1:i64)) (jr_aput ja9 0:i64 53:i64) ja9)) (jr_aput ja14 6:i64 (do (let ja10 = (jr_newArray 1:i64)) (jr_aput ja10 0:i64 54:i64) ja10)) (jr_aput ja14 7:i64 (do (let ja11 = (jr_newArray 1:i64)) (jr_aput ja11 0:i64 55:i64) ja11)) (jr_aput ja14 8:i64 (do (let ja12 = (jr_newArray 1:i64)) (jr_aput ja12 0:i64 56:i64) ja12)) (jr_aput ja14 9:i64 (do (let ja13 = (jr_newArray 1:i64)) (jr_aput ja13 0:i64 57:i64) ja13)) ja14))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PrimitiveLongSingleton__uset_ZERO this (do (let ja15 = (jr_newArray 1:i64)) (jr_aput ja15 0:i64 (jr_aget (PrimitiveLongSingleton__uget_NUMBER_CHAR_ARRAY this) 0:i64)) ja15))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PrimitiveLongSingleton__init_0 i64 -> i64
fn PrimitiveLongSingleton__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PrimitiveLongSingleton__initFields this)
# jsig PrimitiveLongSingleton__new_0 -> i64
fn PrimitiveLongSingleton__new_0 ()
    returning i64
    (PrimitiveLongSingleton__clinit)
    local this : i64 = (jnew (deref jcid_PrimitiveLongSingleton) (deref jsize_PrimitiveLongSingleton))
    (PrimitiveLongSingleton__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PrimitiveLongSingleton__s_getInstance_0 -> i64
fn PrimitiveLongSingleton__s_getInstance_0 ()
    returning i64
    (PrimitiveLongSingleton__clinit)
    return (PrimitiveLongSingleton__sget_instance)
# jsig PrimitiveLongSingleton__m_getNumberFromChar_1__pC i64 i64 -> i64
fn PrimitiveLongSingleton__m_getNumberFromChar_1__pC (this p_numberAsChar)
    returning i64
    let this = (jI this)
    let p_numberAsChar = (jI p_numberAsChar)
    local l_numberAsChar : i64 = p_numberAsChar
    local l_size : i64 = (jr_alen (PrimitiveLongSingleton__uget_NUMBER_CHAR_ARRAY this))
    local l_index : i64 = 0:i64
    local jfirst_N66717 : bool = true
    loop ()
        if (not (deref jfirst_N66717))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N66717 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        if (jt (jb ((jr_aget (PrimitiveLongSingleton__uget_NUMBER_CHAR_ARRAY this) (deref l_index)) == (deref l_numberAsChar))))
            return (jr_aget (PrimitiveLongSingleton__uget_NUMBER_ARRAY this) (deref l_index))
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jthrow (Exception__new_1 (jm_toString_0 (jm_appendchar_1__hC (jm_append_1__hS (StringMaker__new_0) (jr_str "numberAsChar was not in array: ")) (deref l_numberAsChar)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

