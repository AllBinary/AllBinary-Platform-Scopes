#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jclass MultiGeographicMapBehavior extends Object
global MultiGeographicMapBehavior__sinit = 0:i64
# jsig MultiGeographicMapBehavior__clinit -> i64
fn MultiGeographicMapBehavior__clinit ()
    returning i64
    if ((deref MultiGeographicMapBehavior__sinit) != 0:i64)
        return 0:i64
    MultiGeographicMapBehavior__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig MultiGeographicMapBehavior__initFields i64 -> i64
fn MultiGeographicMapBehavior__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MultiGeographicMapBehavior__init_0 i64 -> i64
fn MultiGeographicMapBehavior__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (MultiGeographicMapBehavior__initFields this)
# jsig MultiGeographicMapBehavior__new_0 -> i64
fn MultiGeographicMapBehavior__new_0 ()
    returning i64
    (MultiGeographicMapBehavior__clinit)
    local this : i64 = (jnew (deref jcid_MultiGeographicMapBehavior) (deref jsize_MultiGeographicMapBehavior))
    (MultiGeographicMapBehavior__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MultiGeographicMapBehavior__m_getCellTypeAt_3__pAAO__xBasicGeographicMapA_GeographicMapCellTypeA_GeographicMapCellPosition i64 i64 i64 i64 -> i64
fn MultiGeographicMapBehavior__m_getCellTypeAt_3__pAAO__xBasicGeographicMapA_GeographicMapCellTypeA_GeographicMapCellPosition (this p_geographicMapInterfaceArray p_geographicMapCellTypeArray p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_geographicMapInterfaceArray = (jI p_geographicMapInterfaceArray)
    let p_geographicMapCellTypeArray = (jI p_geographicMapCellTypeArray)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_geographicMapInterfaceArray : i64 = p_geographicMapInterfaceArray
    local l_geographicMapCellTypeArray : i64 = p_geographicMapCellTypeArray
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    local l_size : i64 = (jr_alen (deref l_geographicMapInterfaceArray))
    local l_cellType : i64 = (GeographicMapCellType__sget_NULL_GEOGRAPHIC_MAP_CELL_TYPE)
    local l_index : i64 = (deref l_size)
    local jfirst_N68073 : bool = true
    loop ()
        jfirst_N68073 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        l_cellType = (jm_getCellTypeAt_1__hO__xGeographicMapCellPosition (jr_aget (deref l_geographicMapInterfaceArray) (deref l_index)) (deref l_geographicMapCellPosition))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_geographicMapCellTypeArray) (deref l_index) (deref l_cellType))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_geographicMapCellTypeArray)

