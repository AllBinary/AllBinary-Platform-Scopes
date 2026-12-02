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
# jclass ViewWrapper extends BaseViewWrapper
# jfield ViewWrapper view
global ViewWrapper__sinit = 0:i64
# jsig ViewWrapper__clinit -> i64
fn ViewWrapper__clinit ()
    returning i64
    if ((deref ViewWrapper__sinit) != 0:i64)
        return 0:i64
    ViewWrapper__sinit = 1:i64
    (BaseViewWrapper__clinit)
    return 0:i64
# jsig ViewWrapper__initFields i64 -> i64
fn ViewWrapper__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ViewWrapper__init_1 i64 i64 -> i64
fn ViewWrapper__init_1 (this p_view)
    returning i64
    let this = (jI this)
    let p_view = (jI p_view)
    local l_view : i64 = p_view
    (BaseViewWrapper__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ViewWrapper__initFields this)
    (ViewWrapper__uset_view this (deref l_view))
    return 0:i64
# jsig ViewWrapper__new_1 i64 -> i64
fn ViewWrapper__new_1 (p_view)
    returning i64
    let p_view = (jI p_view)
    (ViewWrapper__clinit)
    local this : i64 = (jnew (deref jcid_ViewWrapper) (deref jsize_ViewWrapper))
    (ViewWrapper__init_1 (deref this) p_view)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ViewWrapper__m_invalidate_0 i64 -> i64
fn ViewWrapper__m_invalidate_0 (this)
    returning i64
    let this = (jI this)
    (jm_invalidate_0 (ViewWrapper__uget_view this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ViewWrapper__m_postInvalidate_0 i64 -> i64
fn ViewWrapper__m_postInvalidate_0 (this)
    returning i64
    let this = (jI this)
    (jm_postInvalidate_0 (ViewWrapper__uget_view this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

