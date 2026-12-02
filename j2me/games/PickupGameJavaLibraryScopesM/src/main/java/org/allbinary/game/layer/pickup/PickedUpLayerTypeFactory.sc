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
# jclass PickedUpLayerTypeFactory extends Object
# jfield PickedUpLayerTypeFactory NONE BEAM MINE PROJECTILE ENHANCEMENT MORPH PART HEAL LIFE POINTS
global PickedUpLayerTypeFactory__sinit = 0:i64
global PickedUpLayerTypeFactory__sv_instance = 0:i64
# jsig PickedUpLayerTypeFactory__sget_instance -> i64
fn PickedUpLayerTypeFactory__sget_instance ()
    returning i64
    (PickedUpLayerTypeFactory__clinit)
    return (deref PickedUpLayerTypeFactory__sv_instance)
# jsig PickedUpLayerTypeFactory__sset_instance i64 -> i64
fn PickedUpLayerTypeFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (PickedUpLayerTypeFactory__clinit)
    PickedUpLayerTypeFactory__sv_instance = v
    return v
# jsig PickedUpLayerTypeFactory__clinit -> i64
fn PickedUpLayerTypeFactory__clinit ()
    returning i64
    if ((deref PickedUpLayerTypeFactory__sinit) != 0:i64)
        return 0:i64
    PickedUpLayerTypeFactory__sinit = 1:i64
    (Object__clinit)
    PickedUpLayerTypeFactory__sv_instance = (PickedUpLayerTypeFactory__new_0)
    return 0:i64
# jsig PickedUpLayerTypeFactory__initFields i64 -> i64
fn PickedUpLayerTypeFactory__initFields (this)
    returning i64
    let this = (jI this)
    (PickedUpLayerTypeFactory__uset_NONE this (PickedUpLayerType__new_1 (jgetf_NULL_STRING (StringUtil__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PickedUpLayerTypeFactory__uset_BEAM this (PickedUpLayerType__new_1 (jr_str "BEAM")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PickedUpLayerTypeFactory__uset_MINE this (PickedUpLayerType__new_1 (jr_str "MINE")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PickedUpLayerTypeFactory__uset_PROJECTILE this (PickedUpLayerType__new_1 (jr_str "PROJECTILE")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PickedUpLayerTypeFactory__uset_ENHANCEMENT this (PickedUpLayerType__new_1 (jr_str "Enhancement")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PickedUpLayerTypeFactory__uset_MORPH this (PickedUpLayerType__new_1 (jr_str "Morph")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PickedUpLayerTypeFactory__uset_PART this (PickedUpLayerType__new_1 (jr_str "Part")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PickedUpLayerTypeFactory__uset_HEAL this (PickedUpLayerType__new_1 (jr_str "Heal")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PickedUpLayerTypeFactory__uset_LIFE this (PickedUpLayerType__new_1 (jr_str "Life")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PickedUpLayerTypeFactory__uset_POINTS this (PickedUpLayerType__new_1 (jr_str "Points")))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PickedUpLayerTypeFactory__init_0 i64 -> i64
fn PickedUpLayerTypeFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PickedUpLayerTypeFactory__initFields this)
# jsig PickedUpLayerTypeFactory__new_0 -> i64
fn PickedUpLayerTypeFactory__new_0 ()
    returning i64
    (PickedUpLayerTypeFactory__clinit)
    local this : i64 = (jnew (deref jcid_PickedUpLayerTypeFactory) (deref jsize_PickedUpLayerTypeFactory))
    (PickedUpLayerTypeFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PickedUpLayerTypeFactory__s_getInstance_0 -> i64
fn PickedUpLayerTypeFactory__s_getInstance_0 ()
    returning i64
    (PickedUpLayerTypeFactory__clinit)
    return (PickedUpLayerTypeFactory__sget_instance)

