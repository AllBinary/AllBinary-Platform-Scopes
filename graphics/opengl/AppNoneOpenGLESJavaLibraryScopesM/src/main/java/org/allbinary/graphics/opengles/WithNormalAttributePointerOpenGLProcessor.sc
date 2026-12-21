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
# jclass WithNormalAttributePointerOpenGLProcessor extends ObjectThreedOpenGLProcessor
global WithNormalAttributePointerOpenGLProcessor__sinit = 0:i64
global WithNormalAttributePointerOpenGLProcessor__sv_instance = 0:i64
# jsig WithNormalAttributePointerOpenGLProcessor__sget_instance -> i64
fn WithNormalAttributePointerOpenGLProcessor__sget_instance ()
    returning i64
    (WithNormalAttributePointerOpenGLProcessor__clinit)
    return (deref WithNormalAttributePointerOpenGLProcessor__sv_instance)
# jsig WithNormalAttributePointerOpenGLProcessor__sset_instance i64 -> i64
fn WithNormalAttributePointerOpenGLProcessor__sset_instance (v)
    returning i64
    let v = (jI v)
    (WithNormalAttributePointerOpenGLProcessor__clinit)
    WithNormalAttributePointerOpenGLProcessor__sv_instance = v
    return v
# jsig WithNormalAttributePointerOpenGLProcessor__clinit -> i64
fn WithNormalAttributePointerOpenGLProcessor__clinit ()
    returning i64
    if ((deref WithNormalAttributePointerOpenGLProcessor__sinit) != 0:i64)
        return 0:i64
    WithNormalAttributePointerOpenGLProcessor__sinit = 1:i64
    (ObjectThreedOpenGLProcessor__clinit)
    WithNormalAttributePointerOpenGLProcessor__sv_instance = (WithNormalAttributePointerOpenGLProcessor__new_0)
    return 0:i64
# jsig WithNormalAttributePointerOpenGLProcessor__initFields i64 -> i64
fn WithNormalAttributePointerOpenGLProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig WithNormalAttributePointerOpenGLProcessor__s_getInstance_0 -> i64
fn WithNormalAttributePointerOpenGLProcessor__s_getInstance_0 ()
    returning i64
    (WithNormalAttributePointerOpenGLProcessor__clinit)
    return (WithNormalAttributePointerOpenGLProcessor__sget_instance)
# jsig WithNormalAttributePointerOpenGLProcessor__init_0 i64 -> i64
fn WithNormalAttributePointerOpenGLProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (ObjectThreedOpenGLProcessor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (WithNormalAttributePointerOpenGLProcessor__initFields this)
    return 0:i64
# jsig WithNormalAttributePointerOpenGLProcessor__new_0 -> i64
fn WithNormalAttributePointerOpenGLProcessor__new_0 ()
    returning i64
    (WithNormalAttributePointerOpenGLProcessor__clinit)
    local this : i64 = (jnew (deref jcid_WithNormalAttributePointerOpenGLProcessor) (deref jsize_WithNormalAttributePointerOpenGLProcessor))
    (WithNormalAttributePointerOpenGLProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig WithNormalAttributePointerOpenGLProcessor__m_process_2__pOO__xGL10_Any i64 i64 i64 -> i64
fn WithNormalAttributePointerOpenGLProcessor__m_process_2__pOO__xGL10_Any (this p_gl p_aObject3d)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_aObject3d = (jI p_aObject3d)
    local l_gl : i64 = p_gl
    local l_aObject3d : i64 = p_aObject3d
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

