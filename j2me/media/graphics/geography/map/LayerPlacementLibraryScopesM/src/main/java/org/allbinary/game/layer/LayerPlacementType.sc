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
# jpackage org.allbinary.game.layer
# jclass LayerPlacementType extends Object
# jfield LayerPlacementType type
global LayerPlacementType__sinit = 0:i64
# jsig LayerPlacementType__clinit -> i64
fn LayerPlacementType__clinit ()
    returning i64
    if ((deref LayerPlacementType__sinit) != 0:i64)
        return 0:i64
    LayerPlacementType__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig LayerPlacementType__initFields i64 -> i64
fn LayerPlacementType__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig LayerPlacementType__init_1 i64 i64 -> i64
fn LayerPlacementType__init_1 (this p_type)
    returning i64
    let this = (jI this)
    let p_type = (jI p_type)
    local l_type : i64 = p_type
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LayerPlacementType__initFields this)
    (LayerPlacementType__uset_type this (deref l_type))
    return 0:i64
# jsig LayerPlacementType__new_1 i64 -> i64
fn LayerPlacementType__new_1 (p_type)
    returning i64
    let p_type = (jI p_type)
    (LayerPlacementType__clinit)
    local this : i64 = (jnew (deref jcid_LayerPlacementType) (deref jsize_LayerPlacementType))
    (LayerPlacementType__init_1 (deref this) p_type)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LayerPlacementType__m_getType_0 i64 -> i64
fn LayerPlacementType__m_getType_0 (this)
    returning i64
    let this = (jI this)
    return (LayerPlacementType__uget_type this)
# jsig LayerPlacementType__m_setType_1__pI i64 i64 -> i64
fn LayerPlacementType__m_setType_1__pI (this p_type)
    returning i64
    let this = (jI this)
    let p_type = (jI p_type)
    local l_type : i64 = p_type
    (LayerPlacementType__uset_type this (deref l_type))
    return 0:i64

