#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2025 AllBinary 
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
# jpackage org.allbinary.logic.math
# jclass J2SEMath extends Object
global J2SEMath__sinit = 0:i64
global J2SEMath__sv_instance = 0:i64
# jsig J2SEMath__sget_instance -> i64
fn J2SEMath__sget_instance ()
    returning i64
    (J2SEMath__clinit)
    return (deref J2SEMath__sv_instance)
# jsig J2SEMath__sset_instance i64 -> i64
fn J2SEMath__sset_instance (v)
    returning i64
    let v = (jI v)
    (J2SEMath__clinit)
    J2SEMath__sv_instance = v
    return v
# jsig J2SEMath__clinit -> i64
fn J2SEMath__clinit ()
    returning i64
    if ((deref J2SEMath__sinit) != 0:i64)
        return 0:i64
    J2SEMath__sinit = 1:i64
    (Object__clinit)
    J2SEMath__sv_instance = (J2SEMath__new_0)
    return 0:i64
# jsig J2SEMath__initFields i64 -> i64
fn J2SEMath__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig J2SEMath__init_0 i64 -> i64
fn J2SEMath__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (J2SEMath__initFields this)
# jsig J2SEMath__new_0 -> i64
fn J2SEMath__new_0 ()
    returning i64
    (J2SEMath__clinit)
    local this : i64 = (jnew (deref jcid_J2SEMath) (deref jsize_J2SEMath))
    (J2SEMath__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig J2SEMath__s_getInstance_0 -> i64
fn J2SEMath__s_getInstance_0 ()
    returning i64
    (J2SEMath__clinit)
    return (J2SEMath__sget_instance)
# jsig J2SEMath__m_round_1__pD i64 i64 -> i64
fn J2SEMath__m_round_1__pD (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    return (Math__s_roundFloat_1 (deref l_value))
# jsig J2SEMath__m_abs_1__pD i64 i64 -> i64
fn J2SEMath__m_abs_1__pD (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    return (do (if (jt (jb ((jf (deref l_value)) < (jf (jd 0.0:f64))))) (jd (0.0:f64 - (jf (deref l_value))))) (else (deref l_value)))
# jsig J2SEMath__m_absdouble_1__pD i64 i64 -> i64
fn J2SEMath__m_absdouble_1__pD (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    return (do (if (jt (jb ((jf (deref l_value)) < (jf (jd 0.0:f64))))) (jd (0.0:f64 - (jf (deref l_value))))) (else (deref l_value)))

