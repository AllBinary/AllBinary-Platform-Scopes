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
# jpackage org.allbinary.image.opengles
# jclass OpenGLESImage extends Image implements OpenGLSurfaceChangedInterface
# jfield OpenGLESImage commonStrings textureFactory openGLBitmap openGLESImageProperties imageProcessor openGLESImageTranslate
global OpenGLESImage__sinit = 0:i64
global OpenGLESImage__sv_NULL_OPENGL_IMAGE = 0:i64
# jsig OpenGLESImage__sget_NULL_OPENGL_IMAGE -> i64
fn OpenGLESImage__sget_NULL_OPENGL_IMAGE ()
    returning i64
    (OpenGLESImage__clinit)
    return (deref OpenGLESImage__sv_NULL_OPENGL_IMAGE)
# jsig OpenGLESImage__sset_NULL_OPENGL_IMAGE i64 -> i64
fn OpenGLESImage__sset_NULL_OPENGL_IMAGE (v)
    returning i64
    let v = (jI v)
    (OpenGLESImage__clinit)
    OpenGLESImage__sv_NULL_OPENGL_IMAGE = v
    return v
global OpenGLESImage__sv_texture2dList = 0:i64
# jsig OpenGLESImage__sget_texture2dList -> i64
fn OpenGLESImage__sget_texture2dList ()
    returning i64
    (OpenGLESImage__clinit)
    return (deref OpenGLESImage__sv_texture2dList)
# jsig OpenGLESImage__sset_texture2dList i64 -> i64
fn OpenGLESImage__sset_texture2dList (v)
    returning i64
    let v = (jI v)
    (OpenGLESImage__clinit)
    OpenGLESImage__sv_texture2dList = v
    return v
global OpenGLESImage__sv_TYPE = 0:i64
# jsig OpenGLESImage__sget_TYPE -> i64
fn OpenGLESImage__sget_TYPE ()
    returning i64
    (OpenGLESImage__clinit)
    return (deref OpenGLESImage__sv_TYPE)
# jsig OpenGLESImage__sset_TYPE i64 -> i64
fn OpenGLESImage__sset_TYPE (v)
    returning i64
    let v = (jI v)
    (OpenGLESImage__clinit)
    OpenGLESImage__sv_TYPE = v
    return v
# jsig OpenGLESImage__clinit -> i64
fn OpenGLESImage__clinit ()
    returning i64
    if ((deref OpenGLESImage__sinit) != 0:i64)
        return 0:i64
    OpenGLESImage__sinit = 1:i64
    (Image__clinit)
    OpenGLESImage__sv_NULL_OPENGL_IMAGE = (OpenGLESImage__new_3 (NullImage__sget_NULL_IMAGE) (PlatformBitmapBaseFactory__sget_NULL_PLATFORM_BITMAP_BASE_FACTORY) (PlatformTextureBaseFactory__sget_NULL_PLATFORM_TEXTURE_BASE_FACTORY))
    OpenGLESImage__sv_texture2dList = (BasicArrayListD__new_0)
    OpenGLESImage__sv_TYPE = 4:i64
    return 0:i64
# jsig OpenGLESImage__initFields i64 -> i64
fn OpenGLESImage__initFields (this)
    returning i64
    let this = (jI this)
    (OpenGLESImage__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLESImage__uset_openGLESImageProperties this (OpenGLESImageProperties__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLESImage__uset_imageProcessor this (OpenGLESImageProcessor__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLESImage__uset_openGLESImageTranslate this (OpenGLESImageTranslate__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLESImage__init_3 i64 i64 i64 i64 -> i64
fn OpenGLESImage__init_3 (this p_image p_bitmapFactory p_textureFactory)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_bitmapFactory = (jI p_bitmapFactory)
    let p_textureFactory = (jI p_textureFactory)
    local l_image : i64 = p_image
    local l_bitmapFactory : i64 = p_bitmapFactory
    local l_textureFactory : i64 = p_textureFactory
    (Image__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLESImage__initFields this)
    (OpenGLESImage__uset_openGLBitmap this (jm_createBitmap_1__hO__xImage (deref l_bitmapFactory) (deref l_image)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLESImage__uset_textureFactory this (deref l_textureFactory))
    return 0:i64
# jsig OpenGLESImage__new_3 i64 i64 i64 -> i64
fn OpenGLESImage__new_3 (p_image p_bitmapFactory p_textureFactory)
    returning i64
    let p_image = (jI p_image)
    let p_bitmapFactory = (jI p_bitmapFactory)
    let p_textureFactory = (jI p_textureFactory)
    (OpenGLESImage__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLESImage) (deref jsize_OpenGLESImage))
    (OpenGLESImage__init_3 (deref this) p_image p_bitmapFactory p_textureFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLESImage__m_set_1__pO__xGL i64 i64 -> i64
fn OpenGLESImage__m_set_1__pO__xGL (this p_gl)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    local l_gl : i64 = p_gl
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (OpenGLESImage__uget_commonStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLESImage__m_initTexture_1__pO__xGL10 i64 i64 -> i64
fn OpenGLESImage__m_initTexture_1__pO__xGL10 (this p_gl)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    local l_gl : i64 = p_gl
    return 0:i64
# jsig OpenGLESImage__m_drawRegion_9__pOIDDDDIII__xGL10_int_float_float_float_float_int_int_int i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn OpenGLESImage__m_drawRegion_9__pOIDDDDIII__xGL10_int_float_float_float_float_int_int_int (this p_gl p_viewHeight p_x_src p_y_src p_width p_height p_x p_y p_z)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_viewHeight = (jI p_viewHeight)
    let p_x_src = (jI p_x_src)
    let p_y_src = (jI p_y_src)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    local l_gl : i64 = p_gl
    local l_viewHeight : i64 = p_viewHeight
    local l_x_src : i64 = p_x_src
    local l_y_src : i64 = p_y_src
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_z : i64 = p_z
    return 0:i64
# jsig OpenGLESImage__m_draw_4__pOIII__xGL10_int_int_int i64 i64 i64 i64 i64 -> i64
fn OpenGLESImage__m_draw_4__pOIII__xGL10_int_int_int (this p_gl p_x p_y p_z)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    let p_z = (jI p_z)
    local l_gl : i64 = p_gl
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    local l_z : i64 = p_z
    return 0:i64
# jsig OpenGLESImage__m_getType_0 i64 -> i64
fn OpenGLESImage__m_getType_0 (this)
    returning i64
    let this = (jI this)
    return (OpenGLESImage__sget_TYPE)

