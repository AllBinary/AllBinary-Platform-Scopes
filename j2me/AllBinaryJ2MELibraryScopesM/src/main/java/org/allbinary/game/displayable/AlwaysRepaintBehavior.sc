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
# jpackage org.allbinary.game.displayable
# jclass AlwaysRepaintBehavior extends RepaintBehavior
# jfield AlwaysRepaintBehavior NAME
global AlwaysRepaintBehavior__sinit = 0:i64
global AlwaysRepaintBehavior__sv_instanceC = 0:i64
# jsig AlwaysRepaintBehavior__sget_instanceC -> i64
fn AlwaysRepaintBehavior__sget_instanceC ()
    returning i64
    (AlwaysRepaintBehavior__clinit)
    return (deref AlwaysRepaintBehavior__sv_instanceC)
# jsig AlwaysRepaintBehavior__sset_instanceC i64 -> i64
fn AlwaysRepaintBehavior__sset_instanceC (v)
    returning i64
    let v = (jI v)
    (AlwaysRepaintBehavior__clinit)
    AlwaysRepaintBehavior__sv_instanceC = v
    return v
# jsig AlwaysRepaintBehavior__clinit -> i64
fn AlwaysRepaintBehavior__clinit ()
    returning i64
    if ((deref AlwaysRepaintBehavior__sinit) != 0:i64)
        return 0:i64
    AlwaysRepaintBehavior__sinit = 1:i64
    (RepaintBehavior__clinit)
    AlwaysRepaintBehavior__sv_instanceC = (AlwaysRepaintBehavior__new_0)
    return 0:i64
# jsig AlwaysRepaintBehavior__initFields i64 -> i64
fn AlwaysRepaintBehavior__initFields (this)
    returning i64
    let this = (jI this)
    (AlwaysRepaintBehavior__uset_NAME this (jr_str "AlwaysRepaintBehavior"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AlwaysRepaintBehavior__init_0 i64 -> i64
fn AlwaysRepaintBehavior__init_0 (this)
    returning i64
    let this = (jI this)
    (RepaintBehavior__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AlwaysRepaintBehavior__initFields this)
# jsig AlwaysRepaintBehavior__new_0 -> i64
fn AlwaysRepaintBehavior__new_0 ()
    returning i64
    (AlwaysRepaintBehavior__clinit)
    local this : i64 = (jnew (deref jcid_AlwaysRepaintBehavior) (deref jsize_AlwaysRepaintBehavior))
    (AlwaysRepaintBehavior__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AlwaysRepaintBehavior__s_getInstance_0 -> i64
fn AlwaysRepaintBehavior__s_getInstance_0 ()
    returning i64
    (AlwaysRepaintBehavior__clinit)
    return (AlwaysRepaintBehavior__sget_instanceC)
# jsig AlwaysRepaintBehavior__m_repaint_1__pO__xCanvas i64 i64 -> i64
fn AlwaysRepaintBehavior__m_repaint_1__pO__xCanvas (this p_canvas)
    returning i64
    let this = (jI this)
    let p_canvas = (jI p_canvas)
    local l_canvas : i64 = p_canvas
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_openGLFeatureFactory : i64 = (OpenGLFeatureFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isFeature_1__hU (deref l_features) (jgetf_OPENGL (deref l_openGLFeatureFactory))))
        (jm_process_0 (DisplayInfoSingleton__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        local l_thread : i64 = (Thread__new_2 (RepaintRunnable__new_1 (deref l_canvas)) (AlwaysRepaintBehavior__uget_NAME this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_start_0 (deref l_thread))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig AlwaysRepaintBehavior__m_onChangeRepaint_1__pO__xCanvas i64 i64 -> i64
fn AlwaysRepaintBehavior__m_onChangeRepaint_1__pO__xCanvas (this p_canvas)
    returning i64
    let this = (jI this)
    let p_canvas = (jI p_canvas)
    local l_canvas : i64 = p_canvas
    return 0:i64

