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
# jclass ShakeAnimationListener extends Object
global ShakeAnimationListener__sinit = 0:i64
# jsig ShakeAnimationListener__clinit -> i64
fn ShakeAnimationListener__clinit ()
    returning i64
    if ((deref ShakeAnimationListener__sinit) != 0:i64)
        return 0:i64
    ShakeAnimationListener__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ShakeAnimationListener__initFields i64 -> i64
fn ShakeAnimationListener__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ShakeAnimationListener__init_0 i64 -> i64
fn ShakeAnimationListener__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ShakeAnimationListener__initFields this)
# jsig ShakeAnimationListener__new_0 -> i64
fn ShakeAnimationListener__new_0 ()
    returning i64
    (ShakeAnimationListener__clinit)
    local this : i64 = (jnew (deref jcid_ShakeAnimationListener) (deref jsize_ShakeAnimationListener))
    (ShakeAnimationListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ShakeAnimationListener__m_onSmallShakeEvent_0 i64 -> i64
fn ShakeAnimationListener__m_onSmallShakeEvent_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ShakeAnimationListener__m_onMediumShakeEvent_0 i64 -> i64
fn ShakeAnimationListener__m_onMediumShakeEvent_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ShakeAnimationListener__m_onLargeShakeEvent_0 i64 -> i64
fn ShakeAnimationListener__m_onLargeShakeEvent_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ShakeAnimationListener__m_onShakeEvent_1__pO__xShakeEvent i64 i64 -> i64
fn ShakeAnimationListener__m_onShakeEvent_1__pO__xShakeEvent (this p_shakeEvent)
    returning i64
    let this = (jI this)
    let p_shakeEvent = (jI p_shakeEvent)
    local l_shakeEvent : i64 = p_shakeEvent
    return 0:i64
# jsig ShakeAnimationListener__m_getType_0 i64 -> i64
fn ShakeAnimationListener__m_getType_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

