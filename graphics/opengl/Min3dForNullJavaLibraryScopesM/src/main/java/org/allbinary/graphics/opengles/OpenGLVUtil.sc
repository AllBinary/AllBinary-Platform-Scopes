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
# jpackage org.allbinary.graphics.opengles
# jclass OpenGLVUtil extends OpenGLVUtilBase
global OpenGLVUtil__sinit = 0:i64
global OpenGLVUtil__sv_instance = 0:i64
# jsig OpenGLVUtil__sget_instance -> i64
fn OpenGLVUtil__sget_instance ()
    returning i64
    (OpenGLVUtil__clinit)
    return (deref OpenGLVUtil__sv_instance)
# jsig OpenGLVUtil__sset_instance i64 -> i64
fn OpenGLVUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (OpenGLVUtil__clinit)
    OpenGLVUtil__sv_instance = v
    return v
# jsig OpenGLVUtil__clinit -> i64
fn OpenGLVUtil__clinit ()
    returning i64
    if ((deref OpenGLVUtil__sinit) != 0:i64)
        return 0:i64
    OpenGLVUtil__sinit = 1:i64
    (OpenGLVUtilBase__clinit)
    OpenGLVUtil__sv_instance = (OpenGLVUtil__new_0)
    return 0:i64
# jsig OpenGLVUtil__initFields i64 -> i64
fn OpenGLVUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OpenGLVUtil__init_0 i64 -> i64
fn OpenGLVUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (OpenGLVUtilBase__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OpenGLVUtil__initFields this)
# jsig OpenGLVUtil__new_0 -> i64
fn OpenGLVUtil__new_0 ()
    returning i64
    (OpenGLVUtil__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLVUtil) (deref jsize_OpenGLVUtil))
    (OpenGLVUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLVUtil__s_getInstance_0 -> i64
fn OpenGLVUtil__s_getInstance_0 ()
    returning i64
    (OpenGLVUtil__clinit)
    return (OpenGLVUtil__sget_instance)

