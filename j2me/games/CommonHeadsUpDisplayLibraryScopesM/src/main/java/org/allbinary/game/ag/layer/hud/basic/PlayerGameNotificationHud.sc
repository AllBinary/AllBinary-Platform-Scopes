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
# jpackage org.allbinary.game.ag.layer.hud.basic
# jclass PlayerGameNotificationHud extends GameNotificationHud implements UpdateMyFontInterface
# jfield PlayerGameNotificationHud gameTickTimeDelayHelper EMPTY_STRING displayInfo timeDelayHelper circularIndexUtil gameNotification permanentGameNotification setAndRemoveProcessor nextUnremoveableProcessor processor PERMANENT_GAME_NOTIFICATION lastString string point width
global PlayerGameNotificationHud__sinit = 0:i64
# jsig PlayerGameNotificationHud__clinit -> i64
fn PlayerGameNotificationHud__clinit ()
    returning i64
    if ((deref PlayerGameNotificationHud__sinit) != 0:i64)
        return 0:i64
    PlayerGameNotificationHud__sinit = 1:i64
    (GameNotificationHud__clinit)
    return 0:i64
# jsig PlayerGameNotificationHud__initFields i64 -> i64
fn PlayerGameNotificationHud__initFields (this)
    returning i64
    let this = (jI this)
    (PlayerGameNotificationHud__uset_gameTickTimeDelayHelper this (GameTickTimeDelayHelperFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PlayerGameNotificationHud__uset_EMPTY_STRING this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PlayerGameNotificationHud__uset_displayInfo this (DisplayInfoSingleton__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PlayerGameNotificationHud__uset_timeDelayHelper this (TimeDelayHelper__new_1 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PlayerGameNotificationHud__uset_gameNotification this (GameNotification__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PlayerGameNotificationHud__uset_permanentGameNotification this (GameNotification__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PlayerGameNotificationHud__uset_setAndRemoveProcessor this (SetAndRemoveProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PlayerGameNotificationHud__uset_nextUnremoveableProcessor this (NextUnremoveableProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PlayerGameNotificationHud__uset_processor this (Processor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PlayerGameNotificationHud__uset_PERMANENT_GAME_NOTIFICATION this (jr_str "Permanent Game Notification: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PlayerGameNotificationHud__uset_lastString this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PlayerGameNotificationHud__uset_string this (PlayerGameNotificationHud__uget_EMPTY_STRING this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PlayerGameNotificationHud__uset_point this (CustomGPoint__sget_NULL_CUSTOM_POINT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlayerGameNotificationHud__init_4 i64 i64 i64 i64 i64 -> i64
fn PlayerGameNotificationHud__init_4 (this p_location p_direction p_bufferZone p_basicColor)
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
    (GameNotificationHud__init_4 this (deref l_location) (deref l_direction) (deref l_bufferZone) (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PlayerGameNotificationHud__initFields this)
    (PlayerGameNotificationHud__uset_circularIndexUtil this (CircularIndexUtil__s_createInstance_1__hI 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameNotificationEventHandler : i64 = (GameNotificationEventHandler__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeAllListeners_0 (deref l_gameNotificationEventHandler))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addListenerInterface_1__hO (deref l_gameNotificationEventHandler) this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlayerGameNotificationHud__new_4 i64 i64 i64 i64 -> i64
fn PlayerGameNotificationHud__new_4 (p_location p_direction p_bufferZone p_basicColor)
    returning i64
    let p_location = (jI p_location)
    let p_direction = (jI p_direction)
    let p_bufferZone = (jI p_bufferZone)
    let p_basicColor = (jI p_basicColor)
    (PlayerGameNotificationHud__clinit)
    local this : i64 = (jnew (deref jcid_PlayerGameNotificationHud) (deref jsize_PlayerGameNotificationHud))
    (PlayerGameNotificationHud__init_4 (deref this) p_location p_direction p_bufferZone p_basicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PlayerGameNotificationHud__m_updateMeasurement_1__pO__xGraphics i64 i64 -> i64
fn PlayerGameNotificationHud__m_updateMeasurement_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    loop ()
        (GameNotificationHud__m_updateMeasurement_1__hO__xGraphics this (deref l_graphics))
        if ((deref jexc) != 0:i64)
            break;
        local l_font : i64 = (jm_getFont_0 (deref l_graphics))
        if ((deref jexc) != 0:i64)
            break;
        (PlayerGameNotificationHud__uset_width this (jm_stringWidth_1__hS (deref l_font) (PlayerGameNotificationHud__uget_string this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_process_0 (PlayerGameNotificationHud__uget_processor this))
        if ((deref jexc) != 0:i64)
            break;
        (PlayerGameNotificationHud__uset_processor this (Processor__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_logUtil : i64 = (LogUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (deref l_logUtil) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_UPDATE (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlayerGameNotificationHud__m_getPoint_2__pII i64 i64 i64 -> i64
fn PlayerGameNotificationHud__m_getPoint_2__pII (this p_x p_y)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (PlayerGameNotificationHud__uset_point this (CustomGPoint__s_getInstance3_2__hII 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setX_1__hI (PlayerGameNotificationHud__uget_point this) (deref l_x))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setY_1__hI (PlayerGameNotificationHud__uget_point this) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PlayerGameNotificationHud__uget_point this)
# jsig PlayerGameNotificationHud__m_add_4__pSOOO__xString_Integer_BasicColor_Boolean i64 i64 i64 i64 i64 -> i64
fn PlayerGameNotificationHud__m_add_4__pSOOO__xString_Integer_BasicColor_Boolean (this p_string p_seconds p_basicColor p_permanent)
    returning i64
    let this = (jI this)
    let p_string = (jI p_string)
    let p_seconds = (jI p_seconds)
    let p_basicColor = (jI p_basicColor)
    let p_permanent = (jI p_permanent)
    local l_string : i64 = p_string
    local l_seconds : i64 = p_seconds
    local l_basicColor : i64 = p_basicColor
    local l_permanent : i64 = p_permanent
    if (jt (jm_booleanValue_0 (deref l_permanent)))
        if (jt (jb ((PlayerGameNotificationHud__uget_lastString this) != (deref l_string))))
            (PlayerGameNotificationHud__uset_lastString this (deref l_string))
            (jm_putF_3__hSOS (PlayerGameNotificationHud__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (PlayerGameNotificationHud__uget_PERMANENT_GAME_NOTIFICATION this)) (deref l_string))) this (jgetf_ADD (PlayerGameNotificationHud__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jm_add_3__hSOO__xString_Integer_BasicColor (PlayerGameNotificationHud__uget_permanentGameNotification this) (deref l_string) (deref l_seconds) (deref l_basicColor))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setSize_1__hI (PlayerGameNotificationHud__uget_circularIndexUtil this) (jm_getSize_0 (PlayerGameNotificationHud__uget_permanentGameNotification this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_add_3__hSOO__xString_Integer_BasicColor (PlayerGameNotificationHud__uget_gameNotification this) (deref l_string) (deref l_seconds) (deref l_basicColor))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig PlayerGameNotificationHud__m_processTick_0 i64 -> i64
fn PlayerGameNotificationHud__m_processTick_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jm_isTime_1__hL (PlayerGameNotificationHud__uget_timeDelayHelper this) (jgetf_startTime (PlayerGameNotificationHud__uget_gameTickTimeDelayHelper this))))
        local l_gameAdState : i64 = (jm_getCurrentInstance_0 (GameAdStateFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jm_isShowingAtLocation_1__hI (deref l_gameAdState) (jm_getLocation_0 this)))
            (PlayerGameNotificationHud__uset_offsetY this -54:i64)
            _;
        else
            (PlayerGameNotificationHud__uset_offsetY this 0:i64)
            _;
        if (jt (jb ((jm_getSize_0 (PlayerGameNotificationHud__uget_gameNotification this)) > 0:i64)))
            (jm_setAndRemove_0 this)
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (jt (jb ((jm_getSize_0 (PlayerGameNotificationHud__uget_permanentGameNotification this)) > 0:i64)))
                (jm_setNextUnremoveable_0 this)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                (PlayerGameNotificationHud__uset_string this (PlayerGameNotificationHud__uget_EMPTY_STRING this))
                _;
            _;
        _;
    return 0:i64
# jsig PlayerGameNotificationHud__m_setAndRemove_0 i64 -> i64
fn PlayerGameNotificationHud__m_setAndRemove_0 (this)
    returning i64
    let this = (jI this)
    (PlayerGameNotificationHud__uset_string this (jm_removeAt_1__hI (jgetf_stringList (PlayerGameNotificationHud__uget_gameNotification this)) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PlayerGameNotificationHud__uset_processor this (PlayerGameNotificationHud__uget_setAndRemoveProcessor this))
    return 0:i64
# jsig PlayerGameNotificationHud__m_setAndRemoveProcess_0 i64 -> i64
fn PlayerGameNotificationHud__m_setAndRemoveProcess_0 (this)
    returning i64
    let this = (jI this)
    (jm_setX_1__hI this (jishr (ji ((jm_getLastWidth_0 (PlayerGameNotificationHud__uget_displayInfo this)) - (PlayerGameNotificationHud__uget_width this))) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setX_1__hI (PlayerGameNotificationHud__uget_point this) (jm_getX_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setY_1__hI (PlayerGameNotificationHud__uget_point this) (jm_getY_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_time : i64 = (jm_removeAt_1__hI (jgetf_timeList (PlayerGameNotificationHud__uget_gameNotification this)) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_iTime : i64 = (ji ((jm_intValue_0 (deref l_time)) * 1000:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_iTime) == 0:i64)))
        l_iTime = 500:i64
        _;
    (jsetf_delay (PlayerGameNotificationHud__uget_timeDelayHelper this) (deref l_iTime))
    (jm_setBasicColorP_1__hO__xBasicColor this (jm_removeAt_1__hI (jgetf_colorList (PlayerGameNotificationHud__uget_gameNotification this)) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlayerGameNotificationHud__m_setNextUnremoveable_0 i64 -> i64
fn PlayerGameNotificationHud__m_setNextUnremoveable_0 (this)
    returning i64
    let this = (jI this)
    local l_index : i64 = (jm_getIndex_0 (PlayerGameNotificationHud__uget_circularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PlayerGameNotificationHud__uset_string this (jr_aget (jgetf_objectArray (jgetf_stringList (PlayerGameNotificationHud__uget_permanentGameNotification this))) (deref l_index)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PlayerGameNotificationHud__uset_processor this (PlayerGameNotificationHud__uget_nextUnremoveableProcessor this))
    return 0:i64
# jsig PlayerGameNotificationHud__m_setNextUnremoveableProcess_0 i64 -> i64
fn PlayerGameNotificationHud__m_setNextUnremoveableProcess_0 (this)
    returning i64
    let this = (jI this)
    local l_index : i64 = (jm_getIndex_0 (PlayerGameNotificationHud__uget_circularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setX_1__hI this (jishr (ji ((jm_getLastWidth_0 (PlayerGameNotificationHud__uget_displayInfo this)) - (PlayerGameNotificationHud__uget_width this))) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setX_1__hI (PlayerGameNotificationHud__uget_point this) (jm_getX_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setY_1__hI (PlayerGameNotificationHud__uget_point this) (jm_getY_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_time : i64 = (jr_aget (jgetf_objectArray (jgetf_timeList (PlayerGameNotificationHud__uget_permanentGameNotification this))) (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jsetf_delay (PlayerGameNotificationHud__uget_timeDelayHelper this) (ji ((jm_intValue_0 (deref l_time)) * 1000:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setBasicColorP_1__hO__xBasicColor this (jr_aget (jgetf_objectArray (jgetf_colorList (PlayerGameNotificationHud__uget_permanentGameNotification this))) (deref l_index)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_next_0 (PlayerGameNotificationHud__uget_circularIndexUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlayerGameNotificationHud__m_clear_0 i64 -> i64
fn PlayerGameNotificationHud__m_clear_0 (this)
    returning i64
    let this = (jI this)
    (jm_clear_0 (PlayerGameNotificationHud__uget_gameNotification this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (PlayerGameNotificationHud__uget_permanentGameNotification this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlayerGameNotificationHud__m_paint_1__pO__xGraphics i64 i64 -> i64
fn PlayerGameNotificationHud__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_process_1__hO__xGraphics (PlayerGameNotificationHud__uget_myFontProcessor this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameNotificationHud__m_paintString_2__hOS__xGraphics_String this (deref l_graphics) (PlayerGameNotificationHud__uget_string this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

