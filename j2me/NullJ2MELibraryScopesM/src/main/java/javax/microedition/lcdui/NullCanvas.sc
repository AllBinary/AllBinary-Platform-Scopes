# Generated Code Do Not Modify
# jpackage javax.microedition.lcdui
# jclass NullCanvas extends Canvas
global NullCanvas__sinit = 0:i64
global NullCanvas__sv_NULL_CANVAS = 0:i64
# jsig NullCanvas__sget_NULL_CANVAS -> i64
fn NullCanvas__sget_NULL_CANVAS ()
    returning i64
    (NullCanvas__clinit)
    return (deref NullCanvas__sv_NULL_CANVAS)
# jsig NullCanvas__sset_NULL_CANVAS i64 -> i64
fn NullCanvas__sset_NULL_CANVAS (v)
    returning i64
    let v = (jI v)
    (NullCanvas__clinit)
    NullCanvas__sv_NULL_CANVAS = v
    return v
# jsig NullCanvas__clinit -> i64
fn NullCanvas__clinit ()
    returning i64
    if ((deref NullCanvas__sinit) != 0:i64)
        return 0:i64
    NullCanvas__sinit = 1:i64
    (Canvas__clinit)
    NullCanvas__sv_NULL_CANVAS = (NullCanvas__new_0)
    return 0:i64
# jsig NullCanvas__initFields i64 -> i64
fn NullCanvas__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullCanvas__init_0 i64 -> i64
fn NullCanvas__init_0 (this)
    returning i64
    let this = (jI this)
    (Canvas__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NullCanvas__initFields this)
    return 0:i64
# jsig NullCanvas__new_0 -> i64
fn NullCanvas__new_0 ()
    returning i64
    (NullCanvas__clinit)
    local this : i64 = (jnew (deref jcid_NullCanvas) (deref jsize_NullCanvas))
    (NullCanvas__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullCanvas__m_setFullScreenMode_1__pZ i64 i64 -> i64
fn NullCanvas__m_setFullScreenMode_1__pZ (this p_mode)
    returning i64
    let this = (jI this)
    let p_mode = (jI p_mode)
    local l_mode : i64 = p_mode
    return 0:i64
# jsig NullCanvas__m_sizeChanged_2__pII i64 i64 i64 -> i64
fn NullCanvas__m_sizeChanged_2__pII (this p_w p_h)
    returning i64
    let this = (jI this)
    let p_w = (jI p_w)
    let p_h = (jI p_h)
    local l_w : i64 = p_w
    local l_h : i64 = p_h
    return 0:i64
# jsig NullCanvas__m_getCommandStack_0 i64 -> i64
fn NullCanvas__m_getCommandStack_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullCanvas__m_isCommand_1__pO__xCommand i64 i64 -> i64
fn NullCanvas__m_isCommand_1__pO__xCommand (this p_command)
    returning i64
    let this = (jI this)
    let p_command = (jI p_command)
    local l_command : i64 = p_command
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullCanvas__m_addCommand_1__pO__xCommand i64 i64 -> i64
fn NullCanvas__m_addCommand_1__pO__xCommand (this p_command)
    returning i64
    let this = (jI this)
    let p_command = (jI p_command)
    local l_command : i64 = p_command
    return 0:i64
# jsig NullCanvas__m_removeCommand_1__pO__xCommand i64 i64 -> i64
fn NullCanvas__m_removeCommand_1__pO__xCommand (this p_command)
    returning i64
    let this = (jI this)
    let p_command = (jI p_command)
    local l_command : i64 = p_command
    return 0:i64
# jsig NullCanvas__m_removeAllCommands_0 i64 -> i64
fn NullCanvas__m_removeAllCommands_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullCanvas__m_setCommandListener_1__pO__xCommandListener i64 i64 -> i64
fn NullCanvas__m_setCommandListener_1__pO__xCommandListener (this p_l)
    returning i64
    let this = (jI this)
    let p_l = (jI p_l)
    local l_l : i64 = p_l
    return 0:i64
# jsig NullCanvas__m_getCustomCommandListener_0 i64 -> i64
fn NullCanvas__m_getCustomCommandListener_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullCanvas__m_isPaused_0 i64 -> i64
fn NullCanvas__m_isPaused_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullCanvas__m_removePauseCommand_0 i64 -> i64
fn NullCanvas__m_removePauseCommand_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullCanvas__m_pause_0 i64 -> i64
fn NullCanvas__m_pause_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullCanvas__m_unPause_0 i64 -> i64
fn NullCanvas__m_unPause_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullCanvas__m_process_0 i64 -> i64
fn NullCanvas__m_process_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullCanvas__m_paint_1__pO__xGraphics i64 i64 -> i64
fn NullCanvas__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64
# jsig NullCanvas__m_destroy_0 i64 -> i64
fn NullCanvas__m_destroy_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullCanvas__m_setPaused_1__pZ i64 i64 -> i64
fn NullCanvas__m_setPaused_1__pZ (this p_isPaused)
    returning i64
    let this = (jI this)
    let p_isPaused = (jI p_isPaused)
    local l_isPaused : i64 = p_isPaused
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NullCanvas__m_pointerDragged_2__pII i64 i64 i64 -> i64
fn NullCanvas__m_pointerDragged_2__pII (this p_x p_y)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    return 0:i64
# jsig NullCanvas__m_pointerPressed_2__pII i64 i64 i64 -> i64
fn NullCanvas__m_pointerPressed_2__pII (this p_x p_y)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    return 0:i64
# jsig NullCanvas__m_pointerReleased_2__pII i64 i64 i64 -> i64
fn NullCanvas__m_pointerReleased_2__pII (this p_x p_y)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    return 0:i64

