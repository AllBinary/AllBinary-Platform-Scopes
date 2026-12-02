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
# jpackage org.allbinary.input.gyro
# jclass OrientationMotionGestureFactory extends Object
# jfield OrientationMotionGestureFactory LEFT RIGHT UP DOWN ROLL_LEFT ROLL_RIGHT
global OrientationMotionGestureFactory__sinit = 0:i64
global OrientationMotionGestureFactory__sv_instance = 0:i64
# jsig OrientationMotionGestureFactory__sget_instance -> i64
fn OrientationMotionGestureFactory__sget_instance ()
    returning i64
    (OrientationMotionGestureFactory__clinit)
    return (deref OrientationMotionGestureFactory__sv_instance)
# jsig OrientationMotionGestureFactory__sset_instance i64 -> i64
fn OrientationMotionGestureFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (OrientationMotionGestureFactory__clinit)
    OrientationMotionGestureFactory__sv_instance = v
    return v
# jsig OrientationMotionGestureFactory__clinit -> i64
fn OrientationMotionGestureFactory__clinit ()
    returning i64
    if ((deref OrientationMotionGestureFactory__sinit) != 0:i64)
        return 0:i64
    OrientationMotionGestureFactory__sinit = 1:i64
    (Object__clinit)
    OrientationMotionGestureFactory__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig OrientationMotionGestureFactory__initFields i64 -> i64
fn OrientationMotionGestureFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OrientationMotionGestureFactory__s_getInstance_0 -> i64
fn OrientationMotionGestureFactory__s_getInstance_0 ()
    returning i64
    (OrientationMotionGestureFactory__clinit)
    if (jt (jb ((OrientationMotionGestureFactory__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (OrientationMotionGestureFactory__sset_instance (OrientationMotionGestureFactory__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (OrientationMotionGestureFactory__sget_instance)
# jsig OrientationMotionGestureFactory__init_0 i64 -> i64
fn OrientationMotionGestureFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrientationMotionGestureFactory__initFields this)
    local l_MAX : i64 = (jgetf_MAX (InputFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrientationMotionGestureFactory__uset_LEFT this (MotionGestureInput__new_2 (ji ((deref l_MAX) - 20:i64)) (jr_str "Left Orient")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrientationMotionGestureFactory__uset_RIGHT this (MotionGestureInput__new_2 (ji ((deref l_MAX) - 21:i64)) (jr_str "Right Orient")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrientationMotionGestureFactory__uset_UP this (MotionGestureInput__new_2 (ji ((deref l_MAX) - 22:i64)) (jr_str "Up Orient")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrientationMotionGestureFactory__uset_DOWN this (MotionGestureInput__new_2 (ji ((deref l_MAX) - 23:i64)) (jr_str "Down Orient")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrientationMotionGestureFactory__uset_ROLL_LEFT this (MotionGestureInput__new_2 (ji ((deref l_MAX) - 24:i64)) (jr_str "Roll Left")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrientationMotionGestureFactory__uset_ROLL_RIGHT this (MotionGestureInput__new_2 (ji ((deref l_MAX) - 25:i64)) (jr_str "Roll Right")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrientationMotionGestureFactory__new_0 -> i64
fn OrientationMotionGestureFactory__new_0 ()
    returning i64
    (OrientationMotionGestureFactory__clinit)
    local this : i64 = (jnew (deref jcid_OrientationMotionGestureFactory) (deref jsize_OrientationMotionGestureFactory))
    (OrientationMotionGestureFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

