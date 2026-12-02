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
# jclass NoGameNotificationHudSingleton extends Object
# jfield NoGameNotificationHudSingleton logUtil gameNotificationHud
global NoGameNotificationHudSingleton__sinit = 0:i64
global NoGameNotificationHudSingleton__sv_instance = 0:i64
# jsig NoGameNotificationHudSingleton__sget_instance -> i64
fn NoGameNotificationHudSingleton__sget_instance ()
    returning i64
    (NoGameNotificationHudSingleton__clinit)
    return (deref NoGameNotificationHudSingleton__sv_instance)
# jsig NoGameNotificationHudSingleton__sset_instance i64 -> i64
fn NoGameNotificationHudSingleton__sset_instance (v)
    returning i64
    let v = (jI v)
    (NoGameNotificationHudSingleton__clinit)
    NoGameNotificationHudSingleton__sv_instance = v
    return v
# jsig NoGameNotificationHudSingleton__clinit -> i64
fn NoGameNotificationHudSingleton__clinit ()
    returning i64
    if ((deref NoGameNotificationHudSingleton__sinit) != 0:i64)
        return 0:i64
    NoGameNotificationHudSingleton__sinit = 1:i64
    (Object__clinit)
    NoGameNotificationHudSingleton__sv_instance = (NoGameNotificationHudSingleton__new_0)
    return 0:i64
# jsig NoGameNotificationHudSingleton__initFields i64 -> i64
fn NoGameNotificationHudSingleton__initFields (this)
    returning i64
    let this = (jI this)
    (NoGameNotificationHudSingleton__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NoGameNotificationHudSingleton__uset_gameNotificationHud this (GameNotificationHud__sget_NULL_GAME_NOTIFICATION))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NoGameNotificationHudSingleton__s_getInstance_0 -> i64
fn NoGameNotificationHudSingleton__s_getInstance_0 ()
    returning i64
    (NoGameNotificationHudSingleton__clinit)
    return (NoGameNotificationHudSingleton__sget_instance)
# jsig NoGameNotificationHudSingleton__init_0 i64 -> i64
fn NoGameNotificationHudSingleton__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NoGameNotificationHudSingleton__initFields this)
    loop ()
        local l_basicHudFactory : i64 = (BasicHudFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        (NoGameNotificationHudSingleton__uset_gameNotificationHud this (NoGameGameNotificationHud__new_0))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (NoGameNotificationHudSingleton__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_CONSTRUCTOR (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig NoGameNotificationHudSingleton__new_0 -> i64
fn NoGameNotificationHudSingleton__new_0 ()
    returning i64
    (NoGameNotificationHudSingleton__clinit)
    local this : i64 = (jnew (deref jcid_NoGameNotificationHudSingleton) (deref jsize_NoGameNotificationHudSingleton))
    (NoGameNotificationHudSingleton__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NoGameNotificationHudSingleton__m_getGameNotificationHud_0 i64 -> i64
fn NoGameNotificationHudSingleton__m_getGameNotificationHud_0 (this)
    returning i64
    let this = (jI this)
    return (NoGameNotificationHudSingleton__uget_gameNotificationHud this)

