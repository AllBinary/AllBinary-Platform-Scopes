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
# jclass AnimationBehaviorFactory extends Object
global AnimationBehaviorFactory__sinit = 0:i64
global AnimationBehaviorFactory__sv_instance = 0:i64
# jsig AnimationBehaviorFactory__sget_instance -> i64
fn AnimationBehaviorFactory__sget_instance ()
    returning i64
    (AnimationBehaviorFactory__clinit)
    return (deref AnimationBehaviorFactory__sv_instance)
# jsig AnimationBehaviorFactory__sset_instance i64 -> i64
fn AnimationBehaviorFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (AnimationBehaviorFactory__clinit)
    AnimationBehaviorFactory__sv_instance = v
    return v
# jsig AnimationBehaviorFactory__clinit -> i64
fn AnimationBehaviorFactory__clinit ()
    returning i64
    if ((deref AnimationBehaviorFactory__sinit) != 0:i64)
        return 0:i64
    AnimationBehaviorFactory__sinit = 1:i64
    (Object__clinit)
    AnimationBehaviorFactory__sv_instance = (AnimationBehaviorFactory__new_0)
    return 0:i64
# jsig AnimationBehaviorFactory__initFields i64 -> i64
fn AnimationBehaviorFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AnimationBehaviorFactory__init_0 i64 -> i64
fn AnimationBehaviorFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AnimationBehaviorFactory__initFields this)
# jsig AnimationBehaviorFactory__new_0 -> i64
fn AnimationBehaviorFactory__new_0 ()
    returning i64
    (AnimationBehaviorFactory__clinit)
    local this : i64 = (jnew (deref jcid_AnimationBehaviorFactory) (deref jsize_AnimationBehaviorFactory))
    (AnimationBehaviorFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AnimationBehaviorFactory__s_getInstance_0 -> i64
fn AnimationBehaviorFactory__s_getInstance_0 ()
    returning i64
    (AnimationBehaviorFactory__clinit)
    return (AnimationBehaviorFactory__sget_instance)
# jsig AnimationBehaviorFactory__m_getOrCreateInstance_0 i64 -> i64
fn AnimationBehaviorFactory__m_getOrCreateInstance_0 (this)
    returning i64
    let this = (jI this)
    return (AnimationBehavior__s_getInstance_0)

