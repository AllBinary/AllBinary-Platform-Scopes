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
# jpackage org.allbinary.game.terrain
# jclass TerrainEventFactory extends Object implements AllBinaryEventObjectFactoryInterface
global TerrainEventFactory__sinit = 0:i64
# jsig TerrainEventFactory__clinit -> i64
fn TerrainEventFactory__clinit ()
    returning i64
    if ((deref TerrainEventFactory__sinit) != 0:i64)
        return 0:i64
    TerrainEventFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TerrainEventFactory__initFields i64 -> i64
fn TerrainEventFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TerrainEventFactory__init_0 i64 -> i64
fn TerrainEventFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TerrainEventFactory__initFields this)
    return 0:i64
# jsig TerrainEventFactory__new_0 -> i64
fn TerrainEventFactory__new_0 ()
    returning i64
    (TerrainEventFactory__clinit)
    local this : i64 = (jnew (deref jcid_TerrainEventFactory) (deref jsize_TerrainEventFactory))
    (TerrainEventFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TerrainEventFactory__m_getInstance_0 i64 -> i64
fn TerrainEventFactory__m_getInstance_0 (this)
    returning i64
    let this = (jI this)
    return (TerrainEvent__new_1 (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))

