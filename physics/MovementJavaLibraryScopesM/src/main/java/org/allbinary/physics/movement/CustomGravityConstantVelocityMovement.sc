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
# jpackage org.allbinary.physics.movement
# jclass CustomGravityConstantVelocityMovement extends BasicConstantVelocityMovement
# jfield CustomGravityConstantVelocityMovement customGravity gravityUtil
global CustomGravityConstantVelocityMovement__sinit = 0:i64
# jsig CustomGravityConstantVelocityMovement__clinit -> i64
fn CustomGravityConstantVelocityMovement__clinit ()
    returning i64
    if ((deref CustomGravityConstantVelocityMovement__sinit) != 0:i64)
        return 0:i64
    CustomGravityConstantVelocityMovement__sinit = 1:i64
    (BasicConstantVelocityMovement__clinit)
    return 0:i64
# jsig CustomGravityConstantVelocityMovement__initFields i64 -> i64
fn CustomGravityConstantVelocityMovement__initFields (this)
    returning i64
    let this = (jI this)
    (CustomGravityConstantVelocityMovement__uset_gravityUtil this (GravityUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CustomGravityConstantVelocityMovement__init_2 i64 i64 i64 -> i64
fn CustomGravityConstantVelocityMovement__init_2 (this p_speedBasicDecimal p_customGravity)
    returning i64
    let this = (jI this)
    let p_speedBasicDecimal = (jI p_speedBasicDecimal)
    let p_customGravity = (jI p_customGravity)
    local l_speedBasicDecimal : i64 = p_speedBasicDecimal
    local l_customGravity : i64 = p_customGravity
    (BasicConstantVelocityMovement__init_2 this (deref l_speedBasicDecimal) (VelocityProperties__new_2 (ji (jm_getUnscaled_0 (deref l_speedBasicDecimal))) (ji (jm_getUnscaled_0 (deref l_speedBasicDecimal)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomGravityConstantVelocityMovement__initFields this)
    (CustomGravityConstantVelocityMovement__uset_customGravity this (deref l_customGravity))
    return 0:i64
# jsig CustomGravityConstantVelocityMovement__new_2 i64 i64 -> i64
fn CustomGravityConstantVelocityMovement__new_2 (p_speedBasicDecimal p_customGravity)
    returning i64
    let p_speedBasicDecimal = (jI p_speedBasicDecimal)
    let p_customGravity = (jI p_customGravity)
    (CustomGravityConstantVelocityMovement__clinit)
    local this : i64 = (jnew (deref jcid_CustomGravityConstantVelocityMovement) (deref jsize_CustomGravityConstantVelocityMovement))
    (CustomGravityConstantVelocityMovement__init_2 (deref this) p_speedBasicDecimal p_customGravity)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CustomGravityConstantVelocityMovement__m_process_1__pO__xAllBinaryGameLayer i64 i64 -> i64
fn CustomGravityConstantVelocityMovement__m_process_1__pO__xAllBinaryGameLayer (this p_layer)
    returning i64
    let this = (jI this)
    let p_layer = (jI p_layer)
    local l_layer : i64 = p_layer
    (BasicConstantVelocityMovement__m_process_1__hO__xAllBinaryGameLayer this (deref l_layer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_process_2__hUI (CustomGravityConstantVelocityMovement__uget_gravityUtil this) (jm_getVelocityProperties_0 this) (CustomGravityConstantVelocityMovement__uget_customGravity this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_velocityProperties : i64 = (jm_getVelocityProperties_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_limitMaxYForwardVelocity_0 (deref l_velocityProperties))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

