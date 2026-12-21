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
# jpackage org.allbinary.image.opengles
# jclass OpenGLESImageExclusionUtil extends Object
# jfield OpenGLESImageExclusionUtil EXCLUSION list
global OpenGLESImageExclusionUtil__sinit = 0:i64
global OpenGLESImageExclusionUtil__sv_instance = 0:i64
# jsig OpenGLESImageExclusionUtil__sget_instance -> i64
fn OpenGLESImageExclusionUtil__sget_instance ()
    returning i64
    (OpenGLESImageExclusionUtil__clinit)
    return (deref OpenGLESImageExclusionUtil__sv_instance)
# jsig OpenGLESImageExclusionUtil__sset_instance i64 -> i64
fn OpenGLESImageExclusionUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (OpenGLESImageExclusionUtil__clinit)
    OpenGLESImageExclusionUtil__sv_instance = v
    return v
# jsig OpenGLESImageExclusionUtil__clinit -> i64
fn OpenGLESImageExclusionUtil__clinit ()
    returning i64
    if ((deref OpenGLESImageExclusionUtil__sinit) != 0:i64)
        return 0:i64
    OpenGLESImageExclusionUtil__sinit = 1:i64
    (Object__clinit)
    OpenGLESImageExclusionUtil__sv_instance = (OpenGLESImageExclusionUtil__new_0)
    return 0:i64
# jsig OpenGLESImageExclusionUtil__initFields i64 -> i64
fn OpenGLESImageExclusionUtil__initFields (this)
    returning i64
    let this = (jI this)
    (OpenGLESImageExclusionUtil__uset_EXCLUSION this (jr_str "font"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLESImageExclusionUtil__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLESImageExclusionUtil__s_getInstance_0 -> i64
fn OpenGLESImageExclusionUtil__s_getInstance_0 ()
    returning i64
    (OpenGLESImageExclusionUtil__clinit)
    return (OpenGLESImageExclusionUtil__sget_instance)
# jsig OpenGLESImageExclusionUtil__init_0 i64 -> i64
fn OpenGLESImageExclusionUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLESImageExclusionUtil__initFields this)
    return 0:i64
# jsig OpenGLESImageExclusionUtil__new_0 -> i64
fn OpenGLESImageExclusionUtil__new_0 ()
    returning i64
    (OpenGLESImageExclusionUtil__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLESImageExclusionUtil) (deref jsize_OpenGLESImageExclusionUtil))
    (OpenGLESImageExclusionUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLESImageExclusionUtil__m_isCustomScaling_1__pO__xImage i64 i64 -> i64
fn OpenGLESImageExclusionUtil__m_isCustomScaling_1__pO__xImage (this p_image)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    local l_image : i64 = p_image
    local l_imageName : i64 = (jm_getName_0 (deref l_image))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_isNormalScaling : i64 = (jb ((jt (jb ((jm_size_0 (OpenGLESImageExclusionUtil__uget_list this)) == 0:i64))) or (jt (jm_startsWith_1__hS (deref l_imageName) (OpenGLESImageExclusionUtil__uget_EXCLUSION this)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (deref l_isNormalScaling))
        return 0:i64
    else
        local l_size : i64 = (jm_size_0 (OpenGLESImageExclusionUtil__uget_list this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_name : i64 = 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N70762 : bool = true
        loop ()
            if (not (deref jfirst_N70762))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N70762 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            l_name = (jm_get_1__hI (OpenGLESImageExclusionUtil__uget_list this) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_startsWith_1__hS (deref l_imageName) (deref l_name)))
                l_isNormalScaling = 1:i64
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (deref l_isNormalScaling))
        return 0:i64
    else
        return 1:i64

