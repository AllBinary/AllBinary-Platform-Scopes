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
# jpackage org.allbinary.game.physics
# jclass FrictionProperties extends Object
global FrictionProperties__sinit = 0:i64
# jsig FrictionProperties__clinit -> i64
fn FrictionProperties__clinit ()
    returning i64
    if ((deref FrictionProperties__sinit) != 0:i64)
        return 0:i64
    FrictionProperties__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig FrictionProperties__initFields i64 -> i64
fn FrictionProperties__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig FrictionProperties__init_0 i64 -> i64
fn FrictionProperties__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FrictionProperties__initFields this)
    return 0:i64
# jsig FrictionProperties__new_0 -> i64
fn FrictionProperties__new_0 ()
    returning i64
    (FrictionProperties__clinit)
    local this : i64 = (jnew (deref jcid_FrictionProperties) (deref jsize_FrictionProperties))
    (FrictionProperties__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FrictionProperties__m_friction_2__pOI__xVelocityProperties_int i64 i64 i64 -> i64
fn FrictionProperties__m_friction_2__pOI__xVelocityProperties_int (this p_velocityProperties p_nominator)
    returning i64
    let this = (jI this)
    let p_velocityProperties = (jI p_velocityProperties)
    let p_nominator = (jI p_nominator)
    local l_velocityProperties : i64 = p_velocityProperties
    local l_nominator : i64 = p_nominator
    (jm_reduce_3__hOII__xVelocityProperties_int_int (DragVelocityBehavior__sget_instance) (deref l_velocityProperties) (deref l_nominator) (FrictionData__s_getFrictionDenominator_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

