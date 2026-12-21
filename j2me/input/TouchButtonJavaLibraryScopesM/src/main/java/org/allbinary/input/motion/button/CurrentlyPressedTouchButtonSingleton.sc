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
# jpackage org.allbinary.input.motion.button
# jclass CurrentlyPressedTouchButtonSingleton extends Object
# jfield CurrentlyPressedTouchButtonSingleton list
global CurrentlyPressedTouchButtonSingleton__sinit = 0:i64
global CurrentlyPressedTouchButtonSingleton__sv_instance = 0:i64
# jsig CurrentlyPressedTouchButtonSingleton__sget_instance -> i64
fn CurrentlyPressedTouchButtonSingleton__sget_instance ()
    returning i64
    (CurrentlyPressedTouchButtonSingleton__clinit)
    return (deref CurrentlyPressedTouchButtonSingleton__sv_instance)
# jsig CurrentlyPressedTouchButtonSingleton__sset_instance i64 -> i64
fn CurrentlyPressedTouchButtonSingleton__sset_instance (v)
    returning i64
    let v = (jI v)
    (CurrentlyPressedTouchButtonSingleton__clinit)
    CurrentlyPressedTouchButtonSingleton__sv_instance = v
    return v
# jsig CurrentlyPressedTouchButtonSingleton__clinit -> i64
fn CurrentlyPressedTouchButtonSingleton__clinit ()
    returning i64
    if ((deref CurrentlyPressedTouchButtonSingleton__sinit) != 0:i64)
        return 0:i64
    CurrentlyPressedTouchButtonSingleton__sinit = 1:i64
    (Object__clinit)
    CurrentlyPressedTouchButtonSingleton__sv_instance = (CurrentlyPressedTouchButtonSingleton__new_0)
    return 0:i64
# jsig CurrentlyPressedTouchButtonSingleton__initFields i64 -> i64
fn CurrentlyPressedTouchButtonSingleton__initFields (this)
    returning i64
    let this = (jI this)
    (CurrentlyPressedTouchButtonSingleton__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CurrentlyPressedTouchButtonSingleton__s_getInstance_0 -> i64
fn CurrentlyPressedTouchButtonSingleton__s_getInstance_0 ()
    returning i64
    (CurrentlyPressedTouchButtonSingleton__clinit)
    return (CurrentlyPressedTouchButtonSingleton__sget_instance)
# jsig CurrentlyPressedTouchButtonSingleton__init_0 i64 -> i64
fn CurrentlyPressedTouchButtonSingleton__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CurrentlyPressedTouchButtonSingleton__initFields this)
    return 0:i64
# jsig CurrentlyPressedTouchButtonSingleton__new_0 -> i64
fn CurrentlyPressedTouchButtonSingleton__new_0 ()
    returning i64
    (CurrentlyPressedTouchButtonSingleton__clinit)
    local this : i64 = (jnew (deref jcid_CurrentlyPressedTouchButtonSingleton) (deref jsize_CurrentlyPressedTouchButtonSingleton))
    (CurrentlyPressedTouchButtonSingleton__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CurrentlyPressedTouchButtonSingleton__m_size_0 i64 -> i64
fn CurrentlyPressedTouchButtonSingleton__m_size_0 (this)
    returning i64
    let this = (jI this)
    return (jm_size_0 (CurrentlyPressedTouchButtonSingleton__uget_list this))
# jsig CurrentlyPressedTouchButtonSingleton__m_removeAt_1__pI i64 i64 -> i64
fn CurrentlyPressedTouchButtonSingleton__m_removeAt_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (jm_removeAt_1__hI (CurrentlyPressedTouchButtonSingleton__uget_list this) (deref l_index))
# jsig CurrentlyPressedTouchButtonSingleton__m_remove_1__pO__xTouchButtonInput i64 i64 -> i64
fn CurrentlyPressedTouchButtonSingleton__m_remove_1__pO__xTouchButtonInput (this p_touchButtonInput)
    returning i64
    let this = (jI this)
    let p_touchButtonInput = (jI p_touchButtonInput)
    local l_touchButtonInput : i64 = p_touchButtonInput
    return (jm_remove_1__hO__xTouchButtonInput (CurrentlyPressedTouchButtonSingleton__uget_list this) (deref l_touchButtonInput))
# jsig CurrentlyPressedTouchButtonSingleton__m_get_1__pI i64 i64 -> i64
fn CurrentlyPressedTouchButtonSingleton__m_get_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    return (jr_aget (jgetf_objectArray (CurrentlyPressedTouchButtonSingleton__uget_list this)) (deref l_index))
# jsig CurrentlyPressedTouchButtonSingleton__m_contains_1__pO__xTouchButtonInput i64 i64 -> i64
fn CurrentlyPressedTouchButtonSingleton__m_contains_1__pO__xTouchButtonInput (this p_touchButtonInput)
    returning i64
    let this = (jI this)
    let p_touchButtonInput = (jI p_touchButtonInput)
    local l_touchButtonInput : i64 = p_touchButtonInput
    return (jm_contains_1__hO__xTouchButtonInput (CurrentlyPressedTouchButtonSingleton__uget_list this) (deref l_touchButtonInput))
# jsig CurrentlyPressedTouchButtonSingleton__m_add_1__pO__xTouchButtonInput i64 i64 -> i64
fn CurrentlyPressedTouchButtonSingleton__m_add_1__pO__xTouchButtonInput (this p_touchButtonInput)
    returning i64
    let this = (jI this)
    let p_touchButtonInput = (jI p_touchButtonInput)
    local l_touchButtonInput : i64 = p_touchButtonInput
    (jm_add_1__hO__xTouchButtonInput (CurrentlyPressedTouchButtonSingleton__uget_list this) (deref l_touchButtonInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

