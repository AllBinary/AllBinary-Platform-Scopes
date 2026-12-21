#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jpackage org.allbinary.game.physics.velocity
# jclass VelocityBehaviorBase extends Object
global VelocityBehaviorBase__sinit = 0:i64
# jsig VelocityBehaviorBase__clinit -> i64
fn VelocityBehaviorBase__clinit ()
    returning i64
    if ((deref VelocityBehaviorBase__sinit) != 0:i64)
        return 0:i64
    VelocityBehaviorBase__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig VelocityBehaviorBase__initFields i64 -> i64
fn VelocityBehaviorBase__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig VelocityBehaviorBase__init_0 i64 -> i64
fn VelocityBehaviorBase__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (VelocityBehaviorBase__initFields this)
# jsig VelocityBehaviorBase__new_0 -> i64
fn VelocityBehaviorBase__new_0 ()
    returning i64
    (VelocityBehaviorBase__clinit)
    local this : i64 = (jnew (deref jcid_VelocityBehaviorBase) (deref jsize_VelocityBehaviorBase))
    (VelocityBehaviorBase__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig VelocityBehaviorBase__m_reduce_3__pOII__xBasicVelocityProperties_int_int i64 i64 i64 i64 -> i64
fn VelocityBehaviorBase__m_reduce_3__pOII__xBasicVelocityProperties_int_int (this p_velocityProperties p_nominator p_denominator)
    returning i64
    let this = (jI this)
    let p_velocityProperties = (jI p_velocityProperties)
    let p_nominator = (jI p_nominator)
    let p_denominator = (jI p_denominator)
    local l_velocityProperties : i64 = p_velocityProperties
    local l_nominator : i64 = p_nominator
    local l_denominator : i64 = p_denominator
    return 0:i64
# jsig VelocityBehaviorBase__m_reduceX_3__pOII__xBasicVelocityProperties_int_int i64 i64 i64 i64 -> i64
fn VelocityBehaviorBase__m_reduceX_3__pOII__xBasicVelocityProperties_int_int (this p_velocityProperties p_nominator p_denominator)
    returning i64
    let this = (jI this)
    let p_velocityProperties = (jI p_velocityProperties)
    let p_nominator = (jI p_nominator)
    let p_denominator = (jI p_denominator)
    local l_velocityProperties : i64 = p_velocityProperties
    local l_nominator : i64 = p_nominator
    local l_denominator : i64 = p_denominator
    return 0:i64
# jsig VelocityBehaviorBase__m_reduceY_3__pOII__xBasicVelocityProperties_int_int i64 i64 i64 i64 -> i64
fn VelocityBehaviorBase__m_reduceY_3__pOII__xBasicVelocityProperties_int_int (this p_velocityProperties p_nominator p_denominator)
    returning i64
    let this = (jI this)
    let p_velocityProperties = (jI p_velocityProperties)
    let p_nominator = (jI p_nominator)
    let p_denominator = (jI p_denominator)
    local l_velocityProperties : i64 = p_velocityProperties
    local l_nominator : i64 = p_nominator
    local l_denominator : i64 = p_denominator
    return 0:i64

