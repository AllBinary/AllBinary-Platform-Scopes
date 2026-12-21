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
# jpackage org.allbinary.game.ai
# jclass ArtificialIntelligenceInterfaceFactoryInterfaceFactory extends Object
# jfield ArtificialIntelligenceInterfaceFactoryInterfaceFactory list
global ArtificialIntelligenceInterfaceFactoryInterfaceFactory__sinit = 0:i64
global ArtificialIntelligenceInterfaceFactoryInterfaceFactory__sv_SINGLETON = 0:i64
# jsig ArtificialIntelligenceInterfaceFactoryInterfaceFactory__sget_SINGLETON -> i64
fn ArtificialIntelligenceInterfaceFactoryInterfaceFactory__sget_SINGLETON ()
    returning i64
    (ArtificialIntelligenceInterfaceFactoryInterfaceFactory__clinit)
    return (deref ArtificialIntelligenceInterfaceFactoryInterfaceFactory__sv_SINGLETON)
# jsig ArtificialIntelligenceInterfaceFactoryInterfaceFactory__sset_SINGLETON i64 -> i64
fn ArtificialIntelligenceInterfaceFactoryInterfaceFactory__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (ArtificialIntelligenceInterfaceFactoryInterfaceFactory__clinit)
    ArtificialIntelligenceInterfaceFactoryInterfaceFactory__sv_SINGLETON = v
    return v
# jsig ArtificialIntelligenceInterfaceFactoryInterfaceFactory__clinit -> i64
fn ArtificialIntelligenceInterfaceFactoryInterfaceFactory__clinit ()
    returning i64
    if ((deref ArtificialIntelligenceInterfaceFactoryInterfaceFactory__sinit) != 0:i64)
        return 0:i64
    ArtificialIntelligenceInterfaceFactoryInterfaceFactory__sinit = 1:i64
    (Object__clinit)
    ArtificialIntelligenceInterfaceFactoryInterfaceFactory__sv_SINGLETON = (ArtificialIntelligenceInterfaceFactoryInterfaceFactory__new_0)
    return 0:i64
# jsig ArtificialIntelligenceInterfaceFactoryInterfaceFactory__initFields i64 -> i64
fn ArtificialIntelligenceInterfaceFactoryInterfaceFactory__initFields (this)
    returning i64
    let this = (jI this)
    (ArtificialIntelligenceInterfaceFactoryInterfaceFactory__uset_list this (jm_getImmutableInstance_0 (BasicArrayListUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ArtificialIntelligenceInterfaceFactoryInterfaceFactory__init_0 i64 -> i64
fn ArtificialIntelligenceInterfaceFactoryInterfaceFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ArtificialIntelligenceInterfaceFactoryInterfaceFactory__initFields this)
# jsig ArtificialIntelligenceInterfaceFactoryInterfaceFactory__new_0 -> i64
fn ArtificialIntelligenceInterfaceFactoryInterfaceFactory__new_0 ()
    returning i64
    (ArtificialIntelligenceInterfaceFactoryInterfaceFactory__clinit)
    local this : i64 = (jnew (deref jcid_ArtificialIntelligenceInterfaceFactoryInterfaceFactory) (deref jsize_ArtificialIntelligenceInterfaceFactoryInterfaceFactory))
    (ArtificialIntelligenceInterfaceFactoryInterfaceFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ArtificialIntelligenceInterfaceFactoryInterfaceFactory__m_clear_0 i64 -> i64
fn ArtificialIntelligenceInterfaceFactoryInterfaceFactory__m_clear_0 (this)
    returning i64
    let this = (jI this)
    (ArtificialIntelligenceInterfaceFactoryInterfaceFactory__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ArtificialIntelligenceInterfaceFactoryInterfaceFactory__s_getInstance_0 -> i64
fn ArtificialIntelligenceInterfaceFactoryInterfaceFactory__s_getInstance_0 ()
    returning i64
    (ArtificialIntelligenceInterfaceFactoryInterfaceFactory__clinit)
    return (ArtificialIntelligenceInterfaceFactoryInterfaceFactory__sget_SINGLETON)
# jsig ArtificialIntelligenceInterfaceFactoryInterfaceFactory__m_getInstanceFromCollection_1__pO__xABHashtable i64 i64 -> i64
fn ArtificialIntelligenceInterfaceFactoryInterfaceFactory__m_getInstanceFromCollection_1__pO__xABHashtable (this p_hashtable)
    returning i64
    let this = (jI this)
    let p_hashtable = (jI p_hashtable)
    local l_hashtable : i64 = p_hashtable
    local l_typeInteger : i64 = (jm_get_1__hO__xAny (deref l_hashtable) (BasicAI__sget_ID))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_type : i64 = (jm_intValue_0 (deref l_typeInteger))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_artificialIntelligenceInterfaceFactoryInterface : i64 = (jr_aget (jgetf_objectArray (ArtificialIntelligenceInterfaceFactoryInterfaceFactory__uget_list this)) (ji ((deref l_type) - 1:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_artificialIntelligenceInterfaceFactoryInterface)
# jsig ArtificialIntelligenceInterfaceFactoryInterfaceFactory__m_add_1__pO__xArtificialIntelligenceInterfaceFactoryInterface i64 i64 -> i64
fn ArtificialIntelligenceInterfaceFactoryInterfaceFactory__m_add_1__pO__xArtificialIntelligenceInterfaceFactoryInterface (this p_artificialIntelligenceInterfaceFactoryInterface)
    returning i64
    let this = (jI this)
    let p_artificialIntelligenceInterfaceFactoryInterface = (jI p_artificialIntelligenceInterfaceFactoryInterface)
    local l_artificialIntelligenceInterfaceFactoryInterface : i64 = p_artificialIntelligenceInterfaceFactoryInterface
    (jm_add_1__hO__xArtificialIntelligenceInterfaceFactoryInterface (ArtificialIntelligenceInterfaceFactoryInterfaceFactory__uget_list this) (deref l_artificialIntelligenceInterfaceFactoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

