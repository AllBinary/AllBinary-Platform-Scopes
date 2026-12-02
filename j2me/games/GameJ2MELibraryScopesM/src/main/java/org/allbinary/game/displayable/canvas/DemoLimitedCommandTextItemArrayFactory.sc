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
# jclass DemoLimitedCommandTextItemArrayFactory extends Object
# jfield DemoLimitedCommandTextItemArrayFactory commandTextItemArrayFactory
global DemoLimitedCommandTextItemArrayFactory__sinit = 0:i64
global DemoLimitedCommandTextItemArrayFactory__sv_instance = 0:i64
# jsig DemoLimitedCommandTextItemArrayFactory__sget_instance -> i64
fn DemoLimitedCommandTextItemArrayFactory__sget_instance ()
    returning i64
    (DemoLimitedCommandTextItemArrayFactory__clinit)
    return (deref DemoLimitedCommandTextItemArrayFactory__sv_instance)
# jsig DemoLimitedCommandTextItemArrayFactory__sset_instance i64 -> i64
fn DemoLimitedCommandTextItemArrayFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (DemoLimitedCommandTextItemArrayFactory__clinit)
    DemoLimitedCommandTextItemArrayFactory__sv_instance = v
    return v
# jsig DemoLimitedCommandTextItemArrayFactory__clinit -> i64
fn DemoLimitedCommandTextItemArrayFactory__clinit ()
    returning i64
    if ((deref DemoLimitedCommandTextItemArrayFactory__sinit) != 0:i64)
        return 0:i64
    DemoLimitedCommandTextItemArrayFactory__sinit = 1:i64
    (Object__clinit)
    DemoLimitedCommandTextItemArrayFactory__sv_instance = (DemoLimitedCommandTextItemArrayFactory__new_0)
    return 0:i64
# jsig DemoLimitedCommandTextItemArrayFactory__initFields i64 -> i64
fn DemoLimitedCommandTextItemArrayFactory__initFields (this)
    returning i64
    let this = (jI this)
    (DemoLimitedCommandTextItemArrayFactory__uset_commandTextItemArrayFactory this (CommandTextItemArrayFactory__new_1 (LimitCommandsVisitor__new_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DemoLimitedCommandTextItemArrayFactory__init_0 i64 -> i64
fn DemoLimitedCommandTextItemArrayFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (DemoLimitedCommandTextItemArrayFactory__initFields this)
# jsig DemoLimitedCommandTextItemArrayFactory__new_0 -> i64
fn DemoLimitedCommandTextItemArrayFactory__new_0 ()
    returning i64
    (DemoLimitedCommandTextItemArrayFactory__clinit)
    local this : i64 = (jnew (deref jcid_DemoLimitedCommandTextItemArrayFactory) (deref jsize_DemoLimitedCommandTextItemArrayFactory))
    (DemoLimitedCommandTextItemArrayFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DemoLimitedCommandTextItemArrayFactory__s_getInstance_0 -> i64
fn DemoLimitedCommandTextItemArrayFactory__s_getInstance_0 ()
    returning i64
    (DemoLimitedCommandTextItemArrayFactory__clinit)
    return (DemoLimitedCommandTextItemArrayFactory__sget_instance)
# jsig DemoLimitedCommandTextItemArrayFactory__m_getCommandTextItemArrayFactory_0 i64 -> i64
fn DemoLimitedCommandTextItemArrayFactory__m_getCommandTextItemArrayFactory_0 (this)
    returning i64
    let this = (jI this)
    return (DemoLimitedCommandTextItemArrayFactory__uget_commandTextItemArrayFactory this)

