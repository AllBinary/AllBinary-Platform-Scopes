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
# jclass NoShakeAnimationListener extends ShakeAnimationListener
global NoShakeAnimationListener__sinit = 0:i64
global NoShakeAnimationListener__sv_NO_SHAKE_ANIMATION_LISTENER = 0:i64
# jsig NoShakeAnimationListener__sget_NO_SHAKE_ANIMATION_LISTENER -> i64
fn NoShakeAnimationListener__sget_NO_SHAKE_ANIMATION_LISTENER ()
    returning i64
    (NoShakeAnimationListener__clinit)
    return (deref NoShakeAnimationListener__sv_NO_SHAKE_ANIMATION_LISTENER)
# jsig NoShakeAnimationListener__sset_NO_SHAKE_ANIMATION_LISTENER i64 -> i64
fn NoShakeAnimationListener__sset_NO_SHAKE_ANIMATION_LISTENER (v)
    returning i64
    let v = (jI v)
    (NoShakeAnimationListener__clinit)
    NoShakeAnimationListener__sv_NO_SHAKE_ANIMATION_LISTENER = v
    return v
# jsig NoShakeAnimationListener__clinit -> i64
fn NoShakeAnimationListener__clinit ()
    returning i64
    if ((deref NoShakeAnimationListener__sinit) != 0:i64)
        return 0:i64
    NoShakeAnimationListener__sinit = 1:i64
    (ShakeAnimationListener__clinit)
    NoShakeAnimationListener__sv_NO_SHAKE_ANIMATION_LISTENER = (NoShakeAnimationListener__new_0)
    return 0:i64
# jsig NoShakeAnimationListener__initFields i64 -> i64
fn NoShakeAnimationListener__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NoShakeAnimationListener__init_0 i64 -> i64
fn NoShakeAnimationListener__init_0 (this)
    returning i64
    let this = (jI this)
    (ShakeAnimationListener__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NoShakeAnimationListener__initFields this)
# jsig NoShakeAnimationListener__new_0 -> i64
fn NoShakeAnimationListener__new_0 ()
    returning i64
    (NoShakeAnimationListener__clinit)
    local this : i64 = (jnew (deref jcid_NoShakeAnimationListener) (deref jsize_NoShakeAnimationListener))
    (NoShakeAnimationListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

