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
# jclass LevelLayersFinder extends Object
# jfield LevelLayersFinder enumerationUtil
global LevelLayersFinder__sinit = 0:i64
global LevelLayersFinder__sv_instance = 0:i64
# jsig LevelLayersFinder__sget_instance -> i64
fn LevelLayersFinder__sget_instance ()
    returning i64
    (LevelLayersFinder__clinit)
    return (deref LevelLayersFinder__sv_instance)
# jsig LevelLayersFinder__sset_instance i64 -> i64
fn LevelLayersFinder__sset_instance (v)
    returning i64
    let v = (jI v)
    (LevelLayersFinder__clinit)
    LevelLayersFinder__sv_instance = v
    return v
# jsig LevelLayersFinder__clinit -> i64
fn LevelLayersFinder__clinit ()
    returning i64
    if ((deref LevelLayersFinder__sinit) != 0:i64)
        return 0:i64
    LevelLayersFinder__sinit = 1:i64
    (Object__clinit)
    LevelLayersFinder__sv_instance = (LevelLayersFinder__new_0)
    return 0:i64
# jsig LevelLayersFinder__initFields i64 -> i64
fn LevelLayersFinder__initFields (this)
    returning i64
    let this = (jI this)
    (LevelLayersFinder__uset_enumerationUtil this (EnumerationUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig LevelLayersFinder__init_0 i64 -> i64
fn LevelLayersFinder__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (LevelLayersFinder__initFields this)
# jsig LevelLayersFinder__new_0 -> i64
fn LevelLayersFinder__new_0 ()
    returning i64
    (LevelLayersFinder__clinit)
    local this : i64 = (jnew (deref jcid_LevelLayersFinder) (deref jsize_LevelLayersFinder))
    (LevelLayersFinder__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig LevelLayersFinder__s_getInstance_0 -> i64
fn LevelLayersFinder__s_getInstance_0 ()
    returning i64
    (LevelLayersFinder__clinit)
    return (LevelLayersFinder__sget_instance)
# jsig LevelLayersFinder__m_get_1__pO__xABHashtable i64 i64 -> i64
fn LevelLayersFinder__m_get_1__pO__xABHashtable (this p_hashtable)
    returning i64
    let this = (jI this)
    let p_hashtable = (jI p_hashtable)
    local l_hashtable : i64 = p_hashtable
    local l_smallIntegerSingletonFactory : i64 = (SmallIntegerSingletonFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_list : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_enumeration : i64 = (jm_keys_0 (deref l_hashtable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_layerHashtableCanBeNull : i64 = 0:i64
    local l_integerCanBeNull : i64 = 0:i64
    local l_cachedIntegerCanBeNull : i64 = 0:i64
    loop ()
        if (jt (jm_hasMoreElements_1__hO__xEnumeration (LevelLayersFinder__uget_enumerationUtil this) (deref l_enumeration)))
            l_layerHashtableCanBeNull = (jm_get_1__hO__xAny (deref l_hashtable) (jm_nextElement_1__hO__xEnumeration (LevelLayersFinder__uget_enumerationUtil this) (deref l_enumeration)))
            if ((deref jexc) != 0:i64)
                break;
            l_integerCanBeNull = (jm_get_1__hO__xAny (deref l_layerHashtableCanBeNull) (Layer__sget_ID))
            if ((deref jexc) != 0:i64)
                break;
            l_cachedIntegerCanBeNull = (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) (jm_intValue_0 (deref l_integerCanBeNull)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jnot (jm_contains_1__hO__xInteger (deref l_list) (deref l_cachedIntegerCanBeNull))))
                (jm_add_1__hO__xInteger (deref l_list) (deref l_cachedIntegerCanBeNull))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_list)

