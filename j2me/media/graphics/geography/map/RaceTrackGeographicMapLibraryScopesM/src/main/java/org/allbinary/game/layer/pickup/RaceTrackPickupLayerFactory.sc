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
# jpackage org.allbinary.game.layer.pickup
# jclass RaceTrackPickupLayerFactory extends Object implements AllBinaryLayerFactoryInterface
global RaceTrackPickupLayerFactory__sinit = 0:i64
# jsig RaceTrackPickupLayerFactory__clinit -> i64
fn RaceTrackPickupLayerFactory__clinit ()
    returning i64
    if ((deref RaceTrackPickupLayerFactory__sinit) != 0:i64)
        return 0:i64
    RaceTrackPickupLayerFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig RaceTrackPickupLayerFactory__initFields i64 -> i64
fn RaceTrackPickupLayerFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RaceTrackPickupLayerFactory__init_0 i64 -> i64
fn RaceTrackPickupLayerFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (RaceTrackPickupLayerFactory__initFields this)
# jsig RaceTrackPickupLayerFactory__new_0 -> i64
fn RaceTrackPickupLayerFactory__new_0 ()
    returning i64
    (RaceTrackPickupLayerFactory__clinit)
    local this : i64 = (jnew (deref jcid_RaceTrackPickupLayerFactory) (deref jsize_RaceTrackPickupLayerFactory))
    (RaceTrackPickupLayerFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RaceTrackPickupLayerFactory__m_getInstance_0 i64 -> i64
fn RaceTrackPickupLayerFactory__m_getInstance_0 (this)
    returning i64
    let this = (jI this)
    return (RaceTrackPickupLayer__new_0)

