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
# jpackage org.allbinary.animation
# jclass AnimationEventHandler extends BasicEventHandler
global AnimationEventHandler__sinit = 0:i64
global AnimationEventHandler__sv_CLASS_LOCK_OBJECT = 0:i64
# jsig AnimationEventHandler__sget_CLASS_LOCK_OBJECT -> i64
fn AnimationEventHandler__sget_CLASS_LOCK_OBJECT ()
    returning i64
    (AnimationEventHandler__clinit)
    return (deref AnimationEventHandler__sv_CLASS_LOCK_OBJECT)
# jsig AnimationEventHandler__sset_CLASS_LOCK_OBJECT i64 -> i64
fn AnimationEventHandler__sset_CLASS_LOCK_OBJECT (v)
    returning i64
    let v = (jI v)
    (AnimationEventHandler__clinit)
    AnimationEventHandler__sv_CLASS_LOCK_OBJECT = v
    return v
global AnimationEventHandler__sv_eventHandler = 0:i64
# jsig AnimationEventHandler__sget_eventHandler -> i64
fn AnimationEventHandler__sget_eventHandler ()
    returning i64
    (AnimationEventHandler__clinit)
    return (deref AnimationEventHandler__sv_eventHandler)
# jsig AnimationEventHandler__sset_eventHandler i64 -> i64
fn AnimationEventHandler__sset_eventHandler (v)
    returning i64
    let v = (jI v)
    (AnimationEventHandler__clinit)
    AnimationEventHandler__sv_eventHandler = v
    return v
# jsig AnimationEventHandler__clinit -> i64
fn AnimationEventHandler__clinit ()
    returning i64
    if ((deref AnimationEventHandler__sinit) != 0:i64)
        return 0:i64
    AnimationEventHandler__sinit = 1:i64
    (BasicEventHandler__clinit)
    AnimationEventHandler__sv_CLASS_LOCK_OBJECT = (SynchObject__new_0)
    AnimationEventHandler__sv_eventHandler = (AnimationEventHandler__new_0)
    return 0:i64
# jsig AnimationEventHandler__initFields i64 -> i64
fn AnimationEventHandler__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AnimationEventHandler__init_0 i64 -> i64
fn AnimationEventHandler__init_0 (this)
    returning i64
    let this = (jI this)
    (BasicEventHandler__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AnimationEventHandler__initFields this)
    return 0:i64
# jsig AnimationEventHandler__new_0 -> i64
fn AnimationEventHandler__new_0 ()
    returning i64
    (AnimationEventHandler__clinit)
    local this : i64 = (jnew (deref jcid_AnimationEventHandler) (deref jsize_AnimationEventHandler))
    (AnimationEventHandler__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AnimationEventHandler__s_getInstance_0 -> i64
fn AnimationEventHandler__s_getInstance_0 ()
    returning i64
    (AnimationEventHandler__clinit)
    return (AnimationEventHandler__sget_eventHandler)

