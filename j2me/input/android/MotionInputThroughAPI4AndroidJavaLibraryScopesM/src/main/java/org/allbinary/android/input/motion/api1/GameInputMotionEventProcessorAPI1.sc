#
# *
# * AllBinary Open License Version 1
# * Copyright (c) 2009 AllBinary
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
# jpackage org.allbinary.android.input.motion.api1
# jclass GameInputMotionEventProcessorAPI1 extends BaseGameInputMotionEventProcessor
# jfield GameInputMotionEventProcessorAPI1 logUtil motionRecognizer
global GameInputMotionEventProcessorAPI1__sinit = 0:i64
global GameInputMotionEventProcessorAPI1__sv_instance = 0:i64
# jsig GameInputMotionEventProcessorAPI1__sget_instance -> i64
fn GameInputMotionEventProcessorAPI1__sget_instance ()
    returning i64
    (GameInputMotionEventProcessorAPI1__clinit)
    return (deref GameInputMotionEventProcessorAPI1__sv_instance)
# jsig GameInputMotionEventProcessorAPI1__sset_instance i64 -> i64
fn GameInputMotionEventProcessorAPI1__sset_instance (v)
    returning i64
    let v = (jI v)
    (GameInputMotionEventProcessorAPI1__clinit)
    GameInputMotionEventProcessorAPI1__sv_instance = v
    return v
# jsig GameInputMotionEventProcessorAPI1__clinit -> i64
fn GameInputMotionEventProcessorAPI1__clinit ()
    returning i64
    if ((deref GameInputMotionEventProcessorAPI1__sinit) != 0:i64)
        return 0:i64
    GameInputMotionEventProcessorAPI1__sinit = 1:i64
    (BaseGameInputMotionEventProcessor__clinit)
    GameInputMotionEventProcessorAPI1__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig GameInputMotionEventProcessorAPI1__initFields i64 -> i64
fn GameInputMotionEventProcessorAPI1__initFields (this)
    returning i64
    let this = (jI this)
    (GameInputMotionEventProcessorAPI1__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputMotionEventProcessorAPI1__uset_motionRecognizer this (AllMotionRecognizer__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameInputMotionEventProcessorAPI1__s_getInstance_0 -> i64
fn GameInputMotionEventProcessorAPI1__s_getInstance_0 ()
    returning i64
    (GameInputMotionEventProcessorAPI1__clinit)
    if (jt (jb ((GameInputMotionEventProcessorAPI1__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (GameInputMotionEventProcessorAPI1__sset_instance (GameInputMotionEventProcessorAPI1__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (GameInputMotionEventProcessorAPI1__sget_instance)
# jsig GameInputMotionEventProcessorAPI1__init_0 i64 -> i64
fn GameInputMotionEventProcessorAPI1__init_0 (this)
    returning i64
    let this = (jI this)
    (BaseGameInputMotionEventProcessor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputMotionEventProcessorAPI1__initFields this)
    return 0:i64
# jsig GameInputMotionEventProcessorAPI1__new_0 -> i64
fn GameInputMotionEventProcessorAPI1__new_0 ()
    returning i64
    (GameInputMotionEventProcessorAPI1__clinit)
    local this : i64 = (jnew (deref jcid_GameInputMotionEventProcessorAPI1) (deref jsize_GameInputMotionEventProcessorAPI1))
    (GameInputMotionEventProcessorAPI1__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameInputMotionEventProcessorAPI1__m_process_1__pO__xMotionEvent i64 i64 -> i64
fn GameInputMotionEventProcessorAPI1__m_process_1__pO__xMotionEvent (this p_motionEvent)
    returning i64
    let this = (jI this)
    let p_motionEvent = (jI p_motionEvent)
    local l_motionEvent : i64 = p_motionEvent
    loop ()
        local l_x : i64 = (ji (jm_getX_0 (deref l_motionEvent)))
        if ((deref jexc) != 0:i64)
            break;
        local l_y : i64 = (ji (jm_getY_0 (deref l_motionEvent)))
        if ((deref jexc) != 0:i64)
            break;
        local l_action : i64 = (jm_getAction_0 (deref l_motionEvent))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_action) == (MotionEvent__sget_ACTION_DOWN))))
            (jm_processStartMotionEvent_4__hIIUI (GameInputMotionEventProcessorAPI1__uget_motionRecognizer this) (deref l_x) (deref l_y) (jm_getDeviceId_0 (deref l_motionEvent)) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            if (jt (jb ((jt (jb ((deref l_action) == (MotionEvent__sget_ACTION_UP)))) or (jt (jb ((deref l_action) == (MotionEvent__sget_ACTION_CANCEL)))))))
                (jm_processEndMotionEvent_4__hIIUI (GameInputMotionEventProcessorAPI1__uget_motionRecognizer this) (deref l_x) (deref l_y) (jm_getDeviceId_0 (deref l_motionEvent)) 0:i64)
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                if (jt (jb ((deref l_action) == (MotionEvent__sget_ACTION_MOVE))))
                    (jm_processDraggedMotionEvent_4__hIIUI (GameInputMotionEventProcessorAPI1__uget_motionRecognizer this) (deref l_x) (deref l_y) (jm_getDeviceId_0 (deref l_motionEvent)) 0:i64)
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (GameInputMotionEventProcessorAPI1__uget_logUtil this) (jgetf_EXCEPTION (GameInputMotionEventProcessorAPI1__uget_commonStrings this)) this (jgetf_PROCESS (GameInputMotionEventProcessorAPI1__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

