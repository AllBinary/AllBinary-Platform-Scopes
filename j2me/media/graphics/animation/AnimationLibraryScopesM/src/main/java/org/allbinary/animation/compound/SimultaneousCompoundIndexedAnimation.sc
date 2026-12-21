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
# jpackage org.allbinary.animation.compound
# jclass SimultaneousCompoundIndexedAnimation extends IndexedAnimation
# jfield SimultaneousCompoundIndexedAnimation animationInterfaceArray
global SimultaneousCompoundIndexedAnimation__sinit = 0:i64
# jsig SimultaneousCompoundIndexedAnimation__clinit -> i64
fn SimultaneousCompoundIndexedAnimation__clinit ()
    returning i64
    if ((deref SimultaneousCompoundIndexedAnimation__sinit) != 0:i64)
        return 0:i64
    SimultaneousCompoundIndexedAnimation__sinit = 1:i64
    (IndexedAnimation__clinit)
    return 0:i64
# jsig SimultaneousCompoundIndexedAnimation__initFields i64 -> i64
fn SimultaneousCompoundIndexedAnimation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SimultaneousCompoundIndexedAnimation__init_2 i64 i64 i64 -> i64
fn SimultaneousCompoundIndexedAnimation__init_2 (this p_animationInterfaceArray p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_animationInterfaceArray = (jI p_animationInterfaceArray)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_animationInterfaceArray : i64 = p_animationInterfaceArray
    local l_animationBehavior : i64 = p_animationBehavior
    (IndexedAnimation__init_1 this (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SimultaneousCompoundIndexedAnimation__initFields this)
    (SimultaneousCompoundIndexedAnimation__uset_animationInterfaceArray this (deref l_animationInterfaceArray))
    return 0:i64
# jsig SimultaneousCompoundIndexedAnimation__new_2 i64 i64 -> i64
fn SimultaneousCompoundIndexedAnimation__new_2 (p_animationInterfaceArray p_animationBehavior)
    returning i64
    let p_animationInterfaceArray = (jI p_animationInterfaceArray)
    let p_animationBehavior = (jI p_animationBehavior)
    (SimultaneousCompoundIndexedAnimation__clinit)
    local this : i64 = (jnew (deref jcid_SimultaneousCompoundIndexedAnimation) (deref jsize_SimultaneousCompoundIndexedAnimation))
    (SimultaneousCompoundIndexedAnimation__init_2 (deref this) p_animationInterfaceArray p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SimultaneousCompoundIndexedAnimation__m_setFrame_1__pI i64 i64 -> i64
fn SimultaneousCompoundIndexedAnimation__m_setFrame_1__pI (this p_frameIndex)
    returning i64
    let this = (jI this)
    let p_frameIndex = (jI p_frameIndex)
    local l_frameIndex : i64 = p_frameIndex
    local l_indexedAnimation : i64 = 0:i64
    local l_index : i64 = (jr_alen (SimultaneousCompoundIndexedAnimation__uget_animationInterfaceArray this))
    local jfirst_N68138 : bool = true
    loop ()
        jfirst_N68138 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        l_indexedAnimation = (jr_aget (SimultaneousCompoundIndexedAnimation__uget_animationInterfaceArray this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setFrame_1__hI (deref l_indexedAnimation) (deref l_frameIndex))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SimultaneousCompoundIndexedAnimation__m_getFrame_0 i64 -> i64
fn SimultaneousCompoundIndexedAnimation__m_getFrame_0 (this)
    returning i64
    let this = (jI this)
    local l_indexedAnimation : i64 = (jr_aget (SimultaneousCompoundIndexedAnimation__uget_animationInterfaceArray this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getFrame_0 (deref l_indexedAnimation))
# jsig SimultaneousCompoundIndexedAnimation__m_getSize_0 i64 -> i64
fn SimultaneousCompoundIndexedAnimation__m_getSize_0 (this)
    returning i64
    let this = (jI this)
    local l_indexedAnimation : i64 = (jr_aget (SimultaneousCompoundIndexedAnimation__uget_animationInterfaceArray this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getSize_0 (deref l_indexedAnimation))
# jsig SimultaneousCompoundIndexedAnimation__m_previousFrame_0 i64 -> i64
fn SimultaneousCompoundIndexedAnimation__m_previousFrame_0 (this)
    returning i64
    let this = (jI this)
    local l_indexedAnimation : i64 = 0:i64
    local l_index : i64 = (jr_alen (SimultaneousCompoundIndexedAnimation__uget_animationInterfaceArray this))
    local jfirst_N68625 : bool = true
    loop ()
        jfirst_N68625 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        l_indexedAnimation = (jr_aget (SimultaneousCompoundIndexedAnimation__uget_animationInterfaceArray this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_previousFrame_0 (deref l_indexedAnimation))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SimultaneousCompoundIndexedAnimation__m_setSequence_1__pA__xintA i64 i64 -> i64
fn SimultaneousCompoundIndexedAnimation__m_setSequence_1__pA__xintA (this p_sequence)
    returning i64
    let this = (jI this)
    let p_sequence = (jI p_sequence)
    local l_sequence : i64 = p_sequence
    return 0:i64
# jsig SimultaneousCompoundIndexedAnimation__m_getSequence_0 i64 -> i64
fn SimultaneousCompoundIndexedAnimation__m_getSequence_0 (this)
    returning i64
    let this = (jI this)
    return (PrimitiveIntUtil__s_getArrayInstance_0)
# jsig SimultaneousCompoundIndexedAnimation__m_nextFrame_0 i64 -> i64
fn SimultaneousCompoundIndexedAnimation__m_nextFrame_0 (this)
    returning i64
    let this = (jI this)
    local l_index : i64 = (jr_alen (SimultaneousCompoundIndexedAnimation__uget_animationInterfaceArray this))
    local jfirst_N68929 : bool = true
    loop ()
        jfirst_N68929 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        (jm_nextFrame_0 (jr_aget (SimultaneousCompoundIndexedAnimation__uget_animationInterfaceArray this) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SimultaneousCompoundIndexedAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn SimultaneousCompoundIndexedAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_size : i64 = (jr_alen (SimultaneousCompoundIndexedAnimation__uget_animationInterfaceArray this))
    local l_index : i64 = 0:i64
    local jfirst_N69127 : bool = true
    loop ()
        if (not (deref jfirst_N69127))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69127 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jm_paintXY_3__hOII__xGraphics_int_int (jr_aget (SimultaneousCompoundIndexedAnimation__uget_animationInterfaceArray this) (deref l_index)) (deref l_graphics) (deref l_x) (deref l_y))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SimultaneousCompoundIndexedAnimation__m_paintThreedXYZ_4__pOIII__xGraphics_int_int_int i64 i64 i64 i64 i64 -> i64
fn SimultaneousCompoundIndexedAnimation__m_paintThreedXYZ_4__pOIII__xGraphics_int_int_int (this p_graphics p_x p_y p_z)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_z : i64 = p_z
    local l_size : i64 = (jr_alen (SimultaneousCompoundIndexedAnimation__uget_animationInterfaceArray this))
    local l_index : i64 = 0:i64
    local jfirst_N69408 : bool = true
    loop ()
        if (not (deref jfirst_N69408))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69408 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jm_paintThreedXYZ_4__hOIII__xGraphics_int_int_int (jr_aget (SimultaneousCompoundIndexedAnimation__uget_animationInterfaceArray this) (deref l_index)) (deref l_graphics) (deref l_x) (deref l_y) (deref l_z))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SimultaneousCompoundIndexedAnimation__m_getAnimationInterfaceArray_0 i64 -> i64
fn SimultaneousCompoundIndexedAnimation__m_getAnimationInterfaceArray_0 (this)
    returning i64
    let this = (jI this)
    return (SimultaneousCompoundIndexedAnimation__uget_animationInterfaceArray this)
# jsig SimultaneousCompoundIndexedAnimation__m_setAnimationInterfaceArray_1__pA__xAnimationA i64 i64 -> i64
fn SimultaneousCompoundIndexedAnimation__m_setAnimationInterfaceArray_1__pA__xAnimationA (this p_animationInterfaceArray)
    returning i64
    let this = (jI this)
    let p_animationInterfaceArray = (jI p_animationInterfaceArray)
    local l_animationInterfaceArray : i64 = p_animationInterfaceArray
    (SimultaneousCompoundIndexedAnimation__uset_animationInterfaceArray this (deref l_animationInterfaceArray))
    return 0:i64

