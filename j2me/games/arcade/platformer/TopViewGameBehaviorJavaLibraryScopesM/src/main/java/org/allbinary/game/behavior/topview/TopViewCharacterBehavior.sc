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
# jpackage org.allbinary.game.behavior.topview
# jclass TopViewCharacterBehavior extends Object
global TopViewCharacterBehavior__sinit = 0:i64
# jsig TopViewCharacterBehavior__clinit -> i64
fn TopViewCharacterBehavior__clinit ()
    returning i64
    if ((deref TopViewCharacterBehavior__sinit) != 0:i64)
        return 0:i64
    TopViewCharacterBehavior__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TopViewCharacterBehavior__initFields i64 -> i64
fn TopViewCharacterBehavior__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TopViewCharacterBehavior__init_0 i64 -> i64
fn TopViewCharacterBehavior__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (TopViewCharacterBehavior__initFields this)
# jsig TopViewCharacterBehavior__new_0 -> i64
fn TopViewCharacterBehavior__new_0 ()
    returning i64
    (TopViewCharacterBehavior__clinit)
    local this : i64 = (jnew (deref jcid_TopViewCharacterBehavior) (deref jsize_TopViewCharacterBehavior))
    (TopViewCharacterBehavior__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TopViewCharacterBehavior__m_terrainEvent_6__pOOIIAO__xAllBinaryLayer_Direction_int_int_BasicGeographicMapA_GeographicMapCellPosition i64 i64 i64 i64 i64 i64 i64 -> i64
fn TopViewCharacterBehavior__m_terrainEvent_6__pOOIIAO__xAllBinaryLayer_Direction_int_int_BasicGeographicMapA_GeographicMapCellPosition (this p_layer p_direction p_x p_y p_geographicMapInterfaceArray p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_layer = (jI p_layer)
    let p_direction = (jI p_direction)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_geographicMapInterfaceArray = (jI p_geographicMapInterfaceArray)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_layer : i64 = p_layer
    local l_direction : i64 = p_direction
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_geographicMapInterfaceArray : i64 = p_geographicMapInterfaceArray
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    return 0:i64
# jsig TopViewCharacterBehavior__m_terrainMove_4__pOAII__xAllBinaryLayer_BasicGeographicMapA_int_int i64 i64 i64 i64 i64 -> i64
fn TopViewCharacterBehavior__m_terrainMove_4__pOAII__xAllBinaryLayer_BasicGeographicMapA_int_int (this p_layer p_geographicMapInterfaceArray p_x p_y)
    returning i64
    let this = (jI this)
    let p_layer = (jI p_layer)
    let p_geographicMapInterfaceArray = (jI p_geographicMapInterfaceArray)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_layer : i64 = p_layer
    local l_geographicMapInterfaceArray : i64 = p_geographicMapInterfaceArray
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    return 0:i64
# jsig TopViewCharacterBehavior__m_hasSolidBlock_2__pAA__xBasicGeographicMapA_GeographicMapCellTypeA i64 i64 i64 -> i64
fn TopViewCharacterBehavior__m_hasSolidBlock_2__pAA__xBasicGeographicMapA_GeographicMapCellTypeA (this p_geographicMapInterfaceArray p_geographicMapCellTypeArray)
    returning i64
    let this = (jI this)
    let p_geographicMapInterfaceArray = (jI p_geographicMapInterfaceArray)
    let p_geographicMapCellTypeArray = (jI p_geographicMapCellTypeArray)
    local l_geographicMapInterfaceArray : i64 = p_geographicMapInterfaceArray
    local l_geographicMapCellTypeArray : i64 = p_geographicMapCellTypeArray
    local l_size : i64 = (jr_alen (deref l_geographicMapInterfaceArray))
    local l_basicTopViewGeographicMapCellTypeFactory : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N70396 : bool = true
    loop ()
        if (not (deref jfirst_N70396))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70396 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_basicTopViewGeographicMapCellTypeFactory = (jm_getGeographicMapCellTypeFactory_0 (jr_aget (deref l_geographicMapInterfaceArray) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isType_1__hO (jgetf_BLOCK_CELL_TYPE (deref l_basicTopViewGeographicMapCellTypeFactory)) (jr_aget (deref l_geographicMapCellTypeArray) (deref l_index))))
            return 1:i64
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

