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
# jpackage org.allbinary.game.input
# jclass GameInputLayerManager extends LayerManager
global GameInputLayerManager__sinit = 0:i64
# jsig GameInputLayerManager__clinit -> i64
fn GameInputLayerManager__clinit ()
    returning i64
    if ((deref GameInputLayerManager__sinit) != 0:i64)
        return 0:i64
    GameInputLayerManager__sinit = 1:i64
    (LayerManager__clinit)
    return 0:i64
# jsig GameInputLayerManager__initFields i64 -> i64
fn GameInputLayerManager__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameInputLayerManager__init_0 i64 -> i64
fn GameInputLayerManager__init_0 (this)
    returning i64
    let this = (jI this)
    (LayerManager__init_1 this (LayerManagerNoDebug__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputLayerManager__initFields this)
    return 0:i64
# jsig GameInputLayerManager__new_0 -> i64
fn GameInputLayerManager__new_0 ()
    returning i64
    (GameInputLayerManager__clinit)
    local this : i64 = (jnew (deref jcid_GameInputLayerManager) (deref jsize_GameInputLayerManager))
    (GameInputLayerManager__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

