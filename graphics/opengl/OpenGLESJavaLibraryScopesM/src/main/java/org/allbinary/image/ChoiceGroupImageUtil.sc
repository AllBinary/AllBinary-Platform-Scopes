#
# *
# * AllBinary Open License Version 1
# * Copyright (c) 2011 AllBinary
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
# jpackage org.allbinary.image
# jclass ChoiceGroupImageUtil extends Object
global ChoiceGroupImageUtil__sinit = 0:i64
global ChoiceGroupImageUtil__sv_instance = 0:i64
# jsig ChoiceGroupImageUtil__sget_instance -> i64
fn ChoiceGroupImageUtil__sget_instance ()
    returning i64
    (ChoiceGroupImageUtil__clinit)
    return (deref ChoiceGroupImageUtil__sv_instance)
# jsig ChoiceGroupImageUtil__sset_instance i64 -> i64
fn ChoiceGroupImageUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (ChoiceGroupImageUtil__clinit)
    ChoiceGroupImageUtil__sv_instance = v
    return v
# jsig ChoiceGroupImageUtil__clinit -> i64
fn ChoiceGroupImageUtil__clinit ()
    returning i64
    if ((deref ChoiceGroupImageUtil__sinit) != 0:i64)
        return 0:i64
    ChoiceGroupImageUtil__sinit = 1:i64
    (Object__clinit)
    ChoiceGroupImageUtil__sv_instance = (ChoiceGroupImageUtil__new_0)
    return 0:i64
# jsig ChoiceGroupImageUtil__initFields i64 -> i64
fn ChoiceGroupImageUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ChoiceGroupImageUtil__init_0 i64 -> i64
fn ChoiceGroupImageUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ChoiceGroupImageUtil__initFields this)
# jsig ChoiceGroupImageUtil__new_0 -> i64
fn ChoiceGroupImageUtil__new_0 ()
    returning i64
    (ChoiceGroupImageUtil__clinit)
    local this : i64 = (jnew (deref jcid_ChoiceGroupImageUtil) (deref jsize_ChoiceGroupImageUtil))
    (ChoiceGroupImageUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ChoiceGroupImageUtil__s_getInstance_0 -> i64
fn ChoiceGroupImageUtil__s_getInstance_0 ()
    returning i64
    (ChoiceGroupImageUtil__clinit)
    return (ChoiceGroupImageUtil__sget_instance)
# jsig ChoiceGroupImageUtil__m_init_0 i64 -> i64
fn ChoiceGroupImageUtil__m_init_0 (this)
    returning i64
    let this = (jI this)
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_choiceGroupFactory : i64 = (ChoiceGroupImageFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_imageArray : i64 = (jm_getImageArray_0 (deref l_choiceGroupFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isDefault_1__hU (deref l_features) (jgetf_OPENGL (OpenGLFeatureFactory__s_getInstance_0))))
        local l_preResourceImageUtil : i64 = (PreResourceImageUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_size : i64 = (jr_alen (deref l_imageArray))
        local l_index : i64 = 0:i64
        local jfirst_N71903 : bool = true
        loop ()
            if (not (deref jfirst_N71903))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N71903 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            (jr_aset (deref l_imageArray) (deref l_index) (jm_encapsulate_1__hO (deref l_preResourceImageUtil) (jr_aget (deref l_imageArray) (deref l_index))))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_init_1__hA__xImageA (deref l_choiceGroupFactory) (deref l_imageArray))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ChoiceGroupImageUtil__m_update_1__pO__xGL i64 i64 -> i64
fn ChoiceGroupImageUtil__m_update_1__pO__xGL (this p_gl)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    local l_gl : i64 = p_gl
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_choiceGroupFactory : i64 = (ChoiceGroupImageFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_imageArray : i64 = (jm_getImageArray_0 (deref l_choiceGroupFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isDefault_1__hU (deref l_features) (jgetf_OPENGL (OpenGLFeatureFactory__s_getInstance_0))))
        local l_preResourceImageUtil : i64 = (PreResourceImageUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_size : i64 = (jr_alen (deref l_imageArray))
        local l_index : i64 = 0:i64
        local jfirst_N72406 : bool = true
        loop ()
            if (not (deref jfirst_N72406))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N72406 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            (jm_updateGL_2__hOO (deref l_preResourceImageUtil) (deref l_gl) (jr_aget (deref l_imageArray) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_init_1__hA__xImageA (deref l_choiceGroupFactory) (deref l_imageArray))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ChoiceGroupImageUtil__m_update_1__pO__xGraphics i64 i64 -> i64
fn ChoiceGroupImageUtil__m_update_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    local l_features : i64 = (Features__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_choiceGroupFactory : i64 = (ChoiceGroupImageFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_imageArray : i64 = (jm_getImageArray_0 (deref l_choiceGroupFactory))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isDefault_1__hU (deref l_features) (jgetf_OPENGL (OpenGLFeatureFactory__s_getInstance_0))))
        local l_preResourceImageUtil : i64 = (PreResourceImageUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_size : i64 = (jr_alen (deref l_imageArray))
        local l_index : i64 = 0:i64
        local jfirst_N72912 : bool = true
        loop ()
            if (not (deref jfirst_N72912))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N72912 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            (jm_update_2__hOO (deref l_preResourceImageUtil) (deref l_graphics) (jr_aget (deref l_imageArray) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_init_1__hA__xImageA (deref l_choiceGroupFactory) (deref l_imageArray))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

