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
# jpackage org.allbinary.direction
# jclass Direction extends Object
# jfield Direction name otherName value frameFactor
global Direction__sinit = 0:i64
global Direction__sv_directionArray = 0:i64
# jsig Direction__sget_directionArray -> i64
fn Direction__sget_directionArray ()
    returning i64
    (Direction__clinit)
    return (deref Direction__sv_directionArray)
# jsig Direction__sset_directionArray i64 -> i64
fn Direction__sset_directionArray (v)
    returning i64
    let v = (jI v)
    (Direction__clinit)
    Direction__sv_directionArray = v
    return v
# jsig Direction__clinit -> i64
fn Direction__clinit ()
    returning i64
    if ((deref Direction__sinit) != 0:i64)
        return 0:i64
    Direction__sinit = 1:i64
    (Object__clinit)
    Direction__sv_directionArray = (jr_newArray 13:i64)
    return 0:i64
# jsig Direction__initFields i64 -> i64
fn Direction__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Direction__init_4 i64 i64 i64 i64 i64 -> i64
fn Direction__init_4 (this p_name p_otherName p_value p_frameFactor)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_otherName = (jI p_otherName)
    let p_value = (jI p_value)
    let p_frameFactor = (jI p_frameFactor)
    local l_name : i64 = p_name
    local l_otherName : i64 = p_otherName
    local l_value : i64 = p_value
    local l_frameFactor : i64 = p_frameFactor
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Direction__initFields this)
    (Direction__uset_name this (deref l_name))
    (Direction__uset_otherName this (deref l_otherName))
    (Direction__uset_value this (deref l_value))
    (Direction__uset_frameFactor this (deref l_frameFactor))
    (jr_aset (Direction__sget_directionArray) (deref l_value) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Direction__new_4 i64 i64 i64 i64 -> i64
fn Direction__new_4 (p_name p_otherName p_value p_frameFactor)
    returning i64
    let p_name = (jI p_name)
    let p_otherName = (jI p_otherName)
    let p_value = (jI p_value)
    let p_frameFactor = (jI p_frameFactor)
    (Direction__clinit)
    local this : i64 = (jnew (deref jcid_Direction) (deref jsize_Direction))
    (Direction__init_4 (deref this) p_name p_otherName p_value p_frameFactor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Direction__s_getInstance_1__pI i64 -> i64
fn Direction__s_getInstance_1__pI (p_direction)
    returning i64
    let p_direction = (jI p_direction)
    (Direction__clinit)
    local l_direction : i64 = p_direction
    return (jr_aget (Direction__sget_directionArray) (deref l_direction))
# jsig Direction__m_getValue_0 i64 -> i64
fn Direction__m_getValue_0 (this)
    returning i64
    let this = (jI this)
    return (Direction__uget_value this)
# jsig Direction__m_getFrameFactor_0 i64 -> i64
fn Direction__m_getFrameFactor_0 (this)
    returning i64
    let this = (jI this)
    return (Direction__uget_frameFactor this)
# jsig Direction__m_getOtherName_0 i64 -> i64
fn Direction__m_getOtherName_0 (this)
    returning i64
    let this = (jI this)
    return (Direction__uget_otherName this)
# jsig Direction__m_getName_0 i64 -> i64
fn Direction__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (Direction__uget_name this)
# jsig Direction__m_toString_0 i64 -> i64
fn Direction__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Direction: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Or: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1 (deref l_stringBuffer) (jr_strOf (jm_getOtherName_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Value: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (Direction__uget_value this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

