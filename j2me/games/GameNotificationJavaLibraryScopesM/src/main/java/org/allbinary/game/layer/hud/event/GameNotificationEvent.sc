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
# jpackage org.allbinary.game.layer.hud.event
# jclass GameNotificationEvent extends AllBinaryEventObject
# jfield GameNotificationEvent string seconds basicColor removeable
global GameNotificationEvent__sinit = 0:i64
# jsig GameNotificationEvent__clinit -> i64
fn GameNotificationEvent__clinit ()
    returning i64
    if ((deref GameNotificationEvent__sinit) != 0:i64)
        return 0:i64
    GameNotificationEvent__sinit = 1:i64
    (AllBinaryEventObject__clinit)
    return 0:i64
# jsig GameNotificationEvent__initFields i64 -> i64
fn GameNotificationEvent__initFields (this)
    returning i64
    let this = (jI this)
    (GameNotificationEvent__uset_string this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameNotificationEvent__uset_basicColor this (jgetf_BLACK (BasicColorFactory__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameNotificationEvent__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn GameNotificationEvent__init_5 (this p_anyType p_string p_seconds p_basicColor p_permanent)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    let p_string = (jI p_string)
    let p_seconds = (jI p_seconds)
    let p_basicColor = (jI p_basicColor)
    let p_permanent = (jI p_permanent)
    local l_anyType : i64 = p_anyType
    local l_string : i64 = p_string
    local l_seconds : i64 = p_seconds
    local l_basicColor : i64 = p_basicColor
    local l_permanent : i64 = p_permanent
    (AllBinaryEventObject__init_1 this (deref l_anyType))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameNotificationEvent__initFields this)
    (jm_setString_1__hS this (deref l_string))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameNotificationEvent__uset_seconds this (deref l_seconds))
    (jm_setBasicColorP_1__hO__xBasicColor this (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameNotificationEvent__uset_removeable this (deref l_permanent))
    return 0:i64
# jsig GameNotificationEvent__new_5 i64 i64 i64 i64 i64 -> i64
fn GameNotificationEvent__new_5 (p_anyType p_string p_seconds p_basicColor p_permanent)
    returning i64
    let p_anyType = (jI p_anyType)
    let p_string = (jI p_string)
    let p_seconds = (jI p_seconds)
    let p_basicColor = (jI p_basicColor)
    let p_permanent = (jI p_permanent)
    (GameNotificationEvent__clinit)
    local this : i64 = (jnew (deref jcid_GameNotificationEvent) (deref jsize_GameNotificationEvent))
    (GameNotificationEvent__init_5 (deref this) p_anyType p_string p_seconds p_basicColor p_permanent)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameNotificationEvent__m_getString_0 i64 -> i64
fn GameNotificationEvent__m_getString_0 (this)
    returning i64
    let this = (jI this)
    return (GameNotificationEvent__uget_string this)
# jsig GameNotificationEvent__m_getSeconds_0 i64 -> i64
fn GameNotificationEvent__m_getSeconds_0 (this)
    returning i64
    let this = (jI this)
    return (GameNotificationEvent__uget_seconds this)
# jsig GameNotificationEvent__m_getBasicColorP_0 i64 -> i64
fn GameNotificationEvent__m_getBasicColorP_0 (this)
    returning i64
    let this = (jI this)
    return (GameNotificationEvent__uget_basicColor this)
# jsig GameNotificationEvent__m_getPermanent_0 i64 -> i64
fn GameNotificationEvent__m_getPermanent_0 (this)
    returning i64
    let this = (jI this)
    return (GameNotificationEvent__uget_removeable this)
# jsig GameNotificationEvent__m_setString_1__pS i64 i64 -> i64
fn GameNotificationEvent__m_setString_1__pS (this p_string)
    returning i64
    let this = (jI this)
    let p_string = (jI p_string)
    local l_string : i64 = p_string
    (GameNotificationEvent__uset_string this (deref l_string))
    return 0:i64
# jsig GameNotificationEvent__m_setBasicColorP_1__pO__xBasicColor i64 i64 -> i64
fn GameNotificationEvent__m_setBasicColorP_1__pO__xBasicColor (this p_basicColor)
    returning i64
    let this = (jI this)
    let p_basicColor = (jI p_basicColor)
    local l_basicColor : i64 = p_basicColor
    (GameNotificationEvent__uset_basicColor this (deref l_basicColor))
    return 0:i64

