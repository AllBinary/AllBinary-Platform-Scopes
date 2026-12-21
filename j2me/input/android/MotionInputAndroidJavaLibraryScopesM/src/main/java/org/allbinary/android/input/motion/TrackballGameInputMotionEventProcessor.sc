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
# jpackage org.allbinary.android.input.motion
# jclass TrackballGameInputMotionEventProcessor extends MotionEventProcessor
# jfield TrackballGameInputMotionEventProcessor logUtil listener commonStrings
global TrackballGameInputMotionEventProcessor__sinit = 0:i64
global TrackballGameInputMotionEventProcessor__sv_PROCESSOR = 0:i64
# jsig TrackballGameInputMotionEventProcessor__sget_PROCESSOR -> i64
fn TrackballGameInputMotionEventProcessor__sget_PROCESSOR ()
    returning i64
    (TrackballGameInputMotionEventProcessor__clinit)
    return (deref TrackballGameInputMotionEventProcessor__sv_PROCESSOR)
# jsig TrackballGameInputMotionEventProcessor__sset_PROCESSOR i64 -> i64
fn TrackballGameInputMotionEventProcessor__sset_PROCESSOR (v)
    returning i64
    let v = (jI v)
    (TrackballGameInputMotionEventProcessor__clinit)
    TrackballGameInputMotionEventProcessor__sv_PROCESSOR = v
    return v
# jsig TrackballGameInputMotionEventProcessor__clinit -> i64
fn TrackballGameInputMotionEventProcessor__clinit ()
    returning i64
    if ((deref TrackballGameInputMotionEventProcessor__sinit) != 0:i64)
        return 0:i64
    TrackballGameInputMotionEventProcessor__sinit = 1:i64
    (MotionEventProcessor__clinit)
    TrackballGameInputMotionEventProcessor__sv_PROCESSOR = (TrackballGameInputMotionEventProcessor__new_0)
    return 0:i64
# jsig TrackballGameInputMotionEventProcessor__initFields i64 -> i64
fn TrackballGameInputMotionEventProcessor__initFields (this)
    returning i64
    let this = (jI this)
    (TrackballGameInputMotionEventProcessor__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TrackballGameInputMotionEventProcessor__uset_listener this (SingleKeyPressGameKeyFromMotionGestureEventListener__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TrackballGameInputMotionEventProcessor__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TrackballGameInputMotionEventProcessor__s_getInstance_0 -> i64
fn TrackballGameInputMotionEventProcessor__s_getInstance_0 ()
    returning i64
    (TrackballGameInputMotionEventProcessor__clinit)
    return (TrackballGameInputMotionEventProcessor__sget_PROCESSOR)
# jsig TrackballGameInputMotionEventProcessor__init_0 i64 -> i64
fn TrackballGameInputMotionEventProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (MotionEventProcessor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TrackballGameInputMotionEventProcessor__initFields this)
    return 0:i64
# jsig TrackballGameInputMotionEventProcessor__new_0 -> i64
fn TrackballGameInputMotionEventProcessor__new_0 ()
    returning i64
    (TrackballGameInputMotionEventProcessor__clinit)
    local this : i64 = (jnew (deref jcid_TrackballGameInputMotionEventProcessor) (deref jsize_TrackballGameInputMotionEventProcessor))
    (TrackballGameInputMotionEventProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TrackballGameInputMotionEventProcessor__m_process_1__pO__xMotionEvent i64 i64 -> i64
fn TrackballGameInputMotionEventProcessor__m_process_1__pO__xMotionEvent (this p_motionEvent)
    returning i64
    let this = (jI this)
    let p_motionEvent = (jI p_motionEvent)
    local l_motionEvent : i64 = p_motionEvent
    loop ()
        local l_x : i64 = (jm_getX_0 (deref l_motionEvent))
        if ((deref jexc) != 0:i64)
            break;
        local l_y : i64 = (jm_getY_0 (deref l_motionEvent))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jf (deref l_x)) < (jf (jd 0.0:f64)))))
            (jm_onCompleteMotionGestureInputEvent_1__hU (TrackballGameInputMotionEventProcessor__uget_listener this) (LeftTrackballInputToGameKeyEventAction__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            if (jt (jb ((jf (deref l_x)) > (jf (jd 0.0:f64)))))
                (jm_onCompleteMotionGestureInputEvent_1__hU (TrackballGameInputMotionEventProcessor__uget_listener this) (RightTrackballInputToGameKeyEventAction__s_getInstance_0))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        if (jt (jb ((jf (deref l_y)) < (jf (jd 0.0:f64)))))
            (jm_onCompleteMotionGestureInputEvent_1__hU (TrackballGameInputMotionEventProcessor__uget_listener this) (UpTrackballInputToGameKeyEventAction__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            if (jt (jb ((jf (deref l_y)) > (jf (jd 0.0:f64)))))
                (jm_onCompleteMotionGestureInputEvent_1__hU (TrackballGameInputMotionEventProcessor__uget_listener this) (DownTrackballInputToGameKeyEventAction__s_getInstance_0))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (TrackballGameInputMotionEventProcessor__uget_logUtil this) (jgetf_EXCEPTION (TrackballGameInputMotionEventProcessor__uget_commonStrings this)) this (jgetf_PROCESS (TrackballGameInputMotionEventProcessor__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

