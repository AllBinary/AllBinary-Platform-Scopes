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
# jpackage org.allbinary.game.physics.acceleration
# jclass BasicAccelerationProperties extends Object
# jfield BasicAccelerationProperties forward reverse
global BasicAccelerationProperties__sinit = 0:i64
# jsig BasicAccelerationProperties__clinit -> i64
fn BasicAccelerationProperties__clinit ()
    returning i64
    if ((deref BasicAccelerationProperties__sinit) != 0:i64)
        return 0:i64
    BasicAccelerationProperties__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasicAccelerationProperties__initFields i64 -> i64
fn BasicAccelerationProperties__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicAccelerationProperties__init_2 i64 i64 i64 -> i64
fn BasicAccelerationProperties__init_2 (this p_forward p_reverse)
    returning i64
    let this = (jI this)
    let p_forward = (jI p_forward)
    let p_reverse = (jI p_reverse)
    local l_forward : i64 = p_forward
    local l_reverse : i64 = p_reverse
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicAccelerationProperties__initFields this)
    (jm_setForward_1__hI this (deref l_forward))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setReverse_1__hI this (deref l_reverse))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicAccelerationProperties__new_2 i64 i64 -> i64
fn BasicAccelerationProperties__new_2 (p_forward p_reverse)
    returning i64
    let p_forward = (jI p_forward)
    let p_reverse = (jI p_reverse)
    (BasicAccelerationProperties__clinit)
    local this : i64 = (jnew (deref jcid_BasicAccelerationProperties) (deref jsize_BasicAccelerationProperties))
    (BasicAccelerationProperties__init_2 (deref this) p_forward p_reverse)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicAccelerationProperties__m_setReverse_1__pI i64 i64 -> i64
fn BasicAccelerationProperties__m_setReverse_1__pI (this p_reverse)
    returning i64
    let this = (jI this)
    let p_reverse = (jI p_reverse)
    local l_reverse : i64 = p_reverse
    (BasicAccelerationProperties__uset_reverse this (deref l_reverse))
    return 0:i64
# jsig BasicAccelerationProperties__m_getReverse_0 i64 -> i64
fn BasicAccelerationProperties__m_getReverse_0 (this)
    returning i64
    let this = (jI this)
    return (BasicAccelerationProperties__uget_reverse this)
# jsig BasicAccelerationProperties__m_setForward_1__pI i64 i64 -> i64
fn BasicAccelerationProperties__m_setForward_1__pI (this p_forward)
    returning i64
    let this = (jI this)
    let p_forward = (jI p_forward)
    local l_forward : i64 = p_forward
    (BasicAccelerationProperties__uset_forward this (deref l_forward))
    return 0:i64
# jsig BasicAccelerationProperties__m_getForward_0 i64 -> i64
fn BasicAccelerationProperties__m_getForward_0 (this)
    returning i64
    let this = (jI this)
    return (BasicAccelerationProperties__uget_forward this)

