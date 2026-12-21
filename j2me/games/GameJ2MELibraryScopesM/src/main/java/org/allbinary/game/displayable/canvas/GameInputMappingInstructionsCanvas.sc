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
# jclass GameInputMappingInstructionsCanvas extends GameCommandCanvas
# jfield GameInputMappingInstructionsCanvas drawStringUtil TITLE instructions colorFillPaintable anchor
global GameInputMappingInstructionsCanvas__sinit = 0:i64
global GameInputMappingInstructionsCanvas__sv_DISPLAY = 0:i64
# jsig GameInputMappingInstructionsCanvas__sget_DISPLAY -> i64
fn GameInputMappingInstructionsCanvas__sget_DISPLAY ()
    returning i64
    (GameInputMappingInstructionsCanvas__clinit)
    return (deref GameInputMappingInstructionsCanvas__sv_DISPLAY)
# jsig GameInputMappingInstructionsCanvas__sset_DISPLAY i64 -> i64
fn GameInputMappingInstructionsCanvas__sset_DISPLAY (v)
    returning i64
    let v = (jI v)
    (GameInputMappingInstructionsCanvas__clinit)
    GameInputMappingInstructionsCanvas__sv_DISPLAY = v
    return v
global GameInputMappingInstructionsCanvas__sv_CLOSE = 0:i64
# jsig GameInputMappingInstructionsCanvas__sget_CLOSE -> i64
fn GameInputMappingInstructionsCanvas__sget_CLOSE ()
    returning i64
    (GameInputMappingInstructionsCanvas__clinit)
    return (deref GameInputMappingInstructionsCanvas__sv_CLOSE)
# jsig GameInputMappingInstructionsCanvas__sset_CLOSE i64 -> i64
fn GameInputMappingInstructionsCanvas__sset_CLOSE (v)
    returning i64
    let v = (jI v)
    (GameInputMappingInstructionsCanvas__clinit)
    GameInputMappingInstructionsCanvas__sv_CLOSE = v
    return v
global GameInputMappingInstructionsCanvas__sv_NAME = 0:i64
# jsig GameInputMappingInstructionsCanvas__sget_NAME -> i64
fn GameInputMappingInstructionsCanvas__sget_NAME ()
    returning i64
    (GameInputMappingInstructionsCanvas__clinit)
    return (deref GameInputMappingInstructionsCanvas__sv_NAME)
# jsig GameInputMappingInstructionsCanvas__sset_NAME i64 -> i64
fn GameInputMappingInstructionsCanvas__sset_NAME (v)
    returning i64
    let v = (jI v)
    (GameInputMappingInstructionsCanvas__clinit)
    GameInputMappingInstructionsCanvas__sv_NAME = v
    return v
# jsig GameInputMappingInstructionsCanvas__clinit -> i64
fn GameInputMappingInstructionsCanvas__clinit ()
    returning i64
    if ((deref GameInputMappingInstructionsCanvas__sinit) != 0:i64)
        return 0:i64
    GameInputMappingInstructionsCanvas__sinit = 1:i64
    (GameCommandCanvas__clinit)
    GameInputMappingInstructionsCanvas__sv_DISPLAY = (Command__new_4 (jr_str "Help") (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (Command__sget_SCREEN) 1:i64)
    GameInputMappingInstructionsCanvas__sv_CLOSE = (Command__new_4 (jr_str "Close") (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (Command__sget_SCREEN) 1:i64)
    GameInputMappingInstructionsCanvas__sv_NAME = (jr_str "GameInputMappingInstructionsCanvas")
    return 0:i64
# jsig GameInputMappingInstructionsCanvas__initFields i64 -> i64
fn GameInputMappingInstructionsCanvas__initFields (this)
    returning i64
    let this = (jI this)
    (GameInputMappingInstructionsCanvas__uset_drawStringUtil this (DrawStringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputMappingInstructionsCanvas__uset_TITLE this (jr_str "Input Instructions"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputMappingInstructionsCanvas__uset_instructions this (do (let ja1 = (jr_newArray 15:i64)) (jr_aput ja1 0:i64 (jr_str "Add Input Mapping:")) (jr_aput ja1 1:i64 (jr_str "1. Select the desired action by generating a currently defined input for a given action.")) (jr_aput ja1 2:i64 (jr_str "(Example: Press the '1' key to select the Fire action)")) (jr_aput ja1 3:i64 (jr_str "2. Make the newly desired input for the selected action.")) (jr_aput ja1 4:i64 (jr_str "(Example: Press 'f' to add it to the selected action)")) (jr_aput ja1 5:i64 (jr_str "Note: If the input is already mapped to another action then it will not be added. You")) (jr_aput ja1 6:i64 (jr_str "will need to deleted from the other action before adding it to another.")) (jr_aput ja1 7:i64 (jr_str "Warning: Not all keys map for a given platform and show as Unknown.")) (jr_aput ja1 8:i64 (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))) (jr_aput ja1 9:i64 (jr_str "Remove Input Mapping:")) (jr_aput ja1 10:i64 (jr_str "1. Select the desired action by generating a currently defined input for a given action.")) (jr_aput ja1 11:i64 (jr_str "(Example: Press the key '1' to select the Fire action)")) (jr_aput ja1 12:i64 (jr_str "2. Select a mapped input for the selected action.")) (jr_aput ja1 13:i64 (jr_str "(Example: Press the key '1' to select the '1' key input for the selected Fire action)")) (jr_aput ja1 14:i64 (jr_str "3. Press the Delete Key.")) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputMappingInstructionsCanvas__uset_anchor this (Anchor__sget_TOP_LEFT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameInputMappingInstructionsCanvas__init_2 i64 i64 i64 -> i64
fn GameInputMappingInstructionsCanvas__init_2 (this p_commandListener p_allBinaryGameLayerManager)
    returning i64
    let this = (jI this)
    let p_commandListener = (jI p_commandListener)
    let p_allBinaryGameLayerManager = (jI p_allBinaryGameLayerManager)
    local l_commandListener : i64 = p_commandListener
    local l_allBinaryGameLayerManager : i64 = p_allBinaryGameLayerManager
    (GameCommandCanvas__init_4 this (deref l_commandListener) (GameInputMappingInstructionsCanvas__sget_NAME) (jm_getBackgroundBasicColor_0 (deref l_allBinaryGameLayerManager)) (jm_getForegroundBasicColor_0 (deref l_allBinaryGameLayerManager)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputMappingInstructionsCanvas__initFields this)
    (jm_putF_3__hSOS (GameInputMappingInstructionsCanvas__uget_logUtil this) (jgetf_START (GameInputMappingInstructionsCanvas__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (GameInputMappingInstructionsCanvas__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputMappingInstructionsCanvas__uset_colorFillPaintable this (jm_getInstance_2__hUZ (ColorFillPaintableFactory__s_getInstance_0) (jm_getBackgroundBasicColor_0 (deref l_allBinaryGameLayerManager)) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameInputMappingInstructionsCanvas__new_2 i64 i64 -> i64
fn GameInputMappingInstructionsCanvas__new_2 (p_commandListener p_allBinaryGameLayerManager)
    returning i64
    let p_commandListener = (jI p_commandListener)
    let p_allBinaryGameLayerManager = (jI p_allBinaryGameLayerManager)
    (GameInputMappingInstructionsCanvas__clinit)
    local this : i64 = (jnew (deref jcid_GameInputMappingInstructionsCanvas) (deref jsize_GameInputMappingInstructionsCanvas))
    (GameInputMappingInstructionsCanvas__init_2 (deref this) p_commandListener p_allBinaryGameLayerManager)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameInputMappingInstructionsCanvas__m_initCommands_1__pO__xCommandListener i64 i64 -> i64
fn GameInputMappingInstructionsCanvas__m_initCommands_1__pO__xCommandListener (this p_cmdListener)
    returning i64
    let this = (jI this)
    let p_cmdListener = (jI p_cmdListener)
    local l_cmdListener : i64 = p_cmdListener
    (jm_removeAllCommands_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addCommand_1__hO this (GameInputMappingInstructionsCanvas__sget_CLOSE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setCommandListener_1__hO__xCommandListener this (deref l_cmdListener))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameInputMappingInstructionsCanvas__m_paint_1__pO__xGraphics i64 i64 -> i64
fn GameInputMappingInstructionsCanvas__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_process_1__hO__xGraphics (GameInputMappingInstructionsCanvas__uget_myFontProcessor this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paint_1__hO__xGraphics (GameInputMappingInstructionsCanvas__uget_colorFillPaintable this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_halfWidth : i64 = (jm_getLastHalfWidth_0 (GameInputMappingInstructionsCanvas__uget_displayInfo this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_beginWidth : i64 = (jishr (jm_stringWidth_1__hS (jm_getFont_0 (deref l_graphics)) (GameInputMappingInstructionsCanvas__uget_TITLE this)) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setColor_1__hU (deref l_graphics) (GameInputMappingInstructionsCanvas__uget_foregroundColor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawString_4__hSIUI (deref l_graphics) (GameInputMappingInstructionsCanvas__uget_TITLE this) (ji ((deref l_halfWidth) - (deref l_beginWidth))) (GameInputMappingInstructionsCanvas__uget_fontHeight this) (GameInputMappingInstructionsCanvas__uget_anchor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawCenterStrings_6__hOAIUIU (GameInputMappingInstructionsCanvas__uget_drawStringUtil this) (deref l_graphics) (GameInputMappingInstructionsCanvas__uget_instructions this) (jm_getLastWidth_0 (GameInputMappingInstructionsCanvas__uget_displayInfo this)) (GameInputMappingInstructionsCanvas__uget_fontHeight this) (deref l_halfWidth) (ji (3:i64 * (GameInputMappingInstructionsCanvas__uget_fontHeight this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameCommandCanvas__m_paint_1__hO__xGraphics this (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

