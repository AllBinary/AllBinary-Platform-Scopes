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
# jclass OpenGLESGL11VBOImage extends OpenGLESImage
# jfield OpenGLESGL11VBOImage glUtil textureVertexFloatBuffer regionRectangleFloatArray regionRectangleVertexFloatBuffer regionTextureRectangleFloatArray regionTextureVertexFloatBuffer
global OpenGLESGL11VBOImage__sinit = 0:i64
# jsig OpenGLESGL11VBOImage__clinit -> i64
fn OpenGLESGL11VBOImage__clinit ()
    returning i64
    if ((deref OpenGLESGL11VBOImage__sinit) != 0:i64)
        return 0:i64
    OpenGLESGL11VBOImage__sinit = 1:i64
    (OpenGLESImage__clinit)
    return 0:i64
# jsig OpenGLESGL11VBOImage__initFields i64 -> i64
fn OpenGLESGL11VBOImage__initFields (this)
    returning i64
    let this = (jI this)
    (OpenGLESGL11VBOImage__uset_glUtil this (GLUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLESGL11VBOImage__uset_textureVertexFloatBuffer this (jm_asFloatBuffer_0 (jm_order_1__hU (ByteBuffer__s_allocateDirect_1__hI (ji ((ji (4:i64 * 4:i64)) * 2:i64))) (ByteOrder__s_nativeOrder_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLESGL11VBOImage__uset_regionRectangleFloatArray this (do (let ja1 = (jr_newArray 12:i64)) (jr_aput ja1 0:i64 (jd 0.0:f64)) (jr_aput ja1 1:i64 (jd 0.0:f64)) (jr_aput ja1 2:i64 (jd 0.0:f64)) (jr_aput ja1 3:i64 (jd 0.0:f64)) (jr_aput ja1 4:i64 (jd 0.0:f64)) (jr_aput ja1 5:i64 (jd 0.0:f64)) (jr_aput ja1 6:i64 (jd 0.0:f64)) (jr_aput ja1 7:i64 (jd 0.0:f64)) (jr_aput ja1 8:i64 (jd 0.0:f64)) (jr_aput ja1 9:i64 (jd 0.0:f64)) (jr_aput ja1 10:i64 (jd 0.0:f64)) (jr_aput ja1 11:i64 (jd 0.0:f64)) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLESGL11VBOImage__uset_regionRectangleVertexFloatBuffer this (jm_asFloatBuffer_0 (jm_order_1__hU (ByteBuffer__s_allocateDirect_1__hI (ji ((ji (4:i64 * 4:i64)) * 3:i64))) (ByteOrder__s_nativeOrder_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLESGL11VBOImage__uset_regionTextureRectangleFloatArray this (jr_newArray 8:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLESGL11VBOImage__uset_regionTextureVertexFloatBuffer this (jm_asFloatBuffer_0 (jm_order_1__hU (ByteBuffer__s_allocateDirect_1__hI (ji ((ji (4:i64 * 4:i64)) * 2:i64))) (ByteOrder__s_nativeOrder_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLESGL11VBOImage__init_3 i64 i64 i64 i64 -> i64
fn OpenGLESGL11VBOImage__init_3 (this p_image p_bitmapFactory p_textureFactory)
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
    (OpenGLESGL11VBOImage__initFields this)
    (jm_initVertices_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_1__hU (OpenGLESGL11VBOImage__uget_regionRectangleVertexFloatBuffer this) (FloatBuffer__s_wrap_1__hA (OpenGLESGL11VBOImage__uget_regionRectangleFloatArray this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_1__hU (OpenGLESGL11VBOImage__uget_regionTextureVertexFloatBuffer this) (FloatBuffer__s_wrap_1__hA (OpenGLESGL11VBOImage__uget_regionTextureRectangleFloatArray this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLESGL11VBOImage__new_3 i64 i64 i64 -> i64
fn OpenGLESGL11VBOImage__new_3 (p_image p_bitmapFactory p_textureFactory)
    returning i64
    let p_image = (jI p_image)
    let p_bitmapFactory = (jI p_bitmapFactory)
    let p_textureFactory = (jI p_textureFactory)
    (OpenGLESGL11VBOImage__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLESGL11VBOImage) (deref jsize_OpenGLESGL11VBOImage))
    (OpenGLESGL11VBOImage__init_3 (deref this) p_image p_bitmapFactory p_textureFactory)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLESGL11VBOImage__m_initVertices_0 i64 -> i64
fn OpenGLESGL11VBOImage__m_initVertices_0 (this)
    returning i64
    let this = (jI this)
    (jm_put_1__hD (OpenGLESGL11VBOImage__uget_textureVertexFloatBuffer this) (jd 0.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_1__hD (OpenGLESGL11VBOImage__uget_textureVertexFloatBuffer this) (jd 1.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_1__hD (OpenGLESGL11VBOImage__uget_textureVertexFloatBuffer this) (jd 1.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_1__hD (OpenGLESGL11VBOImage__uget_textureVertexFloatBuffer this) (jd 1.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_1__hD (OpenGLESGL11VBOImage__uget_textureVertexFloatBuffer this) (jd 0.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_1__hD (OpenGLESGL11VBOImage__uget_textureVertexFloatBuffer this) (jd 0.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_1__hD (OpenGLESGL11VBOImage__uget_textureVertexFloatBuffer this) (jd 1.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_1__hD (OpenGLESGL11VBOImage__uget_textureVertexFloatBuffer this) (jd 0.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_rewind_0 (OpenGLESGL11VBOImage__uget_textureVertexFloatBuffer this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLESGL11VBOImage__m_set_1__pO__xGL i64 i64 -> i64
fn OpenGLESGL11VBOImage__m_set_1__pO__xGL (this p_gl)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    local l_gl : i64 = p_gl
    local l_gl10 : i64 = (deref l_gl)
    if (jt (OpenGLESImage__m_initTexture_1__hO__xGL10 this (deref l_gl10)))
        (jm_load_6__hOIIOIZ (OpenGLESGL11VBOImage__uget_textureFactory this) (deref l_gl10) (GL10__sget_GL_TEXTURE_2D) 0:i64 this 0:i64 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_glDisable_1__hI (deref l_gl10) (GL10__sget_GL_TEXTURE_2D))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_logError_2__hOO (OpenGLLogUtil__s_getInstance_0) (deref l_gl10) this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig OpenGLESGL11VBOImage__m_drawRegion_9__pOIDDDDIII__xGL10_int_float_float_float_float_int_int_int i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn OpenGLESGL11VBOImage__m_drawRegion_9__pOIDDDDIII__xGL10_int_float_float_float_float_int_int_int (this p_gl p_viewHeight p_x_src p_y_src p_width p_height p_x p_y p_z)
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
    (jr_aset (OpenGLESGL11VBOImage__uget_regionRectangleFloatArray this) 0:i64 (jd2f (jl2d (deref l_x))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL11VBOImage__uget_regionRectangleFloatArray this) 7:i64 (jd2f (jl2d (ji ((deref l_viewHeight) - (deref l_y))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL11VBOImage__uget_regionRectangleFloatArray this) 1:i64 (jd2f (jd ((jf (jr_aget (OpenGLESGL11VBOImage__uget_regionRectangleFloatArray this) 7:i64)) - (jf (deref l_height))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL11VBOImage__uget_regionRectangleFloatArray this) 3:i64 (jd2f (jd ((jf (jd2f (jl2d (deref l_x)))) + (jf (deref l_width))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL11VBOImage__uget_regionRectangleFloatArray this) 4:i64 (jr_aget (OpenGLESGL11VBOImage__uget_regionRectangleFloatArray this) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL11VBOImage__uget_regionRectangleFloatArray this) 6:i64 (jd2f (jl2d (deref l_x))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL11VBOImage__uget_regionRectangleFloatArray this) 9:i64 (jr_aget (OpenGLESGL11VBOImage__uget_regionRectangleFloatArray this) 3:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL11VBOImage__uget_regionRectangleFloatArray this) 10:i64 (jr_aget (OpenGLESGL11VBOImage__uget_regionRectangleFloatArray this) 7:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL11VBOImage__uget_regionTextureRectangleFloatArray this) 0:i64 (jd2f (jd ((jf (deref l_x_src)) / (jf (jd2f (jl2d (jm_getWidth_0 this))))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL11VBOImage__uget_regionTextureRectangleFloatArray this) 1:i64 (jd2f (jd ((jf (jd2f (jd ((jf (deref l_y_src)) + (jf (deref l_height)))))) / (jf (jd2f (jl2d (jm_getHeight_0 this))))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL11VBOImage__uget_regionTextureRectangleFloatArray this) 2:i64 (jd2f (jd ((jf (jd2f (jd ((jf (deref l_x_src)) + (jf (deref l_width)))))) / (jf (jd2f (jl2d (jm_getWidth_0 this))))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL11VBOImage__uget_regionTextureRectangleFloatArray this) 3:i64 (jr_aget (OpenGLESGL11VBOImage__uget_regionTextureRectangleFloatArray this) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL11VBOImage__uget_regionTextureRectangleFloatArray this) 4:i64 (jr_aget (OpenGLESGL11VBOImage__uget_regionTextureRectangleFloatArray this) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL11VBOImage__uget_regionTextureRectangleFloatArray this) 5:i64 (jd2f (jd ((jf (deref l_y_src)) / (jf (jd2f (jl2d (jm_getHeight_0 this))))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL11VBOImage__uget_regionTextureRectangleFloatArray this) 6:i64 (jr_aget (OpenGLESGL11VBOImage__uget_regionTextureRectangleFloatArray this) 2:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL11VBOImage__uget_regionTextureRectangleFloatArray this) 7:i64 (jr_aget (OpenGLESGL11VBOImage__uget_regionTextureRectangleFloatArray this) 5:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_position_2__hOI (OpenGLESGL11VBOImage__uget_glUtil this) (OpenGLESGL11VBOImage__uget_regionRectangleVertexFloatBuffer this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_glVertexPointer_4__hIIIO (deref l_gl) 3:i64 (GL10__sget_GL_FLOAT) 0:i64 (OpenGLESGL11VBOImage__uget_regionRectangleVertexFloatBuffer this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_glEnableClientState_1__hI (deref l_gl) (GL10__sget_GL_VERTEX_ARRAY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_glEnable_1__hI (deref l_gl) (GL10__sget_GL_TEXTURE_2D))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_glBindTexture_2__hII (deref l_gl) (GL10__sget_GL_TEXTURE_2D) (jgetf_textureID (OpenGLESGL11VBOImage__uget_openGLESImageProperties this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_glEnableClientState_1__hI (deref l_gl) (GL10__sget_GL_TEXTURE_COORD_ARRAY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_position_2__hOI (OpenGLESGL11VBOImage__uget_glUtil this) (OpenGLESGL11VBOImage__uget_regionTextureVertexFloatBuffer this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_glTexCoordPointer_4__hIIIO (deref l_gl) 2:i64 (GL10__sget_GL_FLOAT) 0:i64 (OpenGLESGL11VBOImage__uget_regionTextureVertexFloatBuffer this))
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
    return 0:i64
# jsig OpenGLESGL11VBOImage__m_draw_4__pOIII__xGL10_int_int_int i64 i64 i64 i64 i64 -> i64
fn OpenGLESGL11VBOImage__m_draw_4__pOIII__xGL10_int_int_int (this p_gl p_x p_y p_z)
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
    (jr_aset (OpenGLESGL11VBOImage__uget_regionRectangleFloatArray this) 0:i64 (jd2f (jl2d (deref l_x))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL11VBOImage__uget_regionRectangleFloatArray this) 7:i64 (jd2f (jl2d (ji ((jm_getLastHeight_0 (DisplayInfoSingleton__s_getInstance_0)) - (deref l_y))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL11VBOImage__uget_regionRectangleFloatArray this) 1:i64 (jd2f (jd ((jf (jr_aget (OpenGLESGL11VBOImage__uget_regionRectangleFloatArray this) 7:i64)) - (jf (jd2f (jl2d (jm_getHeight_0 this))))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL11VBOImage__uget_regionRectangleFloatArray this) 3:i64 (jd2f (jl2d (ji ((deref l_x) + (jm_getWidth_0 this))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL11VBOImage__uget_regionRectangleFloatArray this) 4:i64 (jr_aget (OpenGLESGL11VBOImage__uget_regionRectangleFloatArray this) 1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL11VBOImage__uget_regionRectangleFloatArray this) 6:i64 (jd2f (jl2d (deref l_x))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL11VBOImage__uget_regionRectangleFloatArray this) 9:i64 (jr_aget (OpenGLESGL11VBOImage__uget_regionRectangleFloatArray this) 3:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (OpenGLESGL11VBOImage__uget_regionRectangleFloatArray this) 10:i64 (jr_aget (OpenGLESGL11VBOImage__uget_regionRectangleFloatArray this) 7:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_position_2__hOI (OpenGLESGL11VBOImage__uget_glUtil this) (OpenGLESGL11VBOImage__uget_regionRectangleVertexFloatBuffer this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_glVertexPointer_4__hIIIO (deref l_gl) 3:i64 (GL10__sget_GL_FLOAT) 0:i64 (OpenGLESGL11VBOImage__uget_regionRectangleVertexFloatBuffer this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_glEnableClientState_1__hI (deref l_gl) (GL10__sget_GL_VERTEX_ARRAY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_glEnable_1__hI (deref l_gl) (GL10__sget_GL_TEXTURE_2D))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_glBindTexture_2__hII (deref l_gl) (GL10__sget_GL_TEXTURE_2D) (jgetf_textureID (OpenGLESGL11VBOImage__uget_openGLESImageProperties this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_glEnableClientState_1__hI (deref l_gl) (GL10__sget_GL_TEXTURE_COORD_ARRAY))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_position_2__hOI (OpenGLESGL11VBOImage__uget_glUtil this) (OpenGLESGL11VBOImage__uget_textureVertexFloatBuffer this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_glTexCoordPointer_4__hIIIO (deref l_gl) 2:i64 (GL10__sget_GL_FLOAT) 0:i64 (OpenGLESGL11VBOImage__uget_textureVertexFloatBuffer this))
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
    return 0:i64

