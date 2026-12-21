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
# jpackage javax.microedition.lcdui
# jclass PlatformImage extends Object
global PlatformImage__sinit = 0:i64
# jsig PlatformImage__clinit -> i64
fn PlatformImage__clinit ()
    returning i64
    if ((deref PlatformImage__sinit) != 0:i64)
        return 0:i64
    PlatformImage__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig PlatformImage__initFields i64 -> i64
fn PlatformImage__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PlatformImage__init_0 i64 -> i64
fn PlatformImage__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PlatformImage__initFields this)
# jsig PlatformImage__new_0 -> i64
fn PlatformImage__new_0 ()
    returning i64
    (PlatformImage__clinit)
    local this : i64 = (jnew (deref jcid_PlatformImage) (deref jsize_PlatformImage))
    (PlatformImage__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PlatformImage__m_getImage_1__pO__xAny i64 i64 -> i64
fn PlatformImage__m_getImage_1__pO__xAny (this p_graphicsSurface2)
    returning i64
    let this = (jI this)
    let p_graphicsSurface2 = (jI p_graphicsSurface2)
    local l_graphicsSurface2 : i64 = p_graphicsSurface2
    return (NullImage__sget_NULL_IMAGE)
# jsig PlatformImage__m_getSurfaceWidth_2__pOI__xAny_int i64 i64 i64 -> i64
fn PlatformImage__m_getSurfaceWidth_2__pOI__xAny_int (this p_graphicsSurface2 p_width)
    returning i64
    let this = (jI this)
    let p_graphicsSurface2 = (jI p_graphicsSurface2)
    let p_width = (jI p_width)
    local l_graphicsSurface2 : i64 = p_graphicsSurface2
    local l_width : i64 = p_width
    return (deref l_width)
# jsig PlatformImage__m_getSurfaceHeight_2__pOI__xAny_int i64 i64 i64 -> i64
fn PlatformImage__m_getSurfaceHeight_2__pOI__xAny_int (this p_graphicsSurface2 p_height)
    returning i64
    let this = (jI this)
    let p_graphicsSurface2 = (jI p_graphicsSurface2)
    let p_height = (jI p_height)
    local l_graphicsSurface2 : i64 = p_graphicsSurface2
    local l_height : i64 = p_height
    return (deref l_height)
# jsig PlatformImage__m_getWidth_2__pOI__xImage_int i64 i64 i64 -> i64
fn PlatformImage__m_getWidth_2__pOI__xImage_int (this p_image p_width)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_width = (jI p_width)
    local l_image : i64 = p_image
    local l_width : i64 = p_width
    return (deref l_width)
# jsig PlatformImage__m_getHeight_2__pOI__xImage_int i64 i64 i64 -> i64
fn PlatformImage__m_getHeight_2__pOI__xImage_int (this p_image p_height)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_height = (jI p_height)
    local l_image : i64 = p_image
    local l_height : i64 = p_height
    return (deref l_height)
# jsig PlatformImage__m_getGraphics_4__pOIIO__xAny_int_int_Image i64 i64 i64 i64 i64 -> i64
fn PlatformImage__m_getGraphics_4__pOIIO__xAny_int_int_Image (this p_graphicsSurface p_width p_height p_image)
    returning i64
    let this = (jI this)
    let p_graphicsSurface = (jI p_graphicsSurface)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_image = (jI p_image)
    local l_graphicsSurface : i64 = p_graphicsSurface
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_image : i64 = p_image
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlatformImage__m_drawImage_6__pOIIIOO__xImage_int_int_int_Graphics_Any i64 i64 i64 i64 i64 i64 i64 -> i64
fn PlatformImage__m_drawImage_6__pOIIIOO__xImage_int_int_int_Graphics_Any (this p_image p_x p_y p_anchor p_g2 p_g)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_anchor = (jI p_anchor)
    let p_g2 = (jI p_g2)
    let p_g = (jI p_g)
    local l_image : i64 = p_image
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_anchor : i64 = p_anchor
    local l_g2 : i64 = p_g2
    local l_g : i64 = p_g
    return 0:i64
# jsig PlatformImage__m_drawRegion_10__pOIIIIIIIIO__xImage_int_int_int_int_int_int_int_int_Graphics i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn PlatformImage__m_drawRegion_10__pOIIIIIIIIO__xImage_int_int_int_int_int_int_int_int_Graphics (this p_image p_x_src p_y_src p_width p_height p_transform p_x_dst p_y_dst p_anchor p_g)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_x_src = (jI p_x_src)
    let p_y_src = (jI p_y_src)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_transform = (jI p_transform)
    let p_x_dst = (jI p_x_dst)
    let p_y_dst = (jI p_y_dst)
    let p_anchor = (jI p_anchor)
    let p_g = (jI p_g)
    local l_image : i64 = p_image
    local l_x_src : i64 = p_x_src
    local l_y_src : i64 = p_y_src
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_transform : i64 = p_transform
    local l_x_dst : i64 = p_x_dst
    local l_y_dst : i64 = p_y_dst
    local l_anchor : i64 = p_anchor
    local l_g : i64 = p_g
    return 0:i64
# jsig PlatformImage__m_getRGB_8__pAIIIIIIO__xintA_int_int_int_int_int_int_Image i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn PlatformImage__m_getRGB_8__pAIIIIIIO__xintA_int_int_int_int_int_int_Image (this p_argb p_offset p_scanlength p_x p_y p_width p_height p_image)
    returning i64
    let this = (jI this)
    let p_argb = (jI p_argb)
    let p_offset = (jI p_offset)
    let p_scanlength = (jI p_scanlength)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_image = (jI p_image)
    local l_argb : i64 = p_argb
    local l_offset : i64 = p_offset
    local l_scanlength : i64 = p_scanlength
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_image : i64 = p_image
    return 0:i64
# jsig PlatformImage__m_setRGB_8__pAIIIIIIO__xintA_int_int_int_int_int_int_Image i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn PlatformImage__m_setRGB_8__pAIIIIIIO__xintA_int_int_int_int_int_int_Image (this p_argb p_offset p_scanlength p_x p_y p_width p_height p_image)
    returning i64
    let this = (jI this)
    let p_argb = (jI p_argb)
    let p_offset = (jI p_offset)
    let p_scanlength = (jI p_scanlength)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_image = (jI p_image)
    local l_argb : i64 = p_argb
    local l_offset : i64 = p_offset
    local l_scanlength : i64 = p_scanlength
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_image : i64 = p_image
    return 0:i64
# jsig PlatformImage__m_getData_1__pO__xImage i64 i64 -> i64
fn PlatformImage__m_getData_1__pO__xImage (this p_image)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    local l_image : i64 = p_image
    return (jgetf_NULL_INT_ARRAY (NullUtil__s_getInstance_0))

