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
# jpackage org.allbinary.android.input.motion.api5
# jclass GameInputMotionEventProcessorAPI5 extends BaseGameInputMotionEventProcessor
# jfield GameInputMotionEventProcessorAPI5 logUtil displayInfo motionRecognizerArray TOTAL_MINUS_ONE
global GameInputMotionEventProcessorAPI5__sinit = 0:i64
global GameInputMotionEventProcessorAPI5__sv_instance = 0:i64
# jsig GameInputMotionEventProcessorAPI5__sget_instance -> i64
fn GameInputMotionEventProcessorAPI5__sget_instance ()
    returning i64
    (GameInputMotionEventProcessorAPI5__clinit)
    return (deref GameInputMotionEventProcessorAPI5__sv_instance)
# jsig GameInputMotionEventProcessorAPI5__sset_instance i64 -> i64
fn GameInputMotionEventProcessorAPI5__sset_instance (v)
    returning i64
    let v = (jI v)
    (GameInputMotionEventProcessorAPI5__clinit)
    GameInputMotionEventProcessorAPI5__sv_instance = v
    return v
# jsig GameInputMotionEventProcessorAPI5__clinit -> i64
fn GameInputMotionEventProcessorAPI5__clinit ()
    returning i64
    if ((deref GameInputMotionEventProcessorAPI5__sinit) != 0:i64)
        return 0:i64
    GameInputMotionEventProcessorAPI5__sinit = 1:i64
    (BaseGameInputMotionEventProcessor__clinit)
    GameInputMotionEventProcessorAPI5__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig GameInputMotionEventProcessorAPI5__initFields i64 -> i64
fn GameInputMotionEventProcessorAPI5__initFields (this)
    returning i64
    let this = (jI this)
    (GameInputMotionEventProcessorAPI5__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputMotionEventProcessorAPI5__uset_displayInfo this (DisplayInfoSingleton__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameInputMotionEventProcessorAPI5__s_getInstance_0 -> i64
fn GameInputMotionEventProcessorAPI5__s_getInstance_0 ()
    returning i64
    (GameInputMotionEventProcessorAPI5__clinit)
    if (jt (jb ((GameInputMotionEventProcessorAPI5__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (GameInputMotionEventProcessorAPI5__sset_instance (GameInputMotionEventProcessorAPI5__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (GameInputMotionEventProcessorAPI5__sget_instance)
# jsig GameInputMotionEventProcessorAPI5__init_0 i64 -> i64
fn GameInputMotionEventProcessorAPI5__init_0 (this)
    returning i64
    let this = (jI this)
    (BaseGameInputMotionEventProcessor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputMotionEventProcessorAPI5__initFields this)
    local l_size : i64 = (jgetf_MAX_POINTERS (GameInputMotionInfoAPI5__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputMotionEventProcessorAPI5__uset_motionRecognizerArray this (jr_newArray (deref l_size)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputMotionEventProcessorAPI5__uset_TOTAL_MINUS_ONE this (deref l_size))
    local l_index : i64 = 0:i64
    local jfirst_N69629 : bool = true
    loop ()
        if (not (deref jfirst_N69629))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69629 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jr_aset (GameInputMotionEventProcessorAPI5__uget_motionRecognizerArray this) (deref l_index) (AllMotionRecognizer__new_0))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameInputMotionEventProcessorAPI5__new_0 -> i64
fn GameInputMotionEventProcessorAPI5__new_0 ()
    returning i64
    (GameInputMotionEventProcessorAPI5__clinit)
    local this : i64 = (jnew (deref jcid_GameInputMotionEventProcessorAPI5) (deref jsize_GameInputMotionEventProcessorAPI5))
    (GameInputMotionEventProcessorAPI5__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameInputMotionEventProcessorAPI5__m_isValid_1__pI i64 i64 -> i64
fn GameInputMotionEventProcessorAPI5__m_isValid_1__pI (this p_pointerId)
    returning i64
    let this = (jI this)
    let p_pointerId = (jI p_pointerId)
    local l_pointerId : i64 = p_pointerId
    if (jt (jb ((deref l_pointerId) > (GameInputMotionEventProcessorAPI5__uget_TOTAL_MINUS_ONE this))))
        local l_message : i64 = (jr_str "Log that the pointer Ids are not what would be expected or Android has more than what I set my stuff to support pointerId: ")
        (ForcedLogUtil__s_log_2__hSO (jr_concat (deref l_message) (jr_strOfLong (deref l_pointerId))) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 0:i64
    else
        return 1:i64
# jsig GameInputMotionEventProcessorAPI5__m_process_1__pO__xMotionEvent i64 i64 -> i64
fn GameInputMotionEventProcessorAPI5__m_process_1__pO__xMotionEvent (this p_motionEvent)
    returning i64
    let this = (jI this)
    let p_motionEvent = (jI p_motionEvent)
    local l_motionEvent : i64 = p_motionEvent
    loop ()
        local l_action : i64 = (jm_getAction_0 (deref l_motionEvent))
        if ((deref jexc) != 0:i64)
            break;
        local l_total : i64 = (jr_alen (GameInputMotionEventProcessorAPI5__uget_motionRecognizerArray this))
        if (jt (jb ((deref l_total) > (jm_getPointerCount_0 (deref l_motionEvent)))))
            l_total = (jm_getPointerCount_0 (deref l_motionEvent))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            local l_message : i64 = (jr_str "Log that Android has more pointers than I have expected so increase it motionEvent.getPointerCount(): ")
            (ForcedLogUtil__s_log_2__hSO (jr_concat (deref l_message) (jr_strOf (jm_getPointerCount_0 (deref l_motionEvent)))) this)
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_totalMinusOne : i64 = (ji ((deref l_total) - 1:i64))
        if (jt (jb ((deref l_action) == (MotionEvent__sget_ACTION_DOWN))))
            local l_pointerIndex : i64 = (deref l_totalMinusOne)
            local jfirst_N71572 : bool = true
            loop ()
                if (not (deref jfirst_N71572))
                    l_pointerIndex = (ji ((deref l_pointerIndex) - 1:i64))
                    _;
                jfirst_N71572 = false
                if (not (jt (jb ((deref l_pointerIndex) >= 0:i64))))
                    break;
                local l_pointerId : i64 = (jm_getPointerId_1__hI (deref l_motionEvent) (deref l_pointerIndex))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jm_isValid_1__hI this (deref l_pointerId)))
                    local l_scalableListener : i64 = (jm_getScalableListener_0 (GameInputMotionEventProcessorAPI5__uget_displayInfo this))
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_x : i64 = (ji (jd2f (jd ((jf (ji ((jm_getX_1__hI (deref l_motionEvent) (deref l_pointerIndex)) - (jm_getLeft_0 (GameInputMotionEventProcessorAPI5__uget_displayInfo this))))) / (jf (jm_getRatio_1__hD (deref l_scalableListener) (jm_getRatio_0 (GameInputMotionEventProcessorAPI5__uget_displayInfo this))))))))
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_y : i64 = (ji (jd2f (jd ((jf (ji ((jm_getY_1__hI (deref l_motionEvent) (deref l_pointerIndex)) - (jm_getTop_0 (GameInputMotionEventProcessorAPI5__uget_displayInfo this))))) / (jf (jm_getRatio_1__hD (deref l_scalableListener) (jm_getRatio_0 (GameInputMotionEventProcessorAPI5__uget_displayInfo this))))))))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_processStartMotionEvent_4__hIIUI (jr_aget (GameInputMotionEventProcessorAPI5__uget_motionRecognizerArray this) (deref l_pointerId)) (deref l_x) (deref l_y) (jm_getDeviceId_0 (deref l_motionEvent)) 0:i64)
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            if (jt (jb ((jt (jb ((deref l_action) == (MotionEvent__sget_ACTION_UP)))) or (jt (jb ((deref l_action) == (MotionEvent__sget_ACTION_CANCEL)))))))
                local l_pointerIndex : i64 = (deref l_totalMinusOne)
                local jfirst_N70985 : bool = true
                loop ()
                    if (not (deref jfirst_N70985))
                        l_pointerIndex = (ji ((deref l_pointerIndex) - 1:i64))
                        _;
                    jfirst_N70985 = false
                    if (not (jt (jb ((deref l_pointerIndex) >= 0:i64))))
                        break;
                    local l_pointerId : i64 = (jm_getPointerId_1__hI (deref l_motionEvent) (deref l_pointerIndex))
                    if ((deref jexc) != 0:i64)
                        break;
                    if (jt (jm_isValid_1__hI this (deref l_pointerId)))
                        local l_scalableListener : i64 = (jm_getScalableListener_0 (GameInputMotionEventProcessorAPI5__uget_displayInfo this))
                        if ((deref jexc) != 0:i64)
                            break;
                        local l_x : i64 = (ji (jd2f (jd ((jf (ji ((jm_getX_1__hI (deref l_motionEvent) (deref l_pointerIndex)) - (jm_getLeft_0 (GameInputMotionEventProcessorAPI5__uget_displayInfo this))))) / (jf (jm_getRatio_1__hD (deref l_scalableListener) (jm_getRatio_0 (GameInputMotionEventProcessorAPI5__uget_displayInfo this))))))))
                        if ((deref jexc) != 0:i64)
                            break;
                        local l_y : i64 = (ji (jd2f (jd ((jf (ji ((jm_getY_1__hI (deref l_motionEvent) (deref l_pointerIndex)) - (jm_getTop_0 (GameInputMotionEventProcessorAPI5__uget_displayInfo this))))) / (jf (jm_getRatio_1__hD (deref l_scalableListener) (jm_getRatio_0 (GameInputMotionEventProcessorAPI5__uget_displayInfo this))))))))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_processEndMotionEvent_4__hIIUI (jr_aget (GameInputMotionEventProcessorAPI5__uget_motionRecognizerArray this) (deref l_pointerId)) (deref l_x) (deref l_y) (jm_getDeviceId_0 (deref l_motionEvent)) 0:i64)
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    repeat;
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                if (jt (jb ((deref l_action) == (MotionEvent__sget_ACTION_MOVE))))
                    local l_pointerIndex : i64 = (deref l_totalMinusOne)
                    local jfirst_N70406 : bool = true
                    loop ()
                        if (not (deref jfirst_N70406))
                            l_pointerIndex = (ji ((deref l_pointerIndex) - 1:i64))
                            _;
                        jfirst_N70406 = false
                        if (not (jt (jb ((deref l_pointerIndex) >= 0:i64))))
                            break;
                        local l_pointerId : i64 = (jm_getPointerId_1__hI (deref l_motionEvent) (deref l_pointerIndex))
                        if ((deref jexc) != 0:i64)
                            break;
                        if (jt (jm_isValid_1__hI this (deref l_pointerId)))
                            local l_scalableListener : i64 = (jm_getScalableListener_0 (GameInputMotionEventProcessorAPI5__uget_displayInfo this))
                            if ((deref jexc) != 0:i64)
                                break;
                            local l_x : i64 = (ji (jd2f (jd ((jf (ji ((jm_getX_1__hI (deref l_motionEvent) (deref l_pointerIndex)) - (jm_getLeft_0 (GameInputMotionEventProcessorAPI5__uget_displayInfo this))))) / (jf (jm_getRatio_1__hD (deref l_scalableListener) (jm_getRatio_0 (GameInputMotionEventProcessorAPI5__uget_displayInfo this))))))))
                            if ((deref jexc) != 0:i64)
                                break;
                            local l_y : i64 = (ji (jd2f (jd ((jf (ji ((jm_getY_1__hI (deref l_motionEvent) (deref l_pointerIndex)) - (jm_getTop_0 (GameInputMotionEventProcessorAPI5__uget_displayInfo this))))) / (jf (jm_getRatio_1__hD (deref l_scalableListener) (jm_getRatio_0 (GameInputMotionEventProcessorAPI5__uget_displayInfo this))))))))
                            if ((deref jexc) != 0:i64)
                                break;
                            (jm_processDraggedMotionEvent_4__hIIUI (jr_aget (GameInputMotionEventProcessorAPI5__uget_motionRecognizerArray this) (deref l_pointerId)) (deref l_x) (deref l_y) (jm_getDeviceId_0 (deref l_motionEvent)) 0:i64)
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        repeat;
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (GameInputMotionEventProcessorAPI5__uget_logUtil this) (jgetf_EXCEPTION (GameInputMotionEventProcessorAPI5__uget_commonStrings this)) this (jgetf_PROCESS (GameInputMotionEventProcessorAPI5__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

