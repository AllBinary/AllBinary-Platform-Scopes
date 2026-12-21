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
# jclass SimultaneousCompoundIndexAnimation extends IndexedAnimation
# jfield SimultaneousCompoundIndexAnimation animationInterfaceArray
global SimultaneousCompoundIndexAnimation__sinit = 0:i64
# jsig SimultaneousCompoundIndexAnimation__clinit -> i64
fn SimultaneousCompoundIndexAnimation__clinit ()
    returning i64
    if ((deref SimultaneousCompoundIndexAnimation__sinit) != 0:i64)
        return 0:i64
    SimultaneousCompoundIndexAnimation__sinit = 1:i64
    (IndexedAnimation__clinit)
    return 0:i64
# jsig SimultaneousCompoundIndexAnimation__initFields i64 -> i64
fn SimultaneousCompoundIndexAnimation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SimultaneousCompoundIndexAnimation__init_2 i64 i64 i64 -> i64
fn SimultaneousCompoundIndexAnimation__init_2 (this p_animationInterfaceArray p_animationBehavior)
    returning i64
    let this = (jI this)
    let p_animationInterfaceArray = (jI p_animationInterfaceArray)
    let p_animationBehavior = (jI p_animationBehavior)
    local l_animationInterfaceArray : i64 = p_animationInterfaceArray
    local l_animationBehavior : i64 = p_animationBehavior
    (IndexedAnimation__init_1 this (deref l_animationBehavior))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SimultaneousCompoundIndexAnimation__initFields this)
    (SimultaneousCompoundIndexAnimation__uset_animationInterfaceArray this (deref l_animationInterfaceArray))
    return 0:i64
# jsig SimultaneousCompoundIndexAnimation__new_2 i64 i64 -> i64
fn SimultaneousCompoundIndexAnimation__new_2 (p_animationInterfaceArray p_animationBehavior)
    returning i64
    let p_animationInterfaceArray = (jI p_animationInterfaceArray)
    let p_animationBehavior = (jI p_animationBehavior)
    (SimultaneousCompoundIndexAnimation__clinit)
    local this : i64 = (jnew (deref jcid_SimultaneousCompoundIndexAnimation) (deref jsize_SimultaneousCompoundIndexAnimation))
    (SimultaneousCompoundIndexAnimation__init_2 (deref this) p_animationInterfaceArray p_animationBehavior)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SimultaneousCompoundIndexAnimation__m_setFrame_1__pI i64 i64 -> i64
fn SimultaneousCompoundIndexAnimation__m_setFrame_1__pI (this p_frameIndex)
    returning i64
    let this = (jI this)
    let p_frameIndex = (jI p_frameIndex)
    local l_frameIndex : i64 = p_frameIndex
    local l_index : i64 = (jr_alen (SimultaneousCompoundIndexAnimation__uget_animationInterfaceArray this))
    local jfirst_N68148 : bool = true
    loop ()
        jfirst_N68148 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        (jm_setFrame_1__hI (jr_aget (SimultaneousCompoundIndexAnimation__uget_animationInterfaceArray this) (deref l_index)) (deref l_frameIndex))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SimultaneousCompoundIndexAnimation__m_getFrame_0 i64 -> i64
fn SimultaneousCompoundIndexAnimation__m_getFrame_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getFrame_0 (jr_aget (SimultaneousCompoundIndexAnimation__uget_animationInterfaceArray this) 0:i64))
# jsig SimultaneousCompoundIndexAnimation__m_getAnimationSize_0 i64 -> i64
fn SimultaneousCompoundIndexAnimation__m_getAnimationSize_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getAnimationSize_0 (jr_aget (SimultaneousCompoundIndexAnimation__uget_animationInterfaceArray this) 0:i64))
# jsig SimultaneousCompoundIndexAnimation__m_getSize_0 i64 -> i64
fn SimultaneousCompoundIndexAnimation__m_getSize_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getSize_0 (jr_aget (SimultaneousCompoundIndexAnimation__uget_animationInterfaceArray this) 0:i64))
# jsig SimultaneousCompoundIndexAnimation__m_previousFrame_0 i64 -> i64
fn SimultaneousCompoundIndexAnimation__m_previousFrame_0 (this)
    returning i64
    let this = (jI this)
    local l_index : i64 = (jr_alen (SimultaneousCompoundIndexAnimation__uget_animationInterfaceArray this))
    local jfirst_N68542 : bool = true
    loop ()
        jfirst_N68542 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        (jm_previousFrame_0 (jr_aget (SimultaneousCompoundIndexAnimation__uget_animationInterfaceArray this) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SimultaneousCompoundIndexAnimation__m_nextFrame_0 i64 -> i64
fn SimultaneousCompoundIndexAnimation__m_nextFrame_0 (this)
    returning i64
    let this = (jI this)
    local l_index : i64 = (jr_alen (SimultaneousCompoundIndexAnimation__uget_animationInterfaceArray this))
    local jfirst_N68687 : bool = true
    loop ()
        jfirst_N68687 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        (jm_nextFrame_0 (jr_aget (SimultaneousCompoundIndexAnimation__uget_animationInterfaceArray this) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SimultaneousCompoundIndexAnimation__m_setSequence_1__pA__xintA i64 i64 -> i64
fn SimultaneousCompoundIndexAnimation__m_setSequence_1__pA__xintA (this p_sequence)
    returning i64
    let this = (jI this)
    let p_sequence = (jI p_sequence)
    local l_sequence : i64 = p_sequence
    return 0:i64
# jsig SimultaneousCompoundIndexAnimation__m_getSequence_0 i64 -> i64
fn SimultaneousCompoundIndexAnimation__m_getSequence_0 (this)
    returning i64
    let this = (jI this)
    return (PrimitiveIntUtil__s_getArrayInstance_0)
# jsig SimultaneousCompoundIndexAnimation__m_paintXY_3__pOII__xGraphics_int_int i64 i64 i64 i64 -> i64
fn SimultaneousCompoundIndexAnimation__m_paintXY_3__pOII__xGraphics_int_int (this p_graphics p_x p_y)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_graphics : i64 = p_graphics
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_index : i64 = (jr_alen (SimultaneousCompoundIndexAnimation__uget_animationInterfaceArray this))
    local jfirst_N68965 : bool = true
    loop ()
        jfirst_N68965 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        (jm_paintXY_3__hOII__xGraphics_int_int (jr_aget (SimultaneousCompoundIndexAnimation__uget_animationInterfaceArray this) (deref l_index)) (deref l_graphics) (deref l_x) (deref l_y))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SimultaneousCompoundIndexAnimation__m_paintThreedXYZ_4__pOIII__xGraphics_int_int_int i64 i64 i64 i64 i64 -> i64
fn SimultaneousCompoundIndexAnimation__m_paintThreedXYZ_4__pOIII__xGraphics_int_int_int (this p_graphics p_x p_y p_z)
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
    local l_index : i64 = (jr_alen (SimultaneousCompoundIndexAnimation__uget_animationInterfaceArray this))
    local jfirst_N69204 : bool = true
    loop ()
        jfirst_N69204 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        (jm_paintThreedXYZ_4__hOIII__xGraphics_int_int_int (jr_aget (SimultaneousCompoundIndexAnimation__uget_animationInterfaceArray this) (deref l_index)) (deref l_graphics) (deref l_x) (deref l_y) (deref l_z))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SimultaneousCompoundIndexAnimation__m_set_1__pO__xGL i64 i64 -> i64
fn SimultaneousCompoundIndexAnimation__m_set_1__pO__xGL (this p_gl)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    local l_gl : i64 = p_gl
    local l_index : i64 = (jr_alen (SimultaneousCompoundIndexAnimation__uget_animationInterfaceArray this))
    local jfirst_N69471 : bool = true
    loop ()
        jfirst_N69471 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        (jm_set_1__hO__xGL (jr_aget (SimultaneousCompoundIndexAnimation__uget_animationInterfaceArray this) (deref l_index)) (deref l_gl))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SimultaneousCompoundIndexAnimation__m_getAnimationInterfaceArray_0 i64 -> i64
fn SimultaneousCompoundIndexAnimation__m_getAnimationInterfaceArray_0 (this)
    returning i64
    let this = (jI this)
    return (SimultaneousCompoundIndexAnimation__uget_animationInterfaceArray this)
# jsig SimultaneousCompoundIndexAnimation__m_setAnimationInterfaceArray_1__pA__xIndexedAnimationA i64 i64 -> i64
fn SimultaneousCompoundIndexAnimation__m_setAnimationInterfaceArray_1__pA__xIndexedAnimationA (this p_animationInterfaceArray)
    returning i64
    let this = (jI this)
    let p_animationInterfaceArray = (jI p_animationInterfaceArray)
    local l_animationInterfaceArray : i64 = p_animationInterfaceArray
    (SimultaneousCompoundIndexAnimation__uset_animationInterfaceArray this (deref l_animationInterfaceArray))
    return 0:i64

