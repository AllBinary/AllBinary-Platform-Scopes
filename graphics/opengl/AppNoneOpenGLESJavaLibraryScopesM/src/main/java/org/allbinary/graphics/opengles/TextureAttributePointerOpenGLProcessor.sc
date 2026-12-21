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
# jclass TextureAttributePointerOpenGLProcessor extends ObjectThreedOpenGLProcessor
global TextureAttributePointerOpenGLProcessor__sinit = 0:i64
global TextureAttributePointerOpenGLProcessor__sv_instance = 0:i64
# jsig TextureAttributePointerOpenGLProcessor__sget_instance -> i64
fn TextureAttributePointerOpenGLProcessor__sget_instance ()
    returning i64
    (TextureAttributePointerOpenGLProcessor__clinit)
    return (deref TextureAttributePointerOpenGLProcessor__sv_instance)
# jsig TextureAttributePointerOpenGLProcessor__sset_instance i64 -> i64
fn TextureAttributePointerOpenGLProcessor__sset_instance (v)
    returning i64
    let v = (jI v)
    (TextureAttributePointerOpenGLProcessor__clinit)
    TextureAttributePointerOpenGLProcessor__sv_instance = v
    return v
# jsig TextureAttributePointerOpenGLProcessor__clinit -> i64
fn TextureAttributePointerOpenGLProcessor__clinit ()
    returning i64
    if ((deref TextureAttributePointerOpenGLProcessor__sinit) != 0:i64)
        return 0:i64
    TextureAttributePointerOpenGLProcessor__sinit = 1:i64
    (ObjectThreedOpenGLProcessor__clinit)
    TextureAttributePointerOpenGLProcessor__sv_instance = (TextureAttributePointerOpenGLProcessor__new_0)
    return 0:i64
# jsig TextureAttributePointerOpenGLProcessor__initFields i64 -> i64
fn TextureAttributePointerOpenGLProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TextureAttributePointerOpenGLProcessor__s_getInstance_0 -> i64
fn TextureAttributePointerOpenGLProcessor__s_getInstance_0 ()
    returning i64
    (TextureAttributePointerOpenGLProcessor__clinit)
    return (TextureAttributePointerOpenGLProcessor__sget_instance)
# jsig TextureAttributePointerOpenGLProcessor__init_0 i64 -> i64
fn TextureAttributePointerOpenGLProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (ObjectThreedOpenGLProcessor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TextureAttributePointerOpenGLProcessor__initFields this)
    return 0:i64
# jsig TextureAttributePointerOpenGLProcessor__new_0 -> i64
fn TextureAttributePointerOpenGLProcessor__new_0 ()
    returning i64
    (TextureAttributePointerOpenGLProcessor__clinit)
    local this : i64 = (jnew (deref jcid_TextureAttributePointerOpenGLProcessor) (deref jsize_TextureAttributePointerOpenGLProcessor))
    (TextureAttributePointerOpenGLProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TextureAttributePointerOpenGLProcessor__m_process_2__pOO__xGL10_Any i64 i64 i64 -> i64
fn TextureAttributePointerOpenGLProcessor__m_process_2__pOO__xGL10_Any (this p_gl p_anyType)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_anyType = (jI p_anyType)
    local l_gl : i64 = p_gl
    local l_anyType : i64 = p_anyType
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

