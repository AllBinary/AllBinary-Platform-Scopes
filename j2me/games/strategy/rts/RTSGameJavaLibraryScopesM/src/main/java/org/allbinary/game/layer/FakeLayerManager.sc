#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2002 AllBinary 
# *  
# * By agreeing to this license you and any business entity you represent are 
# * legally bound to the AllBinary Open License Version 1 legal agreement. 
# *  
# * You may obtain the AllBinary Open License Version 1 legal agreement from 
# * AllBinary or the root directory of AllBinary's AllBinary Platform repository. 
# *  
# * Created By: Travis Berthelot  
# 
# Generated Code Do Not Modify
# jpackage org.allbinary.game.layer
# jclass FakeLayerManager extends AllBinaryGameLayerManager implements GeographicMapCompositeInterface
# jfield FakeLayerManager geographicMapInterfaceArray cachedGeographicMapCellTypes
global FakeLayerManager__sinit = 0:i64
# jsig FakeLayerManager__clinit -> i64
fn FakeLayerManager__clinit ()
    returning i64
    if ((deref FakeLayerManager__sinit) != 0:i64)
        return 0:i64
    FakeLayerManager__sinit = 1:i64
    (AllBinaryGameLayerManager__clinit)
    return 0:i64
# jsig FakeLayerManager__initFields i64 -> i64
fn FakeLayerManager__initFields (this)
    returning i64
    let this = (jI this)
    (FakeLayerManager__uset_geographicMapInterfaceArray this (BasicGeographicMap__sget_NULL_BASIC_GEOGRAPHIC_MAP_ARRAY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FakeLayerManager__uset_cachedGeographicMapCellTypes this (GeographicMapCellType__sget_NULL_GEOGRAPHIC_MAP_CELL_TYPE_ARRAY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FakeLayerManager__init_1 i64 i64 -> i64
fn FakeLayerManager__init_1 (this p_gameInfo)
    returning i64
    let this = (jI this)
    let p_gameInfo = (jI p_gameInfo)
    local l_gameInfo : i64 = p_gameInfo
    (AllBinaryGameLayerManager__init_3 this (jgetf_BLACK (BasicColorFactory__s_getInstance_0)) (jgetf_WHITE (BasicColorFactory__s_getInstance_0)) (deref l_gameInfo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FakeLayerManager__initFields this)
    return 0:i64
# jsig FakeLayerManager__new_1 i64 -> i64
fn FakeLayerManager__new_1 (p_gameInfo)
    returning i64
    let p_gameInfo = (jI p_gameInfo)
    (FakeLayerManager__clinit)
    local this : i64 = (jnew (deref jcid_FakeLayerManager) (deref jsize_FakeLayerManager))
    (FakeLayerManager__init_1 (deref this) p_gameInfo)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FakeLayerManager__m_getGeographicMapInterface_0 i64 -> i64
fn FakeLayerManager__m_getGeographicMapInterface_0 (this)
    returning i64
    let this = (jI this)
    return (FakeLayerManager__uget_geographicMapInterfaceArray this)
# jsig FakeLayerManager__m_setGeographicMapInterface_1__pA__xBasicGeographicMapA i64 i64 -> i64
fn FakeLayerManager__m_setGeographicMapInterface_1__pA__xBasicGeographicMapA (this p_geographicMapInterfaceArray)
    returning i64
    let this = (jI this)
    let p_geographicMapInterfaceArray = (jI p_geographicMapInterfaceArray)
    local l_geographicMapInterfaceArray : i64 = p_geographicMapInterfaceArray
    (FakeLayerManager__uset_geographicMapInterfaceArray this (deref l_geographicMapInterfaceArray))
    (FakeLayerManager__uset_cachedGeographicMapCellTypes this (jr_newArray (jr_alen (FakeLayerManager__uget_geographicMapInterfaceArray this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FakeLayerManager__m_geographicMapCellTypeArray_0 i64 -> i64
fn FakeLayerManager__m_geographicMapCellTypeArray_0 (this)
    returning i64
    let this = (jI this)
    return (FakeLayerManager__uget_cachedGeographicMapCellTypes this)

