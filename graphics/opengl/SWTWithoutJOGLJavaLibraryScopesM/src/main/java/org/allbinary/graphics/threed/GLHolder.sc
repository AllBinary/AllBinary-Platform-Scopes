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
# jpackage org.allbinary.graphics.threed
# jclass GLHolder extends Object
# jfield GLHolder isCreated
global GLHolder__sinit = 0:i64
# jsig GLHolder__clinit -> i64
fn GLHolder__clinit ()
    returning i64
    if ((deref GLHolder__sinit) != 0:i64)
        return 0:i64
    GLHolder__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig GLHolder__initFields i64 -> i64
fn GLHolder__initFields (this)
    returning i64
    let this = (jI this)
    (GLHolder__uset_isCreated this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GLHolder__init_0 i64 -> i64
fn GLHolder__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GLHolder__initFields this)
    return 0:i64
# jsig GLHolder__new_0 -> i64
fn GLHolder__new_0 ()
    returning i64
    (GLHolder__clinit)
    local this : i64 = (jnew (deref jcid_GLHolder) (deref jsize_GLHolder))
    (GLHolder__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GLHolder__m_runOnSurfaceCreated_1__pO__xAny i64 i64 -> i64
fn GLHolder__m_runOnSurfaceCreated_1__pO__xAny (this p_renderer)
    returning i64
    let this = (jI this)
    let p_renderer = (jI p_renderer)
    local l_renderer : i64 = p_renderer
    return 0:i64
# jsig GLHolder__m_runOnSurfaceChanged_3__pOII__xAny_int_int i64 i64 i64 i64 -> i64
fn GLHolder__m_runOnSurfaceChanged_3__pOII__xAny_int_int (this p_renderer p_width p_height)
    returning i64
    let this = (jI this)
    let p_renderer = (jI p_renderer)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_renderer : i64 = p_renderer
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    return 0:i64
# jsig GLHolder__m_run_1__pO__xAny i64 i64 -> i64
fn GLHolder__m_run_1__pO__xAny (this p_renderer)
    returning i64
    let this = (jI this)
    let p_renderer = (jI p_renderer)
    local l_renderer : i64 = p_renderer
    return 0:i64

