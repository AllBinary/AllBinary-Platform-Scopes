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
# jclass NoDragVelocityBehavior extends VelocityBehaviorBase
global NoDragVelocityBehavior__sinit = 0:i64
global NoDragVelocityBehavior__sv_instance = 0:i64
# jsig NoDragVelocityBehavior__sget_instance -> i64
fn NoDragVelocityBehavior__sget_instance ()
    returning i64
    (NoDragVelocityBehavior__clinit)
    return (deref NoDragVelocityBehavior__sv_instance)
# jsig NoDragVelocityBehavior__sset_instance i64 -> i64
fn NoDragVelocityBehavior__sset_instance (v)
    returning i64
    let v = (jI v)
    (NoDragVelocityBehavior__clinit)
    NoDragVelocityBehavior__sv_instance = v
    return v
# jsig NoDragVelocityBehavior__clinit -> i64
fn NoDragVelocityBehavior__clinit ()
    returning i64
    if ((deref NoDragVelocityBehavior__sinit) != 0:i64)
        return 0:i64
    NoDragVelocityBehavior__sinit = 1:i64
    (VelocityBehaviorBase__clinit)
    NoDragVelocityBehavior__sv_instance = (NoDragVelocityBehavior__new_0)
    return 0:i64
# jsig NoDragVelocityBehavior__initFields i64 -> i64
fn NoDragVelocityBehavior__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NoDragVelocityBehavior__init_0 i64 -> i64
fn NoDragVelocityBehavior__init_0 (this)
    returning i64
    let this = (jI this)
    (VelocityBehaviorBase__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NoDragVelocityBehavior__initFields this)
# jsig NoDragVelocityBehavior__new_0 -> i64
fn NoDragVelocityBehavior__new_0 ()
    returning i64
    (NoDragVelocityBehavior__clinit)
    local this : i64 = (jnew (deref jcid_NoDragVelocityBehavior) (deref jsize_NoDragVelocityBehavior))
    (NoDragVelocityBehavior__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

