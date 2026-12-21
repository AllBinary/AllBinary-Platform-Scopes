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
# jclass OpenGLESGL10Image extends OpenGLESImage
# jfield OpenGLESGL10Image textureVertexFloatBuffer realOpenGLESImageDraw openGLESImageDraw
global OpenGLESGL10Image__sinit = 0:i64
# jsig OpenGLESGL10Image__clinit -> i64
fn OpenGLESGL10Image__clinit ()
    returning i64
    if ((deref OpenGLESGL10Image__sinit) != 0:i64)
        return 0:i64
    OpenGLESGL10Image__sinit = 1:i64
    (OpenGLESImage__clinit)
    return 0:i64
# jsig OpenGLESGL10Image__initFields i64 -> i64
fn OpenGLESGL10Image__initFields (this)
    returning i64
    let this = (jI this)
    (OpenGLESGL10Image__uset_textureVertexFloatBuffer this (jm_asFloatBuffer_0 (jm_order_1__hU (ByteBuffer__s_allocateDirect_1__hI (ji ((ji (4:i64 * 4:i64)) * 2:i64))) (ByteOrder__s_nativeOrder_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLESGL10Image__uset_realOpenGLESImageDraw this (OpenGLESGL10Image_1__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLESGL10Image__uset_openGLESImageDraw this (OpenGLESImageDraw__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLESGL10Image__init_3 i64 i64 i64 i64 -> i64
fn OpenGLESGL10Image__init_3 (this p_image p_bitmapFactory p_textureFactory)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_bitmapFactory = (jI p_bitmapFactory)
    let p_textureFactory = (jI p_textureFactory)
    local l_image : i64 = p_image
    local l_bitmapFactory : i64 = p_bitmapFactory
    local l_textureFactory : i64 = p_textureFactory
    (OpenGLESImage__init_3 this (deref l_image) (deref l_bitmapFactory) (deref l_textureFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLESGL10Image__initFields this)
    (jm_initVertices_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLESGL10Image__new_3 i64 i64 i64 -> i64
fn OpenGLESGL10Image__new_3 (p_image p_bitmapFactory p_textureFactory)
    returning i64
    let p_image = (jI p_image)
    let p_bitmapFactory = (jI p_bitmapFactory)
    let p_textureFactory = (jI p_textureFactory)
    (OpenGLESGL10Image__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLESGL10Image) (deref jsize_OpenGLESGL10Image))
    (OpenGLESGL10Image__init_3 (deref this) p_image p_bitmapFactory p_textureFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLESGL10Image__m_initVertices_0 i64 -> i64
fn OpenGLESGL10Image__m_initVertices_0 (this)
    returning i64
    let this = (jI this)
    (jm_put_1__hD (OpenGLESGL10Image__uget_textureVertexFloatBuffer this) (jd 0.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_1__hD (OpenGLESGL10Image__uget_textureVertexFloatBuffer this) (jd 1.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_1__hD (OpenGLESGL10Image__uget_textureVertexFloatBuffer this) (jd 1.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_1__hD (OpenGLESGL10Image__uget_textureVertexFloatBuffer this) (jd 1.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_1__hD (OpenGLESGL10Image__uget_textureVertexFloatBuffer this) (jd 0.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_1__hD (OpenGLESGL10Image__uget_textureVertexFloatBuffer this) (jd 0.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_1__hD (OpenGLESGL10Image__uget_textureVertexFloatBuffer this) (jd 1.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_1__hD (OpenGLESGL10Image__uget_textureVertexFloatBuffer this) (jd 0.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_rewind_0 (OpenGLESGL10Image__uget_textureVertexFloatBuffer this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLESGL10Image__m_set_1__pO__xGL i64 i64 -> i64
fn OpenGLESGL10Image__m_set_1__pO__xGL (this p_gl)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    local l_gl : i64 = p_gl
    local l_gl10 : i64 = (deref l_gl)
    if (jt (OpenGLESImage__m_initTexture_1__hO__xGL10 this (deref l_gl10)))
        (jm_load_6__hOIIOIZ (OpenGLESGL10Image__uget_textureFactory this) (deref l_gl10) (GL10__sget_GL_TEXTURE_2D) 0:i64 this 0:i64 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_glDisable_1__hI (deref l_gl10) (GL10__sget_GL_TEXTURE_2D))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (OpenGLESGL10Image__uset_openGLESImageDraw this (OpenGLESGL10Image__uget_realOpenGLESImageDraw this))
        (jm_logError_2__hOO (OpenGLLogUtil__s_getInstance_0) (deref l_gl10) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig OpenGLESGL10Image__m_drawRegion_9__pOIDDDDIII__xGL10_int_float_float_float_float_int_int_int i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn OpenGLESGL10Image__m_drawRegion_9__pOIDDDDIII__xGL10_int_float_float_float_float_int_int_int (this p_gl p_viewHeight p_x_src p_y_src p_width p_height p_x p_y p_z)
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
    (jm_drawRegion_9__hOIDDDDIII__xGL10_int_float_float_float_float_int_int_int (OpenGLESGL10Image__uget_openGLESImageDraw this) (deref l_gl) (deref l_viewHeight) (deref l_x_src) (deref l_y_src) (deref l_width) (deref l_height) (deref l_x) (deref l_y) (deref l_z))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLESGL10Image__m_draw_4__pOIII__xGL10_int_int_int i64 i64 i64 i64 i64 -> i64
fn OpenGLESGL10Image__m_draw_4__pOIII__xGL10_int_int_int (this p_gl p_x p_y p_z)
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
    (jm_draw_4__hOIII__xGL10_int_int_int (OpenGLESGL10Image__uget_openGLESImageDraw this) (deref l_gl) (deref l_x) (deref l_y) (deref l_z))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass OpenGLESGL10Image_1 extends OpenGLESImageDraw
# jfield OpenGLESGL10Image_1 jouter glUtil displayInfoSingleton textureVertexFloatBuffer regionTextureRectangleFloatArray regionTextureVertexFloatBuffer regionRectangleFloatArray regionRectangleVertexFloatBuffer openGLESImageProperties
# jouter OpenGLESGL10Image_1 OpenGLESGL10Image
# jsig OpenGLESGL10Image_1__clinit -> i64
fn OpenGLESGL10Image_1__clinit ()
    returning i64
    return 0:i64
# jsig OpenGLESGL10Image_1__initFields i64 -> i64
fn OpenGLESGL10Image_1__initFields (this)
    returning i64
    let this = (jI this)
    (OpenGLESGL10Image_1__uset_glUtil this (GLUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLESGL10Image_1__uset_displayInfoSingleton this (DisplayInfoSingleton__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLESGL10Image_1__uset_textureVertexFloatBuffer this (OpenGLESGL10Image_1__uget_textureVertexFloatBuffer this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLESGL10Image_1__uset_regionTextureRectangleFloatArray this (jr_newArray 8:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLESGL10Image_1__uset_regionTextureVertexFloatBuffer this (jm_asFloatBuffer_0 (jm_order_1__hU (ByteBuffer__s_allocateDirect_1__hI (ji ((ji (4:i64 * 4:i64)) * 2:i64))) (ByteOrder__s_nativeOrder_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLESGL10Image_1__uset_regionRectangleFloatArray this (do (let ja1 = (jr_newArray 12:i64)) (jr_aput ja1 0:i64 (jd 0.0:f64)) (jr_aput ja1 1:i64 (jd 0.0:f64)) (jr_aput ja1 2:i64 (jd 0.0:f64)) (jr_aput ja1 3:i64 (jd 0.0:f64)) (jr_aput ja1 4:i64 (jd 0.0:f64)) (jr_aput ja1 5:i64 (jd 0.0:f64)) (jr_aput ja1 6:i64 (jd 0.0:f64)) (jr_aput ja1 7:i64 (jd 0.0:f64)) (jr_aput ja1 8:i64 (jd 0.0:f64)) (jr_aput ja1 9:i64 (jd 0.0:f64)) (jr_aput ja1 10:i64 (jd 0.0:f64)) (jr_aput ja1 11:i64 (jd 0.0:f64)) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLESGL10Image_1__uset_regionRectangleVertexFloatBuffer this (jm_asFloatBuffer_0 (jm_order_1__hU (ByteBuffer__s_allocateDirect_1__hI (ji ((ji (4:i64 * 4:i64)) * 3:i64))) (ByteOrder__s_nativeOrder_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLESGL10Image_1__uset_openGLESImageProperties this (OpenGLESGL10Image_1__uget_openGLESImageProperties this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLESGL10Image_1__new_1 i64 -> i64
fn OpenGLESGL10Image_1__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_OpenGLESGL10Image_1) (deref jsize_OpenGLESGL10Image_1))
    (OpenGLESGL10Image_1__uset_jouter (deref this) p_jouter)
    (OpenGLESImageDraw__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLESGL10Image_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLESGL10Image_1__m_drawRegion_9__pOIDDDDIII__xGL10_int_float_float_float_float_int_int_int i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn OpenGLESGL10Image_1__m_drawRegion_9__pOIDDDDIII__xGL10_int_float_float_float_float_int_int_int (this p_gl p_viewHeight p_x_src p_y_src p_width p_height p_x p_y p_z)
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
    local l_imageWidth : i64 = (jm_getWidth_0 (OpenGLESGL10Image_1__uget_jouter this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_imageHeight : i64 = (jm_getHeight_0 (OpenGLESGL10Image_1__uget_jouter this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL10Image_1__uget_regionRectangleFloatArray this) 7:i64 (jd2f (jl2d (deref l_viewHeight))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL10Image_1__uget_regionRectangleFloatArray this) 1:i64 (ji ((jr_aget (OpenGLESGL10Image_1__uget_regionRectangleFloatArray this) 7:i64) - (deref l_height))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL10Image_1__uget_regionRectangleFloatArray this) 3:i64 (deref l_width))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL10Image_1__uget_regionRectangleFloatArray this) 4:i64 (jr_aget (OpenGLESGL10Image_1__uget_regionRectangleFloatArray this) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL10Image_1__uget_regionRectangleFloatArray this) 9:i64 (jr_aget (OpenGLESGL10Image_1__uget_regionRectangleFloatArray this) 3:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL10Image_1__uget_regionRectangleFloatArray this) 10:i64 (jr_aget (OpenGLESGL10Image_1__uget_regionRectangleFloatArray this) 7:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray this) 0:i64 (jidiv (deref l_x_src) (deref l_imageWidth)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray this) 1:i64 (jidiv (ji ((deref l_y_src) + (deref l_height))) (deref l_imageHeight)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray this) 2:i64 (jidiv (ji ((deref l_x_src) + (deref l_width))) (deref l_imageWidth)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray this) 3:i64 (jr_aget (OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray this) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray this) 4:i64 (jr_aget (OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray this) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray this) 5:i64 (jidiv (deref l_y_src) (deref l_imageHeight)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray this) 6:i64 (jr_aget (OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray this) 2:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray this) 7:i64 (jr_aget (OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray this) 5:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_u_center : i64 = (jd2f (jd ((jf (jladd (jr_aget (OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray this) 0:i64) (jr_aget (OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray this) 2:i64))) / (jf (jd 2.0:f64)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_v_center : i64 = (jd2f (jd ((jf (jladd (jr_aget (OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray this) 5:i64) (jr_aget (OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray this) 1:i64))) / (jf (jd 2.0:f64)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_rotateUVs_4__hUDDD (OpenGLESGL10Image_1__uget_glUtil this) (OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray this) (jd2f (jl2d (ji (0:i64 - (jgetf_angle (OpenGLESGL10Image_1__uget_openGLESImageProperties this)))))) (deref l_u_center) (deref l_v_center))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_glPushMatrix_0 (deref l_gl))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_imageProcessor : i64 = (OpenGLESGL10Image_1__uget_imageProcessor this)
    (jm_translate_4__hUODD (OpenGLESGL10Image_1__uget_openGLESImageTranslate this) (deref l_gl) (OpenGLESGL10Image_1__uget_jouter this) (jd2f (jl2d (deref l_x))) (jd2f (jl2d (ji (0:i64 - (deref l_y))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_scale_3__hUDD__xGL10_float_float (deref l_imageProcessor) (deref l_gl) (jgetf_scaleX (OpenGLESGL10Image_1__uget_openGLESImageProperties this)) (jgetf_scaleY (OpenGLESGL10Image_1__uget_openGLESImageProperties this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_colorMask_5__hUDDDD__xGL10_float_float_float_float (deref l_imageProcessor) (deref l_gl) (jgetf_redf (OpenGLESGL10Image_1__uget_openGLESImageProperties this)) (jgetf_greenf (OpenGLESGL10Image_1__uget_openGLESImageProperties this)) (jgetf_bluef (OpenGLESGL10Image_1__uget_openGLESImageProperties this)) (jgetf_alphaf (OpenGLESGL10Image_1__uget_openGLESImageProperties this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_translate2_2__hUO (OpenGLESGL10Image_1__uget_openGLESImageTranslate this) (deref l_gl) (OpenGLESGL10Image_1__uget_jouter this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_1__hU (OpenGLESGL10Image_1__uget_regionRectangleVertexFloatBuffer this) (OpenGLESGL10Image_1__uget_regionRectangleFloatArray this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_position_2__hUI (OpenGLESGL10Image_1__uget_glUtil this) (OpenGLESGL10Image_1__uget_regionRectangleVertexFloatBuffer this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_glVertexPointer_4__hIIIU (deref l_gl) 3:i64 (GL10__sget_GL_FLOAT) 0:i64 (OpenGLESGL10Image_1__uget_regionRectangleVertexFloatBuffer this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_glEnableClientState_1__hI (deref l_gl) (GL10__sget_GL_VERTEX_ARRAY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_glEnable_1__hI (deref l_gl) (GL10__sget_GL_TEXTURE_2D))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_glBindTexture_2__hII (deref l_gl) (GL10__sget_GL_TEXTURE_2D) (jgetf_textureID (OpenGLESGL10Image_1__uget_openGLESImageProperties this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_glEnableClientState_1__hI (deref l_gl) (GL10__sget_GL_TEXTURE_COORD_ARRAY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_1__hU (OpenGLESGL10Image_1__uget_regionTextureVertexFloatBuffer this) (OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_position_2__hUI (OpenGLESGL10Image_1__uget_glUtil this) (OpenGLESGL10Image_1__uget_regionTextureVertexFloatBuffer this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_glTexCoordPointer_4__hIIIU (deref l_gl) 2:i64 (GL10__sget_GL_FLOAT) 0:i64 (OpenGLESGL10Image_1__uget_regionTextureVertexFloatBuffer this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_glDrawArrays_3__hIII (deref l_gl) (GL10__sget_GL_TRIANGLE_STRIP) 0:i64 4:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_glDisableClientState_1__hI (deref l_gl) (GL10__sget_GL_VERTEX_ARRAY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_glDisableClientState_1__hI (deref l_gl) (GL10__sget_GL_TEXTURE_COORD_ARRAY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_glDisable_1__hI (deref l_gl) (GL10__sget_GL_TEXTURE_2D))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_glPopMatrix_0 (deref l_gl))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLESGL10Image_1__m_draw_4__pOIII__xGL10_int_int_int i64 i64 i64 i64 i64 -> i64
fn OpenGLESGL10Image_1__m_draw_4__pOIII__xGL10_int_int_int (this p_gl p_x p_y p_z)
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
    local l_width : i64 = (jm_getWidth_0 (OpenGLESGL10Image_1__uget_jouter this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_height : i64 = (jm_getHeight_0 (OpenGLESGL10Image_1__uget_jouter this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL10Image_1__uget_regionRectangleFloatArray this) 7:i64 (jd2f (jl2d (jm_getLastHeight_0 (OpenGLESGL10Image_1__uget_displayInfoSingleton this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL10Image_1__uget_regionRectangleFloatArray this) 1:i64 (ji ((jr_aget (OpenGLESGL10Image_1__uget_regionRectangleFloatArray this) 7:i64) - (deref l_height))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL10Image_1__uget_regionRectangleFloatArray this) 3:i64 (jd2f (jl2d (deref l_width))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL10Image_1__uget_regionRectangleFloatArray this) 4:i64 (jr_aget (OpenGLESGL10Image_1__uget_regionRectangleFloatArray this) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL10Image_1__uget_regionRectangleFloatArray this) 9:i64 (jr_aget (OpenGLESGL10Image_1__uget_regionRectangleFloatArray this) 3:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL10Image_1__uget_regionRectangleFloatArray this) 10:i64 (jr_aget (OpenGLESGL10Image_1__uget_regionRectangleFloatArray this) 7:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray this) 0:i64 (jd 0.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray this) 1:i64 (jd 1.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray this) 2:i64 (jd 1.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray this) 3:i64 (jd 1.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray this) 4:i64 (jd 0.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray this) 5:i64 (jd 0.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray this) 6:i64 (jd 1.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray this) 7:i64 (jd 0.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_glPushMatrix_0 (deref l_gl))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_translate_4__hUODD (OpenGLESGL10Image_1__uget_openGLESImageTranslate this) (deref l_gl) (OpenGLESGL10Image_1__uget_jouter this) (jd2f (jl2d (deref l_x))) (jd2f (jl2d (ji (0:i64 - (deref l_y))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_imageProcessor : i64 = (OpenGLESGL10Image_1__uget_imageProcessor this)
    (jm_scale_3__hUDD__xGL10_float_float (deref l_imageProcessor) (deref l_gl) (jgetf_scaleX (OpenGLESGL10Image_1__uget_openGLESImageProperties this)) (jgetf_scaleY (OpenGLESGL10Image_1__uget_openGLESImageProperties this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_colorMask_5__hUDDDD__xGL10_float_float_float_float (deref l_imageProcessor) (deref l_gl) (jgetf_redf (OpenGLESGL10Image_1__uget_openGLESImageProperties this)) (jgetf_greenf (OpenGLESGL10Image_1__uget_openGLESImageProperties this)) (jgetf_bluef (OpenGLESGL10Image_1__uget_openGLESImageProperties this)) (jgetf_alphaf (OpenGLESGL10Image_1__uget_openGLESImageProperties this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_translate2_2__hUO (OpenGLESGL10Image_1__uget_openGLESImageTranslate this) (deref l_gl) (OpenGLESGL10Image_1__uget_jouter this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_1__hU (OpenGLESGL10Image_1__uget_regionRectangleVertexFloatBuffer this) (OpenGLESGL10Image_1__uget_regionRectangleFloatArray this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_position_2__hUI (OpenGLESGL10Image_1__uget_glUtil this) (OpenGLESGL10Image_1__uget_regionRectangleVertexFloatBuffer this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_glVertexPointer_4__hIIIU (deref l_gl) 3:i64 (GL10__sget_GL_FLOAT) 0:i64 (OpenGLESGL10Image_1__uget_regionRectangleVertexFloatBuffer this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_glEnableClientState_1__hI (deref l_gl) (GL10__sget_GL_VERTEX_ARRAY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_glEnable_1__hI (deref l_gl) (GL10__sget_GL_TEXTURE_2D))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_glBindTexture_2__hII (deref l_gl) (GL10__sget_GL_TEXTURE_2D) (jgetf_textureID (OpenGLESGL10Image_1__uget_openGLESImageProperties this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_glEnableClientState_1__hI (deref l_gl) (GL10__sget_GL_TEXTURE_COORD_ARRAY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_rotateUVs_4__hUDDD (OpenGLESGL10Image_1__uget_glUtil this) (OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray this) (jd2f (jl2d (ji (0:i64 - (jgetf_angle (OpenGLESGL10Image_1__uget_openGLESImageProperties this)))))) (jd (bitcast 4602678819172646912:i64 f64)) (jd (bitcast 4602678819172646912:i64 f64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_position_2__hOI (OpenGLESGL10Image_1__uget_glUtil this) (OpenGLESGL10Image_1__uget_textureVertexFloatBuffer this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_1__hU (OpenGLESGL10Image_1__uget_textureVertexFloatBuffer this) (OpenGLESGL10Image_1__uget_regionTextureRectangleFloatArray this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_position_2__hOI (OpenGLESGL10Image_1__uget_glUtil this) (OpenGLESGL10Image_1__uget_textureVertexFloatBuffer this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_glTexCoordPointer_4__hIIIO (deref l_gl) 2:i64 (GL10__sget_GL_FLOAT) 0:i64 (OpenGLESGL10Image_1__uget_textureVertexFloatBuffer this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_glDrawArrays_3__hIII (deref l_gl) (GL10__sget_GL_TRIANGLE_STRIP) 0:i64 4:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_glDisableClientState_1__hI (deref l_gl) (GL10__sget_GL_VERTEX_ARRAY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_glDisableClientState_1__hI (deref l_gl) (GL10__sget_GL_TEXTURE_COORD_ARRAY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_glDisable_1__hI (deref l_gl) (GL10__sget_GL_TEXTURE_2D))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_glPopMatrix_0 (deref l_gl))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

