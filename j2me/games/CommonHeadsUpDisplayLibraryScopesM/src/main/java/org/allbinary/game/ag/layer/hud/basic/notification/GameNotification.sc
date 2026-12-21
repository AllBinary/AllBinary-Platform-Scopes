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
# jpackage org.allbinary.game.ag.layer.hud.basic.notification
# jclass GameNotification extends Object
# jfield GameNotification stringList timeList colorList
global GameNotification__sinit = 0:i64
global GameNotification__sv_NULL_GAME_NOTIFICATION_EVENT = 0:i64
# jsig GameNotification__sget_NULL_GAME_NOTIFICATION_EVENT -> i64
fn GameNotification__sget_NULL_GAME_NOTIFICATION_EVENT ()
    returning i64
    (GameNotification__clinit)
    return (deref GameNotification__sv_NULL_GAME_NOTIFICATION_EVENT)
# jsig GameNotification__sset_NULL_GAME_NOTIFICATION_EVENT i64 -> i64
fn GameNotification__sset_NULL_GAME_NOTIFICATION_EVENT (v)
    returning i64
    let v = (jI v)
    (GameNotification__clinit)
    GameNotification__sv_NULL_GAME_NOTIFICATION_EVENT = v
    return v
# jsig GameNotification__clinit -> i64
fn GameNotification__clinit ()
    returning i64
    if ((deref GameNotification__sinit) != 0:i64)
        return 0:i64
    GameNotification__sinit = 1:i64
    (Object__clinit)
    GameNotification__sv_NULL_GAME_NOTIFICATION_EVENT = (GameNotificationEvent__new_5 (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)) (Integer__new_1 0:i64) (jgetf_RED (BasicColorFactory__s_getInstance_0)) (jgetf_FALSE (BooleanFactory__s_getInstance_0)))
    return 0:i64
# jsig GameNotification__initFields i64 -> i64
fn GameNotification__initFields (this)
    returning i64
    let this = (jI this)
    (GameNotification__uset_stringList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameNotification__uset_timeList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameNotification__uset_colorList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameNotification__init_0 i64 -> i64
fn GameNotification__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GameNotification__initFields this)
# jsig GameNotification__new_0 -> i64
fn GameNotification__new_0 ()
    returning i64
    (GameNotification__clinit)
    local this : i64 = (jnew (deref jcid_GameNotification) (deref jsize_GameNotification))
    (GameNotification__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameNotification__m_add_3__pSOO__xString_Integer_BasicColor i64 i64 i64 i64 -> i64
fn GameNotification__m_add_3__pSOO__xString_Integer_BasicColor (this p_string p_seconds p_basicColor)
    returning i64
    let this = (jI this)
    let p_string = (jI p_string)
    let p_seconds = (jI p_seconds)
    let p_basicColor = (jI p_basicColor)
    local l_string : i64 = p_string
    local l_seconds : i64 = p_seconds
    local l_basicColor : i64 = p_basicColor
    if (jt (jnot (jm_contains_1__hS (GameNotification__uget_stringList this) (deref l_string))))
        (jm_add_1__hS (GameNotification__uget_stringList this) (deref l_string))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hO__xInteger (GameNotification__uget_timeList this) (deref l_seconds))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hO__xBasicColor (GameNotification__uget_colorList this) (deref l_basicColor))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig GameNotification__m_clear_0 i64 -> i64
fn GameNotification__m_clear_0 (this)
    returning i64
    let this = (jI this)
    (jm_clear_0 (GameNotification__uget_stringList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (GameNotification__uget_timeList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (GameNotification__uget_colorList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameNotification__m_getSize_0 i64 -> i64
fn GameNotification__m_getSize_0 (this)
    returning i64
    let this = (jI this)
    return (jm_size_0 (GameNotification__uget_stringList this))

