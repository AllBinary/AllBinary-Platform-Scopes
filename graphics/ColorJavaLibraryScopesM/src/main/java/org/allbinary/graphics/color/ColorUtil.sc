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
# jpackage org.allbinary.graphics.color
# jclass ColorUtil extends Object
global ColorUtil__sinit = 0:i64
global ColorUtil__sv_instance = 0:i64
# jsig ColorUtil__sget_instance -> i64
fn ColorUtil__sget_instance ()
    returning i64
    (ColorUtil__clinit)
    return (deref ColorUtil__sv_instance)
# jsig ColorUtil__sset_instance i64 -> i64
fn ColorUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (ColorUtil__clinit)
    ColorUtil__sv_instance = v
    return v
# jsig ColorUtil__clinit -> i64
fn ColorUtil__clinit ()
    returning i64
    if ((deref ColorUtil__sinit) != 0:i64)
        return 0:i64
    ColorUtil__sinit = 1:i64
    (Object__clinit)
    ColorUtil__sv_instance = (ColorUtil__new_0)
    return 0:i64
# jsig ColorUtil__initFields i64 -> i64
fn ColorUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ColorUtil__init_0 i64 -> i64
fn ColorUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ColorUtil__initFields this)
# jsig ColorUtil__new_0 -> i64
fn ColorUtil__new_0 ()
    returning i64
    (ColorUtil__clinit)
    local this : i64 = (jnew (deref jcid_ColorUtil) (deref jsize_ColorUtil))
    (ColorUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ColorUtil__s_getInstance_0 -> i64
fn ColorUtil__s_getInstance_0 ()
    returning i64
    (ColorUtil__clinit)
    return (ColorUtil__sget_instance)
# jsig ColorUtil__m_isGreyishOrWhiteLike_1__pO__xColor i64 i64 -> i64
fn ColorUtil__m_isGreyishOrWhiteLike_1__pO__xColor (this p_color)
    returning i64
    let this = (jI this)
    let p_color = (jI p_color)
    local l_color : i64 = p_color
    if (jt (jb ((jt (jb ((jt (jb ((jr_iabs (ji ((jm_getRed_0 (deref l_color)) - (jm_getGreen_0 (deref l_color))))) > 20:i64))) or (jt (jb ((jr_iabs (ji ((jm_getRed_0 (deref l_color)) - (jm_getBlue_0 (deref l_color))))) > 20:i64)))))) or (jt (jb ((jr_iabs (ji ((jm_getGreen_0 (deref l_color)) - (jm_getBlue_0 (deref l_color))))) > 20:i64))))))
        return 0:i64
    return 1:i64
# jsig ColorUtil__m_isDark_1__pO__xColor i64 i64 -> i64
fn ColorUtil__m_isDark_1__pO__xColor (this p_color)
    returning i64
    let this = (jI this)
    let p_color = (jI p_color)
    local l_color : i64 = p_color
    if (jt (jb ((jt (jb ((jt (jb ((jm_getRed_0 (deref l_color)) < 119:i64))) and (jt (jb ((jm_getRed_0 (deref l_color)) < 119:i64)))))) and (jt (jb ((jm_getRed_0 (deref l_color)) < 119:i64))))))
        return 1:i64
    return 0:i64

