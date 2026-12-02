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
# jpackage org.allbinary.image.opengles
# jclass OpenGLESImageProperties extends Object
# jfield OpenGLESImageProperties textureID scaleX scaleY scaleX2 scaleY2 angle redf greenf bluef alphaf
global OpenGLESImageProperties__sinit = 0:i64
# jsig OpenGLESImageProperties__clinit -> i64
fn OpenGLESImageProperties__clinit ()
    returning i64
    if ((deref OpenGLESImageProperties__sinit) != 0:i64)
        return 0:i64
    OpenGLESImageProperties__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig OpenGLESImageProperties__initFields i64 -> i64
fn OpenGLESImageProperties__initFields (this)
    returning i64
    let this = (jI this)
    (OpenGLESImageProperties__uset_textureID this -1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLESImageProperties__uset_scaleX this (jd 1.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLESImageProperties__uset_scaleY this (jd 1.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLESImageProperties__uset_scaleX2 this (jd 1.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLESImageProperties__uset_scaleY2 this (jd 1.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLESImageProperties__uset_redf this (jd 1.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLESImageProperties__uset_greenf this (jd 1.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLESImageProperties__uset_bluef this (jd 1.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLESImageProperties__uset_alphaf this (jd 1.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLESImageProperties__init_0 i64 -> i64
fn OpenGLESImageProperties__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OpenGLESImageProperties__initFields this)
# jsig OpenGLESImageProperties__new_0 -> i64
fn OpenGLESImageProperties__new_0 ()
    returning i64
    (OpenGLESImageProperties__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLESImageProperties) (deref jsize_OpenGLESImageProperties))
    (OpenGLESImageProperties__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

