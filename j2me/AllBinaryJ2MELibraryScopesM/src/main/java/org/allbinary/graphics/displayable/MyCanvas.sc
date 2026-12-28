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
# jpackage org.allbinary.graphics.displayable
# jclass MyCanvas extends Canvas implements DisplayableInterface MyCommandInterface
# jfield MyCanvas lockObject logUtil commonStrings canvasStrings stringUtil displayInfo name childNameList commandStack commandListener paused touchME
global MyCanvas__sinit = 0:i64
# jsig MyCanvas__clinit -> i64
fn MyCanvas__clinit ()
    returning i64
    if ((deref MyCanvas__sinit) != 0:i64)
        return 0:i64
    MyCanvas__sinit = 1:i64
    (Canvas__clinit)
    return 0:i64
# jsig MyCanvas__initFields i64 -> i64
fn MyCanvas__initFields (this)
    returning i64
    let this = (jI this)
    (MyCanvas__uset_lockObject this (SynchObject__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyCanvas__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyCanvas__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyCanvas__uset_canvasStrings this (CanvasStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyCanvas__uset_stringUtil this (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyCanvas__uset_displayInfo this (DisplayInfoSingleton__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyCanvas__uset_commandListener this (NullCommandListener__sget_NULL_COMMAND_LISTENER))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyCanvas__uset_touchME this (TouchJ2ME__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyCanvas__init_2 i64 i64 i64 -> i64
fn MyCanvas__init_2 (this p_name p_childNameList)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_childNameList = (jI p_childNameList)
    local l_name : i64 = p_name
    local l_childNameList : i64 = p_childNameList
    (Canvas__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyCanvas__initFields this)
    (jm_putF_3__hSOS (MyCanvas__uget_logUtil this) (jgetf_CONSTRUCTOR (MyCanvas__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (MyCanvas__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_update_2__hOS (MyCanvas__uget_displayInfo this) this (jgetf_CONSTRUCTOR (MyCanvas__uget_canvasStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyCanvas__uset_name this (deref l_name))
    (MyCanvas__uset_childNameList this (deref l_childNameList))
    (MyCanvas__uset_commandStack this (jm_createStack_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyCanvas__new_2 i64 i64 -> i64
fn MyCanvas__new_2 (p_name p_childNameList)
    returning i64
    let p_name = (jI p_name)
    let p_childNameList = (jI p_childNameList)
    (MyCanvas__clinit)
    local this : i64 = (jnew (deref jcid_MyCanvas) (deref jsize_MyCanvas))
    (MyCanvas__init_2 (deref this) p_name p_childNameList)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MyCanvas__m_getWidth_0 i64 -> i64
fn MyCanvas__m_getWidth_0 (this)
    returning i64
    let this = (jI this)
    return (Canvas__m_getWidth_0 this)
# jsig MyCanvas__m_getHeight_0 i64 -> i64
fn MyCanvas__m_getHeight_0 (this)
    returning i64
    let this = (jI this)
    return (Canvas__m_getHeight_0 this)
# jsig MyCanvas__m_setFullScreenMode_1__pZ i64 i64 -> i64
fn MyCanvas__m_setFullScreenMode_1__pZ (this p_mode)
    returning i64
    let this = (jI this)
    let p_mode = (jI p_mode)
    local l_mode : i64 = p_mode
    (Canvas__m_setFullScreenMode_1__hZ this (deref l_mode))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_update_2__hOS (MyCanvas__uget_displayInfo this) this (jgetf_SET_FULL_SCREEN_MODE (MyCanvas__uget_canvasStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyCanvas__m_sizeChanged_2__pII i64 i64 i64 -> i64
fn MyCanvas__m_sizeChanged_2__pII (this p_w p_h)
    returning i64
    let this = (jI this)
    let p_w = (jI p_w)
    let p_h = (jI p_h)
    local l_w : i64 = p_w
    local l_h : i64 = p_h
    (jm_update_2__hOS (MyCanvas__uget_displayInfo this) this (jgetf_SIZE_CHANGED (MyCanvas__uget_canvasStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyCanvas__m_getCommandStack_0 i64 -> i64
fn MyCanvas__m_getCommandStack_0 (this)
    returning i64
    let this = (jI this)
    return (MyCanvas__uget_commandStack this)
# jsig MyCanvas__m_isCommand_1__pO__xCommand i64 i64 -> i64
fn MyCanvas__m_isCommand_1__pO__xCommand (this p_command)
    returning i64
    let this = (jI this)
    let p_command = (jI p_command)
    local l_command : i64 = p_command
    return (jm_contains_1__hO__xCommand (MyCanvas__uget_commandStack this) (deref l_command))
# jsig MyCanvas__m_addCommand_1__pO__xCommand i64 i64 -> i64
fn MyCanvas__m_addCommand_1__pO__xCommand (this p_command)
    returning i64
    let this = (jI this)
    let p_command = (jI p_command)
    local l_command : i64 = p_command
    if (jt (jnot (jm_contains_1__hO__xCommand (MyCanvas__uget_commandStack this) (deref l_command))))
        (jm_push_1__hO__xCommand (MyCanvas__uget_commandStack this) (deref l_command))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (Canvas__m_addCommand_1__hO__xCommand this (deref l_command))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig MyCanvas__m_removeCommand_1__pO__xCommand i64 i64 -> i64
fn MyCanvas__m_removeCommand_1__pO__xCommand (this p_command)
    returning i64
    let this = (jI this)
    let p_command = (jI p_command)
    local l_command : i64 = p_command
    (jm_removeElement_1__hO__xCommand (MyCanvas__uget_commandStack this) (deref l_command))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Canvas__m_removeCommand_1__hO__xCommand this (deref l_command))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyCanvas__m_removeAllCommands_0 i64 -> i64
fn MyCanvas__m_removeAllCommands_0 (this)
    returning i64
    let this = (jI this)
    local l_size : i64 = (jm_size_0 (MyCanvas__uget_commandStack this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N84981 : bool = true
    loop ()
        if (not (deref jfirst_N84981))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N84981 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (Canvas__m_removeCommand_1__hO__xCommand this (jm_pop_0 (MyCanvas__uget_commandStack this)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyCanvas__m_setCommandListener_1__pO__xCommandListener i64 i64 -> i64
fn MyCanvas__m_setCommandListener_1__pO__xCommandListener (this p_l)
    returning i64
    let this = (jI this)
    let p_l = (jI p_l)
    local l_l : i64 = p_l
    (Canvas__m_setCommandListener_1__hO__xCommandListener this (deref l_l))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MyCanvas__uset_commandListener this (deref l_l))
    return 0:i64
# jsig MyCanvas__m_getCustomCommandListener_0 i64 -> i64
fn MyCanvas__m_getCustomCommandListener_0 (this)
    returning i64
    let this = (jI this)
    return (MyCanvas__uget_commandListener this)
# jsig MyCanvas__m_isPaused_0 i64 -> i64
fn MyCanvas__m_isPaused_0 (this)
    returning i64
    let this = (jI this)
    return (MyCanvas__uget_paused this)
# jsig MyCanvas__m_removePauseCommand_0 i64 -> i64
fn MyCanvas__m_removePauseCommand_0 (this)
    returning i64
    let this = (jI this)
    (jm_removeCommand_1__hU this (jgetf_PAUSE_COMMAND (MyCommandsFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyCanvas__m_pause_0 i64 -> i64
fn MyCanvas__m_pause_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (MyCanvas__uget_logUtil this) (jgetf_START (MyCanvas__uget_commonStrings this)) this (jgetf_PAUSE (MyCanvas__uget_canvasStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removePauseCommand_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addCommand_1__hU this (jgetf_RESUME_COMMAND (MyCommandsFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPaused_1__hZ this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyCanvas__m_unPause_0 i64 -> i64
fn MyCanvas__m_unPause_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (MyCanvas__uget_logUtil this) (jgetf_START (MyCanvas__uget_commonStrings this)) this (jgetf_UN_PAUSE (MyCanvas__uget_canvasStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeCommand_1__hU this (jgetf_RESUME_COMMAND (MyCommandsFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addCommand_1__hU this (jgetf_PAUSE_COMMAND (MyCommandsFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setPaused_1__hZ this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyCanvas__m_process_0 i64 -> i64
fn MyCanvas__m_process_0 (this)
    returning i64
    let this = (jI this)
    (jm_process_0 (MyCanvas__uget_displayInfo this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyCanvas__m_paint_1__pO__xGraphics i64 i64 -> i64
fn MyCanvas__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64
# jsig MyCanvas__m_draw_1__pO__xGraphics i64 i64 -> i64
fn MyCanvas__m_draw_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64
# jsig MyCanvas__m_hasChild_1__pO__xMyCanvas i64 i64 -> i64
fn MyCanvas__m_hasChild_1__pO__xMyCanvas (this p_displayable)
    returning i64
    let this = (jI this)
    let p_displayable = (jI p_displayable)
    local l_displayable : i64 = p_displayable
    return (jm_contains_1__hS (MyCanvas__uget_childNameList this) (jgetf_name (deref l_displayable)))
# jsig MyCanvas__m_destroy_0 i64 -> i64
fn MyCanvas__m_destroy_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (MyCanvas__uget_logUtil this) (jr_str "Destroyed MyCanvas") this (jr_str "destroy"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyCanvas__m_setPaused_1__pZ i64 i64 -> i64
fn MyCanvas__m_setPaused_1__pZ (this p_isPaused)
    returning i64
    let this = (jI this)
    let p_isPaused = (jI p_isPaused)
    local l_isPaused : i64 = p_isPaused
    (MyCanvas__uset_paused this (deref l_isPaused))
    return 0:i64
# jsig MyCanvas__m_keyPressedByDevice_2__pII i64 i64 i64 -> i64
fn MyCanvas__m_keyPressedByDevice_2__pII (this p_keyCode p_deviceId)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    let p_deviceId = (jI p_deviceId)
    local l_keyCode : i64 = p_keyCode
    local l_deviceId : i64 = p_deviceId
    return 0:i64
# jsig MyCanvas__m_keyRepeatedByDevice_2__pII i64 i64 i64 -> i64
fn MyCanvas__m_keyRepeatedByDevice_2__pII (this p_keyCode p_deviceId)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    let p_deviceId = (jI p_deviceId)
    local l_keyCode : i64 = p_keyCode
    local l_deviceId : i64 = p_deviceId
    return 0:i64
# jsig MyCanvas__m_keyReleasedByDevice_2__pII i64 i64 i64 -> i64
fn MyCanvas__m_keyReleasedByDevice_2__pII (this p_keyCode p_deviceId)
    returning i64
    let this = (jI this)
    let p_keyCode = (jI p_keyCode)
    let p_deviceId = (jI p_deviceId)
    local l_keyCode : i64 = p_keyCode
    local l_deviceId : i64 = p_deviceId
    return 0:i64
# jsig MyCanvas__m_pointerDragged_2__pII i64 i64 i64 -> i64
fn MyCanvas__m_pointerDragged_2__pII (this p_x p_y)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_pointerDragged_2__hII (MyCanvas__uget_touchME this) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyCanvas__m_pointerPressed_2__pII i64 i64 i64 -> i64
fn MyCanvas__m_pointerPressed_2__pII (this p_x p_y)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_pointerPressed_2__hII (MyCanvas__uget_touchME this) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyCanvas__m_pointerReleased_2__pII i64 i64 i64 -> i64
fn MyCanvas__m_pointerReleased_2__pII (this p_x p_y)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_pointerReleased_2__hII (MyCanvas__uget_touchME this) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig MyCanvas__m_nextSong_3__pOII__xSound_int_int i64 i64 i64 i64 -> i64
fn MyCanvas__m_nextSong_3__pOII__xSound_int_int (this p_nextSongSound p_leftVolume p_rightVolume)
    returning i64
    let this = (jI this)
    let p_nextSongSound = (jI p_nextSongSound)
    let p_leftVolume = (jI p_leftVolume)
    let p_rightVolume = (jI p_rightVolume)
    local l_nextSongSound : i64 = p_nextSongSound
    local l_leftVolume : i64 = p_leftVolume
    local l_rightVolume : i64 = p_rightVolume
    return 0:i64

