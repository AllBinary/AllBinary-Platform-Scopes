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
# jclass HighScoresPaintable extends Paintable implements ColorChangeListener UpdateMyFontInterface
# jfield HighScoresPaintable displayInfoSingleton myFontProcessor basicColor highScores anchor charHeight
global HighScoresPaintable__sinit = 0:i64
# jsig HighScoresPaintable__clinit -> i64
fn HighScoresPaintable__clinit ()
    returning i64
    if ((deref HighScoresPaintable__sinit) != 0:i64)
        return 0:i64
    HighScoresPaintable__sinit = 1:i64
    (Paintable__clinit)
    return 0:i64
# jsig HighScoresPaintable__initFields i64 -> i64
fn HighScoresPaintable__initFields (this)
    returning i64
    let this = (jI this)
    (HighScoresPaintable__uset_displayInfoSingleton this (DisplayInfoSingleton__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoresPaintable__uset_myFontProcessor this (UpdateMyFontProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoresPaintable__uset_basicColor this (jgetf_WHITE (BasicColorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoresPaintable__uset_highScores this (NullHighScoresSingletonFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoresPaintable__uset_anchor this (Anchor__sget_TOP_LEFT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoresPaintable__init_0 i64 -> i64
fn HighScoresPaintable__init_0 (this)
    returning i64
    let this = (jI this)
    (Paintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoresPaintable__initFields this)
    return 0:i64
# jsig HighScoresPaintable__new_0 -> i64
fn HighScoresPaintable__new_0 ()
    returning i64
    (HighScoresPaintable__clinit)
    local this : i64 = (jnew (deref jcid_HighScoresPaintable) (deref jsize_HighScoresPaintable))
    (HighScoresPaintable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HighScoresPaintable__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn HighScoresPaintable__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_font : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoresPaintable__uset_charHeight this (jm_getHeight_0 (deref l_font)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoresPaintable__uset_myFontProcessor this (MyFontProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoresPaintable__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn HighScoresPaintable__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    local l_colorChangeEvent : i64 = (deref l_eventObject)
    (HighScoresPaintable__uset_basicColor this (jm_getBasicColorP_0 (deref l_colorChangeEvent)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoresPaintable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn HighScoresPaintable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_process_1__hO__xGraphics (HighScoresPaintable__uget_myFontProcessor this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_width : i64 = (jm_getLastWidth_0 (HighScoresPaintable__uget_displayInfoSingleton this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_height : i64 = (jm_getLastHeight_0 (HighScoresPaintable__uget_displayInfoSingleton this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setColor_1__hI (deref l_graphics) (jm_intValue_0 (jm_getBasicColorP_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_heading : i64 = (jm_getHeading_0 (HighScoresPaintable__uget_highScores this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_topScoresWidth : i64 = (jishr (jm_stringWidth_1__hS (jm_getFont_0 (deref l_graphics)) (deref l_heading)) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_charHeight : i64 = (HighScoresPaintable__uget_charHeight this)
    (jm_drawString_4__hSIII (deref l_graphics) (deref l_heading) (ji ((jishr (deref l_width) 1:i64) - (deref l_topScoresWidth))) (deref l_charHeight) (HighScoresPaintable__uget_anchor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawString_4__hSIII (deref l_graphics) (jm_getColumnOneHeading_0 (HighScoresPaintable__uget_highScores this)) 10:i64 (ji ((deref l_charHeight) * 3:i64)) (HighScoresPaintable__uget_anchor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_columnTwoHeading : i64 = (jm_getColumnTwoHeading_0 (HighScoresPaintable__uget_highScores this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_columnTwoHeadingWidth : i64 = (jm_stringWidth_1__hS (jm_getFont_0 (deref l_graphics)) (deref l_columnTwoHeading))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawString_4__hSIII (deref l_graphics) (deref l_columnTwoHeading) (ji ((ji ((deref l_width) - 10:i64)) - (deref l_columnTwoHeadingWidth))) (ji ((deref l_charHeight) * 3:i64)) (HighScoresPaintable__uget_anchor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 4:i64
    local l_largestSecondColumnWidth : i64 = (deref l_columnTwoHeadingWidth)
    local l_list : i64 = (jm_getList_0 (HighScoresPaintable__uget_highScores this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_vectorIndex : i64 = 0:i64
    local l_highScore : i64 = 0:i64
    loop ()
        if (jt (jb ((jt (jb ((deref l_vectorIndex) < (deref l_size)))) and (jt (jb ((ji ((deref l_charHeight) * (deref l_index))) < (ji ((deref l_height) - (ji ((deref l_charHeight) * 2:i64))))))))))
            l_highScore = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_vectorIndex))
            if ((deref jexc) != 0:i64)
                break;
            local l_nextScoreWidth : i64 = (jm_stringWidth_1__hS (jm_getFont_0 (deref l_graphics)) (jm_getScoreString_0 (deref l_highScore)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_nextScoreWidth) > (deref l_largestSecondColumnWidth))))
                l_largestSecondColumnWidth = (deref l_nextScoreWidth)
                _;
            l_vectorIndex = (ji ((deref l_vectorIndex) + 1:i64))
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    l_vectorIndex = 0:i64
    loop ()
        if (jt (jb ((jt (jb ((deref l_vectorIndex) < (deref l_size)))) and (jt (jb ((ji ((deref l_charHeight) * (deref l_index))) < (ji ((deref l_height) - (ji ((deref l_charHeight) * 2:i64))))))))))
            l_highScore = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_vectorIndex))
            if ((deref jexc) != 0:i64)
                break;
            (jm_drawString_4__hSIII (deref l_graphics) (jm_getName_0 (deref l_highScore)) 10:i64 (ji ((deref l_charHeight) * (deref l_index))) (HighScoresPaintable__uget_anchor this))
            if ((deref jexc) != 0:i64)
                break;
            (jm_drawString_4__hSIII (deref l_graphics) (jm_getScoreString_0 (deref l_highScore)) (ji ((ji ((deref l_width) - 10:i64)) - (deref l_largestSecondColumnWidth))) (ji ((deref l_charHeight) * (deref l_index))) (HighScoresPaintable__uget_anchor this))
            if ((deref jexc) != 0:i64)
                break;
            l_index = (ji ((deref l_index) + 1:i64))
            l_vectorIndex = (ji ((deref l_vectorIndex) + 1:i64))
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoresPaintable__m_setBasicColorP_1__pO__xBasicColor i64 i64 -> i64
fn HighScoresPaintable__m_setBasicColorP_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    (HighScoresPaintable__uset_basicColor this (deref l_basicColor))
    return 0:i64
# jsig HighScoresPaintable__m_getBasicColorP_0 i64 -> i64
fn HighScoresPaintable__m_getBasicColorP_0 (this)
    returning i64
    let this = (jI this)
    return (HighScoresPaintable__uget_basicColor this)
# jsig HighScoresPaintable__m_setHighScores_1__pO__xHighScores i64 i64 -> i64
fn HighScoresPaintable__m_setHighScores_1__pO__xHighScores (this p_highScores)
    returning i64
    let this = (jI this)
    let p_highScores = (jI p_highScores)
    local l_highScores : i64 = p_highScores
    (HighScoresPaintable__uset_highScores this (deref l_highScores))
    return 0:i64

