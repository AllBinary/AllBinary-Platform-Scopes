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
# jclass DemoCanvasBasicStartInputProcessor extends BasicMenuInputProcessor
global DemoCanvasBasicStartInputProcessor__sinit = 0:i64
# jsig DemoCanvasBasicStartInputProcessor__clinit -> i64
fn DemoCanvasBasicStartInputProcessor__clinit ()
    returning i64
    if ((deref DemoCanvasBasicStartInputProcessor__sinit) != 0:i64)
        return 0:i64
    DemoCanvasBasicStartInputProcessor__sinit = 1:i64
    (BasicMenuInputProcessor__clinit)
    return 0:i64
# jsig DemoCanvasBasicStartInputProcessor__initFields i64 -> i64
fn DemoCanvasBasicStartInputProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DemoCanvasBasicStartInputProcessor__init_2 i64 i64 i64 -> i64
fn DemoCanvasBasicStartInputProcessor__init_2 (this p_gameKeyEventList p_gameCanvas)
    returning i64
    let this = (jI this)
    let p_gameKeyEventList = (jI p_gameKeyEventList)
    let p_gameCanvas = (jI p_gameCanvas)
    local l_gameKeyEventList : i64 = p_gameKeyEventList
    local l_gameCanvas : i64 = p_gameCanvas
    (BasicMenuInputProcessor__init_3 this (deref l_gameKeyEventList) -1:i64 (deref l_gameCanvas))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DemoCanvasBasicStartInputProcessor__initFields this)
    return 0:i64
# jsig DemoCanvasBasicStartInputProcessor__new_2 i64 i64 -> i64
fn DemoCanvasBasicStartInputProcessor__new_2 (p_gameKeyEventList p_gameCanvas)
    returning i64
    let p_gameKeyEventList = (jI p_gameKeyEventList)
    let p_gameCanvas = (jI p_gameCanvas)
    (DemoCanvasBasicStartInputProcessor__clinit)
    local this : i64 = (jnew (deref jcid_DemoCanvasBasicStartInputProcessor) (deref jsize_DemoCanvasBasicStartInputProcessor))
    (DemoCanvasBasicStartInputProcessor__init_2 (deref this) p_gameKeyEventList p_gameCanvas)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DemoCanvasBasicStartInputProcessor__m_processInputList_0 i64 -> i64
fn DemoCanvasBasicStartInputProcessor__m_processInputList_0 (this)
    returning i64
    let this = (jI this)
    local l_list : i64 = (jm_getGameKeyEventList_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameKeyEvent : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N76820 : bool = true
    loop ()
        if (not (deref jfirst_N76820))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N76820 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_gameKeyEvent = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (DemoCanvasBasicStartInputProcessor__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Start GameKey: ")) (jm_toString_1__hO__xGameKeyEvent (StringUtil__s_getInstance_0) (deref l_gameKeyEvent)))) this (jgetf_PROCESS_INPUT (GameInputStrings__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_commandAction_2__hUU (jm_getCustomCommandListener_0 (jm_getCanvas_0 this)) (jgetf_START_COMMAND (GameCommandsFactory__s_getInstance_0)) (NullCanvas__sget_NULL_CANVAS))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_size)

