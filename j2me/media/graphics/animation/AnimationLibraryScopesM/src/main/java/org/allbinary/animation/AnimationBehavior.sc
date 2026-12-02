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
# jpackage org.allbinary.animation
# jclass AnimationBehavior extends Object
global AnimationBehavior__sinit = 0:i64
global AnimationBehavior__sv_instance = 0:i64
# jsig AnimationBehavior__sget_instance -> i64
fn AnimationBehavior__sget_instance ()
    returning i64
    (AnimationBehavior__clinit)
    return (deref AnimationBehavior__sv_instance)
# jsig AnimationBehavior__sset_instance i64 -> i64
fn AnimationBehavior__sset_instance (v)
    returning i64
    let v = (jI v)
    (AnimationBehavior__clinit)
    AnimationBehavior__sv_instance = v
    return v
# jsig AnimationBehavior__clinit -> i64
fn AnimationBehavior__clinit ()
    returning i64
    if ((deref AnimationBehavior__sinit) != 0:i64)
        return 0:i64
    AnimationBehavior__sinit = 1:i64
    (Object__clinit)
    AnimationBehavior__sv_instance = (AnimationBehavior__new_0)
    return 0:i64
# jsig AnimationBehavior__initFields i64 -> i64
fn AnimationBehavior__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AnimationBehavior__init_0 i64 -> i64
fn AnimationBehavior__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AnimationBehavior__initFields this)
# jsig AnimationBehavior__new_0 -> i64
fn AnimationBehavior__new_0 ()
    returning i64
    (AnimationBehavior__clinit)
    local this : i64 = (jnew (deref jcid_AnimationBehavior) (deref jsize_AnimationBehavior))
    (AnimationBehavior__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AnimationBehavior__s_getInstance_0 -> i64
fn AnimationBehavior__s_getInstance_0 ()
    returning i64
    (AnimationBehavior__clinit)
    return (AnimationBehavior__sget_instance)
# jsig AnimationBehavior__m_reset_0 i64 -> i64
fn AnimationBehavior__m_reset_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

