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
# jpackage org.allbinary.game.layer.geographic.map
# jclass ImageMiniMapLayer extends MiniMapLayer
# jfield ImageMiniMapLayer image anchor
global ImageMiniMapLayer__sinit = 0:i64
# jsig ImageMiniMapLayer__clinit -> i64
fn ImageMiniMapLayer__clinit ()
    returning i64
    if ((deref ImageMiniMapLayer__sinit) != 0:i64)
        return 0:i64
    ImageMiniMapLayer__sinit = 1:i64
    (MiniMapLayer__clinit)
    return 0:i64
# jsig ImageMiniMapLayer__initFields i64 -> i64
fn ImageMiniMapLayer__initFields (this)
    returning i64
    let this = (jI this)
    (ImageMiniMapLayer__uset_image this (NullImage__sget_NULL_IMAGE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageMiniMapLayer__uset_anchor this (Anchor__sget_TOP_LEFT))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageMiniMapLayer__init_2 i64 i64 i64 -> i64
fn ImageMiniMapLayer__init_2 (this p_geographicMapInterface p_viewPosition)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    let p_viewPosition = (jI p_viewPosition)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    local l_viewPosition : i64 = p_viewPosition
    (MiniMapLayer__init_2 this (deref l_geographicMapInterface) (deref l_viewPosition))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageMiniMapLayer__initFields this)
    return 0:i64
# jsig ImageMiniMapLayer__new_2 i64 i64 -> i64
fn ImageMiniMapLayer__new_2 (p_geographicMapInterface p_viewPosition)
    returning i64
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    let p_viewPosition = (jI p_viewPosition)
    (ImageMiniMapLayer__clinit)
    local this : i64 = (jnew (deref jcid_ImageMiniMapLayer) (deref jsize_ImageMiniMapLayer))
    (ImageMiniMapLayer__init_2 (deref this) p_geographicMapInterface p_viewPosition)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageMiniMapLayer__m_init_0 i64 -> i64
fn ImageMiniMapLayer__m_init_0 (this)
    returning i64
    let this = (jI this)
    local l_aWidth : i64 = (jm_getWidth_0 (ImageMiniMapLayer__uget_allBinaryTiledLayer this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_aHeight : i64 = (jm_getHeight_0 (ImageMiniMapLayer__uget_allBinaryTiledLayer this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageMiniMapLayer__uset_image this (PaintableToImageUtil__s_getImage_3__hUII (ImageMiniMapLayer__uget_allBinaryTiledLayer this) (deref l_aWidth) (deref l_aHeight)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageMiniMapLayer__m_paint_1__pO__xGraphics i64 i64 -> i64
fn ImageMiniMapLayer__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_drawImage_4__hOUUI (deref l_graphics) (ImageMiniMapLayer__uget_image this) (ImageMiniMapLayer__uget_x this) (ImageMiniMapLayer__uget_y this) (ImageMiniMapLayer__uget_anchor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_paintDots_1__hO__xGraphics this (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

