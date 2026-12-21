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
# jclass BasicGeographicMapUtil extends Object
# jfield BasicGeographicMapUtil logUtil
global BasicGeographicMapUtil__sinit = 0:i64
global BasicGeographicMapUtil__sv_instance = 0:i64
# jsig BasicGeographicMapUtil__sget_instance -> i64
fn BasicGeographicMapUtil__sget_instance ()
    returning i64
    (BasicGeographicMapUtil__clinit)
    return (deref BasicGeographicMapUtil__sv_instance)
# jsig BasicGeographicMapUtil__sset_instance i64 -> i64
fn BasicGeographicMapUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (BasicGeographicMapUtil__clinit)
    BasicGeographicMapUtil__sv_instance = v
    return v
# jsig BasicGeographicMapUtil__clinit -> i64
fn BasicGeographicMapUtil__clinit ()
    returning i64
    if ((deref BasicGeographicMapUtil__sinit) != 0:i64)
        return 0:i64
    BasicGeographicMapUtil__sinit = 1:i64
    (Object__clinit)
    BasicGeographicMapUtil__sv_instance = (BasicGeographicMapUtil__new_0)
    return 0:i64
# jsig BasicGeographicMapUtil__initFields i64 -> i64
fn BasicGeographicMapUtil__initFields (this)
    returning i64
    let this = (jI this)
    (BasicGeographicMapUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicGeographicMapUtil__init_0 i64 -> i64
fn BasicGeographicMapUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BasicGeographicMapUtil__initFields this)
# jsig BasicGeographicMapUtil__new_0 -> i64
fn BasicGeographicMapUtil__new_0 ()
    returning i64
    (BasicGeographicMapUtil__clinit)
    local this : i64 = (jnew (deref jcid_BasicGeographicMapUtil) (deref jsize_BasicGeographicMapUtil))
    (BasicGeographicMapUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicGeographicMapUtil__s_getInstance_0 -> i64
fn BasicGeographicMapUtil__s_getInstance_0 ()
    returning i64
    (BasicGeographicMapUtil__clinit)
    return (BasicGeographicMapUtil__sget_instance)
# jsig BasicGeographicMapUtil__m_getBorderingRow_2__pIO__xint_GeographicMapCellPosition i64 i64 i64 -> i64
fn BasicGeographicMapUtil__m_getBorderingRow_2__pIO__xint_GeographicMapCellPosition (this p_direction p_oldGeographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_direction = (jI p_direction)
    let p_oldGeographicMapCellPosition = (jI p_oldGeographicMapCellPosition)
    local l_direction : i64 = p_direction
    local l_oldGeographicMapCellPosition : i64 = p_oldGeographicMapCellPosition
    local l_LOCATION_CHANGE : i64 = 1:i64
    local jcont_N69721 : bool = false
    loop ()
        local jswitch_N69721 : i64 = (deref l_direction)
        if ((deref jswitch_N69721) == 0:i64)
            return (jm_getRow_0 (deref l_oldGeographicMapCellPosition))
        else
            if ((deref jswitch_N69721) == 1:i64)
                return (jm_getRow_0 (deref l_oldGeographicMapCellPosition))
            else
                if ((deref jswitch_N69721) == 2:i64)
                    return (ji ((jm_getRow_0 (deref l_oldGeographicMapCellPosition)) + (deref l_LOCATION_CHANGE)))
                else
                    if ((deref jswitch_N69721) == 3:i64)
                        return (ji ((jm_getRow_0 (deref l_oldGeographicMapCellPosition)) - (deref l_LOCATION_CHANGE)))
                    else
                        (jthrow (Exception__new_1 (jr_str "Only Four Directions")))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    _;
                _;
            _;
        break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicGeographicMapUtil__m_getBorderingColumn_2__pIO__xint_GeographicMapCellPosition i64 i64 i64 -> i64
fn BasicGeographicMapUtil__m_getBorderingColumn_2__pIO__xint_GeographicMapCellPosition (this p_direction p_oldGeographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_direction = (jI p_direction)
    let p_oldGeographicMapCellPosition = (jI p_oldGeographicMapCellPosition)
    local l_direction : i64 = p_direction
    local l_oldGeographicMapCellPosition : i64 = p_oldGeographicMapCellPosition
    local l_LOCATION_CHANGE : i64 = 1:i64
    local jcont_N70056 : bool = false
    loop ()
        local jswitch_N70056 : i64 = (deref l_direction)
        if ((deref jswitch_N70056) == 0:i64)
            return (ji ((jm_getColumn_0 (deref l_oldGeographicMapCellPosition)) - (deref l_LOCATION_CHANGE)))
        else
            if ((deref jswitch_N70056) == 1:i64)
                return (ji ((jm_getColumn_0 (deref l_oldGeographicMapCellPosition)) + (deref l_LOCATION_CHANGE)))
            else
                if ((deref jswitch_N70056) == 2:i64)
                    return (jm_getColumn_0 (deref l_oldGeographicMapCellPosition))
                else
                    if ((deref jswitch_N70056) == 3:i64)
                        return (jm_getColumn_0 (deref l_oldGeographicMapCellPosition))
                    else
                        (jthrow (Exception__new_1 (jr_str "Only Four Directions")))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    _;
                _;
            _;
        break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicGeographicMapUtil__m_isSameCellPosition_2__pOO__xGeographicMapCellPosition_GeographicMapCellPosition i64 i64 i64 -> i64
fn BasicGeographicMapUtil__m_isSameCellPosition_2__pOO__xGeographicMapCellPosition_GeographicMapCellPosition (this p_fromGeographicMapCellPosition p_toGeographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_fromGeographicMapCellPosition = (jI p_fromGeographicMapCellPosition)
    let p_toGeographicMapCellPosition = (jI p_toGeographicMapCellPosition)
    local l_fromGeographicMapCellPosition : i64 = p_fromGeographicMapCellPosition
    local l_toGeographicMapCellPosition : i64 = p_toGeographicMapCellPosition
    local l_fromColumn : i64 = (jm_getColumn_0 (deref l_fromGeographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_fromRow : i64 = (jm_getRow_0 (deref l_fromGeographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_goColumn : i64 = (jm_getColumn_0 (deref l_toGeographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_goRow : i64 = (jm_getRow_0 (deref l_toGeographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((deref l_fromColumn) == (deref l_goColumn)))) and (jt (jb ((deref l_fromRow) == (deref l_goRow)))))))
        return 1:i64
    else
        return 0:i64
# jsig BasicGeographicMapUtil__m_createAllBinaryTiledLayerArray_1__pA__xBasicGeographicMapA i64 i64 -> i64
fn BasicGeographicMapUtil__m_createAllBinaryTiledLayerArray_1__pA__xBasicGeographicMapA (this p_geographicMapInterfaceArray)
    returning i64
    let this = (jI this)
    let p_geographicMapInterfaceArray = (jI p_geographicMapInterfaceArray)
    local l_geographicMapInterfaceArray : i64 = p_geographicMapInterfaceArray
    local l_tiledLayerArray : i64 = (jr_newArray (jr_alen (deref l_geographicMapInterfaceArray)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getAllBinaryTiledLayerArray_3__hAAI__xBasicGeographicMapA_LayerA_int this (deref l_geographicMapInterfaceArray) (deref l_tiledLayerArray) 0:i64)
# jsig BasicGeographicMapUtil__m_getAllBinaryTiledLayerArray_3__pAAI__xBasicGeographicMapA_LayerA_int i64 i64 i64 i64 -> i64
fn BasicGeographicMapUtil__m_getAllBinaryTiledLayerArray_3__pAAI__xBasicGeographicMapA_LayerA_int (this p_geographicMapInterfaceArray p_tiledLayerArray p_startIndex)
    returning i64
    let this = (jI this)
    let p_geographicMapInterfaceArray = (jI p_geographicMapInterfaceArray)
    let p_tiledLayerArray = (jI p_tiledLayerArray)
    let p_startIndex = (jI p_startIndex)
    local l_geographicMapInterfaceArray : i64 = p_geographicMapInterfaceArray
    local l_tiledLayerArray : i64 = p_tiledLayerArray
    local l_startIndex : i64 = p_startIndex
    local l_geographicMapInterface : i64 = 0:i64
    local l_size : i64 = (jr_alen (deref l_geographicMapInterfaceArray))
    local l_count : i64 = 0:i64
    local l_index : i64 = (ji ((deref l_size) + (deref l_startIndex)))
    local jfirst_N70989 : bool = true
    loop ()
        jfirst_N70989 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= (deref l_startIndex)))))
            break;
        l_geographicMapInterface = (jr_aget (deref l_geographicMapInterfaceArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_tiledLayerArray) (do (let jo1 = (deref l_count)) (l_count = (ji (jo1 + 1:i64))) jo1) (jm_getAllBinaryTiledLayer_0 (deref l_geographicMapInterface)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_tiledLayerArray)
# jsig BasicGeographicMapUtil__m_move_3__pAII__xBasicGeographicMapA_int_int i64 i64 i64 i64 -> i64
fn BasicGeographicMapUtil__m_move_3__pAII__xBasicGeographicMapA_int_int (this p_geographicMapInterfaceArray p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_geographicMapInterfaceArray = (jI p_geographicMapInterfaceArray)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_geographicMapInterfaceArray : i64 = p_geographicMapInterfaceArray
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_geographicMapInterface : i64 = 0:i64
    local l_size : i64 = (jr_alen (deref l_geographicMapInterfaceArray))
    local l_index : i64 = (deref l_size)
    local jfirst_N71357 : bool = true
    loop ()
        jfirst_N71357 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        l_geographicMapInterface = (jr_aget (deref l_geographicMapInterfaceArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_moveDXY_2__hII (jm_getAllBinaryTiledLayer_0 (deref l_geographicMapInterface)) (deref l_dx) (deref l_dy))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicGeographicMapUtil__m_setPosition_3__pAII__xBasicGeographicMapA_int_int i64 i64 i64 i64 -> i64
fn BasicGeographicMapUtil__m_setPosition_3__pAII__xBasicGeographicMapA_int_int (this p_geographicMapInterfaceArray p_x p_y)
    returning i64
    let this = (jI this)
    let p_geographicMapInterfaceArray = (jI p_geographicMapInterfaceArray)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_geographicMapInterfaceArray : i64 = p_geographicMapInterfaceArray
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_geographicMapInterface : i64 = 0:i64
    local l_size : i64 = (jr_alen (deref l_geographicMapInterfaceArray))
    local l_index : i64 = (deref l_size)
    local jfirst_N71678 : bool = true
    loop ()
        jfirst_N71678 = false
        if (not (jt (jb ((do (l_index = (ji ((deref l_index) - 1:i64))) (deref l_index)) >= 0:i64))))
            break;
        l_geographicMapInterface = (jr_aget (deref l_geographicMapInterfaceArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setPosition_3__hIII (jm_getAllBinaryTiledLayer_0 (deref l_geographicMapInterface)) (deref l_x) (deref l_y) (jm_getZP_0 (jm_getAllBinaryTiledLayer_0 (deref l_geographicMapInterface))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

