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
# jpackage org.allbinary.game.ag.layer.weapon.mine
# jclass MineLayerFactory extends Object implements AllBinaryLayerFactoryInterface
# jfield MineLayerFactory viewPositionFactoryInterface
global MineLayerFactory__sinit = 0:i64
# jsig MineLayerFactory__clinit -> i64
fn MineLayerFactory__clinit ()
    returning i64
    if ((deref MineLayerFactory__sinit) != 0:i64)
        return 0:i64
    MineLayerFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig MineLayerFactory__initFields i64 -> i64
fn MineLayerFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MineLayerFactory__init_1 i64 i64 -> i64
fn MineLayerFactory__init_1 (this p_viewPositionFactoryInterface)
    returning i64
    let this = (jI this)
    let p_viewPositionFactoryInterface = (jI p_viewPositionFactoryInterface)
    local l_viewPositionFactoryInterface : i64 = p_viewPositionFactoryInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MineLayerFactory__initFields this)
    (MineLayerFactory__uset_viewPositionFactoryInterface this (deref l_viewPositionFactoryInterface))
    return 0:i64
# jsig MineLayerFactory__new_1 i64 -> i64
fn MineLayerFactory__new_1 (p_viewPositionFactoryInterface)
    returning i64
    let p_viewPositionFactoryInterface = (jI p_viewPositionFactoryInterface)
    (MineLayerFactory__clinit)
    local this : i64 = (jnew (deref jcid_MineLayerFactory) (deref jsize_MineLayerFactory))
    (MineLayerFactory__init_1 (deref this) p_viewPositionFactoryInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MineLayerFactory__m_getInstance_0 i64 -> i64
fn MineLayerFactory__m_getInstance_0 (this)
    returning i64
    let this = (jI this)
    return (MineLayer__new_1 (jm_getInstance_0 (MineLayerFactory__uget_viewPositionFactoryInterface this)))

