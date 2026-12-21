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
# jpackage org.allbinary.game.graphics.hud
# jclass BasicHud_1 extends Object implements UpdateMyFontInterface
# jfield BasicHud_1 logUtil commonStrings canvasStrings basicSetColorUtil displayInfo updateMyFontProcessor myFontProcessor location direction bufferZone hudGraphicsPosition x y basicColor color updateMaxWidth updateMaxHeight offsetY
global BasicHud_1__sinit = 0:i64
# jsig BasicHud_1__clinit -> i64
fn BasicHud_1__clinit ()
    returning i64
    if ((deref BasicHud_1__sinit) != 0:i64)
        return 0:i64
    BasicHud_1__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasicHud_1__initFields i64 -> i64
fn BasicHud_1__initFields (this)
    returning i64
    let this = (jI this)
    (BasicHud_1__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicHud_1__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicHud_1__uset_canvasStrings this (CanvasStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicHud_1__uset_basicSetColorUtil this (BasicColorSetUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicHud_1__uset_displayInfo this (DisplayInfoSingleton__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicHud_1__uset_updateMyFontProcessor this (UpdateMyFontProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicHud_1__uset_myFontProcessor this (BasicHud_1__uget_updateMyFontProcessor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicHud_1__uset_hudGraphicsPosition this (HudGraphicsPosition__sget_NULL_HUD_GRAPHICS_POSITION))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicHud_1__uset_basicColor this (jgetf_BLACK (BasicColorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicHud_1__init_4 i64 i64 i64 i64 i64 -> i64
fn BasicHud_1__init_4 (this p_location p_direction p_bufferZone p_basicColor)
    returning i64
    let this = (jI this)
    let p_location = (jI p_location)
    let p_direction = (jI p_direction)
    let p_bufferZone = (jI p_bufferZone)
    let p_basicColor = (jI p_basicColor)
    local l_location : i64 = p_location
    local l_direction : i64 = p_direction
    local l_bufferZone : i64 = p_bufferZone
    local l_basicColor : i64 = p_basicColor
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicHud_1__initFields this)
    (jm_setLocation_1__hI this (deref l_location))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setDirection_1__hI this (deref l_direction))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBufferZone_1__hI this (deref l_bufferZone))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_onDisplayChangeEvent_1__hU this (jgetf_displayChangeEvent (DisplayInfoSingleton__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_1__hO__xBasicColor this (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicHud_1__uset_color this (jm_intValue_0 (deref l_basicColor)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicHud_1__new_4 i64 i64 i64 i64 -> i64
fn BasicHud_1__new_4 (p_location p_direction p_bufferZone p_basicColor)
    returning i64
    let p_location = (jI p_location)
    let p_direction = (jI p_direction)
    let p_bufferZone = (jI p_bufferZone)
    let p_basicColor = (jI p_basicColor)
    (BasicHud_1__clinit)
    local this : i64 = (jnew (deref jcid_BasicHud_1) (deref jsize_BasicHud_1))
    (BasicHud_1__init_4 (deref this) p_location p_direction p_bufferZone p_basicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicHud_1__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn BasicHud_1__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    loop ()
        (BasicHud_1__uset_hudGraphicsPosition this (jm_getHudGraphicsPositionWH_4__hIIII this (jm_getLastWidth_0 (BasicHud_1__uget_displayInfo this)) (jm_getLastHeight_0 (BasicHud_1__uget_displayInfo this)) (BasicHud_1__uget_updateMaxWidth this) (BasicHud_1__uget_updateMaxHeight this)))
        if ((deref jexc) != 0:i64)
            break;
        (BasicHud_1__uset_x this (jm_getX_0 (jm_getPoint_0 (BasicHud_1__uget_hudGraphicsPosition this))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setY_1__hU this (jm_getY_0 (jm_getPoint_0 (BasicHud_1__uget_hudGraphicsPosition this))))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (BasicHud_1__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_ON_DISPLAY_CHANGE_EVENT (BasicHud_1__uget_canvasStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicHud_1__uset_myFontProcessor this (MyFontProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicHud_1__m_getLocation_0 i64 -> i64
fn BasicHud_1__m_getLocation_0 (this)
    returning i64
    let this = (jI this)
    return (BasicHud_1__uget_location this)
# jsig BasicHud_1__m_getDirection_0 i64 -> i64
fn BasicHud_1__m_getDirection_0 (this)
    returning i64
    let this = (jI this)
    return (BasicHud_1__uget_direction this)
# jsig BasicHud_1__m_getHudGraphicsPositionWH_4__pIIII i64 i64 i64 i64 i64 -> i64
fn BasicHud_1__m_getHudGraphicsPositionWH_4__pIIII (this p_width p_height p_maxWidth p_maxHeight)
    returning i64
    let this = (jI this)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_maxWidth = (jI p_maxWidth)
    let p_maxHeight = (jI p_maxHeight)
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_maxWidth : i64 = p_maxWidth
    local l_maxHeight : i64 = p_maxHeight
    local l_x : i64 = 0:i64
    local l_y : i64 = 0:i64
    local l_anchor : i64 = 0:i64
    local l_basicHudFactory : i64 = (BasicHudFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jgetf_BOTTOMLEFT (deref l_basicHudFactory)) == (jm_getLocation_0 this))))
        l_x = (ji ((BasicHud_1__uget_bufferZone this) + 2:i64))
        l_y = (ji ((ji ((deref l_height) - (deref l_maxHeight))) - (BasicHud_1__uget_bufferZone this)))
        l_anchor = ((Graphics__sget_BOTTOM) & (Graphics__sget_LEFT))
        _;
    else
        if (jt (jb ((jgetf_BOTTOMRIGHT (deref l_basicHudFactory)) == (jm_getLocation_0 this))))
            l_x = (ji ((deref l_width) - (deref l_maxWidth)))
            l_y = (ji ((ji ((deref l_height) - (deref l_maxHeight))) - (BasicHud_1__uget_bufferZone this)))
            l_anchor = ((Graphics__sget_BOTTOM) & (Graphics__sget_RIGHT))
            _;
        else
            if (jt (jb ((jgetf_TOPLEFT (deref l_basicHudFactory)) == (jm_getLocation_0 this))))
                l_x = (ji ((BasicHud_1__uget_bufferZone this) + 2:i64))
                l_y = (ji ((BasicHud_1__uget_bufferZone this) + 5:i64))
                l_anchor = (Anchor__sget_TOP_LEFT)
                _;
            else
                if (jt (jb ((jgetf_TOPRIGHT (deref l_basicHudFactory)) == (jm_getLocation_0 this))))
                    l_x = (ji ((deref l_width) - (deref l_maxWidth)))
                    l_y = (ji ((BasicHud_1__uget_bufferZone this) + 5:i64))
                    l_anchor = ((Graphics__sget_TOP) & (Graphics__sget_RIGHT))
                    _;
                else
                    if (jt (jb ((jgetf_TOPCENTER (deref l_basicHudFactory)) == (jm_getLocation_0 this))))
                        l_x = (jidiv (ji ((deref l_width) - (deref l_maxWidth))) 2:i64)
                        l_y = (ji ((BasicHud_1__uget_bufferZone this) + 5:i64))
                        l_anchor = ((Graphics__sget_TOP) & (Graphics__sget_HCENTER))
                        _;
                    else
                        if (jt (jb ((jgetf_BOTTOMCENTER (deref l_basicHudFactory)) == (jm_getLocation_0 this))))
                            l_x = (jidiv (ji ((deref l_width) - (deref l_maxWidth))) 2:i64)
                            l_y = (ji ((ji ((deref l_height) - (deref l_maxHeight))) - (BasicHud_1__uget_bufferZone this)))
                            l_anchor = ((Graphics__sget_BOTTOM) & (Graphics__sget_HCENTER))
                            _;
                        else
                            if (jt (jb ((jgetf_ABSOLUTE (deref l_basicHudFactory)) == (jm_getLocation_0 this))))
                                l_x = (deref l_maxHeight)
                                l_y = (deref l_maxWidth)
                                l_anchor = 0:i64
                                _;
                            _;
                        _;
                    _;
                _;
            _;
        _;
    return (HudGraphicsPosition__new_2 (jm_getPoint_2__hII this (deref l_x) (deref l_y)) (deref l_anchor))
# jsig BasicHud_1__m_onEvent_1__pO__xAllBinaryEventObject i64 i64 -> i64
fn BasicHud_1__m_onEvent_1__pO__xAllBinaryEventObject (this p_eventObject)
    returning i64
    let this = (jI this)
    let p_eventObject = (jI p_eventObject)
    local l_eventObject : i64 = p_eventObject
    (ForcedLogUtil__s_log_2__hSO (jgetf_PERFORMANCE_MESSAGE (EventStrings__s_getInstance_0)) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicHud_1__m_onDisplayChangeEvent_1__pO__xDisplayChangeEvent i64 i64 -> i64
fn BasicHud_1__m_onDisplayChangeEvent_1__pO__xDisplayChangeEvent (this p_displayChangeEvent)
    returning i64
    let this = (jI this)
    let p_displayChangeEvent = (jI p_displayChangeEvent)
    local l_displayChangeEvent : i64 = p_displayChangeEvent
    (BasicHud_1__uset_myFontProcessor this (BasicHud_1__uget_updateMyFontProcessor this))
    return 0:i64
# jsig BasicHud_1__m_getPoint_2__pII i64 i64 i64 -> i64
fn BasicHud_1__m_getPoint_2__pII (this p_x p_y)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    return (jm_createXY_2__hII (PointFactory__s_getInstance_0) (deref l_x) (deref l_y))
# jsig BasicHud_1__m_getBufferZone_0 i64 -> i64
fn BasicHud_1__m_getBufferZone_0 (this)
    returning i64
    let this = (jI this)
    return (BasicHud_1__uget_bufferZone this)
# jsig BasicHud_1__m_setBufferZone_1__pI i64 i64 -> i64
fn BasicHud_1__m_setBufferZone_1__pI (this p_bufferZone)
    returning i64
    let this = (jI this)
    let p_bufferZone = (jI p_bufferZone)
    local l_bufferZone : i64 = p_bufferZone
    (BasicHud_1__uset_bufferZone this (deref l_bufferZone))
    return 0:i64
# jsig BasicHud_1__m_setLocation_1__pI i64 i64 -> i64
fn BasicHud_1__m_setLocation_1__pI (this p_location)
    returning i64
    let this = (jI this)
    let p_location = (jI p_location)
    local l_location : i64 = p_location
    (BasicHud_1__uset_location this (deref l_location))
    return 0:i64
# jsig BasicHud_1__m_setDirection_1__pI i64 i64 -> i64
fn BasicHud_1__m_setDirection_1__pI (this p_direction)
    returning i64
    let this = (jI this)
    let p_direction = (jI p_direction)
    local l_direction : i64 = p_direction
    (BasicHud_1__uset_direction this (deref l_direction))
    return 0:i64
# jsig BasicHud_1__m_getHudGraphicsPosition_0 i64 -> i64
fn BasicHud_1__m_getHudGraphicsPosition_0 (this)
    returning i64
    let this = (jI this)
    return (BasicHud_1__uget_hudGraphicsPosition this)
# jsig BasicHud_1__m_getColor_0 i64 -> i64
fn BasicHud_1__m_getColor_0 (this)
    returning i64
    let this = (jI this)
    return (BasicHud_1__uget_color this)
# jsig BasicHud_1__m_getX_0 i64 -> i64
fn BasicHud_1__m_getX_0 (this)
    returning i64
    let this = (jI this)
    return (BasicHud_1__uget_x this)
# jsig BasicHud_1__m_setX_1__pI i64 i64 -> i64
fn BasicHud_1__m_setX_1__pI (this p_x)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    local l_x : i64 = p_x
    (BasicHud_1__uset_x this (deref l_x))
    return 0:i64
# jsig BasicHud_1__m_setBasicColorP_1__pO__xBasicColor i64 i64 -> i64
fn BasicHud_1__m_setBasicColorP_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    (BasicHud_1__uset_basicColor this (deref l_basicColor))
    return 0:i64
# jsig BasicHud_1__m_getBasicColorP_0 i64 -> i64
fn BasicHud_1__m_getBasicColorP_0 (this)
    returning i64
    let this = (jI this)
    return (BasicHud_1__uget_basicColor this)
# jsig BasicHud_1__m_setY_1__pI i64 i64 -> i64
fn BasicHud_1__m_setY_1__pI (this p_y)
    returning i64
    let this = (jI this)
    let p_y = (jI p_y)
    local l_y : i64 = p_y
    (BasicHud_1__uset_y this (deref l_y))
    return 0:i64
# jsig BasicHud_1__m_getY_0 i64 -> i64
fn BasicHud_1__m_getY_0 (this)
    returning i64
    let this = (jI this)
    return (BasicHud_1__uget_y this)
# jsig BasicHud_1__m_paintSSO_4__pOSSI__xGraphics_String_String_int i64 i64 i64 i64 i64 -> i64
fn BasicHud_1__m_paintSSO_4__pOSSI__xGraphics_String_String_int (this p_graphics p_string p_string2 p_offset)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_string = (jI p_string)
    let p_string2 = (jI p_string2)
    let p_offset = (jI p_offset)
    local l_graphics : i64 = p_graphics
    local l_string : i64 = p_string
    local l_string2 : i64 = p_string2
    local l_offset : i64 = p_offset
    (jm_process_1__hO__xGraphics (BasicHud_1__uget_myFontProcessor this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_2__hOO (BasicHud_1__uget_basicSetColorUtil this) (deref l_graphics) (jm_getBasicColorP_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawString_4__hSIII (deref l_graphics) (deref l_string) (BasicHud_1__uget_x this) (jm_getY_0 this) (jm_getAnchor_0 (BasicHud_1__uget_hudGraphicsPosition this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawString_4__hSIII (deref l_graphics) (deref l_string2) (ji ((BasicHud_1__uget_x this) + (deref l_offset))) (jm_getY_0 this) (jm_getAnchor_0 (BasicHud_1__uget_hudGraphicsPosition this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicHud_1__m_paintSSOO_5__pOSSII__xGraphics_String_String_int_int i64 i64 i64 i64 i64 i64 -> i64
fn BasicHud_1__m_paintSSOO_5__pOSSII__xGraphics_String_String_int_int (this p_graphics p_string p_string2 p_offset p_offset2)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_string = (jI p_string)
    let p_string2 = (jI p_string2)
    let p_offset = (jI p_offset)
    let p_offset2 = (jI p_offset2)
    local l_graphics : i64 = p_graphics
    local l_string : i64 = p_string
    local l_string2 : i64 = p_string2
    local l_offset : i64 = p_offset
    local l_offset2 : i64 = p_offset2
    (jm_process_1__hO__xGraphics (BasicHud_1__uget_myFontProcessor this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setColor_1__hI (deref l_graphics) (jm_getColor_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawString_4__hSIII (deref l_graphics) (deref l_string) (ji ((BasicHud_1__uget_x this) + (deref l_offset))) (jm_getY_0 this) (jm_getAnchor_0 (BasicHud_1__uget_hudGraphicsPosition this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawString_4__hSIII (deref l_graphics) (deref l_string2) (ji ((BasicHud_1__uget_x this) + (deref l_offset2))) (jm_getY_0 this) (jm_getAnchor_0 (BasicHud_1__uget_hudGraphicsPosition this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicHud_1__m_paintDXY_9__pOAIIAIIII__xGraphics_charA_int_int_charA_int_int_int_int i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn BasicHud_1__m_paintDXY_9__pOAIIAIIII__xGraphics_charA_int_int_charA_int_int_int_int (this p_graphics p_charArray p_offset p_len p_charArray2 p_offset2 p_len2 p_xOffset p_xOffset2)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_charArray = (jI p_charArray)
    let p_offset = (jI p_offset)
    let p_len = (jI p_len)
    let p_charArray2 = (jI p_charArray2)
    let p_offset2 = (jI p_offset2)
    let p_len2 = (jI p_len2)
    let p_xOffset = (jI p_xOffset)
    let p_xOffset2 = (jI p_xOffset2)
    local l_graphics : i64 = p_graphics
    local l_charArray : i64 = p_charArray
    local l_offset : i64 = p_offset
    local l_len : i64 = p_len
    local l_charArray2 : i64 = p_charArray2
    local l_offset2 : i64 = p_offset2
    local l_len2 : i64 = p_len2
    local l_xOffset : i64 = p_xOffset
    local l_xOffset2 : i64 = p_xOffset2
    (jm_process_1__hO__xGraphics (BasicHud_1__uget_myFontProcessor this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_2__hOO (BasicHud_1__uget_basicSetColorUtil this) (deref l_graphics) (jm_getBasicColorP_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_y : i64 = (jm_getY_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawChars_6__hAIIIII__xcharA_int_int_int_int_int (deref l_graphics) (deref l_charArray) (deref l_offset) (deref l_len) (ji ((BasicHud_1__uget_x this) + (deref l_xOffset))) (deref l_y) (jm_getAnchor_0 (BasicHud_1__uget_hudGraphicsPosition this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawChars_6__hAIIIII__xcharA_int_int_int_int_int (deref l_graphics) (deref l_charArray2) (deref l_offset2) (deref l_len2) (ji ((BasicHud_1__uget_x this) + (deref l_xOffset2))) (deref l_y) (jm_getAnchor_0 (BasicHud_1__uget_hudGraphicsPosition this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicHud_1__m_paintDX_8__pOAIIAIII__xGraphics_charA_int_int_charA_int_int_int i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn BasicHud_1__m_paintDX_8__pOAIIAIII__xGraphics_charA_int_int_charA_int_int_int (this p_graphics p_charArray p_offset p_len p_charArray2 p_offset2 p_len2 p_xOffset)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_charArray = (jI p_charArray)
    let p_offset = (jI p_offset)
    let p_len = (jI p_len)
    let p_charArray2 = (jI p_charArray2)
    let p_offset2 = (jI p_offset2)
    let p_len2 = (jI p_len2)
    let p_xOffset = (jI p_xOffset)
    local l_graphics : i64 = p_graphics
    local l_charArray : i64 = p_charArray
    local l_offset : i64 = p_offset
    local l_len : i64 = p_len
    local l_charArray2 : i64 = p_charArray2
    local l_offset2 : i64 = p_offset2
    local l_len2 : i64 = p_len2
    local l_xOffset : i64 = p_xOffset
    (jm_process_1__hO__xGraphics (BasicHud_1__uget_myFontProcessor this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_2__hOO (BasicHud_1__uget_basicSetColorUtil this) (deref l_graphics) (jm_getBasicColorP_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_y : i64 = (jm_getY_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawChars_6__hAIIIII__xcharA_int_int_int_int_int (deref l_graphics) (deref l_charArray) (deref l_offset) (deref l_len) (BasicHud_1__uget_x this) (deref l_y) (jm_getAnchor_0 (BasicHud_1__uget_hudGraphicsPosition this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawChars_6__hAIIIII__xcharA_int_int_int_int_int (deref l_graphics) (deref l_charArray2) (deref l_offset2) (deref l_len2) (ji ((BasicHud_1__uget_x this) + (deref l_xOffset))) (deref l_y) (jm_getAnchor_0 (BasicHud_1__uget_hudGraphicsPosition this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicHud_1__m_paintOffsetAndLength_4__pOAII__xGraphics_charA_int_int i64 i64 i64 i64 i64 -> i64
fn BasicHud_1__m_paintOffsetAndLength_4__pOAII__xGraphics_charA_int_int (this p_graphics p_charArray p_offset p_len)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_charArray = (jI p_charArray)
    let p_offset = (jI p_offset)
    let p_len = (jI p_len)
    local l_graphics : i64 = p_graphics
    local l_charArray : i64 = p_charArray
    local l_offset : i64 = p_offset
    local l_len : i64 = p_len
    (jm_process_1__hO__xGraphics (BasicHud_1__uget_myFontProcessor this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_2__hOO (BasicHud_1__uget_basicSetColorUtil this) (deref l_graphics) (jm_getBasicColorP_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_y : i64 = (jm_getY_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawChars_6__hAIIIII__xcharA_int_int_int_int_int (deref l_graphics) (deref l_charArray) (deref l_offset) (deref l_len) (BasicHud_1__uget_x this) (deref l_y) (jm_getAnchor_0 (BasicHud_1__uget_hudGraphicsPosition this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicHud_1__m_paintString_2__pOS__xGraphics_String i64 i64 i64 -> i64
fn BasicHud_1__m_paintString_2__pOS__xGraphics_String (this p_graphics p_string)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_string = (jI p_string)
    local l_graphics : i64 = p_graphics
    local l_string : i64 = p_string
    (jm_process_1__hO__xGraphics (BasicHud_1__uget_myFontProcessor this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_2__hOO (BasicHud_1__uget_basicSetColorUtil this) (deref l_graphics) (jm_getBasicColorP_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_y : i64 = (ji ((jm_getY_0 this) + (BasicHud_1__uget_offsetY this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_drawString_4__hSIII (deref l_graphics) (deref l_string) (BasicHud_1__uget_x this) (deref l_y) (jm_getAnchor_0 (BasicHud_1__uget_hudGraphicsPosition this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

