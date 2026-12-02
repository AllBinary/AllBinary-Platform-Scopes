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
# jpackage org.allbinary.media
# jclass ScaleProperties extends Object
# jfield ScaleProperties scaleX scaleY scaleWidth scaleHeight shouldScale
global ScaleProperties__sinit = 0:i64
global ScaleProperties__sv_instance = 0:i64
# jsig ScaleProperties__sget_instance -> i64
fn ScaleProperties__sget_instance ()
    returning i64
    (ScaleProperties__clinit)
    return (deref ScaleProperties__sv_instance)
# jsig ScaleProperties__sset_instance i64 -> i64
fn ScaleProperties__sset_instance (v)
    returning i64
    let v = (jI v)
    (ScaleProperties__clinit)
    ScaleProperties__sv_instance = v
    return v
# jsig ScaleProperties__clinit -> i64
fn ScaleProperties__clinit ()
    returning i64
    if ((deref ScaleProperties__sinit) != 0:i64)
        return 0:i64
    ScaleProperties__sinit = 1:i64
    (Object__clinit)
    ScaleProperties__sv_instance = (ScaleProperties__new_0)
    return 0:i64
# jsig ScaleProperties__initFields i64 -> i64
fn ScaleProperties__initFields (this)
    returning i64
    let this = (jI this)
    (ScaleProperties__uset_scaleX this (jd 1.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScaleProperties__uset_scaleY this (jd 1.0:f64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ScaleProperties__init_0 i64 -> i64
fn ScaleProperties__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ScaleProperties__initFields this)
# jsig ScaleProperties__new_0 -> i64
fn ScaleProperties__new_0 ()
    returning i64
    (ScaleProperties__clinit)
    local this : i64 = (jnew (deref jcid_ScaleProperties) (deref jsize_ScaleProperties))
    (ScaleProperties__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ScaleProperties__m_toString_0 i64 -> i64
fn ScaleProperties__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_appendfloat_1__hD (jm_append_1__hS (jm_appendfloat_1__hD (jm_append_1__hS (jm_appendboolean_1__hZ (jm_append_1__hS (StringMaker__new_0) (jgetf_COLON_SEP (CommonLabels__s_getInstance_0))) (ScaleProperties__uget_shouldScale this)) (jr_str "scaleX: ")) (ScaleProperties__uget_scaleX this)) (jr_str "scaleY: ")) (ScaleProperties__uget_scaleY this)) (jr_str "scaleWidth: ")) (ScaleProperties__uget_scaleWidth this)) (jr_str "scaleHeight: ")) (ScaleProperties__uget_scaleHeight this)))

