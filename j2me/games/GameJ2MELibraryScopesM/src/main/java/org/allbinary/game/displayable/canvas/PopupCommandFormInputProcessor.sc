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
# jclass PopupCommandFormInputProcessor extends CommandFormInputProcessor
global PopupCommandFormInputProcessor__sinit = 0:i64
# jsig PopupCommandFormInputProcessor__clinit -> i64
fn PopupCommandFormInputProcessor__clinit ()
    returning i64
    if ((deref PopupCommandFormInputProcessor__sinit) != 0:i64)
        return 0:i64
    PopupCommandFormInputProcessor__sinit = 1:i64
    (CommandFormInputProcessor__clinit)
    return 0:i64
# jsig PopupCommandFormInputProcessor__initFields i64 -> i64
fn PopupCommandFormInputProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PopupCommandFormInputProcessor__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn PopupCommandFormInputProcessor__init_5 (this p_gameKeyEventList p_playerInputId p_gameCanvas p_form p_popupMenuInputProcessor)
    returning i64
    let this = (jI this)
    let p_gameKeyEventList = (jI p_gameKeyEventList)
    let p_playerInputId = (jI p_playerInputId)
    let p_gameCanvas = (jI p_gameCanvas)
    let p_form = (jI p_form)
    let p_popupMenuInputProcessor = (jI p_popupMenuInputProcessor)
    local l_gameKeyEventList : i64 = p_gameKeyEventList
    local l_playerInputId : i64 = p_playerInputId
    local l_gameCanvas : i64 = p_gameCanvas
    local l_form : i64 = p_form
    local l_popupMenuInputProcessor : i64 = p_popupMenuInputProcessor
    (CommandFormInputProcessor__init_4 this (deref l_gameKeyEventList) (deref l_playerInputId) (deref l_gameCanvas) (deref l_form))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PopupCommandFormInputProcessor__initFields this)
    return 0:i64
# jsig PopupCommandFormInputProcessor__new_5 i64 i64 i64 i64 i64 -> i64
fn PopupCommandFormInputProcessor__new_5 (p_gameKeyEventList p_playerInputId p_gameCanvas p_form p_popupMenuInputProcessor)
    returning i64
    let p_gameKeyEventList = (jI p_gameKeyEventList)
    let p_playerInputId = (jI p_playerInputId)
    let p_gameCanvas = (jI p_gameCanvas)
    let p_form = (jI p_form)
    let p_popupMenuInputProcessor = (jI p_popupMenuInputProcessor)
    (PopupCommandFormInputProcessor__clinit)
    local this : i64 = (jnew (deref jcid_PopupCommandFormInputProcessor) (deref jsize_PopupCommandFormInputProcessor))
    (PopupCommandFormInputProcessor__init_5 (deref this) p_gameKeyEventList p_playerInputId p_gameCanvas p_form p_popupMenuInputProcessor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PopupCommandFormInputProcessor__m_processInput_1__pI i64 i64 -> i64
fn PopupCommandFormInputProcessor__m_processInput_1__pI (this p_key)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    local l_key : i64 = p_key
    return (CommandFormInputProcessor__m_processInput_1__hI this (deref l_key))
# jsig PopupCommandFormInputProcessor__m_processMotionInput_1__pO__xMotionGestureEvent i64 i64 -> i64
fn PopupCommandFormInputProcessor__m_processMotionInput_1__pO__xMotionGestureEvent (this p_motionGestureEvent)
    returning i64
    let this = (jI this)
    let p_motionGestureEvent = (jI p_motionGestureEvent)
    local l_motionGestureEvent : i64 = p_motionGestureEvent
    (CommandFormInputProcessor__m_processMotionInput_1__hO__xMotionGestureEvent this (deref l_motionGestureEvent))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

