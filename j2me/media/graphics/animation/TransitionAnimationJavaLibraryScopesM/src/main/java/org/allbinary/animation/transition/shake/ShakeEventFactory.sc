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
# jclass ShakeEventFactory extends Object
# jfield ShakeEventFactory MICRO SMALL MEDIUM LARGE
global ShakeEventFactory__sinit = 0:i64
global ShakeEventFactory__sv_instance = 0:i64
# jsig ShakeEventFactory__sget_instance -> i64
fn ShakeEventFactory__sget_instance ()
    returning i64
    (ShakeEventFactory__clinit)
    return (deref ShakeEventFactory__sv_instance)
# jsig ShakeEventFactory__sset_instance i64 -> i64
fn ShakeEventFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (ShakeEventFactory__clinit)
    ShakeEventFactory__sv_instance = v
    return v
# jsig ShakeEventFactory__clinit -> i64
fn ShakeEventFactory__clinit ()
    returning i64
    if ((deref ShakeEventFactory__sinit) != 0:i64)
        return 0:i64
    ShakeEventFactory__sinit = 1:i64
    (Object__clinit)
    ShakeEventFactory__sv_instance = (ShakeEventFactory__new_0)
    return 0:i64
# jsig ShakeEventFactory__initFields i64 -> i64
fn ShakeEventFactory__initFields (this)
    returning i64
    let this = (jI this)
    (ShakeEventFactory__uset_MICRO this (ShakeEvent__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShakeEventFactory__uset_SMALL this (ShakeEvent__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShakeEventFactory__uset_MEDIUM this (ShakeEvent__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ShakeEventFactory__uset_LARGE this (ShakeEvent__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ShakeEventFactory__init_0 i64 -> i64
fn ShakeEventFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ShakeEventFactory__initFields this)
# jsig ShakeEventFactory__new_0 -> i64
fn ShakeEventFactory__new_0 ()
    returning i64
    (ShakeEventFactory__clinit)
    local this : i64 = (jnew (deref jcid_ShakeEventFactory) (deref jsize_ShakeEventFactory))
    (ShakeEventFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ShakeEventFactory__s_getInstance_0 -> i64
fn ShakeEventFactory__s_getInstance_0 ()
    returning i64
    (ShakeEventFactory__clinit)
    return (ShakeEventFactory__sget_instance)
# jsig ShakeEventFactory__m_init_0 i64 -> i64
fn ShakeEventFactory__m_init_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

