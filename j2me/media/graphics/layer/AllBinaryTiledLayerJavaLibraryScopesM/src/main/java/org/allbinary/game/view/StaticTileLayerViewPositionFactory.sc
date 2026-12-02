#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2006 AllBinary 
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
# jpackage org.allbinary.game.view
# jclass StaticTileLayerViewPositionFactory extends Object implements ViewPositionFactoryInterface
global StaticTileLayerViewPositionFactory__sinit = 0:i64
# jsig StaticTileLayerViewPositionFactory__clinit -> i64
fn StaticTileLayerViewPositionFactory__clinit ()
    returning i64
    if ((deref StaticTileLayerViewPositionFactory__sinit) != 0:i64)
        return 0:i64
    StaticTileLayerViewPositionFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig StaticTileLayerViewPositionFactory__initFields i64 -> i64
fn StaticTileLayerViewPositionFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig StaticTileLayerViewPositionFactory__init_0 i64 -> i64
fn StaticTileLayerViewPositionFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (StaticTileLayerViewPositionFactory__initFields this)
# jsig StaticTileLayerViewPositionFactory__new_0 -> i64
fn StaticTileLayerViewPositionFactory__new_0 ()
    returning i64
    (StaticTileLayerViewPositionFactory__clinit)
    local this : i64 = (jnew (deref jcid_StaticTileLayerViewPositionFactory) (deref jsize_StaticTileLayerViewPositionFactory))
    (StaticTileLayerViewPositionFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StaticTileLayerViewPositionFactory__m_getInstance_0 i64 -> i64
fn StaticTileLayerViewPositionFactory__m_getInstance_0 (this)
    returning i64
    let this = (jI this)
    return (StaticTileLayerIntoPositionViewPosition__new_0)

