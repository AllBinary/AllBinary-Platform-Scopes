#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2006 AllBinary 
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
# jpackage org.allbinary.game.layer.geological.resources
# jclass GeologicalResource extends Object
# jfield GeologicalResource total initTotal
global GeologicalResource__sinit = 0:i64
# jsig GeologicalResource__clinit -> i64
fn GeologicalResource__clinit ()
    returning i64
    if ((deref GeologicalResource__sinit) != 0:i64)
        return 0:i64
    GeologicalResource__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig GeologicalResource__initFields i64 -> i64
fn GeologicalResource__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GeologicalResource__init_1 i64 i64 -> i64
fn GeologicalResource__init_1 (this p_initTotal)
    returning i64
    let this = (jI this)
    let p_initTotal = (jI p_initTotal)
    local l_initTotal : i64 = p_initTotal
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeologicalResource__initFields this)
    (GeologicalResource__uset_initTotal this (deref l_initTotal))
    (jm_init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeologicalResource__new_1 i64 -> i64
fn GeologicalResource__new_1 (p_initTotal)
    returning i64
    let p_initTotal = (jI p_initTotal)
    (GeologicalResource__clinit)
    local this : i64 = (jnew (deref jcid_GeologicalResource) (deref jsize_GeologicalResource))
    (GeologicalResource__init_1 (deref this) p_initTotal)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GeologicalResource__m_init_0 i64 -> i64
fn GeologicalResource__m_init_0 (this)
    returning i64
    let this = (jI this)
    (jm_setTotal_1__hI this (GeologicalResource__uget_initTotal this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GeologicalResource__m_add_1__pI i64 i64 -> i64
fn GeologicalResource__m_add_1__pI (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    local l_max : i64 = (Integer__sget_MAX_VALUE)
    if (jt (jb ((ji ((jm_getTotal_0 this) + (deref l_value))) > (deref l_max))))
        (jm_setTotal_1__hI this (deref l_max))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_setTotal_1__hI this (ji ((jm_getTotal_0 this) + (deref l_value))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig GeologicalResource__m_remove_1__pI i64 i64 -> i64
fn GeologicalResource__m_remove_1__pI (this p_value)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    local l_value : i64 = p_value
    if (jt (jb ((ji ((jm_getTotal_0 this) - (deref l_value))) < 0:i64)))
        (jm_setTotal_1__hI this 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_setTotal_1__hI this (ji ((jm_getTotal_0 this) - (deref l_value))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig GeologicalResource__m_getTotal_0 i64 -> i64
fn GeologicalResource__m_getTotal_0 (this)
    returning i64
    let this = (jI this)
    return (GeologicalResource__uget_total this)
# jsig GeologicalResource__m_setTotal_1__pI i64 i64 -> i64
fn GeologicalResource__m_setTotal_1__pI (this p_total)
    returning i64
    let this = (jI this)
    let p_total = (jI p_total)
    local l_total : i64 = p_total
    (GeologicalResource__uset_total this (deref l_total))
    return 0:i64

