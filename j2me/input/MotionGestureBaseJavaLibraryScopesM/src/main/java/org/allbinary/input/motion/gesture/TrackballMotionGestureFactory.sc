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
# jpackage org.allbinary.input.motion.gesture
# jclass TrackballMotionGestureFactory extends Object
# jfield TrackballMotionGestureFactory LEFT RIGHT UP DOWN
global TrackballMotionGestureFactory__sinit = 0:i64
global TrackballMotionGestureFactory__sv_instance = 0:i64
# jsig TrackballMotionGestureFactory__sget_instance -> i64
fn TrackballMotionGestureFactory__sget_instance ()
    returning i64
    (TrackballMotionGestureFactory__clinit)
    return (deref TrackballMotionGestureFactory__sv_instance)
# jsig TrackballMotionGestureFactory__sset_instance i64 -> i64
fn TrackballMotionGestureFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (TrackballMotionGestureFactory__clinit)
    TrackballMotionGestureFactory__sv_instance = v
    return v
# jsig TrackballMotionGestureFactory__clinit -> i64
fn TrackballMotionGestureFactory__clinit ()
    returning i64
    if ((deref TrackballMotionGestureFactory__sinit) != 0:i64)
        return 0:i64
    TrackballMotionGestureFactory__sinit = 1:i64
    (Object__clinit)
    TrackballMotionGestureFactory__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig TrackballMotionGestureFactory__initFields i64 -> i64
fn TrackballMotionGestureFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TrackballMotionGestureFactory__s_getInstance_0 -> i64
fn TrackballMotionGestureFactory__s_getInstance_0 ()
    returning i64
    (TrackballMotionGestureFactory__clinit)
    if (jt (jb ((TrackballMotionGestureFactory__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (TrackballMotionGestureFactory__sset_instance (TrackballMotionGestureFactory__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (TrackballMotionGestureFactory__sget_instance)
# jsig TrackballMotionGestureFactory__init_0 i64 -> i64
fn TrackballMotionGestureFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TrackballMotionGestureFactory__initFields this)
    local l_MAX : i64 = (jgetf_MAX (InputFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TrackballMotionGestureFactory__uset_LEFT this (MotionGestureInput__new_2 (ji ((deref l_MAX) - 26:i64)) (jr_str "L Trackball")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TrackballMotionGestureFactory__uset_RIGHT this (MotionGestureInput__new_2 (ji ((deref l_MAX) - 27:i64)) (jr_str "R Trackball")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TrackballMotionGestureFactory__uset_UP this (MotionGestureInput__new_2 (ji ((deref l_MAX) - 28:i64)) (jr_str "Up Trackball")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TrackballMotionGestureFactory__uset_DOWN this (MotionGestureInput__new_2 (ji ((deref l_MAX) - 29:i64)) (jr_str "D Trackball")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TrackballMotionGestureFactory__new_0 -> i64
fn TrackballMotionGestureFactory__new_0 ()
    returning i64
    (TrackballMotionGestureFactory__clinit)
    local this : i64 = (jnew (deref jcid_TrackballMotionGestureFactory) (deref jsize_TrackballMotionGestureFactory))
    (TrackballMotionGestureFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

