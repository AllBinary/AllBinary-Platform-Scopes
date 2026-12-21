#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2006 AllBinary 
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
# jclass AllBinaryTiledLayer extends Layer implements NamedInterface PaintableInterface
# jfield AllBinaryTiledLayer cellWidth cellHeight halfWidth halfHeight halfCellWidth halfCellHeight dataId
global AllBinaryTiledLayer__sinit = 0:i64
# jsig AllBinaryTiledLayer__clinit -> i64
fn AllBinaryTiledLayer__clinit ()
    returning i64
    if ((deref AllBinaryTiledLayer__sinit) != 0:i64)
        return 0:i64
    AllBinaryTiledLayer__sinit = 1:i64
    (Layer__clinit)
    return 0:i64
# jsig AllBinaryTiledLayer__initFields i64 -> i64
fn AllBinaryTiledLayer__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllBinaryTiledLayer__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn AllBinaryTiledLayer__init_5 (this p_dataId p_width p_height p_cellWidth p_cellHeight)
    returning i64
    let this = (jI this)
    let p_dataId = (jI p_dataId)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_cellWidth = (jI p_cellWidth)
    let p_cellHeight = (jI p_cellHeight)
    local l_dataId : i64 = p_dataId
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_cellWidth : i64 = p_cellWidth
    local l_cellHeight : i64 = p_cellHeight
    (Layer__init_2 this 0:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryTiledLayer__initFields this)
    (AllBinaryTiledLayer__uset_dataId this (deref l_dataId))
    (jm_setLayerWidth_1__hI this (deref l_width))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayerHeight_1__hI this (deref l_height))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Layer__m_setPosition_3__hIII this 0:i64 0:i64 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryTiledLayer__uset_cellWidth this (deref l_cellWidth))
    (AllBinaryTiledLayer__uset_cellHeight this (deref l_cellHeight))
    (AllBinaryTiledLayer__uset_halfWidth this (jishr (jm_getWidth_0 this) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryTiledLayer__uset_halfHeight this (jishr (jm_getHeight_0 this) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryTiledLayer__uset_halfCellWidth this (jishr (deref l_cellWidth) 1:i64))
    (AllBinaryTiledLayer__uset_halfCellHeight this (jishr (deref l_cellHeight) 1:i64))
    return 0:i64
# jsig AllBinaryTiledLayer__new_5 i64 i64 i64 i64 i64 -> i64
fn AllBinaryTiledLayer__new_5 (p_dataId p_width p_height p_cellWidth p_cellHeight)
    returning i64
    let p_dataId = (jI p_dataId)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_cellWidth = (jI p_cellWidth)
    let p_cellHeight = (jI p_cellHeight)
    (AllBinaryTiledLayer__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryTiledLayer) (deref jsize_AllBinaryTiledLayer))
    (AllBinaryTiledLayer__init_5 (deref this) p_dataId p_width p_height p_cellWidth p_cellHeight)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinaryTiledLayer__m_setCells_1__pA__xintAA i64 i64 -> i64
fn AllBinaryTiledLayer__m_setCells_1__pA__xintAA (this p_mapTwoDArray)
    returning i64
    let this = (jI this)
    let p_mapTwoDArray = (jI p_mapTwoDArray)
    local l_mapTwoDArray : i64 = p_mapTwoDArray
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Start: r: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jr_alen (deref l_mapTwoDArray)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " c: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jr_alen (jr_aget (deref l_mapTwoDArray) 0:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " rows: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_getRows_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " columns: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_getColumns_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (AllBinaryTiledLayer__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "setCells"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_rows : i64 = (jm_getRows_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_columns : i64 = (jm_getColumns_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_col : i64 = 0:i64
    local jfirst_N70274 : bool = true
    loop ()
        if (not (deref jfirst_N70274))
            l_col = (ji ((deref l_col) + 1:i64))
            _;
        jfirst_N70274 = false
        if (not (jt (jb ((deref l_col) < (deref l_columns)))))
            break;
        local l_row : i64 = 0:i64
        local jfirst_N70282 : bool = true
        loop ()
            if (not (deref jfirst_N70282))
                l_row = (ji ((deref l_row) + 1:i64))
                _;
            jfirst_N70282 = false
            if (not (jt (jb ((deref l_row) < (deref l_rows)))))
                break;
            (jm_setCell_3__hIIU this (deref l_col) (deref l_row) (jr_aget (jr_aget (deref l_mapTwoDArray) (deref l_row)) (deref l_col)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryTiledLayer__m_updateCells_3__pAII__xintAA_int_int i64 i64 i64 i64 -> i64
fn AllBinaryTiledLayer__m_updateCells_3__pAII__xintAA_int_int (this p_mapTwoDArray p_fromTileId p_toTileId)
    returning i64
    let this = (jI this)
    let p_mapTwoDArray = (jI p_mapTwoDArray)
    let p_fromTileId = (jI p_fromTileId)
    let p_toTileId = (jI p_toTileId)
    local l_mapTwoDArray : i64 = p_mapTwoDArray
    local l_fromTileId : i64 = p_fromTileId
    local l_toTileId : i64 = p_toTileId
    local l_rows : i64 = (jm_getRows_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_columns : i64 = (jm_getColumns_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_col : i64 = 0:i64
    local jfirst_N70632 : bool = true
    loop ()
        if (not (deref jfirst_N70632))
            l_col = (ji ((deref l_col) + 1:i64))
            _;
        jfirst_N70632 = false
        if (not (jt (jb ((deref l_col) < (deref l_columns)))))
            break;
        local l_row : i64 = 0:i64
        local jfirst_N70640 : bool = true
        loop ()
            if (not (deref jfirst_N70640))
                l_row = (ji ((deref l_row) + 1:i64))
                _;
            jfirst_N70640 = false
            if (not (jt (jb ((deref l_row) < (deref l_rows)))))
                break;
            if (jt (jb ((deref l_fromTileId) == (jr_aget (jr_aget (deref l_mapTwoDArray) (deref l_row)) (deref l_col)))))
                (jr_aset (jr_aget (deref l_mapTwoDArray) (deref l_row)) (deref l_col) (deref l_toTileId))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_setCell_3__hIIU this (deref l_col) (deref l_row) (jr_aget (jr_aget (deref l_mapTwoDArray) (deref l_row)) (deref l_col)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryTiledLayer__m_getName_0 i64 -> i64
fn AllBinaryTiledLayer__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (jr_classNameOf this)
# jsig AllBinaryTiledLayer__m_paint_1__pO__xGraphics i64 i64 -> i64
fn AllBinaryTiledLayer__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64
# jsig AllBinaryTiledLayer__m_paintThreed_1__pO__xGraphics i64 i64 -> i64
fn AllBinaryTiledLayer__m_paintThreed_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    return 0:i64
# jsig AllBinaryTiledLayer__m_getX2_0 i64 -> i64
fn AllBinaryTiledLayer__m_getX2_0 (this)
    returning i64
    let this = (jI this)
    return (ji ((AllBinaryTiledLayer__uget_x this) + (jm_getWidth_0 this)))
# jsig AllBinaryTiledLayer__m_getY2_0 i64 -> i64
fn AllBinaryTiledLayer__m_getY2_0 (this)
    returning i64
    let this = (jI this)
    return (ji ((AllBinaryTiledLayer__uget_y this) + (jm_getHeight_0 this)))
# jsig AllBinaryTiledLayer__m_getZ2_0 i64 -> i64
fn AllBinaryTiledLayer__m_getZ2_0 (this)
    returning i64
    let this = (jI this)
    return (ji (jladd (AllBinaryTiledLayer__uget_z this) (jm_getDepth_0 this)))
# jsig AllBinaryTiledLayer__m_getCellWidth_0 i64 -> i64
fn AllBinaryTiledLayer__m_getCellWidth_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryTiledLayer__uget_cellWidth this)
# jsig AllBinaryTiledLayer__m_getCellHeight_0 i64 -> i64
fn AllBinaryTiledLayer__m_getCellHeight_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryTiledLayer__uget_cellHeight this)
# jsig AllBinaryTiledLayer__m_getCell_2__pII i64 i64 i64 -> i64
fn AllBinaryTiledLayer__m_getCell_2__pII (this p_col p_row)
    returning i64
    let this = (jI this)
    let p_col = (jI p_col)
    let p_row = (jI p_row)
    local l_col : i64 = p_col
    local l_row : i64 = p_row
    return -1:i64
# jsig AllBinaryTiledLayer__m_getColumns_0 i64 -> i64
fn AllBinaryTiledLayer__m_getColumns_0 (this)
    returning i64
    let this = (jI this)
    return -1:i64
# jsig AllBinaryTiledLayer__m_getRows_0 i64 -> i64
fn AllBinaryTiledLayer__m_getRows_0 (this)
    returning i64
    let this = (jI this)
    return -1:i64
# jsig AllBinaryTiledLayer__m_setCell_3__pIII i64 i64 i64 i64 -> i64
fn AllBinaryTiledLayer__m_setCell_3__pIII (this p_col p_row p_tileIndex)
    returning i64
    let this = (jI this)
    let p_col = (jI p_col)
    let p_row = (jI p_row)
    let p_tileIndex = (jI p_tileIndex)
    local l_col : i64 = p_col
    local l_row : i64 = p_row
    local l_tileIndex : i64 = p_tileIndex
    return 0:i64
# jsig AllBinaryTiledLayer__m_getHalfWidth_0 i64 -> i64
fn AllBinaryTiledLayer__m_getHalfWidth_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryTiledLayer__uget_halfWidth this)
# jsig AllBinaryTiledLayer__m_getHalfHeight_0 i64 -> i64
fn AllBinaryTiledLayer__m_getHalfHeight_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryTiledLayer__uget_halfHeight this)
# jsig AllBinaryTiledLayer__m_getDataId_0 i64 -> i64
fn AllBinaryTiledLayer__m_getDataId_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryTiledLayer__uget_dataId this)
# jsig AllBinaryTiledLayer__m_getHalfCellWidth_0 i64 -> i64
fn AllBinaryTiledLayer__m_getHalfCellWidth_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryTiledLayer__uget_halfCellWidth this)
# jsig AllBinaryTiledLayer__m_getHalfCellHeight_0 i64 -> i64
fn AllBinaryTiledLayer__m_getHalfCellHeight_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryTiledLayer__uget_halfCellHeight this)
# jsig AllBinaryTiledLayer__m_isOnTileLayer_2__pII i64 i64 i64 -> i64
fn AllBinaryTiledLayer__m_isOnTileLayer_2__pII (this p_column p_row)
    returning i64
    let this = (jI this)
    let p_column = (jI p_column)
    let p_row = (jI p_row)
    local l_column : i64 = p_column
    local l_row : i64 = p_row
    if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((jm_getColumns_0 this) > (deref l_column)))) and (jt (jb ((jm_getRows_0 this) > (deref l_row))))))) and (jt (jb ((deref l_row) >= 0:i64)))))) and (jt (jb ((deref l_column) >= 0:i64))))))
        return 1:i64
    else
        return 0:i64
# jsig AllBinaryTiledLayer__m_getAnimatedTile_1__pI i64 i64 -> i64
fn AllBinaryTiledLayer__m_getAnimatedTile_1__pI (this p_animationTileIndex)
    returning i64
    let this = (jI this)
    let p_animationTileIndex = (jI p_animationTileIndex)
    local l_animationTileIndex : i64 = p_animationTileIndex
    return (deref l_animationTileIndex)

