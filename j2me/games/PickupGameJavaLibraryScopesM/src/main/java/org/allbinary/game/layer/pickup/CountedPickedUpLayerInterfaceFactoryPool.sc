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
# jclass CountedPickedUpLayerInterfaceFactoryPool extends Object
# jfield CountedPickedUpLayerInterfaceFactoryPool list
global CountedPickedUpLayerInterfaceFactoryPool__sinit = 0:i64
global CountedPickedUpLayerInterfaceFactoryPool__sv_SINGLETON = 0:i64
# jsig CountedPickedUpLayerInterfaceFactoryPool__sget_SINGLETON -> i64
fn CountedPickedUpLayerInterfaceFactoryPool__sget_SINGLETON ()
    returning i64
    (CountedPickedUpLayerInterfaceFactoryPool__clinit)
    return (deref CountedPickedUpLayerInterfaceFactoryPool__sv_SINGLETON)
# jsig CountedPickedUpLayerInterfaceFactoryPool__sset_SINGLETON i64 -> i64
fn CountedPickedUpLayerInterfaceFactoryPool__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (CountedPickedUpLayerInterfaceFactoryPool__clinit)
    CountedPickedUpLayerInterfaceFactoryPool__sv_SINGLETON = v
    return v
# jsig CountedPickedUpLayerInterfaceFactoryPool__clinit -> i64
fn CountedPickedUpLayerInterfaceFactoryPool__clinit ()
    returning i64
    if ((deref CountedPickedUpLayerInterfaceFactoryPool__sinit) != 0:i64)
        return 0:i64
    CountedPickedUpLayerInterfaceFactoryPool__sinit = 1:i64
    (Object__clinit)
    CountedPickedUpLayerInterfaceFactoryPool__sv_SINGLETON = (CountedPickedUpLayerInterfaceFactoryPool__new_0)
    return 0:i64
# jsig CountedPickedUpLayerInterfaceFactoryPool__initFields i64 -> i64
fn CountedPickedUpLayerInterfaceFactoryPool__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CountedPickedUpLayerInterfaceFactoryPool__init_0 i64 -> i64
fn CountedPickedUpLayerInterfaceFactoryPool__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CountedPickedUpLayerInterfaceFactoryPool__initFields this)
    (CountedPickedUpLayerInterfaceFactoryPool__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CountedPickedUpLayerInterfaceFactoryPool__new_0 -> i64
fn CountedPickedUpLayerInterfaceFactoryPool__new_0 ()
    returning i64
    (CountedPickedUpLayerInterfaceFactoryPool__clinit)
    local this : i64 = (jnew (deref jcid_CountedPickedUpLayerInterfaceFactoryPool) (deref jsize_CountedPickedUpLayerInterfaceFactoryPool))
    (CountedPickedUpLayerInterfaceFactoryPool__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CountedPickedUpLayerInterfaceFactoryPool__m_getList_0 i64 -> i64
fn CountedPickedUpLayerInterfaceFactoryPool__m_getList_0 (this)
    returning i64
    let this = (jI this)
    return (CountedPickedUpLayerInterfaceFactoryPool__uget_list this)
# jsig CountedPickedUpLayerInterfaceFactoryPool__s_getInstance_0 -> i64
fn CountedPickedUpLayerInterfaceFactoryPool__s_getInstance_0 ()
    returning i64
    (CountedPickedUpLayerInterfaceFactoryPool__clinit)
    return (CountedPickedUpLayerInterfaceFactoryPool__sget_SINGLETON)
# jsig CountedPickedUpLayerInterfaceFactoryPool__s_init_0 -> i64
fn CountedPickedUpLayerInterfaceFactoryPool__s_init_0 ()
    returning i64
    (CountedPickedUpLayerInterfaceFactoryPool__clinit)
    (CountedPickedUpLayerInterfaceFactoryPool__sset_SINGLETON (CountedPickedUpLayerInterfaceFactoryPool__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

