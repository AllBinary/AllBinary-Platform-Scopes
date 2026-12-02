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
# jpackage org.allbinary.device
# jclass OpenGLESGraphicsFactory extends Object
global OpenGLESGraphicsFactory__sinit = 0:i64
# jsig OpenGLESGraphicsFactory__clinit -> i64
fn OpenGLESGraphicsFactory__clinit ()
    returning i64
    if ((deref OpenGLESGraphicsFactory__sinit) != 0:i64)
        return 0:i64
    OpenGLESGraphicsFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig OpenGLESGraphicsFactory__initFields i64 -> i64
fn OpenGLESGraphicsFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OpenGLESGraphicsFactory__init_0 i64 -> i64
fn OpenGLESGraphicsFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OpenGLESGraphicsFactory__initFields this)
# jsig OpenGLESGraphicsFactory__new_0 -> i64
fn OpenGLESGraphicsFactory__new_0 ()
    returning i64
    (OpenGLESGraphicsFactory__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLESGraphicsFactory) (deref jsize_OpenGLESGraphicsFactory))
    (OpenGLESGraphicsFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLESGraphicsFactory__m_getOpenGLESGraphicsInstance_0 i64 -> i64
fn OpenGLESGraphicsFactory__m_getOpenGLESGraphicsInstance_0 (this)
    returning i64
    let this = (jI this)
    return (OpenGLESNullGraphicsFactory__s_getInstance_0)

