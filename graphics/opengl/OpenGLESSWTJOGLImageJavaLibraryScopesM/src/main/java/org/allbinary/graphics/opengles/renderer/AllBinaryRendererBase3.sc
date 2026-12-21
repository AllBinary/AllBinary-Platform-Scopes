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
# jclass AllBinaryRendererBase3 extends Object
# jfield AllBinaryRendererBase3 list
global AllBinaryRendererBase3__sinit = 0:i64
# jsig AllBinaryRendererBase3__clinit -> i64
fn AllBinaryRendererBase3__clinit ()
    returning i64
    if ((deref AllBinaryRendererBase3__sinit) != 0:i64)
        return 0:i64
    AllBinaryRendererBase3__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig AllBinaryRendererBase3__initFields i64 -> i64
fn AllBinaryRendererBase3__initFields (this)
    returning i64
    let this = (jI this)
    (AllBinaryRendererBase3__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryRendererBase3__init_0 i64 -> i64
fn AllBinaryRendererBase3__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AllBinaryRendererBase3__initFields this)
# jsig AllBinaryRendererBase3__new_0 -> i64
fn AllBinaryRendererBase3__new_0 ()
    returning i64
    (AllBinaryRendererBase3__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryRendererBase3) (deref jsize_AllBinaryRendererBase3))
    (AllBinaryRendererBase3__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinaryRendererBase3__m_update_1__pO__xGL10 i64 i64 -> i64
fn AllBinaryRendererBase3__m_update_1__pO__xGL10 (this p_gl)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    local l_gl : i64 = p_gl
    loop ()
        if (jt (jb ((jm_size_0 (AllBinaryRendererBase3__uget_list this)) > 0:i64)))
            local l_openGLESImage : i64 = (jm_removeAt_1__hI (AllBinaryRendererBase3__uget_list this) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_openGLESImage) != 0:i64)))
                (jm_set_1__hO__xGL10 (deref l_openGLESImage) (deref l_gl))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryRendererBase3__m_add_1__pO__xImage i64 i64 -> i64
fn AllBinaryRendererBase3__m_add_1__pO__xImage (this p_image)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    local l_image : i64 = p_image
    (jm_add_1__hO__xImage (AllBinaryRendererBase3__uget_list this) (deref l_image))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

