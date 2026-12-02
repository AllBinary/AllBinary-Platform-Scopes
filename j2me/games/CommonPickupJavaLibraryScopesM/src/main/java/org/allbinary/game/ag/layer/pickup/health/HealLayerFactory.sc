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
# jpackage org.allbinary.game.ag.layer.pickup.health
# jclass HealLayerFactory extends Object implements AllBinaryLayerFactoryInterface
global HealLayerFactory__sinit = 0:i64
# jsig HealLayerFactory__clinit -> i64
fn HealLayerFactory__clinit ()
    returning i64
    if ((deref HealLayerFactory__sinit) != 0:i64)
        return 0:i64
    HealLayerFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig HealLayerFactory__initFields i64 -> i64
fn HealLayerFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig HealLayerFactory__init_0 i64 -> i64
fn HealLayerFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (HealLayerFactory__initFields this)
# jsig HealLayerFactory__new_0 -> i64
fn HealLayerFactory__new_0 ()
    returning i64
    (HealLayerFactory__clinit)
    local this : i64 = (jnew (deref jcid_HealLayerFactory) (deref jsize_HealLayerFactory))
    (HealLayerFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HealLayerFactory__m_getInstance_0 i64 -> i64
fn HealLayerFactory__m_getInstance_0 (this)
    returning i64
    let this = (jI this)
    return (HealLayer__new_0)

