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
# jclass ImmediateCommandFormInputProcessor extends CommandFormInputProcessor
# jfield ImmediateCommandFormInputProcessor timeHelper gameCommandCanvas
global ImmediateCommandFormInputProcessor__sinit = 0:i64
# jsig ImmediateCommandFormInputProcessor__clinit -> i64
fn ImmediateCommandFormInputProcessor__clinit ()
    returning i64
    if ((deref ImmediateCommandFormInputProcessor__sinit) != 0:i64)
        return 0:i64
    ImmediateCommandFormInputProcessor__sinit = 1:i64
    (CommandFormInputProcessor__clinit)
    return 0:i64
# jsig ImmediateCommandFormInputProcessor__initFields i64 -> i64
fn ImmediateCommandFormInputProcessor__initFields (this)
    returning i64
    let this = (jI this)
    (ImmediateCommandFormInputProcessor__uset_timeHelper this (TimeDelayHelper__new_1 25:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImmediateCommandFormInputProcessor__init_4 i64 i64 i64 i64 i64 -> i64
fn ImmediateCommandFormInputProcessor__init_4 (this p_gameKeyEventList p_playerInputId p_gameCommandCanvas p_form)
    returning i64
    let this = (jI this)
    let p_gameKeyEventList = (jI p_gameKeyEventList)
    let p_playerInputId = (jI p_playerInputId)
    let p_gameCommandCanvas = (jI p_gameCommandCanvas)
    let p_form = (jI p_form)
    local l_gameKeyEventList : i64 = p_gameKeyEventList
    local l_playerInputId : i64 = p_playerInputId
    local l_gameCommandCanvas : i64 = p_gameCommandCanvas
    local l_form : i64 = p_form
    (CommandFormInputProcessor__init_4 this (deref l_gameKeyEventList) (deref l_playerInputId) (deref l_gameCommandCanvas) (deref l_form))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImmediateCommandFormInputProcessor__initFields this)
    (ImmediateCommandFormInputProcessor__uset_gameCommandCanvas this (deref l_gameCommandCanvas))
    return 0:i64
# jsig ImmediateCommandFormInputProcessor__new_4 i64 i64 i64 i64 -> i64
fn ImmediateCommandFormInputProcessor__new_4 (p_gameKeyEventList p_playerInputId p_gameCommandCanvas p_form)
    returning i64
    let p_gameKeyEventList = (jI p_gameKeyEventList)
    let p_playerInputId = (jI p_playerInputId)
    let p_gameCommandCanvas = (jI p_gameCommandCanvas)
    let p_form = (jI p_form)
    (ImmediateCommandFormInputProcessor__clinit)
    local this : i64 = (jnew (deref jcid_ImmediateCommandFormInputProcessor) (deref jsize_ImmediateCommandFormInputProcessor))
    (ImmediateCommandFormInputProcessor__init_4 (deref this) p_gameKeyEventList p_playerInputId p_gameCommandCanvas p_form)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImmediateCommandFormInputProcessor__m_onPressGameKeyEvent_1__pO__xGameKeyEvent i64 i64 -> i64
fn ImmediateCommandFormInputProcessor__m_onPressGameKeyEvent_1__pO__xGameKeyEvent (this p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    loop ()
        (CommandFormInputProcessor__m_onPressGameKeyEvent_1__hO__xGameKeyEvent this (deref l_gameKeyEvent))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isTimeTNT_0 (ImmediateCommandFormInputProcessor__uget_timeHelper this)))
            (jm_processInputList_0 this)
            if ((deref jexc) != 0:i64)
                break;
            (jm_onChangeRepaint_1__hU (jgetf_repaintBehavior (ImmediateCommandFormInputProcessor__uget_gameCommandCanvas this)) (jm_getCanvas_0 this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (ImmediateCommandFormInputProcessor__uget_logUtil this) (jgetf_EXCEPTION (ImmediateCommandFormInputProcessor__uget_commonStrings this)) this (jgetf_ON_PRESS_GAME_KEY (ImmediateCommandFormInputProcessor__uget_gameInputStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImmediateCommandFormInputProcessor__m_onDownGameKeyEvent_1__pO__xGameKeyEvent i64 i64 -> i64
fn ImmediateCommandFormInputProcessor__m_onDownGameKeyEvent_1__pO__xGameKeyEvent (this p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    loop ()
        (CommandFormInputProcessor__m_onDownGameKeyEvent_1__hO__xGameKeyEvent this (deref l_gameKeyEvent))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isTimeTNT_0 (ImmediateCommandFormInputProcessor__uget_timeHelper this)))
            (jm_processInputList_0 this)
            if ((deref jexc) != 0:i64)
                break;
            (jm_onChangeRepaint_1__hU (jgetf_repaintBehavior (ImmediateCommandFormInputProcessor__uget_gameCommandCanvas this)) (jm_getCanvas_0 this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (ImmediateCommandFormInputProcessor__uget_logUtil this) (jgetf_EXCEPTION (ImmediateCommandFormInputProcessor__uget_commonStrings this)) this (jgetf_ON_DOWN_GAME_KEY (ImmediateCommandFormInputProcessor__uget_gameInputStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImmediateCommandFormInputProcessor__m_onUpGameKeyEvent_1__pO__xGameKeyEvent i64 i64 -> i64
fn ImmediateCommandFormInputProcessor__m_onUpGameKeyEvent_1__pO__xGameKeyEvent (this p_gameKeyEvent)
    returning i64
    let this = (jI this)
    let p_gameKeyEvent = (jI p_gameKeyEvent)
    local l_gameKeyEvent : i64 = p_gameKeyEvent
    loop ()
        (CommandFormInputProcessor__m_onUpGameKeyEvent_1__hO__xGameKeyEvent this (deref l_gameKeyEvent))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isTimeTNT_0 (ImmediateCommandFormInputProcessor__uget_timeHelper this)))
            (jm_processInputList_0 this)
            if ((deref jexc) != 0:i64)
                break;
            (jm_onChangeRepaint_1__hU (jgetf_repaintBehavior (ImmediateCommandFormInputProcessor__uget_gameCommandCanvas this)) (jm_getCanvas_0 this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (ImmediateCommandFormInputProcessor__uget_logUtil this) (jgetf_EXCEPTION (ImmediateCommandFormInputProcessor__uget_commonStrings this)) this (jgetf_ON_UP_GAME_KEY (ImmediateCommandFormInputProcessor__uget_gameInputStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImmediateCommandFormInputProcessor__m_onMotionGestureEvent_1__pO__xMotionGestureEvent i64 i64 -> i64
fn ImmediateCommandFormInputProcessor__m_onMotionGestureEvent_1__pO__xMotionGestureEvent (this p_motionGestureEvent)
    returning i64
    let this = (jI this)
    let p_motionGestureEvent = (jI p_motionGestureEvent)
    local l_motionGestureEvent : i64 = p_motionGestureEvent
    loop ()
        (CommandFormInputProcessor__m_onMotionGestureEvent_1__hO__xMotionGestureEvent this (deref l_motionGestureEvent))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isTimeTNT_0 (ImmediateCommandFormInputProcessor__uget_timeHelper this)))
            (jm_processInputList_0 this)
            if ((deref jexc) != 0:i64)
                break;
            (jm_onChangeRepaint_1__hU (jgetf_repaintBehavior (ImmediateCommandFormInputProcessor__uget_gameCommandCanvas this)) (jm_getCanvas_0 this))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (ImmediateCommandFormInputProcessor__uget_logUtil this) (jgetf_EXCEPTION (ImmediateCommandFormInputProcessor__uget_commonStrings this)) this (jr_str "onMotionGestureEvent") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

