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
# jclass OpenGLImageFactory extends Object
global OpenGLImageFactory__sinit = 0:i64
global OpenGLImageFactory__sv_NULL_OPENGL_IMAGE_FACTORY = 0:i64
# jsig OpenGLImageFactory__sget_NULL_OPENGL_IMAGE_FACTORY -> i64
fn OpenGLImageFactory__sget_NULL_OPENGL_IMAGE_FACTORY ()
    returning i64
    (OpenGLImageFactory__clinit)
    return (deref OpenGLImageFactory__sv_NULL_OPENGL_IMAGE_FACTORY)
# jsig OpenGLImageFactory__sset_NULL_OPENGL_IMAGE_FACTORY i64 -> i64
fn OpenGLImageFactory__sset_NULL_OPENGL_IMAGE_FACTORY (v)
    returning i64
    let v = (jI v)
    (OpenGLImageFactory__clinit)
    OpenGLImageFactory__sv_NULL_OPENGL_IMAGE_FACTORY = v
    return v
# jsig OpenGLImageFactory__clinit -> i64
fn OpenGLImageFactory__clinit ()
    returning i64
    if ((deref OpenGLImageFactory__sinit) != 0:i64)
        return 0:i64
    OpenGLImageFactory__sinit = 1:i64
    (Object__clinit)
    OpenGLImageFactory__sv_NULL_OPENGL_IMAGE_FACTORY = (OpenGLImageFactory__new_0)
    return 0:i64
# jsig OpenGLImageFactory__initFields i64 -> i64
fn OpenGLImageFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OpenGLImageFactory__init_0 i64 -> i64
fn OpenGLImageFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OpenGLImageFactory__initFields this)
# jsig OpenGLImageFactory__new_0 -> i64
fn OpenGLImageFactory__new_0 ()
    returning i64
    (OpenGLImageFactory__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLImageFactory) (deref jsize_OpenGLImageFactory))
    (OpenGLImageFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLImageFactory__m_getInstance_3__pOOO__xImage_PlatformBitmapBaseFactory_PlatformTextureBaseFactory i64 i64 i64 i64 -> i64
fn OpenGLImageFactory__m_getInstance_3__pOOO__xImage_PlatformBitmapBaseFactory_PlatformTextureBaseFactory (this p_image p_bitmapFactory p_textureFactory)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_bitmapFactory = (jI p_bitmapFactory)
    let p_textureFactory = (jI p_textureFactory)
    local l_image : i64 = p_image
    local l_bitmapFactory : i64 = p_bitmapFactory
    local l_textureFactory : i64 = p_textureFactory
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

