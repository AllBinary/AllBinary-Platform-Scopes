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
# jpackage org.allbinary.game.init
# jclass BasicBuildGameInitializerFactory extends Object implements GameInitializationInterfaceFactoryInterface
global BasicBuildGameInitializerFactory__sinit = 0:i64
global BasicBuildGameInitializerFactory__sv_NULL_BASE_BUILD_GMAE_INITIALIZER_FACTORY = 0:i64
# jsig BasicBuildGameInitializerFactory__sget_NULL_BASE_BUILD_GMAE_INITIALIZER_FACTORY -> i64
fn BasicBuildGameInitializerFactory__sget_NULL_BASE_BUILD_GMAE_INITIALIZER_FACTORY ()
    returning i64
    (BasicBuildGameInitializerFactory__clinit)
    return (deref BasicBuildGameInitializerFactory__sv_NULL_BASE_BUILD_GMAE_INITIALIZER_FACTORY)
# jsig BasicBuildGameInitializerFactory__sset_NULL_BASE_BUILD_GMAE_INITIALIZER_FACTORY i64 -> i64
fn BasicBuildGameInitializerFactory__sset_NULL_BASE_BUILD_GMAE_INITIALIZER_FACTORY (v)
    returning i64
    let v = (jI v)
    (BasicBuildGameInitializerFactory__clinit)
    BasicBuildGameInitializerFactory__sv_NULL_BASE_BUILD_GMAE_INITIALIZER_FACTORY = v
    return v
# jsig BasicBuildGameInitializerFactory__clinit -> i64
fn BasicBuildGameInitializerFactory__clinit ()
    returning i64
    if ((deref BasicBuildGameInitializerFactory__sinit) != 0:i64)
        return 0:i64
    BasicBuildGameInitializerFactory__sinit = 1:i64
    (Object__clinit)
    BasicBuildGameInitializerFactory__sv_NULL_BASE_BUILD_GMAE_INITIALIZER_FACTORY = (BasicBuildGameInitializerFactory__new_0)
    return 0:i64
# jsig BasicBuildGameInitializerFactory__initFields i64 -> i64
fn BasicBuildGameInitializerFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicBuildGameInitializerFactory__init_0 i64 -> i64
fn BasicBuildGameInitializerFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BasicBuildGameInitializerFactory__initFields this)
# jsig BasicBuildGameInitializerFactory__new_0 -> i64
fn BasicBuildGameInitializerFactory__new_0 ()
    returning i64
    (BasicBuildGameInitializerFactory__clinit)
    local this : i64 = (jnew (deref jcid_BasicBuildGameInitializerFactory) (deref jsize_BasicBuildGameInitializerFactory))
    (BasicBuildGameInitializerFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicBuildGameInitializerFactory__m_getInstance_0 i64 -> i64
fn BasicBuildGameInitializerFactory__m_getInstance_0 (this)
    returning i64
    let this = (jI this)
    return (BaseGameInitialization__sget_NULL_BASE_GAME_INITIALIZATION)

