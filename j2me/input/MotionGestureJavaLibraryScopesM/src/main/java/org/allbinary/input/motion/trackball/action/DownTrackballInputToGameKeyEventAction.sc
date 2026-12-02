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
# jclass DownTrackballInputToGameKeyEventAction extends GameKeyCompleteMotionGestureInputEvent
global DownTrackballInputToGameKeyEventAction__sinit = 0:i64
global DownTrackballInputToGameKeyEventAction__sv_instance = 0:i64
# jsig DownTrackballInputToGameKeyEventAction__sget_instance -> i64
fn DownTrackballInputToGameKeyEventAction__sget_instance ()
    returning i64
    (DownTrackballInputToGameKeyEventAction__clinit)
    return (deref DownTrackballInputToGameKeyEventAction__sv_instance)
# jsig DownTrackballInputToGameKeyEventAction__sset_instance i64 -> i64
fn DownTrackballInputToGameKeyEventAction__sset_instance (v)
    returning i64
    let v = (jI v)
    (DownTrackballInputToGameKeyEventAction__clinit)
    DownTrackballInputToGameKeyEventAction__sv_instance = v
    return v
# jsig DownTrackballInputToGameKeyEventAction__clinit -> i64
fn DownTrackballInputToGameKeyEventAction__clinit ()
    returning i64
    if ((deref DownTrackballInputToGameKeyEventAction__sinit) != 0:i64)
        return 0:i64
    DownTrackballInputToGameKeyEventAction__sinit = 1:i64
    (GameKeyCompleteMotionGestureInputEvent__clinit)
    DownTrackballInputToGameKeyEventAction__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig DownTrackballInputToGameKeyEventAction__initFields i64 -> i64
fn DownTrackballInputToGameKeyEventAction__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DownTrackballInputToGameKeyEventAction__s_getInstance_0 -> i64
fn DownTrackballInputToGameKeyEventAction__s_getInstance_0 ()
    returning i64
    (DownTrackballInputToGameKeyEventAction__clinit)
    if (jt (jb ((DownTrackballInputToGameKeyEventAction__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (DownTrackballInputToGameKeyEventAction__sset_instance (DownTrackballInputToGameKeyEventAction__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (DownTrackballInputToGameKeyEventAction__sget_instance)
# jsig DownTrackballInputToGameKeyEventAction__init_0 i64 -> i64
fn DownTrackballInputToGameKeyEventAction__init_0 (this)
    returning i64
    let this = (jI this)
    (GameKeyCompleteMotionGestureInputEvent__init_3 this (jr_str "Down Action") (jgetf_DOWN (TrackballMotionGestureFactory__s_getInstance_0)) (jm_getInputMapping_0 (jm_getPersistentInputMappingInstance_0 (PlatformInputMappingFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownTrackballInputToGameKeyEventAction__initFields this)
    return 0:i64
# jsig DownTrackballInputToGameKeyEventAction__new_0 -> i64
fn DownTrackballInputToGameKeyEventAction__new_0 ()
    returning i64
    (DownTrackballInputToGameKeyEventAction__clinit)
    local this : i64 = (jnew (deref jcid_DownTrackballInputToGameKeyEventAction) (deref jsize_DownTrackballInputToGameKeyEventAction))
    (DownTrackballInputToGameKeyEventAction__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

