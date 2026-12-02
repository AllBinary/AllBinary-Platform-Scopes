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
# jpackage org.allbinary.input.motion.gyro.action
# jclass DownOrientationInputToGameKeyEventAction extends GameKeyCompleteMotionGestureInputEvent
global DownOrientationInputToGameKeyEventAction__sinit = 0:i64
global DownOrientationInputToGameKeyEventAction__sv_instance = 0:i64
# jsig DownOrientationInputToGameKeyEventAction__sget_instance -> i64
fn DownOrientationInputToGameKeyEventAction__sget_instance ()
    returning i64
    (DownOrientationInputToGameKeyEventAction__clinit)
    return (deref DownOrientationInputToGameKeyEventAction__sv_instance)
# jsig DownOrientationInputToGameKeyEventAction__sset_instance i64 -> i64
fn DownOrientationInputToGameKeyEventAction__sset_instance (v)
    returning i64
    let v = (jI v)
    (DownOrientationInputToGameKeyEventAction__clinit)
    DownOrientationInputToGameKeyEventAction__sv_instance = v
    return v
# jsig DownOrientationInputToGameKeyEventAction__clinit -> i64
fn DownOrientationInputToGameKeyEventAction__clinit ()
    returning i64
    if ((deref DownOrientationInputToGameKeyEventAction__sinit) != 0:i64)
        return 0:i64
    DownOrientationInputToGameKeyEventAction__sinit = 1:i64
    (GameKeyCompleteMotionGestureInputEvent__clinit)
    DownOrientationInputToGameKeyEventAction__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig DownOrientationInputToGameKeyEventAction__initFields i64 -> i64
fn DownOrientationInputToGameKeyEventAction__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DownOrientationInputToGameKeyEventAction__s_getInstance_0 -> i64
fn DownOrientationInputToGameKeyEventAction__s_getInstance_0 ()
    returning i64
    (DownOrientationInputToGameKeyEventAction__clinit)
    if (jt (jb ((DownOrientationInputToGameKeyEventAction__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (DownOrientationInputToGameKeyEventAction__sset_instance (DownOrientationInputToGameKeyEventAction__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (DownOrientationInputToGameKeyEventAction__sget_instance)
# jsig DownOrientationInputToGameKeyEventAction__init_0 i64 -> i64
fn DownOrientationInputToGameKeyEventAction__init_0 (this)
    returning i64
    let this = (jI this)
    (GameKeyCompleteMotionGestureInputEvent__init_3 this (jr_str "Down Action") (jgetf_DOWN (OrientationMotionGestureFactory__s_getInstance_0)) (jm_getInputMapping_0 (jm_getPersistentInputMappingInstance_0 (PlatformInputMappingFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DownOrientationInputToGameKeyEventAction__initFields this)
    return 0:i64
# jsig DownOrientationInputToGameKeyEventAction__new_0 -> i64
fn DownOrientationInputToGameKeyEventAction__new_0 ()
    returning i64
    (DownOrientationInputToGameKeyEventAction__clinit)
    local this : i64 = (jnew (deref jcid_DownOrientationInputToGameKeyEventAction) (deref jsize_DownOrientationInputToGameKeyEventAction))
    (DownOrientationInputToGameKeyEventAction__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

