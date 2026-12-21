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
# jpackage org.allbinary.game.score.displayable
# jclass HighScoresCanvas extends GameCommandCanvas implements HighScoresResultsListener
# jfield HighScoresCanvas paintable highScoreCommandsFactory waitPaintable highScoresPaintable highScoresFactoryInterface colorFillPaintable highScoresHelper gameInfo highScoresCanvasInputProcessor currentCommand hasPainted
global HighScoresCanvas__sinit = 0:i64
global HighScoresCanvas__sv_NAME = 0:i64
# jsig HighScoresCanvas__sget_NAME -> i64
fn HighScoresCanvas__sget_NAME ()
    returning i64
    (HighScoresCanvas__clinit)
    return (deref HighScoresCanvas__sv_NAME)
# jsig HighScoresCanvas__sset_NAME i64 -> i64
fn HighScoresCanvas__sset_NAME (v)
    returning i64
    let v = (jI v)
    (HighScoresCanvas__clinit)
    HighScoresCanvas__sv_NAME = v
    return v
# jsig HighScoresCanvas__clinit -> i64
fn HighScoresCanvas__clinit ()
    returning i64
    if ((deref HighScoresCanvas__sinit) != 0:i64)
        return 0:i64
    HighScoresCanvas__sinit = 1:i64
    (GameCommandCanvas__clinit)
    HighScoresCanvas__sv_NAME = (jr_str "HighScoresCanvas")
    return 0:i64
# jsig HighScoresCanvas__initFields i64 -> i64
fn HighScoresCanvas__initFields (this)
    returning i64
    let this = (jI this)
    (HighScoresCanvas__uset_paintable this (NullPaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoresCanvas__uset_highScoreCommandsFactory this (HighScoreCommandsFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoresCanvas__uset_waitPaintable this (SimpleTextPaintable__new_2 (jgetf_PLEASE_WAIT_FOR_SERVER (HighScoresCanvas__uget_commonStrings this)) (jgetf_WHITE (BasicColorFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoresCanvas__uset_highScoresHelper this (HighScoresHelperBase__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoresCanvas__uset_currentCommand this (jr_aget (jgetf_HIGH_SCORE_COMMANDS (HighScoresCanvas__uget_highScoreCommandsFactory this)) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoresCanvas__uset_hasPainted this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoresCanvas__init_6 i64 i64 i64 i64 i64 i64 i64 -> i64
fn HighScoresCanvas__init_6 (this p_commandListener p_allBinaryGameLayerManager p_gameInfo p_paintable p_highScoresFactoryInterface p_highScoresCanvasInputProcessorFactoryInterface)
    returning i64
    let this = (jI this)
    let p_commandListener = (jI p_commandListener)
    let p_allBinaryGameLayerManager = (jI p_allBinaryGameLayerManager)
    let p_gameInfo = (jI p_gameInfo)
    let p_paintable = (jI p_paintable)
    let p_highScoresFactoryInterface = (jI p_highScoresFactoryInterface)
    let p_highScoresCanvasInputProcessorFactoryInterface = (jI p_highScoresCanvasInputProcessorFactoryInterface)
    local l_commandListener : i64 = p_commandListener
    local l_allBinaryGameLayerManager : i64 = p_allBinaryGameLayerManager
    local l_gameInfo : i64 = p_gameInfo
    local l_paintable : i64 = p_paintable
    local l_highScoresFactoryInterface : i64 = p_highScoresFactoryInterface
    local l_highScoresCanvasInputProcessorFactoryInterface : i64 = p_highScoresCanvasInputProcessorFactoryInterface
    (GameCommandCanvas__init_4 this (deref l_commandListener) (HighScoresCanvas__sget_NAME) (jm_getBackgroundBasicColor_0 (deref l_allBinaryGameLayerManager)) (jm_getForegroundBasicColor_0 (deref l_allBinaryGameLayerManager)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoresCanvas__initFields this)
    (jm_putF_3__hSOS (HighScoresCanvas__uget_logUtil this) (jgetf_START (HighScoresCanvas__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (HighScoresCanvas__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoresCanvas__uset_highScoresPaintable this (deref l_paintable))
    (HighScoresCanvas__uset_highScoresFactoryInterface this (deref l_highScoresFactoryInterface))
    (HighScoresCanvas__uset_highScoresCanvasInputProcessor this (jm_getInstance_1__hO (deref l_highScoresCanvasInputProcessorFactoryInterface) this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoresCanvas__uset_gameInfo this (deref l_gameInfo))
    (jm_setBasicColorP_1__hU (HighScoresCanvas__uget_waitPaintable this) (jm_getForegroundBasicColor_0 (deref l_allBinaryGameLayerManager)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_1__hU (jm_getHighScoresPaintable_0 this) (jm_getForegroundBasicColor_0 (deref l_allBinaryGameLayerManager)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoresCanvas__uset_colorFillPaintable this (jm_getInstance_2__hUZ (ColorFillPaintableFactory__s_getInstance_0) (jm_getBackgroundBasicColor_0 (deref l_allBinaryGameLayerManager)) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jr_alen (jm_getHighScoresArray_0 (HighScoresCanvas__uget_highScoresHelper this))) == (jr_alen (jgetf_NO_HIGH_SCORES (NoHighScoresFactory__s_getInstance_0))))))
        (jm_setPaintable_1__hO this (HighScoresCanvas__uget_waitPaintable this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_putF_3__hSOS (HighScoresCanvas__uget_logUtil this) (jr_str "Show HighScores that are already loaded") this (jgetf_CONSTRUCTOR (HighScoresCanvas__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_updateCommand_1__hO this (HighScoresCanvas__uget_currentCommand this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setPaintable_1__hO this (jm_getHighScoresPaintable_0 this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_runTask_1__hO__xHighScoreRunnable (SecondaryThreadPool__s_getInstance_0) (HighScoreRunnable__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoresCanvas__new_6 i64 i64 i64 i64 i64 i64 -> i64
fn HighScoresCanvas__new_6 (p_commandListener p_allBinaryGameLayerManager p_gameInfo p_paintable p_highScoresFactoryInterface p_highScoresCanvasInputProcessorFactoryInterface)
    returning i64
    let p_commandListener = (jI p_commandListener)
    let p_allBinaryGameLayerManager = (jI p_allBinaryGameLayerManager)
    let p_gameInfo = (jI p_gameInfo)
    let p_paintable = (jI p_paintable)
    let p_highScoresFactoryInterface = (jI p_highScoresFactoryInterface)
    let p_highScoresCanvasInputProcessorFactoryInterface = (jI p_highScoresCanvasInputProcessorFactoryInterface)
    (HighScoresCanvas__clinit)
    local this : i64 = (jnew (deref jcid_HighScoresCanvas) (deref jsize_HighScoresCanvas))
    (HighScoresCanvas__init_6 (deref this) p_commandListener p_allBinaryGameLayerManager p_gameInfo p_paintable p_highScoresFactoryInterface p_highScoresCanvasInputProcessorFactoryInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HighScoresCanvas__m_initCommands_1__pO__xCommandListener i64 i64 -> i64
fn HighScoresCanvas__m_initCommands_1__pO__xCommandListener (this p_cmdListener)
    returning i64
    let this = (jI this)
    let p_cmdListener = (jI p_cmdListener)
    local l_cmdListener : i64 = p_cmdListener
    (jm_removeAllCommands_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addCommand_1__hU this (jgetf_CLOSE_AND_SHOW_GAME_CANVAS (GameCommandsFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setCommandListener_1__hO__xCommandListener this (deref l_cmdListener))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoresCanvas__m_open_0 i64 -> i64
fn HighScoresCanvas__m_open_0 (this)
    returning i64
    let this = (jI this)
    (GameCommandCanvas__m_open_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_open_0 (HighScoresCanvas__uget_highScoresCanvasInputProcessor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoresCanvas__m_close_0 i64 -> i64
fn HighScoresCanvas__m_close_0 (this)
    returning i64
    let this = (jI this)
    (GameCommandCanvas__m_close_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_close_0 (HighScoresCanvas__uget_highScoresCanvasInputProcessor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoresCanvas__m_paint_1__pO__xGraphics i64 i64 -> i64
fn HighScoresCanvas__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_paint_1__hO__xGraphics (HighScoresCanvas__uget_colorFillPaintable this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paint_1__hO__xGraphics (HighScoresCanvas__uget_paintable this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((HighScoresCanvas__uget_waitPaintable this) != (HighScoresCanvas__uget_paintable this))))
        (jm_paint_1__hO__xGraphics (HighScoresCanvas__uget_highScoresCanvasInputProcessor this) (deref l_graphics))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (GameCommandCanvas__m_paint_1__hO__xGraphics this (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoresCanvas__uset_hasPainted this 1:i64)
    return 0:i64
# jsig HighScoresCanvas__m_executeUpdate_0 i64 -> i64
fn HighScoresCanvas__m_executeUpdate_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_fetchHighScores_2__hOO (HighScoresCanvas__uget_highScoresFactoryInterface this) (jm_getGameInfo_0 this) this)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (HighScoresCanvas__uget_logUtil this) (jgetf_EXCEPTION (HighScoresCanvas__uget_commonStrings this)) this (jgetf_UPDATE (HighScoresCanvas__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoresCanvas__m_getHighScoresPaintable_0 i64 -> i64
fn HighScoresCanvas__m_getHighScoresPaintable_0 (this)
    returning i64
    let this = (jI this)
    return (HighScoresCanvas__uget_highScoresPaintable this)
# jsig HighScoresCanvas__m_setHighScoresArray_1__pA__xHighScoresA i64 i64 -> i64
fn HighScoresCanvas__m_setHighScoresArray_1__pA__xHighScoresA (this p_highScoresArray)
    returning i64
    let this = (jI this)
    let p_highScoresArray = (jI p_highScoresArray)
    local l_highScoresArray : i64 = p_highScoresArray
    loop ()
        if (jt (jb ((deref l_highScoresArray) != 0:i64)))
            (jm_putF_3__hSOS (HighScoresCanvas__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jgetf_START (HighScoresCanvas__uget_commonStrings this))) (jr_alen (deref l_highScoresArray)))) this (jr_str "setHighScoresArray"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_putF_3__hSOS (HighScoresCanvas__uget_logUtil this) (jgetf_START (HighScoresCanvas__uget_commonStrings this)) this (jr_str "setHighScoresArray"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_setHighScoresArray_1__hA__xHighScoresA (HighScoresCanvas__uget_highScoresHelper this) (deref l_highScoresArray))
        if ((deref jexc) != 0:i64)
            break;
        (jm_updateCommand_1__hO this (HighScoresCanvas__uget_currentCommand this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setPaintable_1__hO this (jm_getHighScoresPaintable_0 this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (HighScoresCanvas__uget_logUtil this) (jgetf_EXCEPTION (HighScoresCanvas__uget_commonStrings this)) this (jgetf_UPDATE (HighScoresCanvas__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoresCanvas__m_updateCommand_1__pO__xCommand i64 i64 -> i64
fn HighScoresCanvas__m_updateCommand_1__pO__xCommand (this p_command)
    returning i64
    let this = (jI this)
    let p_command = (jI p_command)
    local l_command : i64 = p_command
    (jm_putF_3__hSOS (HighScoresCanvas__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_START (HighScoresCanvas__uget_commonStrings this))) (jm_toString_1__hO__xCommand (HighScoresCanvas__uget_stringUtil this) (deref l_command)))) this (jgetf_UPDATE (HighScoresCanvas__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameCommandsFactory : i64 = (GameCommandsFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isHighScoreCommand_1__hO__xCommand (HighScoresCanvas__uget_highScoreCommandsFactory this) (deref l_command)))
        local l_index : i64 = (jm_getIndex_1__hO__xCommand (HighScoresCanvas__uget_highScoreCommandsFactory this) (deref l_command))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_nextIndex : i64 = (ji ((deref l_index) + 1:i64))
        local l_highScoresArray : i64 = (jm_getHighScoresArray_0 (HighScoresCanvas__uget_highScoresHelper this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_nextIndex) >= (jr_alen (deref l_highScoresArray)))))
            l_nextIndex = 0:i64
            _;
        if (jt (jb ((jr_alen (deref l_highScoresArray)) > 0:i64)))
            (jm_setHighScores_1__hO (jm_getHighScoresPaintable_0 this) (jr_aget (deref l_highScoresArray) (deref l_index)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (jm_setHighScores_1__hU (jm_getHighScoresPaintable_0 this) (NullHighScoresSingletonFactory__s_getInstance_0))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        if (jt (jb ((deref l_index) != (deref l_nextIndex))))
            (jm_removeAllCommands_0 this)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_addCommand_1__hU this (jgetf_CLOSE_AND_SHOW_GAME_CANVAS (deref l_gameCommandsFactory)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_addCommand_1__hU this (jr_aget (jgetf_HIGH_SCORE_COMMANDS (HighScoresCanvas__uget_highScoreCommandsFactory this)) (deref l_nextIndex)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    (HighScoresCanvas__uset_currentCommand this (deref l_command))
    (jm_close_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameCommandCanvas__m_initMenu_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_open_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_onChangeRepaint_1__hO (HighScoresCanvas__uget_repaintBehavior this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoresCanvas__m_getGameInfo_0 i64 -> i64
fn HighScoresCanvas__m_getGameInfo_0 (this)
    returning i64
    let this = (jI this)
    return (HighScoresCanvas__uget_gameInfo this)
# jsig HighScoresCanvas__m_setPaintable_1__pO__xPaintable i64 i64 -> i64
fn HighScoresCanvas__m_setPaintable_1__pO__xPaintable (this p_paintable)
    returning i64
    let this = (jI this)
    let p_paintable = (jI p_paintable)
    local l_paintable : i64 = p_paintable
    (HighScoresCanvas__uset_paintable this (deref l_paintable))
    (jm_onChangeRepaint_1__hO (HighScoresCanvas__uget_repaintBehavior this) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

