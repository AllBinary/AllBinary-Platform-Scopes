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
# jclass LayerPlacementTypeFactory extends Object
# jfield LayerPlacementTypeFactory MAP LEFT DOWN UP RIGHT
global LayerPlacementTypeFactory__sinit = 0:i64
global LayerPlacementTypeFactory__sv_instance = 0:i64
# jsig LayerPlacementTypeFactory__sget_instance -> i64
fn LayerPlacementTypeFactory__sget_instance ()
    returning i64
    (LayerPlacementTypeFactory__clinit)
    return (deref LayerPlacementTypeFactory__sv_instance)
# jsig LayerPlacementTypeFactory__sset_instance i64 -> i64
fn LayerPlacementTypeFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (LayerPlacementTypeFactory__clinit)
    LayerPlacementTypeFactory__sv_instance = v
    return v
# jsig LayerPlacementTypeFactory__clinit -> i64
fn LayerPlacementTypeFactory__clinit ()
    returning i64
    if ((deref LayerPlacementTypeFactory__sinit) != 0:i64)
        return 0:i64
    LayerPlacementTypeFactory__sinit = 1:i64
    (Object__clinit)
    LayerPlacementTypeFactory__sv_instance = (LayerPlacementTypeFactory__new_0)
    return 0:i64
# jsig LayerPlacementTypeFactory__initFields i64 -> i64
fn LayerPlacementTypeFactory__initFields (this)
    returning i64
    let this = (jI this)
    (LayerPlacementTypeFactory__uset_MAP this (LayerPlacementType__new_1 (Integer__sget_MAX_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LayerPlacementTypeFactory__uset_LEFT this (LayerPlacementType__new_1 (jm_getValue_0 (jgetf_LEFT (DirectionFactory__s_getInstance_0)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LayerPlacementTypeFactory__uset_DOWN this (LayerPlacementType__new_1 (jm_getValue_0 (jgetf_DOWN (DirectionFactory__s_getInstance_0)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LayerPlacementTypeFactory__uset_UP this (LayerPlacementType__new_1 (jm_getValue_0 (jgetf_UP (DirectionFactory__s_getInstance_0)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (LayerPlacementTypeFactory__uset_RIGHT this (LayerPlacementType__new_1 (jm_getValue_0 (jgetf_RIGHT (DirectionFactory__s_getInstance_0)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LayerPlacementTypeFactory__init_0 i64 -> i64
fn LayerPlacementTypeFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LayerPlacementTypeFactory__initFields this)
# jsig LayerPlacementTypeFactory__new_0 -> i64
fn LayerPlacementTypeFactory__new_0 ()
    returning i64
    (LayerPlacementTypeFactory__clinit)
    local this : i64 = (jnew (deref jcid_LayerPlacementTypeFactory) (deref jsize_LayerPlacementTypeFactory))
    (LayerPlacementTypeFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LayerPlacementTypeFactory__s_getInstance_0 -> i64
fn LayerPlacementTypeFactory__s_getInstance_0 ()
    returning i64
    (LayerPlacementTypeFactory__clinit)
    return (LayerPlacementTypeFactory__sget_instance)

