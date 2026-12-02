#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jpackage org.allbinary.graphics.opengles.shader
# jclass NullOpenGLTextureProcessor extends Object
global NullOpenGLTextureProcessor__sinit = 0:i64
global NullOpenGLTextureProcessor__sv_instance = 0:i64
# jsig NullOpenGLTextureProcessor__sget_instance -> i64
fn NullOpenGLTextureProcessor__sget_instance ()
    returning i64
    (NullOpenGLTextureProcessor__clinit)
    return (deref NullOpenGLTextureProcessor__sv_instance)
# jsig NullOpenGLTextureProcessor__sset_instance i64 -> i64
fn NullOpenGLTextureProcessor__sset_instance (v)
    returning i64
    let v = (jI v)
    (NullOpenGLTextureProcessor__clinit)
    NullOpenGLTextureProcessor__sv_instance = v
    return v
# jsig NullOpenGLTextureProcessor__clinit -> i64
fn NullOpenGLTextureProcessor__clinit ()
    returning i64
    if ((deref NullOpenGLTextureProcessor__sinit) != 0:i64)
        return 0:i64
    NullOpenGLTextureProcessor__sinit = 1:i64
    (Object__clinit)
    NullOpenGLTextureProcessor__sv_instance = (OpenGLObject3dProcessor__new_0)
    return 0:i64
# jsig NullOpenGLTextureProcessor__initFields i64 -> i64
fn NullOpenGLTextureProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullOpenGLTextureProcessor__init_0 i64 -> i64
fn NullOpenGLTextureProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullOpenGLTextureProcessor__initFields this)
# jsig NullOpenGLTextureProcessor__new_0 -> i64
fn NullOpenGLTextureProcessor__new_0 ()
    returning i64
    (NullOpenGLTextureProcessor__clinit)
    local this : i64 = (jnew (deref jcid_NullOpenGLTextureProcessor) (deref jsize_NullOpenGLTextureProcessor))
    (NullOpenGLTextureProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullOpenGLTextureProcessor__s_getInstance_0 -> i64
fn NullOpenGLTextureProcessor__s_getInstance_0 ()
    returning i64
    (NullOpenGLTextureProcessor__clinit)
    return (NullOpenGLTextureProcessor__sget_instance)

