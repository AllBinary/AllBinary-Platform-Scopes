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
# jclass CommandFormInputProcessor extends BasicMenuInputProcessor
# jfield CommandFormInputProcessor MOTION_GESTURE_SOURCE_ID CLICK_DELAY clickTimeHelper DOUBLE_CLICK_DELAY doubleClickTimeHelper isSingleKeyProcessing form hasPressed PROCESS_COMMAND NAME_LABEL
global CommandFormInputProcessor__sinit = 0:i64
# jsig CommandFormInputProcessor__clinit -> i64
fn CommandFormInputProcessor__clinit ()
    returning i64
    if ((deref CommandFormInputProcessor__sinit) != 0:i64)
        return 0:i64
    CommandFormInputProcessor__sinit = 1:i64
    (BasicMenuInputProcessor__clinit)
    return 0:i64
# jsig CommandFormInputProcessor__initFields i64 -> i64
fn CommandFormInputProcessor__initFields (this)
    returning i64
    let this = (jI this)
    (CommandFormInputProcessor__uset_MOTION_GESTURE_SOURCE_ID this (jgetf_MOTION_GESTURE_SOURCE_ID (GameKeyEventFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommandFormInputProcessor__uset_CLICK_DELAY this 150:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommandFormInputProcessor__uset_clickTimeHelper this (TimeDelayHelper__new_1 (CommandFormInputProcessor__uget_CLICK_DELAY this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommandFormInputProcessor__uset_DOUBLE_CLICK_DELAY this 1200:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommandFormInputProcessor__uset_doubleClickTimeHelper this (TimeDelayHelper__new_1 (CommandFormInputProcessor__uget_DOUBLE_CLICK_DELAY this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommandFormInputProcessor__uset_isSingleKeyProcessing this (jm_isSingleKeyProcessing_0 (InputFeatureFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommandFormInputProcessor__uset_hasPressed this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommandFormInputProcessor__uset_PROCESS_COMMAND this (jr_str "processCommand"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommandFormInputProcessor__uset_NAME_LABEL this (jr_str " ScrollSelectionForm: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CommandFormInputProcessor__init_4 i64 i64 i64 i64 i64 -> i64
fn CommandFormInputProcessor__init_4 (this p_gameKeyEventList p_playerInputId p_gameCanvas p_form)
    returning i64
    let this = (jI this)
    let p_gameKeyEventList = (jI p_gameKeyEventList)
    let p_playerInputId = (jI p_playerInputId)
    let p_gameCanvas = (jI p_gameCanvas)
    let p_form = (jI p_form)
    local l_gameKeyEventList : i64 = p_gameKeyEventList
    local l_playerInputId : i64 = p_playerInputId
    local l_gameCanvas : i64 = p_gameCanvas
    local l_form : i64 = p_form
    (BasicMenuInputProcessor__init_3 this (deref l_gameKeyEventList) (deref l_playerInputId) (deref l_gameCanvas))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommandFormInputProcessor__initFields this)
    (CommandFormInputProcessor__uset_form this (deref l_form))
    return 0:i64
# jsig CommandFormInputProcessor__new_4 i64 i64 i64 i64 -> i64
fn CommandFormInputProcessor__new_4 (p_gameKeyEventList p_playerInputId p_gameCanvas p_form)
    returning i64
    let p_gameKeyEventList = (jI p_gameKeyEventList)
    let p_playerInputId = (jI p_playerInputId)
    let p_gameCanvas = (jI p_gameCanvas)
    let p_form = (jI p_form)
    (CommandFormInputProcessor__clinit)
    local this : i64 = (jnew (deref jcid_CommandFormInputProcessor) (deref jsize_CommandFormInputProcessor))
    (CommandFormInputProcessor__init_4 (deref this) p_gameKeyEventList p_playerInputId p_gameCanvas p_form)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CommandFormInputProcessor__m_processInput_1__pI i64 i64 -> i64
fn CommandFormInputProcessor__m_processInput_1__pI (this p_key)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    local l_key : i64 = p_key
    if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((deref l_key) == (Canvas__sget_LEFT)))) or (jt (jb ((deref l_key) == (Canvas__sget_RIGHT))))))) or (jt (jb ((deref l_key) == (Canvas__sget_UP))))))) or (jt (jb ((deref l_key) == (Canvas__sget_DOWN)))))))
        (jm_add_1__hU (PrimaryPlayerQueueFactory__s_getInstance_0) (SelectSound__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_processInputKey_1__hI (CommandFormInputProcessor__uget_form this) (deref l_key))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 1:i64
    else
        if (jt (jb ((deref l_key) == (Canvas__sget_FIRE))))
            (jm_add_1__hU (PrimaryPlayerQueueFactory__s_getInstance_0) (SelectSound__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                return 0:i64
            return (jm_processCommand_0 this)
        _;
    return 0:i64
# jsig CommandFormInputProcessor__m_processCommand_0 i64 -> i64
fn CommandFormInputProcessor__m_processCommand_0 (this)
    returning i64
    let this = (jI this)
    local l_commandCurrentSelectionForm : i64 = (CommandFormInputProcessor__uget_form this)
    local l_command : i64 = (jm_getSelectedCommand_0 (deref l_commandCurrentSelectionForm))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (CommandFormInputProcessor__uget_logUtil this) (jm_toString_0 (deref l_command)) this (CommandFormInputProcessor__uget_PROCESS_COMMAND this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_openGLFeatureFactory : i64 = (OpenGLFeatureFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jt (SWTUtil__sget_isSWT)) and (jt (jm_isFeature_1__hU (deref l_features) (jgetf_OPENGL (deref l_openGLFeatureFactory))))))) and (jt (jb ((deref l_command) != (jgetf_EXIT_COMMAND (GameCommandsFactory__s_getInstance_0))))))))
        (jm_run_0 (CommandRunnable__new_2 this (deref l_command)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_runTask_1__hO__xCommandRunnable (PrimaryThreadPool__s_getInstance_0) (CommandRunnable__new_2 this (deref l_command)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jb ((deref l_command) == (jgetf_QUIT_COMMAND (GameCommandsFactory__s_getInstance_0)))))
        return -1:i64
    else
        return 1:i64
# jsig CommandFormInputProcessor__m_processInputList_0 i64 -> i64
fn CommandFormInputProcessor__m_processInputList_0 (this)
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
        local jfirst_N83635 : bool = true
        loop ()
            if (not (deref jfirst_N83635))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N83635 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            l_gameKeyEvent = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            l_key = (jm_getKey_0 (deref l_gameKeyEvent))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_getSourceId_0 (deref l_gameKeyEvent)) != (CommandFormInputProcessor__uget_MOTION_GESTURE_SOURCE_ID this))))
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
        (jm_put_4__hSOSU (CommandFormInputProcessor__uget_logUtil this) (jgetf_EXCEPTION (CommandFormInputProcessor__uget_commonStrings this)) this (jgetf_PROCESS_INPUT (CommandFormInputProcessor__uget_gameInputStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return -1:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CommandFormInputProcessor__m_processMotionInputs_0 i64 -> i64
fn CommandFormInputProcessor__m_processMotionInputs_0 (this)
    returning i64
    let this = (jI this)
    local l_lastIndex : i64 = (ji ((jm_size_0 (CommandFormInputProcessor__uget_motionGestureEventList this)) - 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_lastIndex) >= 0:i64)))
        local l_motionGestureEvent : i64 = (jr_aget (jgetf_objectArray (CommandFormInputProcessor__uget_motionGestureEventList this)) (deref l_lastIndex))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_processMotionInput_1__hO__xMotionGestureEvent this (deref l_motionGestureEvent))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_clear_0 (CommandFormInputProcessor__uget_motionGestureEventList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_lastIndex)
# jsig CommandFormInputProcessor__m_processMotionInput_1__pO__xMotionGestureEvent i64 i64 -> i64
fn CommandFormInputProcessor__m_processMotionInput_1__pO__xMotionGestureEvent (this p_motionGestureEvent)
    returning i64
    let this = (jI this)
    let p_motionGestureEvent = (jI p_motionGestureEvent)
    local l_motionGestureEvent : i64 = p_motionGestureEvent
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
        if (jt (jm_isInForm_1__hO__xGPoint (CommandFormInputProcessor__uget_form this) (deref l_point)))
            local l_index : i64 = (jm_getSelectedIndexForPoint_1__hO__xGPoint (CommandFormInputProcessor__uget_form this) (deref l_point))
            if ((deref jexc) != 0:i64)
                return 0:i64
            if (jt (jb ((deref l_index) != -1:i64)))
                (jm_add_1__hU (PrimaryPlayerQueueFactory__s_getInstance_0) (SelectSound__s_getInstance_0))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                if (jt (jb ((deref l_index) == (jm_getSelectedIndex_0 (CommandFormInputProcessor__uget_form this)))))
                    if (jt (jm_isTimeTNT_0 (CommandFormInputProcessor__uget_clickTimeHelper this)))
                        (jm_processCommand_0 this)
                        if ((deref jexc) != 0:i64)
                            return 0:i64
                        _;
                    _;
                else
                    (jm_setSelectedIndex_1__hI (CommandFormInputProcessor__uget_form this) (deref l_index))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                _;
            else
                _;
            _;
        if (jt (CommandFormInputProcessor__uget_hasPressed this))
            if (jt (jnot (jm_isTimeTNT_0 (CommandFormInputProcessor__uget_doubleClickTimeHelper this))))
                (jm_putF_3__hSOS (CommandFormInputProcessor__uget_logUtil this) (jr_str "Double Press") this (jgetf_PROCESS_MOTION_INPUT (CommandFormInputProcessor__uget_gameInputStrings this)))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_processCommand_0 this)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            (jsetf_delay (CommandFormInputProcessor__uget_doubleClickTimeHelper this) (CommandFormInputProcessor__uget_DOUBLE_CLICK_DELAY this))
            (jm_setStartTimeTNT_0 (CommandFormInputProcessor__uget_doubleClickTimeHelper this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (CommandFormInputProcessor__uset_hasPressed this 0:i64)
        _;
    else
        if (jt (jb ((deref l_motionGestureInput) == (jgetf_PRESSED (deref l_touchMotionGestureFactory)))))
            (jsetf_delay (CommandFormInputProcessor__uget_doubleClickTimeHelper this) 0:i64)
            (CommandFormInputProcessor__uset_hasPressed this 1:i64)
            _;
        _;
    return 0:i64
# jsig CommandFormInputProcessor__m_toString_0 i64 -> i64
fn CommandFormInputProcessor__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (BasicMenuInputProcessor__m_toString_0 this)) (CommandFormInputProcessor__uget_NAME_LABEL this)) (jm_toString_0 (CommandFormInputProcessor__uget_form this))))

