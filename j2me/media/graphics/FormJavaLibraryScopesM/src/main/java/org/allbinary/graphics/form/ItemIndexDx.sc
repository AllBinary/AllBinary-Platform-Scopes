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
# jpackage org.allbinary.graphics.form
# jclass ItemIndexDx extends Object
global ItemIndexDx__sinit = 0:i64
global ItemIndexDx__sv_instance = 0:i64
# jsig ItemIndexDx__sget_instance -> i64
fn ItemIndexDx__sget_instance ()
    returning i64
    (ItemIndexDx__clinit)
    return (deref ItemIndexDx__sv_instance)
# jsig ItemIndexDx__sset_instance i64 -> i64
fn ItemIndexDx__sset_instance (v)
    returning i64
    let v = (jI v)
    (ItemIndexDx__clinit)
    ItemIndexDx__sv_instance = v
    return v
# jsig ItemIndexDx__clinit -> i64
fn ItemIndexDx__clinit ()
    returning i64
    if ((deref ItemIndexDx__sinit) != 0:i64)
        return 0:i64
    ItemIndexDx__sinit = 1:i64
    (Object__clinit)
    ItemIndexDx__sv_instance = (ItemIndexDx__new_0)
    return 0:i64
# jsig ItemIndexDx__initFields i64 -> i64
fn ItemIndexDx__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ItemIndexDx__init_0 i64 -> i64
fn ItemIndexDx__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ItemIndexDx__initFields this)
# jsig ItemIndexDx__new_0 -> i64
fn ItemIndexDx__new_0 ()
    returning i64
    (ItemIndexDx__clinit)
    local this : i64 = (jnew (deref jcid_ItemIndexDx) (deref jsize_ItemIndexDx))
    (ItemIndexDx__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ItemIndexDx__s_getInstance_0 -> i64
fn ItemIndexDx__s_getInstance_0 ()
    returning i64
    (ItemIndexDx__clinit)
    return (ItemIndexDx__sget_instance)
# jsig ItemIndexDx__m_getDx_4__pIOII__xint_ABCustomItem_int_int i64 i64 i64 i64 i64 -> i64
fn ItemIndexDx__m_getDx_4__pIOII__xint_ABCustomItem_int_int (this p_index p_item p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    let p_item = (jI p_item)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_index : i64 = p_index
    local l_item : i64 = p_item
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    return 0:i64

