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
# jpackage org.allbinary.graphics.opengles.renderer
# jclass RendererStrings extends Object
# jfield RendererStrings ON_SURFACE_CREATED ON_SURFACE_CHANGED ON_DRAW_FRAME ON_DRAW_FRAME_THREED ON_DRAW_FRAME_2D
global RendererStrings__sinit = 0:i64
global RendererStrings__sv_instance = 0:i64
# jsig RendererStrings__sget_instance -> i64
fn RendererStrings__sget_instance ()
    returning i64
    (RendererStrings__clinit)
    return (deref RendererStrings__sv_instance)
# jsig RendererStrings__sset_instance i64 -> i64
fn RendererStrings__sset_instance (v)
    returning i64
    let v = (jI v)
    (RendererStrings__clinit)
    RendererStrings__sv_instance = v
    return v
# jsig RendererStrings__clinit -> i64
fn RendererStrings__clinit ()
    returning i64
    if ((deref RendererStrings__sinit) != 0:i64)
        return 0:i64
    RendererStrings__sinit = 1:i64
    (Object__clinit)
    RendererStrings__sv_instance = (RendererStrings__new_0)
    return 0:i64
# jsig RendererStrings__initFields i64 -> i64
fn RendererStrings__initFields (this)
    returning i64
    let this = (jI this)
    (RendererStrings__uset_ON_SURFACE_CREATED this (jr_str "onSurfaceCreated"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RendererStrings__uset_ON_SURFACE_CHANGED this (jr_str "onSurfaceChanged"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RendererStrings__uset_ON_DRAW_FRAME this (jr_str "onDrawFrame"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RendererStrings__uset_ON_DRAW_FRAME_THREED this (jr_str "onDrawFrameThreed"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RendererStrings__uset_ON_DRAW_FRAME_2D this (jr_str "onDrawFrame2d"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RendererStrings__init_0 i64 -> i64
fn RendererStrings__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (RendererStrings__initFields this)
# jsig RendererStrings__new_0 -> i64
fn RendererStrings__new_0 ()
    returning i64
    (RendererStrings__clinit)
    local this : i64 = (jnew (deref jcid_RendererStrings) (deref jsize_RendererStrings))
    (RendererStrings__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RendererStrings__s_getInstance_0 -> i64
fn RendererStrings__s_getInstance_0 ()
    returning i64
    (RendererStrings__clinit)
    return (RendererStrings__sget_instance)

