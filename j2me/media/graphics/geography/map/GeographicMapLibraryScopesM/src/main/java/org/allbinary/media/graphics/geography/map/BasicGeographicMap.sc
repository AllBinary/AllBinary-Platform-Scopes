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
# jclass BasicGeographicMap extends SimpleGeographicMap implements GeographicMapInterface
# jfield BasicGeographicMap mathUtil geographicMapCellPositionFactory geographicMapCellPositionFactoryInterface geographicMapCellTypeFactory
global BasicGeographicMap__sinit = 0:i64
global BasicGeographicMap__sv_NULL_BASIC_GEOGRAPHIC_MAP_ARRAY = 0:i64
# jsig BasicGeographicMap__sget_NULL_BASIC_GEOGRAPHIC_MAP_ARRAY -> i64
fn BasicGeographicMap__sget_NULL_BASIC_GEOGRAPHIC_MAP_ARRAY ()
    returning i64
    (BasicGeographicMap__clinit)
    return (deref BasicGeographicMap__sv_NULL_BASIC_GEOGRAPHIC_MAP_ARRAY)
# jsig BasicGeographicMap__sset_NULL_BASIC_GEOGRAPHIC_MAP_ARRAY i64 -> i64
fn BasicGeographicMap__sset_NULL_BASIC_GEOGRAPHIC_MAP_ARRAY (v)
    returning i64
    let v = (jI v)
    (BasicGeographicMap__clinit)
    BasicGeographicMap__sv_NULL_BASIC_GEOGRAPHIC_MAP_ARRAY = v
    return v
# jsig BasicGeographicMap__clinit -> i64
fn BasicGeographicMap__clinit ()
    returning i64
    if ((deref BasicGeographicMap__sinit) != 0:i64)
        return 0:i64
    BasicGeographicMap__sinit = 1:i64
    (SimpleGeographicMap__clinit)
    BasicGeographicMap__sv_NULL_BASIC_GEOGRAPHIC_MAP_ARRAY = (jr_newArray 0:i64)
    return 0:i64
# jsig BasicGeographicMap__initFields i64 -> i64
fn BasicGeographicMap__initFields (this)
    returning i64
    let this = (jI this)
    (BasicGeographicMap__uset_mathUtil this (MathUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicGeographicMap__init_9 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn BasicGeographicMap__init_9 (this p_id p_name p_cellTypeIdToGeographicMapCellType p_tiledLayer p_foregroundBasicColor p_backgroundBasicColor p_geographicMapCellPositionFactoryInterface p_geographicMapCellPositionBaseFactory p_geographicMapCellTypeFactory)
    returning i64
    let this = (jI this)
    let p_id = (jI p_id)
    let p_name = (jI p_name)
    let p_cellTypeIdToGeographicMapCellType = (jI p_cellTypeIdToGeographicMapCellType)
    let p_tiledLayer = (jI p_tiledLayer)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_geographicMapCellPositionFactoryInterface = (jI p_geographicMapCellPositionFactoryInterface)
    let p_geographicMapCellPositionBaseFactory = (jI p_geographicMapCellPositionBaseFactory)
    let p_geographicMapCellTypeFactory = (jI p_geographicMapCellTypeFactory)
    local l_id : i64 = p_id
    local l_name : i64 = p_name
    local l_cellTypeIdToGeographicMapCellType : i64 = p_cellTypeIdToGeographicMapCellType
    local l_tiledLayer : i64 = p_tiledLayer
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    local l_backgroundBasicColor : i64 = p_backgroundBasicColor
    local l_geographicMapCellPositionFactoryInterface : i64 = p_geographicMapCellPositionFactoryInterface
    local l_geographicMapCellPositionBaseFactory : i64 = p_geographicMapCellPositionBaseFactory
    local l_geographicMapCellTypeFactory : i64 = p_geographicMapCellTypeFactory
    (SimpleGeographicMap__init_6 this (deref l_id) (deref l_name) (deref l_cellTypeIdToGeographicMapCellType) (deref l_tiledLayer) (deref l_foregroundBasicColor) (deref l_backgroundBasicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGeographicMap__initFields this)
    (BasicGeographicMap__uset_geographicMapCellPositionFactoryInterface this (deref l_geographicMapCellPositionFactoryInterface))
    (BasicGeographicMap__uset_geographicMapCellPositionFactory this (jm_getInstance_1__hO (deref l_geographicMapCellPositionBaseFactory) this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGeographicMap__uset_geographicMapCellTypeFactory this (deref l_geographicMapCellTypeFactory))
    return 0:i64
# jsig BasicGeographicMap__new_9 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn BasicGeographicMap__new_9 (p_id p_name p_cellTypeIdToGeographicMapCellType p_tiledLayer p_foregroundBasicColor p_backgroundBasicColor p_geographicMapCellPositionFactoryInterface p_geographicMapCellPositionBaseFactory p_geographicMapCellTypeFactory)
    returning i64
    let p_id = (jI p_id)
    let p_name = (jI p_name)
    let p_cellTypeIdToGeographicMapCellType = (jI p_cellTypeIdToGeographicMapCellType)
    let p_tiledLayer = (jI p_tiledLayer)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_geographicMapCellPositionFactoryInterface = (jI p_geographicMapCellPositionFactoryInterface)
    let p_geographicMapCellPositionBaseFactory = (jI p_geographicMapCellPositionBaseFactory)
    let p_geographicMapCellTypeFactory = (jI p_geographicMapCellTypeFactory)
    (BasicGeographicMap__clinit)
    local this : i64 = (jnew (deref jcid_BasicGeographicMap) (deref jsize_BasicGeographicMap))
    (BasicGeographicMap__init_9 (deref this) p_id p_name p_cellTypeIdToGeographicMapCellType p_tiledLayer p_foregroundBasicColor p_backgroundBasicColor p_geographicMapCellPositionFactoryInterface p_geographicMapCellPositionBaseFactory p_geographicMapCellTypeFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicGeographicMap__m_getCellPosition_2__pIO__xint_GeographicMapCellPosition i64 i64 i64 -> i64
fn BasicGeographicMap__m_getCellPosition_2__pIO__xint_GeographicMapCellPosition (this p_direction p_oldGeographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_direction = (jI p_direction)
    let p_oldGeographicMapCellPosition = (jI p_oldGeographicMapCellPosition)
    local l_direction : i64 = p_direction
    local l_oldGeographicMapCellPosition : i64 = p_oldGeographicMapCellPosition
    local jcont_N69613 : bool = false
    loop ()
        local jswitch_N69613 : i64 = (deref l_direction)
        if ((deref jswitch_N69613) == 0:i64)
            return (jm_getAt_2__hII (BasicGeographicMap__uget_geographicMapCellPositionFactory this) (ji ((jm_getColumn_0 (deref l_oldGeographicMapCellPosition)) - 1:i64)) (jm_getRow_0 (deref l_oldGeographicMapCellPosition)))
        else
            if ((deref jswitch_N69613) == 1:i64)
                return (jm_getAt_2__hII (BasicGeographicMap__uget_geographicMapCellPositionFactory this) (ji ((jm_getColumn_0 (deref l_oldGeographicMapCellPosition)) + 1:i64)) (jm_getRow_0 (deref l_oldGeographicMapCellPosition)))
            else
                if ((deref jswitch_N69613) == 2:i64)
                    return (jm_getAt_2__hII (BasicGeographicMap__uget_geographicMapCellPositionFactory this) (jm_getColumn_0 (deref l_oldGeographicMapCellPosition)) (ji ((jm_getRow_0 (deref l_oldGeographicMapCellPosition)) - 1:i64)))
                else
                    if ((deref jswitch_N69613) == 3:i64)
                        return (jm_getAt_2__hII (BasicGeographicMap__uget_geographicMapCellPositionFactory this) (jm_getColumn_0 (deref l_oldGeographicMapCellPosition)) (ji ((jm_getRow_0 (deref l_oldGeographicMapCellPosition)) + 1:i64)))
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
# jsig BasicGeographicMap__m_getCellPositionNoThrow_2__pIO__xint_GeographicMapCellPosition i64 i64 i64 -> i64
fn BasicGeographicMap__m_getCellPositionNoThrow_2__pIO__xint_GeographicMapCellPosition (this p_direction p_oldGeographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_direction = (jI p_direction)
    let p_oldGeographicMapCellPosition = (jI p_oldGeographicMapCellPosition)
    local l_direction : i64 = p_direction
    local l_oldGeographicMapCellPosition : i64 = p_oldGeographicMapCellPosition
    local jcont_N70084 : bool = false
    loop ()
        local jswitch_N70084 : i64 = (deref l_direction)
        if ((deref jswitch_N70084) == 0:i64)
            if (jt (jb ((ji ((jm_getColumn_0 (deref l_oldGeographicMapCellPosition)) - 1:i64)) >= 0:i64)))
                return (jm_getAt_2__hII (BasicGeographicMap__uget_geographicMapCellPositionFactory this) (ji ((jm_getColumn_0 (deref l_oldGeographicMapCellPosition)) - 1:i64)) (jm_getRow_0 (deref l_oldGeographicMapCellPosition)))
            else
                return (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION)
        else
            if ((deref jswitch_N70084) == 1:i64)
                if (jt (jb ((ji ((jm_getColumn_0 (deref l_oldGeographicMapCellPosition)) + 1:i64)) < (jm_getColumns_0 (jm_getAllBinaryTiledLayer_0 this)))))
                    return (jm_getAt_2__hII (BasicGeographicMap__uget_geographicMapCellPositionFactory this) (ji ((jm_getColumn_0 (deref l_oldGeographicMapCellPosition)) + 1:i64)) (jm_getRow_0 (deref l_oldGeographicMapCellPosition)))
                else
                    return (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION)
            else
                if ((deref jswitch_N70084) == 2:i64)
                    if (jt (jb ((ji ((jm_getRow_0 (deref l_oldGeographicMapCellPosition)) - 1:i64)) >= 0:i64)))
                        return (jm_getAt_2__hII (BasicGeographicMap__uget_geographicMapCellPositionFactory this) (jm_getColumn_0 (deref l_oldGeographicMapCellPosition)) (ji ((jm_getRow_0 (deref l_oldGeographicMapCellPosition)) - 1:i64)))
                    else
                        return (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION)
                else
                    if ((deref jswitch_N70084) == 3:i64)
                        if (jt (jb ((ji ((jm_getRow_0 (deref l_oldGeographicMapCellPosition)) + 1:i64)) < (jm_getRows_0 (jm_getAllBinaryTiledLayer_0 this)))))
                            return (jm_getAt_2__hII (BasicGeographicMap__uget_geographicMapCellPositionFactory this) (jm_getColumn_0 (deref l_oldGeographicMapCellPosition)) (ji ((jm_getRow_0 (deref l_oldGeographicMapCellPosition)) + 1:i64)))
                        else
                            return (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION)
                    else
                        return (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION)
# jsig BasicGeographicMap__m_isOfFourDirections_2__pOO__xGeographicMapCellPosition_GeographicMapCellPosition i64 i64 i64 -> i64
fn BasicGeographicMap__m_isOfFourDirections_2__pOO__xGeographicMapCellPosition_GeographicMapCellPosition (this p_oldGeographicMapCellPosition p_newGeographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_oldGeographicMapCellPosition = (jI p_oldGeographicMapCellPosition)
    let p_newGeographicMapCellPosition = (jI p_newGeographicMapCellPosition)
    local l_oldGeographicMapCellPosition : i64 = p_oldGeographicMapCellPosition
    local l_newGeographicMapCellPosition : i64 = p_newGeographicMapCellPosition
    local l_index : i64 = 0:i64
    local jfirst_N70866 : bool = true
    loop ()
        if (not (deref jfirst_N70866))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70866 = false
        if (not (jt (jb ((deref l_index) < 4:i64))))
            break;
        if (jt (jb ((deref l_newGeographicMapCellPosition) == (jm_getCellPositionNoThrow_2__hIO__xint_GeographicMapCellPosition this (deref l_index) (deref l_oldGeographicMapCellPosition)))))
            return 1:i64
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicGeographicMap__m_getCellPositionAtXY_2__pII i64 i64 i64 -> i64
fn BasicGeographicMap__m_getCellPositionAtXY_2__pII (this p_x p_y)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_allBinaryTiledLayer : i64 = (jm_getAllBinaryTiledLayer_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i_column : i64 = (jm_abs_1__hI (BasicGeographicMap__uget_mathUtil this) (jidiv (deref l_x) (jm_getCellHeight_0 (deref l_allBinaryTiledLayer))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i_row : i64 = (jm_abs_1__hI (BasicGeographicMap__uget_mathUtil this) (jidiv (deref l_y) (jm_getCellWidth_0 (deref l_allBinaryTiledLayer))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getAt_2__hII (BasicGeographicMap__uget_geographicMapCellPositionFactory this) (deref l_i_column) (deref l_i_row))
# jsig BasicGeographicMap__m_getCellPositionAtXYNoThrow_2__pII i64 i64 i64 -> i64
fn BasicGeographicMap__m_getCellPositionAtXYNoThrow_2__pII (this p_x p_y)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_allBinaryTiledLayer : i64 = (jm_getAllBinaryTiledLayer_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i_column : i64 = (jm_abs_1__hI (BasicGeographicMap__uget_mathUtil this) (jidiv (deref l_x) (jm_getCellHeight_0 (deref l_allBinaryTiledLayer))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i_row : i64 = (jm_abs_1__hI (BasicGeographicMap__uget_mathUtil this) (jidiv (deref l_y) (jm_getCellWidth_0 (deref l_allBinaryTiledLayer))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jm_getColumns_0 (deref l_allBinaryTiledLayer)) > (deref l_i_column)))) and (jt (jb ((jm_getRows_0 (deref l_allBinaryTiledLayer)) > (deref l_i_row)))))))
        loop ()
            return (jm_getAt_2__hII (BasicGeographicMap__uget_geographicMapCellPositionFactory this) (deref l_i_column) (deref l_i_row))
    else
        return (SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION)
# jsig BasicGeographicMap__m_isOnMap_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn BasicGeographicMap__m_isOnMap_1__pO__xGeographicMapCellPosition (this p_geographicMapCellPosition)
    returning i64
    let this = (jI this)
    let p_geographicMapCellPosition = (jI p_geographicMapCellPosition)
    local l_geographicMapCellPosition : i64 = p_geographicMapCellPosition
    local l_allBinaryTiledLayer : i64 = (jm_getAllBinaryTiledLayer_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i_column : i64 = (jm_getColumn_0 (deref l_geographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i_row : i64 = (jm_getRow_0 (deref l_geographicMapCellPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((jm_getColumns_0 (deref l_allBinaryTiledLayer)) > (deref l_i_column)))) and (jt (jb ((jm_getRows_0 (deref l_allBinaryTiledLayer)) > (deref l_i_row)))))))
        return 1:i64
    else
        return 0:i64
# jsig BasicGeographicMap__m_getCellPositionAtNoThrow_5__pIIIIO__xint_int_int_int_BasicArrayList i64 i64 i64 i64 i64 i64 -> i64
fn BasicGeographicMap__m_getCellPositionAtNoThrow_5__pIIIIO__xint_int_int_int_BasicArrayList (this p_x p_y p_x2 p_y2 p_geographicMapCellPositionList)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_x2 = (jI p_x2)
    let p_y2 = (jI p_y2)
    let p_geographicMapCellPositionList = (jI p_geographicMapCellPositionList)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_x2 : i64 = p_x2
    local l_y2 : i64 = p_y2
    local l_geographicMapCellPositionList : i64 = p_geographicMapCellPositionList
    (jm_clear_0 (deref l_geographicMapCellPositionList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_allBinaryTiledLayer : i64 = (jm_getAllBinaryTiledLayer_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i_columnMin : i64 = (jm_abs_1__hI (BasicGeographicMap__uget_mathUtil this) (jidiv (deref l_x) (jm_getCellHeight_0 (deref l_allBinaryTiledLayer))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i_rowMin : i64 = (jm_abs_1__hI (BasicGeographicMap__uget_mathUtil this) (jidiv (deref l_y) (jm_getCellWidth_0 (deref l_allBinaryTiledLayer))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i_columnMax : i64 = (ji ((jm_abs_1__hI (BasicGeographicMap__uget_mathUtil this) (jidiv (deref l_x2) (jm_getCellHeight_0 (deref l_allBinaryTiledLayer)))) + 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i_rowMax : i64 = (ji ((jm_abs_1__hI (BasicGeographicMap__uget_mathUtil this) (jidiv (deref l_y2) (jm_getCellWidth_0 (deref l_allBinaryTiledLayer)))) + 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_columnIndex : i64 = (deref l_i_columnMin)
    local jfirst_N72639 : bool = true
    loop ()
        if (not (deref jfirst_N72639))
            l_columnIndex = (ji ((deref l_columnIndex) + 1:i64))
            _;
        jfirst_N72639 = false
        if (not (jt (jb ((deref l_columnIndex) < (deref l_i_columnMax)))))
            break;
        local l_rowIndex : i64 = (deref l_i_rowMin)
        local jfirst_N72647 : bool = true
        loop ()
            if (not (deref jfirst_N72647))
                l_rowIndex = (ji ((deref l_rowIndex) + 1:i64))
                _;
            jfirst_N72647 = false
            if (not (jt (jb ((deref l_rowIndex) < (deref l_i_rowMax)))))
                break;
            if (jt (jb ((jt (jb ((jm_getColumns_0 (deref l_allBinaryTiledLayer)) > (deref l_columnIndex)))) and (jt (jb ((jm_getRows_0 (deref l_allBinaryTiledLayer)) > (deref l_rowIndex)))))))
                (jm_add_1__hU (deref l_geographicMapCellPositionList) (jm_getAt_2__hII (BasicGeographicMap__uget_geographicMapCellPositionFactory this) (deref l_columnIndex) (deref l_rowIndex)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_geographicMapCellPositionList)
# jsig BasicGeographicMap__m_getCellPositionsAt_3__pOAA__xLayer_GeographicMapCellPositionAA_GeographicMapCellPositionAA i64 i64 i64 i64 -> i64
fn BasicGeographicMap__m_getCellPositionsAt_3__pOAA__xLayer_GeographicMapCellPositionAA_GeographicMapCellPositionAA (this p_layer p_currentCellPositionArray p_cellPositionArray)
    returning i64
    let this = (jI this)
    let p_layer = (jI p_layer)
    let p_currentCellPositionArray = (jI p_currentCellPositionArray)
    let p_cellPositionArray = (jI p_cellPositionArray)
    local l_layer : i64 = p_layer
    local l_currentCellPositionArray : i64 = p_currentCellPositionArray
    local l_cellPositionArray : i64 = p_cellPositionArray
    local l_hasChanged : i64 = 0:i64
    local l_size : i64 = (jr_alen (deref l_cellPositionArray))
    local l_size2 : i64 = (jr_alen (jr_aget (deref l_cellPositionArray) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_xPortion : i64 = (jidiv (jm_getXP_0 (deref l_layer)) (ji ((deref l_size) - 1:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_yPortion : i64 = (jidiv (jm_getYP_0 (deref l_layer)) (ji ((deref l_size) - 1:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N73361 : bool = true
    loop ()
        if (not (deref jfirst_N73361))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N73361 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_index2 : i64 = 0:i64
        local jfirst_N73369 : bool = true
        loop ()
            if (not (deref jfirst_N73369))
                l_index2 = (ji ((deref l_index2) + 1:i64))
                _;
            jfirst_N73369 = false
            if (not (jt (jb ((deref l_index2) < (deref l_size2)))))
                break;
            local l_x : i64 = (ji ((deref l_xPortion) * (deref l_index)))
            local l_y : i64 = (ji ((deref l_yPortion) * (deref l_index)))
            (jr_aset (jr_aget (deref l_cellPositionArray) (deref l_index)) (deref l_index2) (jm_getCellPositionAtXY_2__hII this (deref l_x) (deref l_y)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jr_aget (jr_aget (deref l_currentCellPositionArray) (deref l_index)) (deref l_index2)) != (jr_aget (jr_aget (deref l_cellPositionArray) (deref l_index)) (deref l_index2)))))
                l_hasChanged = 1:i64
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hasChanged)
# jsig BasicGeographicMap__m_getCellTypeAtXY_2__pII i64 i64 i64 -> i64
fn BasicGeographicMap__m_getCellTypeAtXY_2__pII (this p_x p_y)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_cellPosition : i64 = (jm_getCellPositionAtXY_2__hII this (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getCellTypeAt_1__hO__xGeographicMapCellPosition this (deref l_cellPosition))
# jsig BasicGeographicMap__m_getGeographicMapCellPositionFactory_0 i64 -> i64
fn BasicGeographicMap__m_getGeographicMapCellPositionFactory_0 (this)
    returning i64
    let this = (jI this)
    return (BasicGeographicMap__uget_geographicMapCellPositionFactory this)
# jsig BasicGeographicMap__m_getGeographicMapCellPositionFactoryInterface_0 i64 -> i64
fn BasicGeographicMap__m_getGeographicMapCellPositionFactoryInterface_0 (this)
    returning i64
    let this = (jI this)
    return (BasicGeographicMap__uget_geographicMapCellPositionFactoryInterface this)
# jsig BasicGeographicMap__m_getGeographicMapCellTypeFactory_0 i64 -> i64
fn BasicGeographicMap__m_getGeographicMapCellTypeFactory_0 (this)
    returning i64
    let this = (jI this)
    return (BasicGeographicMap__uget_geographicMapCellTypeFactory this)
# jsig BasicGeographicMap__m_getId_0 i64 -> i64
fn BasicGeographicMap__m_getId_0 (this)
    returning i64
    let this = (jI this)
    return (SimpleGeographicMap__m_getId_0 this)
# jsig BasicGeographicMap__m_getName_0 i64 -> i64
fn BasicGeographicMap__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (SimpleGeographicMap__m_getName_0 this)
# jsig BasicGeographicMap__m_reset_0 i64 -> i64
fn BasicGeographicMap__m_reset_0 (this)
    returning i64
    let this = (jI this)
    (SimpleGeographicMap__m_reset_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicGeographicMap__m_getAllBinaryTiledLayer_0 i64 -> i64
fn BasicGeographicMap__m_getAllBinaryTiledLayer_0 (this)
    returning i64
    let this = (jI this)
    return (SimpleGeographicMap__m_getAllBinaryTiledLayer_0 this)
# jsig BasicGeographicMap__m_getCellTypeFromMapCellTypeInt_1__pI i64 i64 -> i64
fn BasicGeographicMap__m_getCellTypeFromMapCellTypeInt_1__pI (this p_cellTypeId)
    returning i64
    let this = (jI this)
    let p_cellTypeId = (jI p_cellTypeId)
    local l_cellTypeId : i64 = p_cellTypeId
    return (SimpleGeographicMap__m_getCellTypeFromMapCellTypeInt_1__hI this (deref l_cellTypeId))
# jsig BasicGeographicMap__m_getCellTypeAt_1__pO__xGeographicMapCellPosition i64 i64 -> i64
fn BasicGeographicMap__m_getCellTypeAt_1__pO__xGeographicMapCellPosition (this p_cellPosition)
    returning i64
    let this = (jI this)
    let p_cellPosition = (jI p_cellPosition)
    local l_cellPosition : i64 = p_cellPosition
    return (SimpleGeographicMap__m_getCellTypeAt_1__hO__xGeographicMapCellPosition this (deref l_cellPosition))
# jsig BasicGeographicMap__m_getForegroundBasicColor_0 i64 -> i64
fn BasicGeographicMap__m_getForegroundBasicColor_0 (this)
    returning i64
    let this = (jI this)
    return (SimpleGeographicMap__m_getForegroundBasicColor_0 this)
# jsig BasicGeographicMap__m_getBackgroundBasicColor_0 i64 -> i64
fn BasicGeographicMap__m_getBackgroundBasicColor_0 (this)
    returning i64
    let this = (jI this)
    return (SimpleGeographicMap__m_getBackgroundBasicColor_0 this)

