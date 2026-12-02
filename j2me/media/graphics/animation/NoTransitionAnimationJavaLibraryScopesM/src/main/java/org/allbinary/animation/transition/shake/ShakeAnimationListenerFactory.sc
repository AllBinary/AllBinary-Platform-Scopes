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
# jpackage org.allbinary.animation.transition.shake
# jclass ShakeAnimationListenerFactory extends Object
global ShakeAnimationListenerFactory__sinit = 0:i64
# jsig ShakeAnimationListenerFactory__clinit -> i64
fn ShakeAnimationListenerFactory__clinit ()
    returning i64
    if ((deref ShakeAnimationListenerFactory__sinit) != 0:i64)
        return 0:i64
    ShakeAnimationListenerFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ShakeAnimationListenerFactory__initFields i64 -> i64
fn ShakeAnimationListenerFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ShakeAnimationListenerFactory__init_0 i64 -> i64
fn ShakeAnimationListenerFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ShakeAnimationListenerFactory__initFields this)
# jsig ShakeAnimationListenerFactory__new_0 -> i64
fn ShakeAnimationListenerFactory__new_0 ()
    returning i64
    (ShakeAnimationListenerFactory__clinit)
    local this : i64 = (jnew (deref jcid_ShakeAnimationListenerFactory) (deref jsize_ShakeAnimationListenerFactory))
    (ShakeAnimationListenerFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ShakeAnimationListenerFactory__s_getInstance_0 -> i64
fn ShakeAnimationListenerFactory__s_getInstance_0 ()
    returning i64
    (ShakeAnimationListenerFactory__clinit)
    return (NoShakeAnimationListener__new_0)

