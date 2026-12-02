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
# jpackage org.allbinary.input.motion.trackball.action
# jclass RightTrackballInputToGameKeyEventAction extends GameKeyCompleteMotionGestureInputEvent
global RightTrackballInputToGameKeyEventAction__sinit = 0:i64
global RightTrackballInputToGameKeyEventAction__sv_instance = 0:i64
# jsig RightTrackballInputToGameKeyEventAction__sget_instance -> i64
fn RightTrackballInputToGameKeyEventAction__sget_instance ()
    returning i64
    (RightTrackballInputToGameKeyEventAction__clinit)
    return (deref RightTrackballInputToGameKeyEventAction__sv_instance)
# jsig RightTrackballInputToGameKeyEventAction__sset_instance i64 -> i64
fn RightTrackballInputToGameKeyEventAction__sset_instance (v)
    returning i64
    let v = (jI v)
    (RightTrackballInputToGameKeyEventAction__clinit)
    RightTrackballInputToGameKeyEventAction__sv_instance = v
    return v
# jsig RightTrackballInputToGameKeyEventAction__clinit -> i64
fn RightTrackballInputToGameKeyEventAction__clinit ()
    returning i64
    if ((deref RightTrackballInputToGameKeyEventAction__sinit) != 0:i64)
        return 0:i64
    RightTrackballInputToGameKeyEventAction__sinit = 1:i64
    (GameKeyCompleteMotionGestureInputEvent__clinit)
    RightTrackballInputToGameKeyEventAction__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig RightTrackballInputToGameKeyEventAction__initFields i64 -> i64
fn RightTrackballInputToGameKeyEventAction__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RightTrackballInputToGameKeyEventAction__s_getInstance_0 -> i64
fn RightTrackballInputToGameKeyEventAction__s_getInstance_0 ()
    returning i64
    (RightTrackballInputToGameKeyEventAction__clinit)
    if (jt (jb ((RightTrackballInputToGameKeyEventAction__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (RightTrackballInputToGameKeyEventAction__sset_instance (RightTrackballInputToGameKeyEventAction__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (RightTrackballInputToGameKeyEventAction__sget_instance)
# jsig RightTrackballInputToGameKeyEventAction__init_0 i64 -> i64
fn RightTrackballInputToGameKeyEventAction__init_0 (this)
    returning i64
    let this = (jI this)
    (GameKeyCompleteMotionGestureInputEvent__init_3 this (jr_str "Right Action") (jgetf_RIGHT (TrackballMotionGestureFactory__s_getInstance_0)) (jm_getInputMapping_0 (jm_getPersistentInputMappingInstance_0 (PlatformInputMappingFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RightTrackballInputToGameKeyEventAction__initFields this)
    return 0:i64
# jsig RightTrackballInputToGameKeyEventAction__new_0 -> i64
fn RightTrackballInputToGameKeyEventAction__new_0 ()
    returning i64
    (RightTrackballInputToGameKeyEventAction__clinit)
    local this : i64 = (jnew (deref jcid_RightTrackballInputToGameKeyEventAction) (deref jsize_RightTrackballInputToGameKeyEventAction))
    (RightTrackballInputToGameKeyEventAction__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

