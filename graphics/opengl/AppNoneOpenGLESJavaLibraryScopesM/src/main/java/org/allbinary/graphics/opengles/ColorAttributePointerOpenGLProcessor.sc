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
# jclass ColorAttributePointerOpenGLProcessor extends ObjectThreedOpenGLProcessor
global ColorAttributePointerOpenGLProcessor__sinit = 0:i64
global ColorAttributePointerOpenGLProcessor__sv_instance = 0:i64
# jsig ColorAttributePointerOpenGLProcessor__sget_instance -> i64
fn ColorAttributePointerOpenGLProcessor__sget_instance ()
    returning i64
    (ColorAttributePointerOpenGLProcessor__clinit)
    return (deref ColorAttributePointerOpenGLProcessor__sv_instance)
# jsig ColorAttributePointerOpenGLProcessor__sset_instance i64 -> i64
fn ColorAttributePointerOpenGLProcessor__sset_instance (v)
    returning i64
    let v = (jI v)
    (ColorAttributePointerOpenGLProcessor__clinit)
    ColorAttributePointerOpenGLProcessor__sv_instance = v
    return v
# jsig ColorAttributePointerOpenGLProcessor__clinit -> i64
fn ColorAttributePointerOpenGLProcessor__clinit ()
    returning i64
    if ((deref ColorAttributePointerOpenGLProcessor__sinit) != 0:i64)
        return 0:i64
    ColorAttributePointerOpenGLProcessor__sinit = 1:i64
    (ObjectThreedOpenGLProcessor__clinit)
    ColorAttributePointerOpenGLProcessor__sv_instance = (ColorAttributePointerOpenGLProcessor__new_0)
    return 0:i64
# jsig ColorAttributePointerOpenGLProcessor__initFields i64 -> i64
fn ColorAttributePointerOpenGLProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ColorAttributePointerOpenGLProcessor__s_getInstance_0 -> i64
fn ColorAttributePointerOpenGLProcessor__s_getInstance_0 ()
    returning i64
    (ColorAttributePointerOpenGLProcessor__clinit)
    return (ColorAttributePointerOpenGLProcessor__sget_instance)
# jsig ColorAttributePointerOpenGLProcessor__init_0 i64 -> i64
fn ColorAttributePointerOpenGLProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (ObjectThreedOpenGLProcessor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ColorAttributePointerOpenGLProcessor__initFields this)
    return 0:i64
# jsig ColorAttributePointerOpenGLProcessor__new_0 -> i64
fn ColorAttributePointerOpenGLProcessor__new_0 ()
    returning i64
    (ColorAttributePointerOpenGLProcessor__clinit)
    local this : i64 = (jnew (deref jcid_ColorAttributePointerOpenGLProcessor) (deref jsize_ColorAttributePointerOpenGLProcessor))
    (ColorAttributePointerOpenGLProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ColorAttributePointerOpenGLProcessor__m_process_2__pOO__xGL10_Any i64 i64 i64 -> i64
fn ColorAttributePointerOpenGLProcessor__m_process_2__pOO__xGL10_Any (this p_gl p_anyType)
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

