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
# jclass XYOscillateVelocityMovement extends BasicConstantVelocityMovement
# jfield XYOscillateVelocityMovement oscillateMin oscillateMax oscillate oscillatePositive
global XYOscillateVelocityMovement__sinit = 0:i64
# jsig XYOscillateVelocityMovement__clinit -> i64
fn XYOscillateVelocityMovement__clinit ()
    returning i64
    if ((deref XYOscillateVelocityMovement__sinit) != 0:i64)
        return 0:i64
    XYOscillateVelocityMovement__sinit = 1:i64
    (BasicConstantVelocityMovement__clinit)
    return 0:i64
# jsig XYOscillateVelocityMovement__initFields i64 -> i64
fn XYOscillateVelocityMovement__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig XYOscillateVelocityMovement__init_3 i64 i64 i64 i64 -> i64
fn XYOscillateVelocityMovement__init_3 (this p_speedBasicDecimal p_oscillateMin p_oscillateMax)
    returning i64
    let this = (jI this)
    let p_speedBasicDecimal = (jI p_speedBasicDecimal)
    let p_oscillateMin = (jI p_oscillateMin)
    let p_oscillateMax = (jI p_oscillateMax)
    local l_speedBasicDecimal : i64 = p_speedBasicDecimal
    local l_oscillateMin : i64 = p_oscillateMin
    local l_oscillateMax : i64 = p_oscillateMax
    (BasicConstantVelocityMovement__init_2 this (deref l_speedBasicDecimal) (VelocityProperties__new_2 (ji (jm_getUnscaled_0 (deref l_speedBasicDecimal))) (ji (jm_getUnscaled_0 (deref l_speedBasicDecimal)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (XYOscillateVelocityMovement__initFields this)
    (XYOscillateVelocityMovement__uset_oscillateMin this (deref l_oscillateMin))
    (XYOscillateVelocityMovement__uset_oscillateMax this (deref l_oscillateMax))
    return 0:i64
# jsig XYOscillateVelocityMovement__new_3 i64 i64 i64 -> i64
fn XYOscillateVelocityMovement__new_3 (p_speedBasicDecimal p_oscillateMin p_oscillateMax)
    returning i64
    let p_speedBasicDecimal = (jI p_speedBasicDecimal)
    let p_oscillateMin = (jI p_oscillateMin)
    let p_oscillateMax = (jI p_oscillateMax)
    (XYOscillateVelocityMovement__clinit)
    local this : i64 = (jnew (deref jcid_XYOscillateVelocityMovement) (deref jsize_XYOscillateVelocityMovement))
    (XYOscillateVelocityMovement__init_3 (deref this) p_speedBasicDecimal p_oscillateMin p_oscillateMax)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig XYOscillateVelocityMovement__m_process_1__pO__xAllBinaryGameLayer i64 i64 -> i64
fn XYOscillateVelocityMovement__m_process_1__pO__xAllBinaryGameLayer (this p_layer)
    returning i64
    let this = (jI this)
    let p_layer = (jI p_layer)
    local l_layer : i64 = p_layer
    (BasicConstantVelocityMovement__m_process_1__hO__xAllBinaryGameLayer this (deref l_layer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((XYOscillateVelocityMovement__uget_oscillate this) < (XYOscillateVelocityMovement__uget_oscillateMin this))))
        (XYOscillateVelocityMovement__uset_oscillatePositive this 1:i64)
        (jm_addint_1__hI (jm_getVelocityYBasicDecimalP_0 (jm_getVelocityProperties_0 this)) 3000:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((XYOscillateVelocityMovement__uget_oscillate this) > (XYOscillateVelocityMovement__uget_oscillateMax this))))
            (XYOscillateVelocityMovement__uset_oscillatePositive this 0:i64)
            (jm_subtractint_1__hI (jm_getVelocityYBasicDecimalP_0 (jm_getVelocityProperties_0 this)) 3000:i64)
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if (jt (XYOscillateVelocityMovement__uget_oscillatePositive this))
        (XYOscillateVelocityMovement__uset_oscillate this (ji ((XYOscillateVelocityMovement__uget_oscillate this) + 1:i64)))
        (jm_addint_1__hI (jm_getVelocityXBasicDecimalP_0 (jm_getVelocityProperties_0 this)) 5000:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (XYOscillateVelocityMovement__uset_oscillate this (ji ((XYOscillateVelocityMovement__uget_oscillate this) - 1:i64)))
        (jm_subtractint_1__hI (jm_getVelocityXBasicDecimalP_0 (jm_getVelocityProperties_0 this)) 5000:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

