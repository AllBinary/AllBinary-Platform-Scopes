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
# jclass OrthogonalLightingOpenGLProcessorFactory extends Object
# jfield OrthogonalLightingOpenGLProcessorFactory sceneLightingOrthogonalModeOpenGLProcessor sceneLightsOrthogonalModeOpenGLProcessor
global OrthogonalLightingOpenGLProcessorFactory__sinit = 0:i64
global OrthogonalLightingOpenGLProcessorFactory__sv_instance = 0:i64
# jsig OrthogonalLightingOpenGLProcessorFactory__sget_instance -> i64
fn OrthogonalLightingOpenGLProcessorFactory__sget_instance ()
    returning i64
    (OrthogonalLightingOpenGLProcessorFactory__clinit)
    return (deref OrthogonalLightingOpenGLProcessorFactory__sv_instance)
# jsig OrthogonalLightingOpenGLProcessorFactory__sset_instance i64 -> i64
fn OrthogonalLightingOpenGLProcessorFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (OrthogonalLightingOpenGLProcessorFactory__clinit)
    OrthogonalLightingOpenGLProcessorFactory__sv_instance = v
    return v
# jsig OrthogonalLightingOpenGLProcessorFactory__clinit -> i64
fn OrthogonalLightingOpenGLProcessorFactory__clinit ()
    returning i64
    if ((deref OrthogonalLightingOpenGLProcessorFactory__sinit) != 0:i64)
        return 0:i64
    OrthogonalLightingOpenGLProcessorFactory__sinit = 1:i64
    (Object__clinit)
    OrthogonalLightingOpenGLProcessorFactory__sv_instance = (OrthogonalLightingOpenGLProcessorFactory__new_0)
    return 0:i64
# jsig OrthogonalLightingOpenGLProcessorFactory__initFields i64 -> i64
fn OrthogonalLightingOpenGLProcessorFactory__initFields (this)
    returning i64
    let this = (jI this)
    (OrthogonalLightingOpenGLProcessorFactory__uset_sceneLightingOrthogonalModeOpenGLProcessor this (NullOpenGLProcessorFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OrthogonalLightingOpenGLProcessorFactory__uset_sceneLightsOrthogonalModeOpenGLProcessor this (NullOpenGLProcessorFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OrthogonalLightingOpenGLProcessorFactory__init_0 i64 -> i64
fn OrthogonalLightingOpenGLProcessorFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OrthogonalLightingOpenGLProcessorFactory__initFields this)
# jsig OrthogonalLightingOpenGLProcessorFactory__new_0 -> i64
fn OrthogonalLightingOpenGLProcessorFactory__new_0 ()
    returning i64
    (OrthogonalLightingOpenGLProcessorFactory__clinit)
    local this : i64 = (jnew (deref jcid_OrthogonalLightingOpenGLProcessorFactory) (deref jsize_OrthogonalLightingOpenGLProcessorFactory))
    (OrthogonalLightingOpenGLProcessorFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OrthogonalLightingOpenGLProcessorFactory__s_getInstance_0 -> i64
fn OrthogonalLightingOpenGLProcessorFactory__s_getInstance_0 ()
    returning i64
    (OrthogonalLightingOpenGLProcessorFactory__clinit)
    return (OrthogonalLightingOpenGLProcessorFactory__sget_instance)

