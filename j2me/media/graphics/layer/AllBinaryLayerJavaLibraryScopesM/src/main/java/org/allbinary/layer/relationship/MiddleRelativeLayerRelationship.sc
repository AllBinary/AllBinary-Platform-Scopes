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
# jpackage org.allbinary.layer.relationship
# jclass MiddleRelativeLayerRelationship extends RelativeLayerRelationship
global MiddleRelativeLayerRelationship__sinit = 0:i64
# jsig MiddleRelativeLayerRelationship__clinit -> i64
fn MiddleRelativeLayerRelationship__clinit ()
    returning i64
    if ((deref MiddleRelativeLayerRelationship__sinit) != 0:i64)
        return 0:i64
    MiddleRelativeLayerRelationship__sinit = 1:i64
    (RelativeLayerRelationship__clinit)
    return 0:i64
# jsig MiddleRelativeLayerRelationship__initFields i64 -> i64
fn MiddleRelativeLayerRelationship__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MiddleRelativeLayerRelationship__init_1 i64 i64 -> i64
fn MiddleRelativeLayerRelationship__init_1 (this p_layer)
    returning i64
    let this = (jI this)
    let p_layer = (jI p_layer)
    local l_layer : i64 = p_layer
    (RelativeLayerRelationship__init_3 this (deref l_layer) (jm_createXY_2__hII (PointFactory__s_getInstance_0) (jm_getHalfWidth_0 (deref l_layer)) (jm_getHalfHeight_0 (deref l_layer))) (jm_getImmutableInstance_0 (BasicArrayListUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (MiddleRelativeLayerRelationship__initFields this)
    return 0:i64
# jsig MiddleRelativeLayerRelationship__new_1 i64 -> i64
fn MiddleRelativeLayerRelationship__new_1 (p_layer)
    returning i64
    let p_layer = (jI p_layer)
    (MiddleRelativeLayerRelationship__clinit)
    local this : i64 = (jnew (deref jcid_MiddleRelativeLayerRelationship) (deref jsize_MiddleRelativeLayerRelationship))
    (MiddleRelativeLayerRelationship__init_1 (deref this) p_layer)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

