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
# jpackage org.allbinary.game.displayable.canvas
# jclass PopupMenuInputProcessor extends BasicMenuInputProcessor
# jfield PopupMenuInputProcessor rectangleCollisionUtil CLICK_DELAY clickTimeHelper rectangle
global PopupMenuInputProcessor__sinit = 0:i64
# jsig PopupMenuInputProcessor__clinit -> i64
fn PopupMenuInputProcessor__clinit ()
    returning i64
    if ((deref PopupMenuInputProcessor__sinit) != 0:i64)
        return 0:i64
    PopupMenuInputProcessor__sinit = 1:i64
    (BasicMenuInputProcessor__clinit)
    return 0:i64
# jsig PopupMenuInputProcessor__initFields i64 -> i64
fn PopupMenuInputProcessor__initFields (this)
    returning i64
    let this = (jI this)
    (PopupMenuInputProcessor__uset_rectangleCollisionUtil this (RectangleCollisionUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PopupMenuInputProcessor__uset_CLICK_DELAY this 120:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PopupMenuInputProcessor__uset_clickTimeHelper this (TimeDelayHelper__new_1 (PopupMenuInputProcessor__uget_CLICK_DELAY this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PopupMenuInputProcessor__init_4 i64 i64 i64 i64 i64 -> i64
fn PopupMenuInputProcessor__init_4 (this p_gameKeyEventList p_playerInputId p_gameCanvas p_rectangle)
    returning i64
    let this = (jI this)
    let p_gameKeyEventList = (jI p_gameKeyEventList)
    let p_playerInputId = (jI p_playerInputId)
    let p_gameCanvas = (jI p_gameCanvas)
    let p_rectangle = (jI p_rectangle)
    local l_gameKeyEventList : i64 = p_gameKeyEventList
    local l_playerInputId : i64 = p_playerInputId
    local l_gameCanvas : i64 = p_gameCanvas
    local l_rectangle : i64 = p_rectangle
    (BasicMenuInputProcessor__init_3 this (deref l_gameKeyEventList) (deref l_playerInputId) (deref l_gameCanvas))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PopupMenuInputProcessor__initFields this)
    (PopupMenuInputProcessor__uset_rectangle this (deref l_rectangle))
    return 0:i64
# jsig PopupMenuInputProcessor__new_4 i64 i64 i64 i64 -> i64
fn PopupMenuInputProcessor__new_4 (p_gameKeyEventList p_playerInputId p_gameCanvas p_rectangle)
    returning i64
    let p_gameKeyEventList = (jI p_gameKeyEventList)
    let p_playerInputId = (jI p_playerInputId)
    let p_gameCanvas = (jI p_gameCanvas)
    let p_rectangle = (jI p_rectangle)
    (PopupMenuInputProcessor__clinit)
    local this : i64 = (jnew (deref jcid_PopupMenuInputProcessor) (deref jsize_PopupMenuInputProcessor))
    (PopupMenuInputProcessor__init_4 (deref this) p_gameKeyEventList p_playerInputId p_gameCanvas p_rectangle)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PopupMenuInputProcessor__m_init_1__pO__xRectangle i64 i64 -> i64
fn PopupMenuInputProcessor__m_init_1__pO__xRectangle (this p_rectangle)
    returning i64
    let this = (jI this)
    let p_rectangle = (jI p_rectangle)
    local l_rectangle : i64 = p_rectangle
    (PopupMenuInputProcessor__uset_rectangle this (deref l_rectangle))
    return 0:i64
# jsig PopupMenuInputProcessor__m_processInput_1__pI i64 i64 -> i64
fn PopupMenuInputProcessor__m_processInput_1__pI (this p_key)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    local l_key : i64 = p_key
    if (jt (jb ((deref l_key) == (Canvas__sget_KEY_STAR))))
        local l_gameCanvas : i64 = (jm_getCanvas_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_toggleMenu_0 (deref l_gameCanvas))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 1:i64
    return 0:i64
# jsig PopupMenuInputProcessor__m_processInputList_0 i64 -> i64
fn PopupMenuInputProcessor__m_processInputList_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_motionInputsIndex : i64 = (jm_processMotionInputs_0 this)
        if ((deref jexc) != 0:i64)
            break;
        local l_list : i64 = (jm_getGameKeyEventList_0 this)
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jm_size_0 (deref l_list))
        if ((deref jexc) != 0:i64)
            break;
        local l_key : i64 = 0:i64
        local l_gameKeyEvent : i64 = 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N82909 : bool = true
        loop ()
            if (not (deref jfirst_N82909))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N82909 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            l_gameKeyEvent = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_gameKeyEvent) != 0:i64)))
                l_key = (jm_getKey_0 (deref l_gameKeyEvent))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((jm_processInput_1__hI this (deref l_key)) == 1:i64)))
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        (jm_clear_0 this)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((deref l_size) > 0:i64))) or (jt (jb ((deref l_motionInputsIndex) >= 0:i64))))))
            return 1:i64
        else
            return -1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (PopupMenuInputProcessor__uget_logUtil this) (jgetf_EXCEPTION (PopupMenuInputProcessor__uget_commonStrings this)) this (jgetf_PROCESS_INPUT (GameInputStrings__s_getInstance_0)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return -1:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PopupMenuInputProcessor__m_processMotionInputs_0 i64 -> i64
fn PopupMenuInputProcessor__m_processMotionInputs_0 (this)
    returning i64
    let this = (jI this)
    local l_lastIndex : i64 = (ji ((jm_size_0 (PopupMenuInputProcessor__uget_motionGestureEventList this)) - 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_lastIndex) >= 0:i64)))
        local l_motionGestureEvent : i64 = (jr_aget (jgetf_objectArray (PopupMenuInputProcessor__uget_motionGestureEventList this)) (deref l_lastIndex))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_processMotionInput_1__hO__xMotionGestureEvent this (deref l_motionGestureEvent))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_clear_0 (PopupMenuInputProcessor__uget_motionGestureEventList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_lastIndex)
# jsig PopupMenuInputProcessor__m_processMotionInput_1__pO__xMotionGestureEvent i64 i64 -> i64
fn PopupMenuInputProcessor__m_processMotionInput_1__pO__xMotionGestureEvent (this p_motionGestureEvent)
    returning i64
    let this = (jI this)
    let p_motionGestureEvent = (jI p_motionGestureEvent)
    local l_motionGestureEvent : i64 = p_motionGestureEvent
    if (jt (jb ((deref l_motionGestureEvent) == 0:i64)))
        (jm_putF_3__hSOS (PopupMenuInputProcessor__uget_logUtil this) (jr_str "Exception: Bug") this (jgetf_PROCESS_MOTION_INPUT (PopupMenuInputProcessor__uget_gameInputStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 0:i64
    local l_touchMotionGestureFactory : i64 = (TouchMotionGestureFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_motionGestureInput : i64 = (jm_getMotionGesture_0 (deref l_motionGestureEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_motionGestureInput) == (jgetf_RELEASED (deref l_touchMotionGestureFactory)))))
        local l_point : i64 = (jm_getCurrentPoint_0 (deref l_motionGestureEvent))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_rectPoint : i64 = (jm_getPoint_0 (PopupMenuInputProcessor__uget_rectangle this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jm_isInside_6__hIIIIII (PopupMenuInputProcessor__uget_rectangleCollisionUtil this) (jm_getX_0 (deref l_rectPoint)) (jm_getY_0 (deref l_rectPoint)) (ji ((jm_getMaxX_0 (PopupMenuInputProcessor__uget_rectangle this)) + 20:i64)) (jm_getMaxY_0 (PopupMenuInputProcessor__uget_rectangle this)) (jm_getX_0 (deref l_point)) (jm_getY_0 (deref l_point))))
            if (jt (jm_isTimeTNT_0 (PopupMenuInputProcessor__uget_clickTimeHelper this)))
                local l_gameCanvas : i64 = (jm_getCanvas_0 this)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_toggleMenu_0 (deref l_gameCanvas))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    return 0:i64

