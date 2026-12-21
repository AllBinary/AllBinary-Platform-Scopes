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
# jclass CancelTouchButtonInputFactory extends Object
# jfield CancelTouchButtonInputFactory cancelInputArray
global CancelTouchButtonInputFactory__sinit = 0:i64
global CancelTouchButtonInputFactory__sv_instance = 0:i64
# jsig CancelTouchButtonInputFactory__sget_instance -> i64
fn CancelTouchButtonInputFactory__sget_instance ()
    returning i64
    (CancelTouchButtonInputFactory__clinit)
    return (deref CancelTouchButtonInputFactory__sv_instance)
# jsig CancelTouchButtonInputFactory__sset_instance i64 -> i64
fn CancelTouchButtonInputFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (CancelTouchButtonInputFactory__clinit)
    CancelTouchButtonInputFactory__sv_instance = v
    return v
# jsig CancelTouchButtonInputFactory__clinit -> i64
fn CancelTouchButtonInputFactory__clinit ()
    returning i64
    if ((deref CancelTouchButtonInputFactory__sinit) != 0:i64)
        return 0:i64
    CancelTouchButtonInputFactory__sinit = 1:i64
    (Object__clinit)
    CancelTouchButtonInputFactory__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig CancelTouchButtonInputFactory__initFields i64 -> i64
fn CancelTouchButtonInputFactory__initFields (this)
    returning i64
    let this = (jI this)
    (CancelTouchButtonInputFactory__uset_cancelInputArray this (jr_newArray (jgetf_MAX (InputFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CancelTouchButtonInputFactory__s_getInstance_0 -> i64
fn CancelTouchButtonInputFactory__s_getInstance_0 ()
    returning i64
    (CancelTouchButtonInputFactory__clinit)
    if (jt (jb ((CancelTouchButtonInputFactory__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (CancelTouchButtonInputFactory__sset_instance (CancelTouchButtonInputFactory__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (CancelTouchButtonInputFactory__sget_instance)
# jsig CancelTouchButtonInputFactory__init_0 i64 -> i64
fn CancelTouchButtonInputFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CancelTouchButtonInputFactory__initFields this)
    local l_basicTouchInputFactory : i64 = (BasicTouchInputFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (ji ((jr_alen (CancelTouchButtonInputFactory__uget_cancelInputArray this)) - 1:i64))
    local jfirst_N67580 : bool = true
    loop ()
        if (not (deref jfirst_N67580))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N67580 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        (jr_aset (CancelTouchButtonInputFactory__uget_cancelInputArray this) (deref l_index) (jgetf_NONE (deref l_basicTouchInputFactory)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (CancelTouchButtonInputFactory__uget_cancelInputArray this) (jm_getSourceId_0 (jgetf_UP (deref l_basicTouchInputFactory))) (jgetf_DOWN (deref l_basicTouchInputFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (CancelTouchButtonInputFactory__uget_cancelInputArray this) (jm_getSourceId_0 (jgetf_DOWN (deref l_basicTouchInputFactory))) (jgetf_UP (deref l_basicTouchInputFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (CancelTouchButtonInputFactory__uget_cancelInputArray this) (jm_getSourceId_0 (jgetf_LEFT (deref l_basicTouchInputFactory))) (jgetf_RIGHT (deref l_basicTouchInputFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (CancelTouchButtonInputFactory__uget_cancelInputArray this) (jm_getSourceId_0 (jgetf_RIGHT (deref l_basicTouchInputFactory))) (jgetf_LEFT (deref l_basicTouchInputFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CancelTouchButtonInputFactory__new_0 -> i64
fn CancelTouchButtonInputFactory__new_0 ()
    returning i64
    (CancelTouchButtonInputFactory__clinit)
    local this : i64 = (jnew (deref jcid_CancelTouchButtonInputFactory) (deref jsize_CancelTouchButtonInputFactory))
    (CancelTouchButtonInputFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CancelTouchButtonInputFactory__m_getCancel_1__pO__xTouchButtonInput i64 i64 -> i64
fn CancelTouchButtonInputFactory__m_getCancel_1__pO__xTouchButtonInput (this p_touchButtonInput)
    returning i64
    let this = (jI this)
    let p_touchButtonInput = (jI p_touchButtonInput)
    local l_touchButtonInput : i64 = p_touchButtonInput
    return (jr_aget (CancelTouchButtonInputFactory__uget_cancelInputArray this) (jm_getSourceId_0 (deref l_touchButtonInput)))

