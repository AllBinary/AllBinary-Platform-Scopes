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
# jclass MotionGestureRecognizer extends Object
# jfield MotionGestureRecognizer logUtil j2seMath origin previous intermediate line motionGesturesHandler movedMotionGesturesHandler scrolledMotionGesturesHandler motionEventCircularPool
global MotionGestureRecognizer__sinit = 0:i64
# jsig MotionGestureRecognizer__clinit -> i64
fn MotionGestureRecognizer__clinit ()
    returning i64
    if ((deref MotionGestureRecognizer__sinit) != 0:i64)
        return 0:i64
    MotionGestureRecognizer__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig MotionGestureRecognizer__initFields i64 -> i64
fn MotionGestureRecognizer__initFields (this)
    returning i64
    let this = (jI this)
    (MotionGestureRecognizer__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MotionGestureRecognizer__uset_j2seMath this (J2SEMath__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MotionGestureRecognizer__uset_origin this (jgetf_ZERO_ZERO (PointFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MotionGestureRecognizer__uset_previous this (MotionGestureRecognizer__uget_origin this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MotionGestureRecognizer__uset_intermediate this (MotionGestureRecognizer__uget_origin this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MotionGestureRecognizer__uset_line this (Line__new_2 (MotionGestureRecognizer__uget_origin this) (MotionGestureRecognizer__uget_origin this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MotionGestureRecognizer__init_1 i64 i64 -> i64
fn MotionGestureRecognizer__init_1 (this p_id)
    returning i64
    let this = (jI this)
    let p_id = (jI p_id)
    local l_id : i64 = p_id
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MotionGestureRecognizer__initFields this)
    (MotionGestureRecognizer__uset_motionEventCircularPool this (MotionEventCircularPool__s_createPool_1__hI (deref l_id)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_motionGesturesHandler : i64 = (BasicEventHandler__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_movedMotionGesturesHandler : i64 = (deref l_motionGesturesHandler)
    local l_scrolledMotionGesturesHandler : i64 = (deref l_motionGesturesHandler)
    loop ()
        l_motionGesturesHandler = (BasicMotionGesturesHandler__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        l_movedMotionGesturesHandler = (MovedMotionGesturesHandler__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        l_scrolledMotionGesturesHandler = (ScrolledMotionGesturesHandler__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (MotionGestureRecognizer__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_CONSTRUCTOR (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MotionGestureRecognizer__uset_motionGesturesHandler this (deref l_motionGesturesHandler))
    (MotionGestureRecognizer__uset_movedMotionGesturesHandler this (deref l_movedMotionGesturesHandler))
    (MotionGestureRecognizer__uset_scrolledMotionGesturesHandler this (deref l_scrolledMotionGesturesHandler))
    return 0:i64
# jsig MotionGestureRecognizer__new_1 i64 -> i64
fn MotionGestureRecognizer__new_1 (p_id)
    returning i64
    let p_id = (jI p_id)
    (MotionGestureRecognizer__clinit)
    local this : i64 = (jnew (deref jcid_MotionGestureRecognizer) (deref jsize_MotionGestureRecognizer))
    (MotionGestureRecognizer__init_1 (deref this) p_id)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MotionGestureRecognizer__m_processPressedMotionEvent_3__pOII__xGPoint_int_int i64 i64 i64 i64 -> i64
fn MotionGestureRecognizer__m_processPressedMotionEvent_3__pOII__xGPoint_int_int (this p_current p_deviceId p_button)
    returning i64
    let this = (jI this)
    let p_current = (jI p_current)
    let p_deviceId = (jI p_deviceId)
    let p_button = (jI p_button)
    local l_current : i64 = p_current
    local l_deviceId : i64 = p_deviceId
    local l_button : i64 = p_button
    (MotionGestureRecognizer__uset_intermediate this (MotionGestureRecognizer__uget_origin this))
    (MotionGestureRecognizer__uset_previous this (MotionGestureRecognizer__uget_origin this))
    local l_event : i64 = (jm_getInstance_1__hU (MotionGestureRecognizer__uget_motionEventCircularPool this) (jgetf_PRESSED (TouchMotionGestureFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPreviousPoint_1__hO (deref l_event) (MotionGestureRecognizer__uget_previous this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setCurrentPoint_1__hO__xGPoint (deref l_event) (deref l_current))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fireEvent_1__hO__xMotionGestureEvent (MotionGestureRecognizer__uget_motionGesturesHandler this) (deref l_event))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 1:i64
# jsig MotionGestureRecognizer__m_processReleasedMotionEvent_3__pOII__xGPoint_int_int i64 i64 i64 i64 -> i64
fn MotionGestureRecognizer__m_processReleasedMotionEvent_3__pOII__xGPoint_int_int (this p_current p_deviceId p_button)
    returning i64
    let this = (jI this)
    let p_current = (jI p_current)
    let p_deviceId = (jI p_deviceId)
    let p_button = (jI p_button)
    local l_current : i64 = p_current
    local l_deviceId : i64 = p_deviceId
    local l_button : i64 = p_button
    local l_event : i64 = (jm_getInstance_1__hU (MotionGestureRecognizer__uget_motionEventCircularPool this) (jgetf_RELEASED (TouchMotionGestureFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPreviousPoint_1__hO (deref l_event) (MotionGestureRecognizer__uget_previous this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setCurrentPoint_1__hO__xGPoint (deref l_event) (deref l_current))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fireEvent_1__hO__xMotionGestureEvent (MotionGestureRecognizer__uget_motionGesturesHandler this) (deref l_event))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 1:i64
# jsig MotionGestureRecognizer__m_processDraggedMotionEvent_3__pOII__xGPoint_int_int i64 i64 i64 i64 -> i64
fn MotionGestureRecognizer__m_processDraggedMotionEvent_3__pOII__xGPoint_int_int (this p_current p_deviceId p_buttonMask)
    returning i64
    let this = (jI this)
    let p_current = (jI p_current)
    let p_deviceId = (jI p_deviceId)
    let p_buttonMask = (jI p_buttonMask)
    local l_current : i64 = p_current
    local l_deviceId : i64 = p_deviceId
    local l_buttonMask : i64 = p_buttonMask
    if (jt (jb ((jt (jb ((MotionGestureRecognizer__uget_previous this) == (MotionGestureRecognizer__uget_origin this)))) or (jt (jb ((MotionGestureRecognizer__uget_intermediate this) == (MotionGestureRecognizer__uget_origin this)))))))
        (MotionGestureRecognizer__uset_previous this (deref l_current))
        (MotionGestureRecognizer__uset_intermediate this (deref l_current))
        return 0:i64
    (jm_setP1_1__hO (MotionGestureRecognizer__uget_line this) (MotionGestureRecognizer__uget_previous this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setP2_1__hO__xGPoint (MotionGestureRecognizer__uget_line this) (deref l_current))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_minimumMotionGesture : i64 = (jm_getMinimumMotionGesture_0 (MotionGestureConfigurationFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jm_abs_1__hD (MotionGestureRecognizer__uget_j2seMath this) (jd2f (jm_getDeltaX_0 (MotionGestureRecognizer__uget_line this)))) < (deref l_minimumMotionGesture)))) and (jt (jb ((jm_abs_1__hD (MotionGestureRecognizer__uget_j2seMath this) (jd2f (jm_getDeltaY_0 (MotionGestureRecognizer__uget_line this)))) < (deref l_minimumMotionGesture)))))))
        (MotionGestureRecognizer__uset_intermediate this (deref l_current))
        return 0:i64
    local l_gradient : i64 = (jm_getGradient_0 (MotionGestureRecognizer__uget_line this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_absGradient : i64 = (jl2d (jm_abs_1__hD (MotionGestureRecognizer__uget_j2seMath this) (jd2f (deref l_gradient))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_conf : i64 = (MotionGestureConfigurationFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_touchMotionGestureFactory : i64 = (TouchMotionGestureFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_newMotionGesture : i64 = (jgetf_NO_MOTION (deref l_touchMotionGestureFactory))
    local l_diagonalToleranceHigher : i64 = (jd 12.0:f64)
    local l_diagonalToleranceLower : i64 = (jd 12.0:f64)
    if (jt (jm_isDiagonalMotionGestureAllowed_0 (deref l_conf)))
        l_diagonalToleranceHigher = (jl2d (ji (90:i64 - (jm_getDiagonalTolerance_0 (deref l_conf)))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        l_diagonalToleranceLower = (jl2d (jm_getDiagonalTolerance_0 (deref l_conf)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((jf (deref l_absGradient)) > (jf (Math__s_tan_1 (Math__s_toRadians_1 (deref l_diagonalToleranceHigher)))))))
        if (jt (jb ((jf (jm_getDeltaY_0 (MotionGestureRecognizer__uget_line this))) > (jf (jd 0.0:f64)))))
            l_newMotionGesture = (jgetf_UP (deref l_touchMotionGestureFactory))
            _;
        else
            l_newMotionGesture = (jgetf_DOWN (deref l_touchMotionGestureFactory))
            _;
        _;
    else
        if (jt (jb ((jf (deref l_absGradient)) < (jf (Math__s_tan_1 (Math__s_toRadians_1 (deref l_diagonalToleranceLower)))))))
            if (jt (jb ((jf (jm_getDeltaX_0 (MotionGestureRecognizer__uget_line this))) > (jf (jd 0.0:f64)))))
                l_newMotionGesture = (jgetf_LEFT (deref l_touchMotionGestureFactory))
                _;
            else
                l_newMotionGesture = (jgetf_RIGHT (deref l_touchMotionGestureFactory))
                _;
            _;
        else
            if (jt (jb ((jf (deref l_gradient)) > (jf (jd 0.0:f64)))))
                if (jt (jb ((jf (jm_getDeltaX_0 (MotionGestureRecognizer__uget_line this))) > (jf (jd 0.0:f64)))))
                    l_newMotionGesture = (jgetf_DIAGONAL_UP_LEFT (deref l_touchMotionGestureFactory))
                    _;
                else
                    l_newMotionGesture = (jgetf_DIAGONAL_DOWN_RIGHT (deref l_touchMotionGestureFactory))
                    _;
                _;
            else
                if (jt (jb ((jf (jm_getDeltaX_0 (MotionGestureRecognizer__uget_line this))) > (jf (jd 0.0:f64)))))
                    l_newMotionGesture = (jgetf_DIAGONAL_DOWN_LEFT (deref l_touchMotionGestureFactory))
                    _;
                else
                    l_newMotionGesture = (jgetf_DIAGONAL_UP_RIGHT (deref l_touchMotionGestureFactory))
                    _;
                _;
            _;
        _;
    (MotionGestureRecognizer__uset_previous this (deref l_current))
    (MotionGestureRecognizer__uset_intermediate this (deref l_current))
    local l_event : i64 = (jm_getInstance_1__hO__xMotionGestureInput (MotionGestureRecognizer__uget_motionEventCircularPool this) (deref l_newMotionGesture))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPreviousPoint_1__hO (deref l_event) (MotionGestureRecognizer__uget_previous this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setCurrentPoint_1__hO__xGPoint (deref l_event) (deref l_current))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fireEvent_1__hO__xMotionGestureEvent (MotionGestureRecognizer__uget_motionGesturesHandler this) (deref l_event))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MotionGestureRecognizer__m_processMovedMotionEvent_3__pOII__xGPoint_int_int i64 i64 i64 i64 -> i64
fn MotionGestureRecognizer__m_processMovedMotionEvent_3__pOII__xGPoint_int_int (this p_current p_deviceId p_button)
    returning i64
    let this = (jI this)
    let p_current = (jI p_current)
    let p_deviceId = (jI p_deviceId)
    let p_button = (jI p_button)
    local l_current : i64 = p_current
    local l_deviceId : i64 = p_deviceId
    local l_button : i64 = p_button
    local l_event : i64 = (jm_getInstance_1__hU (MotionGestureRecognizer__uget_motionEventCircularPool this) (jgetf_NO_MOTION (TouchMotionGestureFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPreviousPoint_1__hO (deref l_event) (MotionGestureRecognizer__uget_previous this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setCurrentPoint_1__hO__xGPoint (deref l_event) (deref l_current))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fireEvent_1__hO__xMotionGestureEvent (MotionGestureRecognizer__uget_movedMotionGesturesHandler this) (deref l_event))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 1:i64
# jsig MotionGestureRecognizer__m_processScrolledMotionEvent_3__pOII__xGPoint_int_int i64 i64 i64 i64 -> i64
fn MotionGestureRecognizer__m_processScrolledMotionEvent_3__pOII__xGPoint_int_int (this p_current p_deviceId p_button)
    returning i64
    let this = (jI this)
    let p_current = (jI p_current)
    let p_deviceId = (jI p_deviceId)
    let p_button = (jI p_button)
    local l_current : i64 = p_current
    local l_deviceId : i64 = p_deviceId
    local l_button : i64 = p_button
    local l_touchMotionGestureFactory : i64 = (TouchMotionGestureFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_newMotionGesture : i64 = (jgetf_NO_MOTION (deref l_touchMotionGestureFactory))
    if (jt (jb ((deref l_button) > 0:i64)))
        l_newMotionGesture = (jgetf_SCROLL_UP (deref l_touchMotionGestureFactory))
        _;
    else
        if (jt (jb ((deref l_button) < 0:i64)))
            l_newMotionGesture = (jgetf_SCROLL_DOWN (deref l_touchMotionGestureFactory))
            _;
        _;
    local l_event : i64 = (jm_getInstance_1__hO__xMotionGestureInput (MotionGestureRecognizer__uget_motionEventCircularPool this) (deref l_newMotionGesture))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPreviousPoint_1__hO (deref l_event) (MotionGestureRecognizer__uget_previous this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setCurrentPoint_1__hO__xGPoint (deref l_event) (deref l_current))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fireEvent_1__hO__xMotionGestureEvent (MotionGestureRecognizer__uget_scrolledMotionGesturesHandler this) (deref l_event))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 1:i64
# jsig MotionGestureRecognizer__m_getMotionGesturesHandler_0 i64 -> i64
fn MotionGestureRecognizer__m_getMotionGesturesHandler_0 (this)
    returning i64
    let this = (jI this)
    return (MotionGestureRecognizer__uget_motionGesturesHandler this)

