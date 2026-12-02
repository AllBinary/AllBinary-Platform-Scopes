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
# jpackage org.allbinary.game.displayable.canvas
# jclass GameLimitedCommandTextItemArrayFactory extends Object
# jfield GameLimitedCommandTextItemArrayFactory commandTextItemArrayFactory
global GameLimitedCommandTextItemArrayFactory__sinit = 0:i64
global GameLimitedCommandTextItemArrayFactory__sv_instance = 0:i64
# jsig GameLimitedCommandTextItemArrayFactory__sget_instance -> i64
fn GameLimitedCommandTextItemArrayFactory__sget_instance ()
    returning i64
    (GameLimitedCommandTextItemArrayFactory__clinit)
    return (deref GameLimitedCommandTextItemArrayFactory__sv_instance)
# jsig GameLimitedCommandTextItemArrayFactory__sset_instance i64 -> i64
fn GameLimitedCommandTextItemArrayFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (GameLimitedCommandTextItemArrayFactory__clinit)
    GameLimitedCommandTextItemArrayFactory__sv_instance = v
    return v
# jsig GameLimitedCommandTextItemArrayFactory__clinit -> i64
fn GameLimitedCommandTextItemArrayFactory__clinit ()
    returning i64
    if ((deref GameLimitedCommandTextItemArrayFactory__sinit) != 0:i64)
        return 0:i64
    GameLimitedCommandTextItemArrayFactory__sinit = 1:i64
    (Object__clinit)
    GameLimitedCommandTextItemArrayFactory__sv_instance = (GameLimitedCommandTextItemArrayFactory__new_0)
    return 0:i64
# jsig GameLimitedCommandTextItemArrayFactory__initFields i64 -> i64
fn GameLimitedCommandTextItemArrayFactory__initFields (this)
    returning i64
    let this = (jI this)
    (GameLimitedCommandTextItemArrayFactory__uset_commandTextItemArrayFactory this (CommandTextItemArrayFactory__new_1 (LimitCommandsVisitor__new_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameLimitedCommandTextItemArrayFactory__init_0 i64 -> i64
fn GameLimitedCommandTextItemArrayFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GameLimitedCommandTextItemArrayFactory__initFields this)
# jsig GameLimitedCommandTextItemArrayFactory__new_0 -> i64
fn GameLimitedCommandTextItemArrayFactory__new_0 ()
    returning i64
    (GameLimitedCommandTextItemArrayFactory__clinit)
    local this : i64 = (jnew (deref jcid_GameLimitedCommandTextItemArrayFactory) (deref jsize_GameLimitedCommandTextItemArrayFactory))
    (GameLimitedCommandTextItemArrayFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameLimitedCommandTextItemArrayFactory__s_getInstance_0 -> i64
fn GameLimitedCommandTextItemArrayFactory__s_getInstance_0 ()
    returning i64
    (GameLimitedCommandTextItemArrayFactory__clinit)
    return (GameLimitedCommandTextItemArrayFactory__sget_instance)
# jsig GameLimitedCommandTextItemArrayFactory__m_getCommandTextItemArrayFactory_0 i64 -> i64
fn GameLimitedCommandTextItemArrayFactory__m_getCommandTextItemArrayFactory_0 (this)
    returning i64
    let this = (jI this)
    return (GameLimitedCommandTextItemArrayFactory__uget_commandTextItemArrayFactory this)

