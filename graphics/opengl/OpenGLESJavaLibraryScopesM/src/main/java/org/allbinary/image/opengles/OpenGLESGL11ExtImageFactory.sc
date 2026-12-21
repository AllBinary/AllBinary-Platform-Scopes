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
# jclass OpenGLESGL11ExtImageFactory extends OpenGLImageFactory
global OpenGLESGL11ExtImageFactory__sinit = 0:i64
# jsig OpenGLESGL11ExtImageFactory__clinit -> i64
fn OpenGLESGL11ExtImageFactory__clinit ()
    returning i64
    if ((deref OpenGLESGL11ExtImageFactory__sinit) != 0:i64)
        return 0:i64
    OpenGLESGL11ExtImageFactory__sinit = 1:i64
    (OpenGLImageFactory__clinit)
    return 0:i64
# jsig OpenGLESGL11ExtImageFactory__initFields i64 -> i64
fn OpenGLESGL11ExtImageFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OpenGLESGL11ExtImageFactory__init_0 i64 -> i64
fn OpenGLESGL11ExtImageFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (OpenGLImageFactory__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OpenGLESGL11ExtImageFactory__initFields this)
# jsig OpenGLESGL11ExtImageFactory__new_0 -> i64
fn OpenGLESGL11ExtImageFactory__new_0 ()
    returning i64
    (OpenGLESGL11ExtImageFactory__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLESGL11ExtImageFactory) (deref jsize_OpenGLESGL11ExtImageFactory))
    (OpenGLESGL11ExtImageFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLESGL11ExtImageFactory__m_getInstance_3__pOOO__xImage_PlatformBitmapBaseFactory_PlatformTextureBaseFactory i64 i64 i64 i64 -> i64
fn OpenGLESGL11ExtImageFactory__m_getInstance_3__pOOO__xImage_PlatformBitmapBaseFactory_PlatformTextureBaseFactory (this p_image p_bitmapFactory p_textureFactory)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    let p_bitmapFactory = (jI p_bitmapFactory)
    let p_textureFactory = (jI p_textureFactory)
    local l_image : i64 = p_image
    local l_bitmapFactory : i64 = p_bitmapFactory
    local l_textureFactory : i64 = p_textureFactory
    return (OpenGLESGL11ExtImage__new_3 (deref l_image) (deref l_bitmapFactory) (deref l_textureFactory))

