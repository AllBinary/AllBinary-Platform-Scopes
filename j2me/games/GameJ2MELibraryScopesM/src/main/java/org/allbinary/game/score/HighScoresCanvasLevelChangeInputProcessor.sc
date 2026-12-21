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
# jpackage org.allbinary.game.score
# jclass HighScoresCanvasLevelChangeInputProcessor extends HighScoresCanvasInputProcessor implements UpdateMyFontInterface
# jfield HighScoresCanvasLevelChangeInputProcessor displayInfoSingleton INSTRUCTIONS myFontProcessor anchor fontHeight
global HighScoresCanvasLevelChangeInputProcessor__sinit = 0:i64
# jsig HighScoresCanvasLevelChangeInputProcessor__clinit -> i64
fn HighScoresCanvasLevelChangeInputProcessor__clinit ()
    returning i64
    if ((deref HighScoresCanvasLevelChangeInputProcessor__sinit) != 0:i64)
        return 0:i64
    HighScoresCanvasLevelChangeInputProcessor__sinit = 1:i64
    (HighScoresCanvasInputProcessor__clinit)
    return 0:i64
# jsig HighScoresCanvasLevelChangeInputProcessor__initFields i64 -> i64
fn HighScoresCanvasLevelChangeInputProcessor__initFields (this)
    returning i64
    let this = (jI this)
    (HighScoresCanvasLevelChangeInputProcessor__uset_displayInfoSingleton this (DisplayInfoSingleton__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoresCanvasLevelChangeInputProcessor__uset_INSTRUCTIONS this (jr_str "(Right = Next Track, Left = Previous Track)"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoresCanvasLevelChangeInputProcessor__uset_myFontProcessor this (UpdateMyFontProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoresCanvasLevelChangeInputProcessor__uset_anchor this (Anchor__sget_TOP_LEFT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoresCanvasLevelChangeInputProcessor__uset_fontHeight this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoresCanvasLevelChangeInputProcessor__init_1 i64 i64 -> i64
fn HighScoresCanvasLevelChangeInputProcessor__init_1 (this p_highScoresCanvas)
    returning i64
    let this = (jI this)
    let p_highScoresCanvas = (jI p_highScoresCanvas)
    local l_highScoresCanvas : i64 = p_highScoresCanvas
    (HighScoresCanvasInputProcessor__init_1 this (deref l_highScoresCanvas))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoresCanvasLevelChangeInputProcessor__initFields this)
    return 0:i64
# jsig HighScoresCanvasLevelChangeInputProcessor__new_1 i64 -> i64
fn HighScoresCanvasLevelChangeInputProcessor__new_1 (p_highScoresCanvas)
    returning i64
    let p_highScoresCanvas = (jI p_highScoresCanvas)
    (HighScoresCanvasLevelChangeInputProcessor__clinit)
    local this : i64 = (jnew (deref jcid_HighScoresCanvasLevelChangeInputProcessor) (deref jsize_HighScoresCanvasLevelChangeInputProcessor))
    (HighScoresCanvasLevelChangeInputProcessor__init_1 (deref this) p_highScoresCanvas)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HighScoresCanvasLevelChangeInputProcessor__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn HighScoresCanvasLevelChangeInputProcessor__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_font : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoresCanvasLevelChangeInputProcessor__uset_fontHeight this (jm_getHeight_0 (deref l_font)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoresCanvasLevelChangeInputProcessor__uset_myFontProcessor this (MyFontProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoresCanvasLevelChangeInputProcessor__m_open_0 i64 -> i64
fn HighScoresCanvasLevelChangeInputProcessor__m_open_0 (this)
    returning i64
    let this = (jI this)
    (jm_addListener_1__hO (GameKeyEventHandler__s_getInstance_0) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoresCanvasLevelChangeInputProcessor__m_close_0 i64 -> i64
fn HighScoresCanvasLevelChangeInputProcessor__m_close_0 (this)
    returning i64
    let this = (jI this)
    (jm_removeListener_1__hO (GameKeyEventHandler__s_getInstance_0) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoresCanvasLevelChangeInputProcessor__m_update_0 i64 -> i64
fn HighScoresCanvasLevelChangeInputProcessor__m_update_0 (this)
    returning i64
    let this = (jI this)
    local l_list : i64 = (jm_getGameKeyEventList_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N80030 : bool = true
    loop ()
        if (not (deref jfirst_N80030))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N80030 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_anyType : i64 = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        local l_key : i64 = (GameKeyEventUtil__s_getKey_1__hO__xAny (deref l_anyType))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_key) == (Canvas__sget_RIGHT))))
            (jm_nextGameLevel_0 (jm_getGameInfo_0 (jm_getHighScoresCanvas_0 this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            if (jt (jb ((deref l_key) == (Canvas__sget_LEFT))))
                (jm_previousGameLevel_0 (jm_getGameInfo_0 (jm_getHighScoresCanvas_0 this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        (jm_executeUpdate_0 (jm_getHighScoresCanvas_0 this))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoresCanvasLevelChangeInputProcessor__m_paint_1__pO__xGraphics i64 i64 -> i64
fn HighScoresCanvasLevelChangeInputProcessor__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_process_1__hO__xGraphics (HighScoresCanvasLevelChangeInputProcessor__uget_myFontProcessor this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_width : i64 = (jm_getLastWidth_0 (HighScoresCanvasLevelChangeInputProcessor__uget_displayInfoSingleton this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_topScoresWidth : i64 = (jishr (jm_stringWidth_1__hS (jm_getFont_0 (deref l_graphics)) (HighScoresCanvasLevelChangeInputProcessor__uget_INSTRUCTIONS this)) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawString_4__hSIII (deref l_graphics) (HighScoresCanvasLevelChangeInputProcessor__uget_INSTRUCTIONS this) (ji ((jishr (deref l_width) 1:i64) - (deref l_topScoresWidth))) (ji ((HighScoresCanvasLevelChangeInputProcessor__uget_fontHeight this) * 2:i64)) (HighScoresCanvasLevelChangeInputProcessor__uget_anchor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

