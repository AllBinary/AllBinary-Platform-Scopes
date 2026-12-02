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
# jpackage org.allbinary.graphics
# jclass RendererStateFactory extends Object
# jfield RendererStateFactory loaded surfaceChanged
global RendererStateFactory__sinit = 0:i64
global RendererStateFactory__sv_instance = 0:i64
# jsig RendererStateFactory__sget_instance -> i64
fn RendererStateFactory__sget_instance ()
    returning i64
    (RendererStateFactory__clinit)
    return (deref RendererStateFactory__sv_instance)
# jsig RendererStateFactory__sset_instance i64 -> i64
fn RendererStateFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (RendererStateFactory__clinit)
    RendererStateFactory__sv_instance = v
    return v
# jsig RendererStateFactory__clinit -> i64
fn RendererStateFactory__clinit ()
    returning i64
    if ((deref RendererStateFactory__sinit) != 0:i64)
        return 0:i64
    RendererStateFactory__sinit = 1:i64
    (Object__clinit)
    RendererStateFactory__sv_instance = (RendererStateFactory__new_0)
    return 0:i64
# jsig RendererStateFactory__initFields i64 -> i64
fn RendererStateFactory__initFields (this)
    returning i64
    let this = (jI this)
    (RendererStateFactory__uset_loaded this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RendererStateFactory__uset_surfaceChanged this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RendererStateFactory__init_0 i64 -> i64
fn RendererStateFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (RendererStateFactory__initFields this)
# jsig RendererStateFactory__new_0 -> i64
fn RendererStateFactory__new_0 ()
    returning i64
    (RendererStateFactory__clinit)
    local this : i64 = (jnew (deref jcid_RendererStateFactory) (deref jsize_RendererStateFactory))
    (RendererStateFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RendererStateFactory__s_getInstance_0 -> i64
fn RendererStateFactory__s_getInstance_0 ()
    returning i64
    (RendererStateFactory__clinit)
    return (RendererStateFactory__sget_instance)
# jsig RendererStateFactory__m_setLoaded_1__pZ i64 i64 -> i64
fn RendererStateFactory__m_setLoaded_1__pZ (this p_loaded)
    returning i64
    let this = (jI this)
    let p_loaded = (jI p_loaded)
    local l_loaded : i64 = p_loaded
    (RendererStateFactory__uset_loaded this (deref l_loaded))
    return 0:i64
# jsig RendererStateFactory__m_isLoaded_0 i64 -> i64
fn RendererStateFactory__m_isLoaded_0 (this)
    returning i64
    let this = (jI this)
    return (RendererStateFactory__uget_loaded this)
# jsig RendererStateFactory__m_setSurfaceChanged_1__pZ i64 i64 -> i64
fn RendererStateFactory__m_setSurfaceChanged_1__pZ (this p_initialized)
    returning i64
    let this = (jI this)
    let p_initialized = (jI p_initialized)
    local l_initialized : i64 = p_initialized
    (RendererStateFactory__uset_surfaceChanged this (deref l_initialized))
    return 0:i64
# jsig RendererStateFactory__m_isSurfaceChanged_0 i64 -> i64
fn RendererStateFactory__m_isSurfaceChanged_0 (this)
    returning i64
    let this = (jI this)
    return (RendererStateFactory__uget_surfaceChanged this)

