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
# jpackage org.allbinary.media.graphics.geography.map
# jclass GeographicMapCellPositionFactory extends GeographicMapCellPositionBaseFactory
# jfield GeographicMapCellPositionFactory logUtil
global GeographicMapCellPositionFactory__sinit = 0:i64
global GeographicMapCellPositionFactory__sv_hashtable = 0:i64
# jsig GeographicMapCellPositionFactory__sget_hashtable -> i64
fn GeographicMapCellPositionFactory__sget_hashtable ()
    returning i64
    (GeographicMapCellPositionFactory__clinit)
    return (deref GeographicMapCellPositionFactory__sv_hashtable)
# jsig GeographicMapCellPositionFactory__sset_hashtable i64 -> i64
fn GeographicMapCellPositionFactory__sset_hashtable (v)
    returning i64
    let v = (jI v)
    (GeographicMapCellPositionFactory__clinit)
    GeographicMapCellPositionFactory__sv_hashtable = v
    return v
# jsig GeographicMapCellPositionFactory__clinit -> i64
fn GeographicMapCellPositionFactory__clinit ()
    returning i64
    if ((deref GeographicMapCellPositionFactory__sinit) != 0:i64)
        return 0:i64
    GeographicMapCellPositionFactory__sinit = 1:i64
    (GeographicMapCellPositionBaseFactory__clinit)
    GeographicMapCellPositionFactory__sv_hashtable = (jm_createHashtable_0 (StdUtil__s_getInstance_0))
    return 0:i64
# jsig GeographicMapCellPositionFactory__initFields i64 -> i64
fn GeographicMapCellPositionFactory__initFields (this)
    returning i64
    let this = (jI this)
    (GeographicMapCellPositionFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeographicMapCellPositionFactory__init_0 i64 -> i64
fn GeographicMapCellPositionFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (GeographicMapCellPositionBaseFactory__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GeographicMapCellPositionFactory__initFields this)
# jsig GeographicMapCellPositionFactory__new_0 -> i64
fn GeographicMapCellPositionFactory__new_0 ()
    returning i64
    (GeographicMapCellPositionFactory__clinit)
    local this : i64 = (jnew (deref jcid_GeographicMapCellPositionFactory) (deref jsize_GeographicMapCellPositionFactory))
    (GeographicMapCellPositionFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GeographicMapCellPositionFactory__m_getInstance_1__pO__xBasicGeographicMap i64 i64 -> i64
fn GeographicMapCellPositionFactory__m_getInstance_1__pO__xBasicGeographicMap (this p_geographicMapInterface)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_allBinaryTiledLayer : i64 = (jm_getAllBinaryTiledLayer_0 (deref l_geographicMapInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_geographicMapCellPositionFactoryCanBeNull : i64 = (jm_get_1__hU (GeographicMapCellPositionFactory__sget_hashtable) (jm_getDataId_0 (deref l_allBinaryTiledLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_geographicMapCellPositionFactoryCanBeNull) == 0:i64)))
        (jm_putF_3__hSOS (GeographicMapCellPositionFactory__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jr_str "Creating GeographicMapCellPositionFactory for TileLayer: ")) (jm_intValue_0 (jm_getDataId_0 (deref l_allBinaryTiledLayer))))) this (jgetf_GET_INSTANCE (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        l_geographicMapCellPositionFactoryCanBeNull = (BasicGeographicMapCellPositionFactory__new_1 (deref l_geographicMapInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_2__hUO (GeographicMapCellPositionFactory__sget_hashtable) (jm_getDataId_0 (deref l_allBinaryTiledLayer)) (deref l_geographicMapCellPositionFactoryCanBeNull))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (deref l_geographicMapCellPositionFactoryCanBeNull)
    else
        (jm_putF_3__hSOS (GeographicMapCellPositionFactory__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jr_str "Reusing GeographicMapCellPositionFactory for TileLayer: ")) (jm_intValue_0 (jm_getDataId_0 (deref l_allBinaryTiledLayer))))) this (jgetf_GET_INSTANCE (deref l_commonStrings)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (deref l_geographicMapCellPositionFactoryCanBeNull)
# jsig GeographicMapCellPositionFactory__s_getHashtable_0 -> i64
fn GeographicMapCellPositionFactory__s_getHashtable_0 ()
    returning i64
    (GeographicMapCellPositionFactory__clinit)
    return (GeographicMapCellPositionFactory__sget_hashtable)

