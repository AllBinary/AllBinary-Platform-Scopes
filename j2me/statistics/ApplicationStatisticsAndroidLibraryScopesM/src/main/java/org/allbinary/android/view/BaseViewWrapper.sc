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
# jpackage org.allbinary.android.view
# jclass BaseViewWrapper extends Object
global BaseViewWrapper__sinit = 0:i64
global BaseViewWrapper__sv_NULL_VIEW_WRAPPER = 0:i64
# jsig BaseViewWrapper__sget_NULL_VIEW_WRAPPER -> i64
fn BaseViewWrapper__sget_NULL_VIEW_WRAPPER ()
    returning i64
    (BaseViewWrapper__clinit)
    return (deref BaseViewWrapper__sv_NULL_VIEW_WRAPPER)
# jsig BaseViewWrapper__sset_NULL_VIEW_WRAPPER i64 -> i64
fn BaseViewWrapper__sset_NULL_VIEW_WRAPPER (v)
    returning i64
    let v = (jI v)
    (BaseViewWrapper__clinit)
    BaseViewWrapper__sv_NULL_VIEW_WRAPPER = v
    return v
# jsig BaseViewWrapper__clinit -> i64
fn BaseViewWrapper__clinit ()
    returning i64
    if ((deref BaseViewWrapper__sinit) != 0:i64)
        return 0:i64
    BaseViewWrapper__sinit = 1:i64
    (Object__clinit)
    BaseViewWrapper__sv_NULL_VIEW_WRAPPER = (BaseViewWrapper__new_0)
    return 0:i64
# jsig BaseViewWrapper__initFields i64 -> i64
fn BaseViewWrapper__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BaseViewWrapper__init_0 i64 -> i64
fn BaseViewWrapper__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BaseViewWrapper__initFields this)
# jsig BaseViewWrapper__new_0 -> i64
fn BaseViewWrapper__new_0 ()
    returning i64
    (BaseViewWrapper__clinit)
    local this : i64 = (jnew (deref jcid_BaseViewWrapper) (deref jsize_BaseViewWrapper))
    (BaseViewWrapper__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BaseViewWrapper__m_invalidate_0 i64 -> i64
fn BaseViewWrapper__m_invalidate_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BaseViewWrapper__m_postInvalidate_0 i64 -> i64
fn BaseViewWrapper__m_postInvalidate_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

