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
# jpackage org.allbinary.input.motion.touch.action
# jclass ReleaseTouchInputToGameKeyEventAction extends GameKeyCompleteMotionGestureInputEvent
# jfield ReleaseTouchInputToGameKeyEventAction NONE
global ReleaseTouchInputToGameKeyEventAction__sinit = 0:i64
global ReleaseTouchInputToGameKeyEventAction__sv_instance = 0:i64
# jsig ReleaseTouchInputToGameKeyEventAction__sget_instance -> i64
fn ReleaseTouchInputToGameKeyEventAction__sget_instance ()
    returning i64
    (ReleaseTouchInputToGameKeyEventAction__clinit)
    return (deref ReleaseTouchInputToGameKeyEventAction__sv_instance)
# jsig ReleaseTouchInputToGameKeyEventAction__sset_instance i64 -> i64
fn ReleaseTouchInputToGameKeyEventAction__sset_instance (v)
    returning i64
    let v = (jI v)
    (ReleaseTouchInputToGameKeyEventAction__clinit)
    ReleaseTouchInputToGameKeyEventAction__sv_instance = v
    return v
# jsig ReleaseTouchInputToGameKeyEventAction__clinit -> i64
fn ReleaseTouchInputToGameKeyEventAction__clinit ()
    returning i64
    if ((deref ReleaseTouchInputToGameKeyEventAction__sinit) != 0:i64)
        return 0:i64
    ReleaseTouchInputToGameKeyEventAction__sinit = 1:i64
    (GameKeyCompleteMotionGestureInputEvent__clinit)
    ReleaseTouchInputToGameKeyEventAction__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig ReleaseTouchInputToGameKeyEventAction__initFields i64 -> i64
fn ReleaseTouchInputToGameKeyEventAction__initFields (this)
    returning i64
    let this = (jI this)
    (ReleaseTouchInputToGameKeyEventAction__uset_NONE this (jgetf_NONE (GameKeyFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ReleaseTouchInputToGameKeyEventAction__s_getInstance_0 -> i64
fn ReleaseTouchInputToGameKeyEventAction__s_getInstance_0 ()
    returning i64
    (ReleaseTouchInputToGameKeyEventAction__clinit)
    if (jt (jb ((ReleaseTouchInputToGameKeyEventAction__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (ReleaseTouchInputToGameKeyEventAction__sset_instance (ReleaseTouchInputToGameKeyEventAction__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (ReleaseTouchInputToGameKeyEventAction__sget_instance)
# jsig ReleaseTouchInputToGameKeyEventAction__init_0 i64 -> i64
fn ReleaseTouchInputToGameKeyEventAction__init_0 (this)
    returning i64
    let this = (jI this)
    (GameKeyCompleteMotionGestureInputEvent__init_3 this (jr_str "Release Action") (jgetf_RELEASED (TouchMotionGestureFactory__s_getInstance_0)) (jm_getInputMapping_0 (jm_getPersistentInputMappingInstance_0 (PlatformInputMappingFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ReleaseTouchInputToGameKeyEventAction__initFields this)
    loop ()
        (jm_setGameKey_1__hO this (ReleaseTouchInputToGameKeyEventAction__uget_NONE this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setGameKeyEvent_1__hU this (jm_getInstanceForInput_2__hOO (GameKeyEventFactory__s_getInstance_0) this (ReleaseTouchInputToGameKeyEventAction__uget_NONE this)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (ReleaseTouchInputToGameKeyEventAction__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_CONSTRUCTOR (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ReleaseTouchInputToGameKeyEventAction__new_0 -> i64
fn ReleaseTouchInputToGameKeyEventAction__new_0 ()
    returning i64
    (ReleaseTouchInputToGameKeyEventAction__clinit)
    local this : i64 = (jnew (deref jcid_ReleaseTouchInputToGameKeyEventAction) (deref jsize_ReleaseTouchInputToGameKeyEventAction))
    (ReleaseTouchInputToGameKeyEventAction__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ReleaseTouchInputToGameKeyEventAction__m_update_0 i64 -> i64
fn ReleaseTouchInputToGameKeyEventAction__m_update_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

