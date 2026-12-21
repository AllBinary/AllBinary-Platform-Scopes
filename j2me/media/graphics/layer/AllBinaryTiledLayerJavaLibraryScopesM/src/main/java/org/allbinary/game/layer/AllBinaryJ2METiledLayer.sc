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
# jclass AllBinaryJ2METiledLayer extends AllBinaryTiledLayer
# jfield AllBinaryJ2METiledLayer tiledLayerP debugColor font2
global AllBinaryJ2METiledLayer__sinit = 0:i64
# jsig AllBinaryJ2METiledLayer__clinit -> i64
fn AllBinaryJ2METiledLayer__clinit ()
    returning i64
    if ((deref AllBinaryJ2METiledLayer__sinit) != 0:i64)
        return 0:i64
    AllBinaryJ2METiledLayer__sinit = 1:i64
    (AllBinaryTiledLayer__clinit)
    return 0:i64
# jsig AllBinaryJ2METiledLayer__initFields i64 -> i64
fn AllBinaryJ2METiledLayer__initFields (this)
    returning i64
    let this = (jI this)
    (AllBinaryJ2METiledLayer__uset_font2 this (Font__s_getFont_3__hIII (Font__sget_FACE_SYSTEM) (Font__sget_STYLE_PLAIN) 4:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryJ2METiledLayer__init_4 i64 i64 i64 i64 i64 -> i64
fn AllBinaryJ2METiledLayer__init_4 (this p_dataId p_tiledLayer p_mapTwoDArray p_debugColor)
    returning i64
    let this = (jI this)
    let p_dataId = (jI p_dataId)
    let p_tiledLayer = (jI p_tiledLayer)
    let p_mapTwoDArray = (jI p_mapTwoDArray)
    let p_debugColor = (jI p_debugColor)
    local l_dataId : i64 = p_dataId
    local l_tiledLayer : i64 = p_tiledLayer
    local l_mapTwoDArray : i64 = p_mapTwoDArray
    local l_debugColor : i64 = p_debugColor
    (AllBinaryTiledLayer__init_5 this (deref l_dataId) (jm_getWidth_0 (deref l_tiledLayer)) (jm_getHeight_0 (deref l_tiledLayer)) (jm_getCellWidth_0 (deref l_tiledLayer)) (jm_getCellHeight_0 (deref l_tiledLayer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryJ2METiledLayer__initFields this)
    (AllBinaryJ2METiledLayer__uset_tiledLayerP this (deref l_tiledLayer))
    (AllBinaryJ2METiledLayer__uset_debugColor this (deref l_debugColor))
    (jm_setCells_1__hA__xintAA this (deref l_mapTwoDArray))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryJ2METiledLayer__new_4 i64 i64 i64 i64 -> i64
fn AllBinaryJ2METiledLayer__new_4 (p_dataId p_tiledLayer p_mapTwoDArray p_debugColor)
    returning i64
    let p_dataId = (jI p_dataId)
    let p_tiledLayer = (jI p_tiledLayer)
    let p_mapTwoDArray = (jI p_mapTwoDArray)
    let p_debugColor = (jI p_debugColor)
    (AllBinaryJ2METiledLayer__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryJ2METiledLayer) (deref jsize_AllBinaryJ2METiledLayer))
    (AllBinaryJ2METiledLayer__init_4 (deref this) p_dataId p_tiledLayer p_mapTwoDArray p_debugColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinaryJ2METiledLayer__m_paint_1__pO__xGraphics i64 i64 -> i64
fn AllBinaryJ2METiledLayer__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_paint_1__hO__xGraphics (AllBinaryJ2METiledLayer__uget_tiledLayerP this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryJ2METiledLayer__m_paintDebug_1__pO__xGraphics i64 i64 -> i64
fn AllBinaryJ2METiledLayer__m_paintDebug_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_font : i64 = (jm_getFont_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFont_1__hO (deref l_graphics) (AllBinaryJ2METiledLayer__uget_font2 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setColor_1__hI (deref l_graphics) (AllBinaryJ2METiledLayer__uget_debugColor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_x : i64 = (jm_getX_0 (AllBinaryJ2METiledLayer__uget_tiledLayerP this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_y : i64 = (jm_getY_0 (AllBinaryJ2METiledLayer__uget_tiledLayerP this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_firstColumn : i64 = 0:i64
    local l_firstRow : i64 = 0:i64
    local l_totalColumns : i64 = (jm_getColumns_0 (AllBinaryJ2METiledLayer__uget_tiledLayerP this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_totalRows : i64 = (jm_getRows_0 (AllBinaryJ2METiledLayer__uget_tiledLayerP this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_x0 : i64 = (deref l_x)
    local l_tile : i64 = 0:i64
    local l_tileHeight : i64 = (jm_getCellHeight_0 (AllBinaryJ2METiledLayer__uget_tiledLayerP this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_tileWidth : i64 = (jm_getCellWidth_0 (AllBinaryJ2METiledLayer__uget_tiledLayerP this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringMaker : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_rowIndex : i64 = (deref l_firstRow)
    local jfirst_N70553 : bool = true
    loop ()
        if (not (deref jfirst_N70553))
            l_rowIndex = (ji ((deref l_rowIndex) + 1:i64))
            l_y = (ji ((deref l_y) + (deref l_tileHeight)))
            _;
        jfirst_N70553 = false
        if (not (jt (jb ((deref l_rowIndex) < (deref l_totalRows)))))
            break;
        l_x = (deref l_x0)
        local l_columnIndex : i64 = (deref l_firstColumn)
        local jfirst_N70586 : bool = true
        loop ()
            if (not (deref jfirst_N70586))
                l_columnIndex = (ji ((deref l_columnIndex) + 1:i64))
                l_x = (ji ((deref l_x) + (deref l_tileWidth)))
                _;
            jfirst_N70586 = false
            if (not (jt (jb ((deref l_columnIndex) < (deref l_totalColumns)))))
                break;
            l_tile = (jm_getCell_2__hII (AllBinaryJ2METiledLayer__uget_tiledLayerP this) (deref l_columnIndex) (deref l_rowIndex))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_tile) < 0:i64)))
                l_tile = (jm_getAnimatedTile_1__hI (AllBinaryJ2METiledLayer__uget_tiledLayerP this) (deref l_tile))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            if (jt (jb ((deref l_tile) == 0:i64)))
                repeat;
            l_tile = (ji ((deref l_tile) - 1:i64))
            (jm_delete_2__hII (deref l_stringMaker) 0:i64 (jm_length_0 (deref l_stringMaker)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_drawString_4__hSIII (deref l_graphics) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (deref l_stringMaker) (deref l_columnIndex)) (jgetf_COMMA (deref l_commonSeps))) (deref l_rowIndex)) (jgetf_COLON (deref l_commonSeps))) (deref l_tile))) (ji ((deref l_x) + 5:i64)) (ji ((deref l_y) + 10:i64)) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setFont_1__hO__xFont (deref l_graphics) (deref l_font))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryJ2METiledLayer__m_moveDXY_2__pII i64 i64 i64 -> i64
fn AllBinaryJ2METiledLayer__m_moveDXY_2__pII (this p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    (jm_move_2__hII (AllBinaryJ2METiledLayer__uget_tiledLayerP this) (deref l_dx) (deref l_dy))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryTiledLayer__m_moveDXY_2__hII this (ji (0:i64 - (deref l_dx))) (ji (0:i64 - (deref l_dy))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryJ2METiledLayer__m_setPosition_3__pIII i64 i64 i64 i64 -> i64
fn AllBinaryJ2METiledLayer__m_setPosition_3__pIII (this p_x p_y p_z)
    returning i64
    let this = (jI this)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_z : i64 = p_z
    (jm_setPosition_2__hII (AllBinaryJ2METiledLayer__uget_tiledLayerP this) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryTiledLayer__m_setPosition_3__hIII this (ji (0:i64 - (deref l_x))) (ji (0:i64 - (deref l_y))) (deref l_z))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryJ2METiledLayer__m_getTiledLayer_0 i64 -> i64
fn AllBinaryJ2METiledLayer__m_getTiledLayer_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryJ2METiledLayer__uget_tiledLayerP this)
# jsig AllBinaryJ2METiledLayer__m_getCellWidth_0 i64 -> i64
fn AllBinaryJ2METiledLayer__m_getCellWidth_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getCellWidth_0 (AllBinaryJ2METiledLayer__uget_tiledLayerP this))
# jsig AllBinaryJ2METiledLayer__m_getCellHeight_0 i64 -> i64
fn AllBinaryJ2METiledLayer__m_getCellHeight_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getCellHeight_0 (AllBinaryJ2METiledLayer__uget_tiledLayerP this))
# jsig AllBinaryJ2METiledLayer__m_getCell_2__pII i64 i64 i64 -> i64
fn AllBinaryJ2METiledLayer__m_getCell_2__pII (this p_col p_row)
    returning i64
    let this = (jI this)
    let p_col = (jI p_col)
    let p_row = (jI p_row)
    local l_col : i64 = p_col
    local l_row : i64 = p_row
    return (jm_getCell_2__hII (AllBinaryJ2METiledLayer__uget_tiledLayerP this) (deref l_col) (deref l_row))
# jsig AllBinaryJ2METiledLayer__m_getColumns_0 i64 -> i64
fn AllBinaryJ2METiledLayer__m_getColumns_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getColumns_0 (AllBinaryJ2METiledLayer__uget_tiledLayerP this))
# jsig AllBinaryJ2METiledLayer__m_getRows_0 i64 -> i64
fn AllBinaryJ2METiledLayer__m_getRows_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getRows_0 (AllBinaryJ2METiledLayer__uget_tiledLayerP this))
# jsig AllBinaryJ2METiledLayer__m_setCell_3__pIII i64 i64 i64 i64 -> i64
fn AllBinaryJ2METiledLayer__m_setCell_3__pIII (this p_col p_row p_index)
    returning i64
    let this = (jI this)
    let p_col = (jI p_col)
    let p_row = (jI p_row)
    let p_index = (jI p_index)
    local l_col : i64 = p_col
    local l_row : i64 = p_row
    local l_index : i64 = p_index
    (jm_setCell_3__hIII (AllBinaryJ2METiledLayer__uget_tiledLayerP this) (deref l_col) (deref l_row) (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryJ2METiledLayer__m_getAnimatedTile_1__pI i64 i64 -> i64
fn AllBinaryJ2METiledLayer__m_getAnimatedTile_1__pI (this p_animationTileIndex)
    returning i64
    let this = (jI this)
    let p_animationTileIndex = (jI p_animationTileIndex)
    local l_animationTileIndex : i64 = p_animationTileIndex
    return (jm_getAnimatedTile_1__hI (AllBinaryJ2METiledLayer__uget_tiledLayerP this) (deref l_animationTileIndex))

