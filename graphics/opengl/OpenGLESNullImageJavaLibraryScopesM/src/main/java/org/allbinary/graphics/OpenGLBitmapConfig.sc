#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2026 AllBinary 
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
# jpackage org.allbinary.graphics
# jclass OpenGLBitmapConfig extends Object
# jfield OpenGLBitmapConfig bitmapConfig
global OpenGLBitmapConfig__sinit = 0:i64
# jsig OpenGLBitmapConfig__clinit -> i64
fn OpenGLBitmapConfig__clinit ()
    returning i64
    if ((deref OpenGLBitmapConfig__sinit) != 0:i64)
        return 0:i64
    OpenGLBitmapConfig__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig OpenGLBitmapConfig__initFields i64 -> i64
fn OpenGLBitmapConfig__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OpenGLBitmapConfig__init_1 i64 i64 -> i64
fn OpenGLBitmapConfig__init_1 (this p_bitmapConfig)
    returning i64
    let this = (jI this)
    let p_bitmapConfig = (jI p_bitmapConfig)
    local l_bitmapConfig : i64 = p_bitmapConfig
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLBitmapConfig__initFields this)
    (OpenGLBitmapConfig__uset_bitmapConfig this (deref l_bitmapConfig))
    return 0:i64
# jsig OpenGLBitmapConfig__new_1 i64 -> i64
fn OpenGLBitmapConfig__new_1 (p_bitmapConfig)
    returning i64
    let p_bitmapConfig = (jI p_bitmapConfig)
    (OpenGLBitmapConfig__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLBitmapConfig) (deref jsize_OpenGLBitmapConfig))
    (OpenGLBitmapConfig__init_1 (deref this) p_bitmapConfig)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

