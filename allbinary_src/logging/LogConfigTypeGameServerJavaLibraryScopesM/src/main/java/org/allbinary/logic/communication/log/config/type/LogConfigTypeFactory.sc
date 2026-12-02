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
# jpackage org.allbinary.logic.communication.log.config.type
# jclass LogConfigTypeFactory extends Object
# jfield LogConfigTypeFactory NO_DESCRIPTION INIT_SERVER LOBBY_SERVER GAME_SERVER GAME_SIMULATOR CUSTOM_TYPES
global LogConfigTypeFactory__sinit = 0:i64
global LogConfigTypeFactory__sv_instance = 0:i64
# jsig LogConfigTypeFactory__sget_instance -> i64
fn LogConfigTypeFactory__sget_instance ()
    returning i64
    (LogConfigTypeFactory__clinit)
    return (deref LogConfigTypeFactory__sv_instance)
# jsig LogConfigTypeFactory__sset_instance i64 -> i64
fn LogConfigTypeFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (LogConfigTypeFactory__clinit)
    LogConfigTypeFactory__sv_instance = v
    return v
# jsig LogConfigTypeFactory__clinit -> i64
fn LogConfigTypeFactory__clinit ()
    returning i64
    if ((deref LogConfigTypeFactory__sinit) != 0:i64)
        return 0:i64
    LogConfigTypeFactory__sinit = 1:i64
    (Object__clinit)
    LogConfigTypeFactory__sv_instance = (LogConfigTypeFactory__new_0)
    return 0:i64
# jsig LogConfigTypeFactory__initFields i64 -> i64
fn LogConfigTypeFactory__initFields (this)
    returning i64
    let this = (jI this)
    (LogConfigTypeFactory__uset_NO_DESCRIPTION this (jr_str "No Description"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogConfigTypeFactory__uset_INIT_SERVER this (LogConfigType__new_2 (jr_str "Init Server") (LogConfigTypeFactory__uget_NO_DESCRIPTION this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogConfigTypeFactory__uset_LOBBY_SERVER this (LogConfigType__new_2 (jr_str "Lobby Server") (LogConfigTypeFactory__uget_NO_DESCRIPTION this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogConfigTypeFactory__uset_GAME_SERVER this (LogConfigType__new_2 (jr_str "Game Server") (LogConfigTypeFactory__uget_NO_DESCRIPTION this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogConfigTypeFactory__uset_GAME_SIMULATOR this (LogConfigType__new_2 (jr_str "Game Simulator") (LogConfigTypeFactory__uget_NO_DESCRIPTION this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogConfigTypeFactory__uset_CUSTOM_TYPES this (LogConfigType__new_2 (jr_str "Custom Types") (LogConfigTypeFactory__uget_NO_DESCRIPTION this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LogConfigTypeFactory__s_getInstance_0 -> i64
fn LogConfigTypeFactory__s_getInstance_0 ()
    returning i64
    (LogConfigTypeFactory__clinit)
    return (LogConfigTypeFactory__sget_instance)
# jsig LogConfigTypeFactory__init_0 i64 -> i64
fn LogConfigTypeFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LogConfigTypeFactory__initFields this)
    (jm_add_1__hO (LogConfigTypes__sget_LOGGING) (LogConfigTypeFactory__uget_INIT_SERVER this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LogConfigTypeFactory__new_0 -> i64
fn LogConfigTypeFactory__new_0 ()
    returning i64
    (LogConfigTypeFactory__clinit)
    local this : i64 = (jnew (deref jcid_LogConfigTypeFactory) (deref jsize_LogConfigTypeFactory))
    (LogConfigTypeFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

