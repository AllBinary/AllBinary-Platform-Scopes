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
# jpackage org.allbinary.graphics.canvas.transition.progress
# jclass ProgressCanvas extends RunnableCanvas implements PaintableInterface UpdateMyFontInterface
# jfield ProgressCanvas hasPainted backgroundBasicColor GAUGE_PAINTABLE maxValue gauge TEXT updateMyFontProcessor myFontProcessor allbinaryMidlet value text background paintable inProgress IN_GAME_PROCESSOR inGameProcessor progressEndListener backgroundLabel START_BACKGROUND ADD_PORTION ADD_EARLY_PORTION
global ProgressCanvas__sinit = 0:i64
# jsig ProgressCanvas__clinit -> i64
fn ProgressCanvas__clinit ()
    returning i64
    if ((deref ProgressCanvas__sinit) != 0:i64)
        return 0:i64
    ProgressCanvas__sinit = 1:i64
    (RunnableCanvas__clinit)
    return 0:i64
# jsig ProgressCanvas__initFields i64 -> i64
fn ProgressCanvas__initFields (this)
    returning i64
    let this = (jI this)
    (ProgressCanvas__uset_GAUGE_PAINTABLE this (ProgressPaintable__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProgressCanvas__uset_maxValue this (jd 100.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProgressCanvas__uset_TEXT this (jgetf_LOADING (ProgressCanvas__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProgressCanvas__uset_updateMyFontProcessor this (UpdateMyFontProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProgressCanvas__uset_myFontProcessor this (ProgressCanvas__uget_updateMyFontProcessor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProgressCanvas__uset_allbinaryMidlet this (AllBinaryMidlet__s_getNullInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProgressCanvas__uset_text this (ProgressCanvas__uget_TEXT this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProgressCanvas__uset_background this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProgressCanvas__uset_paintable this (ProgressCanvas__uget_GAUGE_PAINTABLE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProgressCanvas__uset_inProgress this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProgressCanvas__uset_IN_GAME_PROCESSOR this (ProgressCanvas_1__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProgressCanvas__uset_inGameProcessor this (Processor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProgressCanvas__uset_progressEndListener this (ProgressEndListener__sget_instance))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProgressCanvas__uset_backgroundLabel this (jr_str "Background AI Game Loading..."))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProgressCanvas__uset_START_BACKGROUND this (jr_str "startBackground"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProgressCanvas__uset_ADD_PORTION this (jr_str "addPortion"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProgressCanvas__uset_ADD_EARLY_PORTION this (jr_str "addEarlyPortion"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ProgressCanvas__init_3 i64 i64 i64 i64 -> i64
fn ProgressCanvas__init_3 (this p_title p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let this = (jI this)
    let p_title = (jI p_title)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    local l_title : i64 = p_title
    local l_backgroundBasicColor : i64 = p_backgroundBasicColor
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    (RunnableCanvas__init_3 this (NullCommandListener__sget_NULL_COMMAND_LISTENER) (jgetf_EMPTY_CHILD_NAME_LIST (CanvasStrings__s_getInstance_0)) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProgressCanvas__initFields this)
    (ProgressCanvas__uset_backgroundBasicColor this (deref l_backgroundBasicColor))
    (ProgressCanvas__uset_gauge this (ABCustomGaugeItem__new_5 (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (jr_d2i (ProgressCanvas__uget_maxValue this)) 0:i64 (deref l_backgroundBasicColor) (deref l_foregroundBasicColor)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ProgressCanvas__new_3 i64 i64 i64 -> i64
fn ProgressCanvas__new_3 (p_title p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let p_title = (jI p_title)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    (ProgressCanvas__clinit)
    local this : i64 = (jnew (deref jcid_ProgressCanvas) (deref jsize_ProgressCanvas))
    (ProgressCanvas__init_3 (deref this) p_title p_backgroundBasicColor p_foregroundBasicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ProgressCanvas__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn ProgressCanvas__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_font : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHeight_1__hI (ProgressCanvas__uget_gauge this) (ji ((jm_getHeight_0 (deref l_font)) + 2:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProgressCanvas__uset_myFontProcessor this (MyFontProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ProgressCanvas__m_init_1__pO__xAllBinaryMidlet i64 i64 -> i64
fn ProgressCanvas__m_init_1__pO__xAllBinaryMidlet (this p_gameMidlet)
    returning i64
    let this = (jI this)
    let p_gameMidlet = (jI p_gameMidlet)
    local l_gameMidlet : i64 = p_gameMidlet
    (ProgressCanvas__uset_allbinaryMidlet this (deref l_gameMidlet))
    return 0:i64
# jsig ProgressCanvas__m_update_1__pO__xGraphics i64 i64 -> i64
fn ProgressCanvas__m_update_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64
# jsig ProgressCanvas__m_initCommands_1__pO__xCommandListener i64 i64 -> i64
fn ProgressCanvas__m_initCommands_1__pO__xCommandListener (this p_cmdListener)
    returning i64
    let this = (jI this)
    let p_cmdListener = (jI p_cmdListener)
    local l_cmdListener : i64 = p_cmdListener
    return 0:i64
# jsig ProgressCanvas__m_getMaxValue_0 i64 -> i64
fn ProgressCanvas__m_getMaxValue_0 (this)
    returning i64
    let this = (jI this)
    return (ProgressCanvas__uget_maxValue this)
# jsig ProgressCanvas__m_start_0 i64 -> i64
fn ProgressCanvas__m_start_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (ProgressCanvas__uget_logUtil this) (jgetf_START (ProgressCanvas__uget_commonStrings this)) this (jgetf_START_METHOD_NAME (ProgressCanvas__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBackground_1__hZ this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHeight_1__hI (ProgressCanvas__uget_gauge this) 30:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLabel_1__hS (ProgressCanvas__uget_gauge this) (jgetf_PLEASE_WAIT (ProgressCanvas__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS this (ProgressCanvas__uget_TEXT this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setValue_1__hI this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProgressCanvas__uset_inGameProcessor this (Processor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProgressCanvas__uset_paintable this (ProgressCanvas__uget_GAUGE_PAINTABLE this))
    (ProgressCanvas__uset_inProgress this 1:i64)
    return 0:i64
# jsig ProgressCanvas__m_startBackground_1__pZ i64 i64 -> i64
fn ProgressCanvas__m_startBackground_1__pZ (this p_background)
    returning i64
    let this = (jI this)
    let p_background = (jI p_background)
    local l_background : i64 = p_background
    (jm_putF_3__hSOS (ProgressCanvas__uget_logUtil this) (jgetf_START (ProgressCanvas__uget_commonStrings this)) this (ProgressCanvas__uget_START_BACKGROUND this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBackground_1__hZ this (deref l_background))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProgressCanvas__uset_myFontProcessor this (ProgressCanvas__uget_updateMyFontProcessor this))
    (jm_setLabel_1__hS (ProgressCanvas__uget_gauge this) (ProgressCanvas__uget_backgroundLabel this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS this (ProgressCanvas__uget_TEXT this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setValue_1__hI this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProgressCanvas__uset_inGameProcessor this (Processor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProgressCanvas__uset_paintable this (ProgressCanvas__uget_GAUGE_PAINTABLE this))
    return 0:i64
# jsig ProgressCanvas__m_endActual_0 i64 -> i64
fn ProgressCanvas__m_endActual_0 (this)
    returning i64
    let this = (jI this)
    (jm_commandAction_2__hUU (ProgressCanvas__uget_allbinaryMidlet this) (jgetf_SHOW_GAME_CANVAS (GameCommandsFactory__s_getInstance_0)) (NullCanvas__sget_NULL_CANVAS))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProgressCanvas__uset_inProgress this 0:i64)
    (jm_inGame_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ProgressCanvas__m_inGame_0 i64 -> i64
fn ProgressCanvas__m_inGame_0 (this)
    returning i64
    let this = (jI this)
    (jm_onEndEvent_0 (ProgressCanvas__uget_progressEndListener this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProgressCanvas__uset_inGameProcessor this (ProgressCanvas__uget_IN_GAME_PROCESSOR this))
    return 0:i64
# jsig ProgressCanvas__m_end_0 i64 -> i64
fn ProgressCanvas__m_end_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (ProgressCanvas__uget_logUtil this) (jgetf_START (ProgressCanvas__uget_commonStrings this)) this (jgetf_END_METHOD_NAME (ProgressCanvas__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setValue_1__hD (ProgressCanvas__uget_gauge this) (jm_getMaxValue_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_endActual_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProgressCanvas__uset_paintable this (NullPaintable__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ProgressCanvas__m_endFromInitialLazyLoadingComplete_0 i64 -> i64
fn ProgressCanvas__m_endFromInitialLazyLoadingComplete_0 (this)
    returning i64
    let this = (jI this)
    (jm_onEndEvent_0 (ProgressCanvas__uget_progressEndListener this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setValue_1__hD (ProgressCanvas__uget_gauge this) (jm_getMaxValue_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProgressCanvas__uset_inGameProcessor this (ProgressCanvas__uget_IN_GAME_PROCESSOR this))
    return 0:i64
# jsig ProgressCanvas__m_isInGame_0 i64 -> i64
fn ProgressCanvas__m_isInGame_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((ProgressCanvas__uget_inGameProcessor this) == (ProgressCanvas__uget_IN_GAME_PROCESSOR this))))
        return 1:i64
    return 0:i64
# jsig ProgressCanvas__m_endIfPaintedSinceStart_0 i64 -> i64
fn ProgressCanvas__m_endIfPaintedSinceStart_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ProgressCanvas__m_addEarlyPortion_3__pISI i64 i64 i64 i64 -> i64
fn ProgressCanvas__m_addEarlyPortion_3__pISI (this p_value p_text p_index)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    let p_text = (jI p_text)
    let p_index = (jI p_index)
    local l_value : i64 = p_value
    local l_text : i64 = p_text
    local l_index : i64 = p_index
    (jm_setText_1__hS this (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (deref l_text)) (jm_toString_0 (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) (deref l_index))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setValue_1__hU (ProgressCanvas__uget_gauge this) (jd2f (jd ((jf (jm_getValue_0 (ProgressCanvas__uget_gauge this))) + (jf (jd2f (jd ((jf (jm_getMaxValue_0 this)) / (jf (jd2f (jl2d (deref l_value))))))))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ProgressCanvas__m_addPortion_3__pISI i64 i64 i64 i64 -> i64
fn ProgressCanvas__m_addPortion_3__pISI (this p_value p_text p_index)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    let p_text = (jI p_text)
    let p_index = (jI p_index)
    local l_value : i64 = p_value
    local l_text : i64 = p_text
    local l_index : i64 = p_index
    (jm_setText_1__hS this (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (deref l_text)) (jm_toString_0 (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) (deref l_index))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PreLogUtil__s_put_3__hSOS (ProgressCanvas__uget_text this) this (ProgressCanvas__uget_ADD_PORTION this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setValue_1__hU (ProgressCanvas__uget_gauge this) (jd2f (jd ((jf (jm_getValue_0 (ProgressCanvas__uget_gauge this))) + (jf (jd2f (jd ((jf (jm_getMaxValue_0 this)) / (jf (jd2f (jl2d (deref l_value))))))))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ProgressCanvas__m_addNormalPortion_2__pIS i64 i64 i64 -> i64
fn ProgressCanvas__m_addNormalPortion_2__pIS (this p_value p_text)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    let p_text = (jI p_text)
    local l_value : i64 = p_value
    local l_text : i64 = p_text
    if (jt (jb ((ProgressCanvas__uget_text this) != (deref l_text))))
        (PreLogUtil__s_put_3__hSOS (deref l_text) this (ProgressCanvas__uget_ADD_PORTION this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_setText_1__hS this (deref l_text))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setValue_1__hU (ProgressCanvas__uget_gauge this) (jd2f (jd ((jf (jm_getValue_0 (ProgressCanvas__uget_gauge this))) + (jf (jd2f (jd ((jf (jm_getMaxValue_0 this)) / (jf (jd2f (jl2d (deref l_value))))))))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ProgressCanvas__m_setValue_1__pI i64 i64 -> i64
fn ProgressCanvas__m_setValue_1__pI (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    (ProgressCanvas__uset_value this (jd2f (jl2d (deref l_value))))
    (jm_setValue_1__hD (ProgressCanvas__uget_gauge this) (jd2f (jl2d (deref l_value))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ProgressCanvas__m_paint_1__pO__xGraphics i64 i64 -> i64
fn ProgressCanvas__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_paint_1__hO__xGraphics (ProgressCanvas__uget_paintable this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ProgressCanvas__m_paint2_1__pO__xGraphics i64 i64 -> i64
fn ProgressCanvas__m_paint2_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_process_1__hO__xGraphics (ProgressCanvas__uget_myFontProcessor this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setColor_1__hI (deref l_graphics) (jm_intValue_0 (ProgressCanvas__uget_backgroundBasicColor this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fillRect_4__hIIII (deref l_graphics) 0:i64 0:i64 (jm_getLastWidth_0 (ProgressCanvas__uget_displayInfo this)) (jm_getLastHeight_0 (ProgressCanvas__uget_displayInfo this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paintXY_3__hOII__xGraphics_int_int (ProgressCanvas__uget_gauge this) (deref l_graphics) 0:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProgressCanvas__uset_hasPainted this 1:i64)
    return 0:i64
# jsig ProgressCanvas__m_paintThreed_1__pO__xGraphics i64 i64 -> i64
fn ProgressCanvas__m_paintThreed_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64
# jsig ProgressCanvas__m_getValue_0 i64 -> i64
fn ProgressCanvas__m_getValue_0 (this)
    returning i64
    let this = (jI this)
    return (ProgressCanvas__uget_value this)
# jsig ProgressCanvas__m_setText_1__pS i64 i64 -> i64
fn ProgressCanvas__m_setText_1__pS (this p_text)
    returning i64
    let this = (jI this)
    let p_text = (jI p_text)
    local l_text : i64 = p_text
    (ProgressCanvas__uset_text this (deref l_text))
    return 0:i64
# jsig ProgressCanvas__m_getText_0 i64 -> i64
fn ProgressCanvas__m_getText_0 (this)
    returning i64
    let this = (jI this)
    return (ProgressCanvas__uget_text this)
# jsig ProgressCanvas__m_setBackground_1__pZ i64 i64 -> i64
fn ProgressCanvas__m_setBackground_1__pZ (this p_background)
    returning i64
    let this = (jI this)
    let p_background = (jI p_background)
    local l_background : i64 = p_background
    (ProgressCanvas__uset_background this (deref l_background))
    return 0:i64
# jsig ProgressCanvas__m_isBackground_0 i64 -> i64
fn ProgressCanvas__m_isBackground_0 (this)
    returning i64
    let this = (jI this)
    return (ProgressCanvas__uget_background this)
# jclass ProgressCanvas_1 extends Processor
# jfield ProgressCanvas_1 jouter pathFindingThreadPool
# jouter ProgressCanvas_1 ProgressCanvas
# jsig ProgressCanvas_1__clinit -> i64
fn ProgressCanvas_1__clinit ()
    returning i64
    return 0:i64
# jsig ProgressCanvas_1__initFields i64 -> i64
fn ProgressCanvas_1__initFields (this)
    returning i64
    let this = (jI this)
    (ProgressCanvas_1__uset_pathFindingThreadPool this (PathFindingThreadPool__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ProgressCanvas_1__new_1 i64 -> i64
fn ProgressCanvas_1__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ProgressCanvas_1) (deref jsize_ProgressCanvas_1))
    (ProgressCanvas_1__uset_jouter (deref this) p_jouter)
    (Processor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ProgressCanvas_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ProgressCanvas_1__m_process_0 i64 -> i64
fn ProgressCanvas_1__m_process_0 (this)
    returning i64
    let this = (jI this)
    (jm_runAPriorityTask_0 (ProgressCanvas_1__uget_pathFindingThreadPool this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

