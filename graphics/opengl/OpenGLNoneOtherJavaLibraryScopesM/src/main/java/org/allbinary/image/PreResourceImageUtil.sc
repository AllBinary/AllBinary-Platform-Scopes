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
# jclass PreResourceImageUtil extends Object
global PreResourceImageUtil__sinit = 0:i64
global PreResourceImageUtil__sv_instance = 0:i64
# jsig PreResourceImageUtil__sget_instance -> i64
fn PreResourceImageUtil__sget_instance ()
    returning i64
    (PreResourceImageUtil__clinit)
    return (deref PreResourceImageUtil__sv_instance)
# jsig PreResourceImageUtil__sset_instance i64 -> i64
fn PreResourceImageUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (PreResourceImageUtil__clinit)
    PreResourceImageUtil__sv_instance = v
    return v
# jsig PreResourceImageUtil__clinit -> i64
fn PreResourceImageUtil__clinit ()
    returning i64
    if ((deref PreResourceImageUtil__sinit) != 0:i64)
        return 0:i64
    PreResourceImageUtil__sinit = 1:i64
    (Object__clinit)
    PreResourceImageUtil__sv_instance = (PreResourceImageUtil__new_0)
    return 0:i64
# jsig PreResourceImageUtil__initFields i64 -> i64
fn PreResourceImageUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PreResourceImageUtil__init_0 i64 -> i64
fn PreResourceImageUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PreResourceImageUtil__initFields this)
# jsig PreResourceImageUtil__new_0 -> i64
fn PreResourceImageUtil__new_0 ()
    returning i64
    (PreResourceImageUtil__clinit)
    local this : i64 = (jnew (deref jcid_PreResourceImageUtil) (deref jsize_PreResourceImageUtil))
    (PreResourceImageUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PreResourceImageUtil__s_getInstance_0 -> i64
fn PreResourceImageUtil__s_getInstance_0 ()
    returning i64
    (PreResourceImageUtil__clinit)
    return (PreResourceImageUtil__sget_instance)
# jsig PreResourceImageUtil__m_encapsulate_1__pO__xImage i64 i64 -> i64
fn PreResourceImageUtil__m_encapsulate_1__pO__xImage (this p_image)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    local l_image : i64 = p_image
    return (deref l_image)
# jsig PreResourceImageUtil__m_updateGL_2__pOO__xGL_Image i64 i64 i64 -> i64
fn PreResourceImageUtil__m_updateGL_2__pOO__xGL_Image (this p_gl p_image)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_image = (jI p_image)
    local l_gl : i64 = p_gl
    local l_image : i64 = p_image
    return 0:i64
# jsig PreResourceImageUtil__m_update_2__pOO__xGraphics_Image i64 i64 i64 -> i64
fn PreResourceImageUtil__m_update_2__pOO__xGraphics_Image (this p_graphics p_image)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    let p_image = (jI p_image)
    local l_graphics : i64 = p_graphics
    local l_image : i64 = p_image
    return 0:i64

