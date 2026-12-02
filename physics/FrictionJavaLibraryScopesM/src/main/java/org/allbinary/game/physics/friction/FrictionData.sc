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
# jpackage org.allbinary.game.physics.friction
# jclass FrictionData extends Object
global FrictionData__sinit = 0:i64
global FrictionData__sv_FRICTION_DENOMINATOR = 0:i64
# jsig FrictionData__sget_FRICTION_DENOMINATOR -> i64
fn FrictionData__sget_FRICTION_DENOMINATOR ()
    returning i64
    (FrictionData__clinit)
    return (deref FrictionData__sv_FRICTION_DENOMINATOR)
# jsig FrictionData__sset_FRICTION_DENOMINATOR i64 -> i64
fn FrictionData__sset_FRICTION_DENOMINATOR (v)
    returning i64
    let v = (jI v)
    (FrictionData__clinit)
    FrictionData__sv_FRICTION_DENOMINATOR = v
    return v
# jsig FrictionData__clinit -> i64
fn FrictionData__clinit ()
    returning i64
    if ((deref FrictionData__sinit) != 0:i64)
        return 0:i64
    FrictionData__sinit = 1:i64
    (Object__clinit)
    FrictionData__sv_FRICTION_DENOMINATOR = 100:i64
    return 0:i64
# jsig FrictionData__initFields i64 -> i64
fn FrictionData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig FrictionData__init_0 i64 -> i64
fn FrictionData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FrictionData__initFields this)
    return 0:i64
# jsig FrictionData__new_0 -> i64
fn FrictionData__new_0 ()
    returning i64
    (FrictionData__clinit)
    local this : i64 = (jnew (deref jcid_FrictionData) (deref jsize_FrictionData))
    (FrictionData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FrictionData__s_getFrictionDenominator_0 -> i64
fn FrictionData__s_getFrictionDenominator_0 ()
    returning i64
    (FrictionData__clinit)
    return (FrictionData__sget_FRICTION_DENOMINATOR)

