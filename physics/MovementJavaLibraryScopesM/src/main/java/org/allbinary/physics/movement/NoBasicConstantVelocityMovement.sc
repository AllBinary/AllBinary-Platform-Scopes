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
# jclass NoBasicConstantVelocityMovement extends BasicConstantVelocityMovement
global NoBasicConstantVelocityMovement__sinit = 0:i64
# jsig NoBasicConstantVelocityMovement__clinit -> i64
fn NoBasicConstantVelocityMovement__clinit ()
    returning i64
    if ((deref NoBasicConstantVelocityMovement__sinit) != 0:i64)
        return 0:i64
    NoBasicConstantVelocityMovement__sinit = 1:i64
    (BasicConstantVelocityMovement__clinit)
    return 0:i64
# jsig NoBasicConstantVelocityMovement__initFields i64 -> i64
fn NoBasicConstantVelocityMovement__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NoBasicConstantVelocityMovement__init_0 i64 -> i64
fn NoBasicConstantVelocityMovement__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicConstantVelocityMovement__init_2 this (BasicDecimal__sget_ZERO_BIGDECIMAL) (BasicVelocityProperties__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NoBasicConstantVelocityMovement__initFields this)
    return 0:i64
# jsig NoBasicConstantVelocityMovement__new_0 -> i64
fn NoBasicConstantVelocityMovement__new_0 ()
    returning i64
    (NoBasicConstantVelocityMovement__clinit)
    local this : i64 = (jnew (deref jcid_NoBasicConstantVelocityMovement) (deref jsize_NoBasicConstantVelocityMovement))
    (NoBasicConstantVelocityMovement__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NoBasicConstantVelocityMovement__m_process_1__pO__xAllBinaryGameLayer i64 i64 -> i64
fn NoBasicConstantVelocityMovement__m_process_1__pO__xAllBinaryGameLayer (this p_layer)
    returning i64
    let this = (jI this)
    let p_layer = (jI p_layer)
    local l_layer : i64 = p_layer
    return 0:i64

