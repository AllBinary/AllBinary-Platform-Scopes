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
# jclass TouchMotionGestureFactory extends Object
# jfield TouchMotionGestureFactory LEFT RIGHT UP DOWN PRESSED RELEASED DIAGONAL_DOWN_RIGHT DIAGONAL_DOWN_LEFT DIAGONAL_UP_RIGHT DIAGONAL_UP_LEFT SCROLL_UP SCROLL_DOWN NO_MOTION LAST_MOTION
global TouchMotionGestureFactory__sinit = 0:i64
global TouchMotionGestureFactory__sv_instance = 0:i64
# jsig TouchMotionGestureFactory__sget_instance -> i64
fn TouchMotionGestureFactory__sget_instance ()
    returning i64
    (TouchMotionGestureFactory__clinit)
    return (deref TouchMotionGestureFactory__sv_instance)
# jsig TouchMotionGestureFactory__sset_instance i64 -> i64
fn TouchMotionGestureFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (TouchMotionGestureFactory__clinit)
    TouchMotionGestureFactory__sv_instance = v
    return v
# jsig TouchMotionGestureFactory__clinit -> i64
fn TouchMotionGestureFactory__clinit ()
    returning i64
    if ((deref TouchMotionGestureFactory__sinit) != 0:i64)
        return 0:i64
    TouchMotionGestureFactory__sinit = 1:i64
    (Object__clinit)
    TouchMotionGestureFactory__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig TouchMotionGestureFactory__initFields i64 -> i64
fn TouchMotionGestureFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TouchMotionGestureFactory__s_getInstance_0 -> i64
fn TouchMotionGestureFactory__s_getInstance_0 ()
    returning i64
    (TouchMotionGestureFactory__clinit)
    if (jt (jb ((TouchMotionGestureFactory__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (TouchMotionGestureFactory__sset_instance (TouchMotionGestureFactory__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (TouchMotionGestureFactory__sget_instance)
# jsig TouchMotionGestureFactory__init_0 i64 -> i64
fn TouchMotionGestureFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchMotionGestureFactory__initFields this)
    local l_MAX : i64 = (jgetf_MAX (InputFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchMotionGestureFactory__uset_LEFT this (MotionGestureInput__new_2 (ji ((deref l_MAX) - 3:i64)) (jr_str "Left Touch")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchMotionGestureFactory__uset_RIGHT this (MotionGestureInput__new_2 (ji ((deref l_MAX) - 4:i64)) (jr_str "Right Touch")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchMotionGestureFactory__uset_UP this (MotionGestureInput__new_2 (ji ((deref l_MAX) - 5:i64)) (jr_str "Up Touch")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchMotionGestureFactory__uset_DOWN this (MotionGestureInput__new_2 (ji ((deref l_MAX) - 6:i64)) (jr_str "Down Touch")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchMotionGestureFactory__uset_PRESSED this (MotionGestureInput__new_2 (ji ((deref l_MAX) - 7:i64)) (jr_str "Screen Press")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchMotionGestureFactory__uset_RELEASED this (MotionGestureInput__new_2 (ji ((deref l_MAX) - 8:i64)) (jr_str "Released")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchMotionGestureFactory__uset_DIAGONAL_DOWN_RIGHT this (MotionGestureInput__new_2 (ji ((deref l_MAX) - 9:i64)) (jr_str "Diagonal Dn R")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchMotionGestureFactory__uset_DIAGONAL_DOWN_LEFT this (MotionGestureInput__new_2 (ji ((deref l_MAX) - 10:i64)) (jr_str "Diagonal Dn L")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchMotionGestureFactory__uset_DIAGONAL_UP_RIGHT this (MotionGestureInput__new_2 (ji ((deref l_MAX) - 11:i64)) (jr_str "Diagonal Up R")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchMotionGestureFactory__uset_DIAGONAL_UP_LEFT this (MotionGestureInput__new_2 (ji ((deref l_MAX) - 12:i64)) (jr_str "Diagonal Up L")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchMotionGestureFactory__uset_SCROLL_UP this (MotionGestureInput__new_2 (ji ((deref l_MAX) - 13:i64)) (jr_str "Scroll Up")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchMotionGestureFactory__uset_SCROLL_DOWN this (MotionGestureInput__new_2 (ji ((deref l_MAX) - 14:i64)) (jr_str "Scroll Down")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchMotionGestureFactory__uset_NO_MOTION this (MotionGestureInput__new_2 (ji ((deref l_MAX) - 2:i64)) (jr_str "No Motion")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchMotionGestureFactory__uset_LAST_MOTION this (MotionGestureInput__new_2 (ji ((deref l_MAX) - 19:i64)) (jr_str "Last Motion")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TouchMotionGestureFactory__new_0 -> i64
fn TouchMotionGestureFactory__new_0 ()
    returning i64
    (TouchMotionGestureFactory__clinit)
    local this : i64 = (jnew (deref jcid_TouchMotionGestureFactory) (deref jsize_TouchMotionGestureFactory))
    (TouchMotionGestureFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

