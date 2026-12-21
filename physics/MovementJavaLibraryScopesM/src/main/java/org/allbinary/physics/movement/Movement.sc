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
# jclass Movement extends Object implements MovementInterface
global Movement__sinit = 0:i64
# jsig Movement__clinit -> i64
fn Movement__clinit ()
    returning i64
    if ((deref Movement__sinit) != 0:i64)
        return 0:i64
    Movement__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Movement__initFields i64 -> i64
fn Movement__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Movement__init_0 i64 -> i64
fn Movement__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Movement__initFields this)
    return 0:i64
# jsig Movement__new_0 -> i64
fn Movement__new_0 ()
    returning i64
    (Movement__clinit)
    local this : i64 = (jnew (deref jcid_Movement) (deref jsize_Movement))
    (Movement__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Movement__m_init_3__pOII__xBasicDecimal_int_int i64 i64 i64 i64 -> i64
fn Movement__m_init_3__pOII__xBasicDecimal_int_int (this p_speedBasicDecimal p_angle p_otherAngle)
    returning i64
    let this = (jI this)
    let p_speedBasicDecimal = (jI p_speedBasicDecimal)
    let p_angle = (jI p_angle)
    let p_otherAngle = (jI p_otherAngle)
    local l_speedBasicDecimal : i64 = p_speedBasicDecimal
    local l_angle : i64 = p_angle
    local l_otherAngle : i64 = p_otherAngle
    return 0:i64
# jsig Movement__m_process_1__pO__xAllBinaryGameLayer i64 i64 -> i64
fn Movement__m_process_1__pO__xAllBinaryGameLayer (this p_layer)
    returning i64
    let this = (jI this)
    let p_layer = (jI p_layer)
    local l_layer : i64 = p_layer
    return 0:i64
# jsig Movement__m_stop_0 i64 -> i64
fn Movement__m_stop_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

