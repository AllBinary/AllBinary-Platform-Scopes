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
# jpackage org.allbinary.game.tracking
# jclass GenericTrackingLayerCircularStaticPool extends AllBinaryLayerCircularPool
global GenericTrackingLayerCircularStaticPool__sinit = 0:i64
global GenericTrackingLayerCircularStaticPool__sv_SINGLETON = 0:i64
# jsig GenericTrackingLayerCircularStaticPool__sget_SINGLETON -> i64
fn GenericTrackingLayerCircularStaticPool__sget_SINGLETON ()
    returning i64
    (GenericTrackingLayerCircularStaticPool__clinit)
    return (deref GenericTrackingLayerCircularStaticPool__sv_SINGLETON)
# jsig GenericTrackingLayerCircularStaticPool__sset_SINGLETON i64 -> i64
fn GenericTrackingLayerCircularStaticPool__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (GenericTrackingLayerCircularStaticPool__clinit)
    GenericTrackingLayerCircularStaticPool__sv_SINGLETON = v
    return v
# jsig GenericTrackingLayerCircularStaticPool__clinit -> i64
fn GenericTrackingLayerCircularStaticPool__clinit ()
    returning i64
    if ((deref GenericTrackingLayerCircularStaticPool__sinit) != 0:i64)
        return 0:i64
    GenericTrackingLayerCircularStaticPool__sinit = 1:i64
    (AllBinaryLayerCircularPool__clinit)
    GenericTrackingLayerCircularStaticPool__sv_SINGLETON = (GenericTrackingLayerCircularStaticPool__new_0)
    return 0:i64
# jsig GenericTrackingLayerCircularStaticPool__initFields i64 -> i64
fn GenericTrackingLayerCircularStaticPool__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GenericTrackingLayerCircularStaticPool__init_0 i64 -> i64
fn GenericTrackingLayerCircularStaticPool__init_0 (this)
    returning i64
    let this = (jI this)
    (AllBinaryLayerCircularPool__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericTrackingLayerCircularStaticPool__initFields this)
    return 0:i64
# jsig GenericTrackingLayerCircularStaticPool__new_0 -> i64
fn GenericTrackingLayerCircularStaticPool__new_0 ()
    returning i64
    (GenericTrackingLayerCircularStaticPool__clinit)
    local this : i64 = (jnew (deref jcid_GenericTrackingLayerCircularStaticPool) (deref jsize_GenericTrackingLayerCircularStaticPool))
    (GenericTrackingLayerCircularStaticPool__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GenericTrackingLayerCircularStaticPool__s_getInstance_0 -> i64
fn GenericTrackingLayerCircularStaticPool__s_getInstance_0 ()
    returning i64
    (GenericTrackingLayerCircularStaticPool__clinit)
    return (GenericTrackingLayerCircularStaticPool__sget_SINGLETON)

