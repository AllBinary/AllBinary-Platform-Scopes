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
# jclass RepaintBehavior extends Object
# jfield RepaintBehavior logUtil NAME
global RepaintBehavior__sinit = 0:i64
global RepaintBehavior__sv_instance = 0:i64
# jsig RepaintBehavior__sget_instance -> i64
fn RepaintBehavior__sget_instance ()
    returning i64
    (RepaintBehavior__clinit)
    return (deref RepaintBehavior__sv_instance)
# jsig RepaintBehavior__sset_instance i64 -> i64
fn RepaintBehavior__sset_instance (v)
    returning i64
    let v = (jI v)
    (RepaintBehavior__clinit)
    RepaintBehavior__sv_instance = v
    return v
# jsig RepaintBehavior__clinit -> i64
fn RepaintBehavior__clinit ()
    returning i64
    if ((deref RepaintBehavior__sinit) != 0:i64)
        return 0:i64
    RepaintBehavior__sinit = 1:i64
    (Object__clinit)
    RepaintBehavior__sv_instance = (RepaintBehavior__new_0)
    return 0:i64
# jsig RepaintBehavior__initFields i64 -> i64
fn RepaintBehavior__initFields (this)
    returning i64
    let this = (jI this)
    (RepaintBehavior__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RepaintBehavior__uset_NAME this (jr_str "RepaintBehavior"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RepaintBehavior__init_0 i64 -> i64
fn RepaintBehavior__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (RepaintBehavior__initFields this)
# jsig RepaintBehavior__new_0 -> i64
fn RepaintBehavior__new_0 ()
    returning i64
    (RepaintBehavior__clinit)
    local this : i64 = (jnew (deref jcid_RepaintBehavior) (deref jsize_RepaintBehavior))
    (RepaintBehavior__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RepaintBehavior__s_getInstance_0 -> i64
fn RepaintBehavior__s_getInstance_0 ()
    returning i64
    (RepaintBehavior__clinit)
    return (RepaintBehavior__sget_instance)
# jsig RepaintBehavior__m_repaint_1__pO__xCanvas i64 i64 -> i64
fn RepaintBehavior__m_repaint_1__pO__xCanvas (this p_canvas)
    returning i64
    let this = (jI this)
    let p_canvas = (jI p_canvas)
    local l_canvas : i64 = p_canvas
    return 0:i64
# jsig RepaintBehavior__m_onChangeRepaint_1__pO__xCanvas i64 i64 -> i64
fn RepaintBehavior__m_onChangeRepaint_1__pO__xCanvas (this p_canvas)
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
        local l_thread : i64 = (Thread__new_2 (RepaintRunnable__new_1 (deref l_canvas)) (RepaintBehavior__uget_NAME this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_start_0 (deref l_thread))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

