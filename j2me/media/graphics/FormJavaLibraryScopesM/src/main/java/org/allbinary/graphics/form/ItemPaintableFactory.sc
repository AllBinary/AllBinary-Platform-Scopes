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
# jpackage org.allbinary.graphics.form
# jclass ItemPaintableFactory extends ItemPaintable
global ItemPaintableFactory__sinit = 0:i64
global ItemPaintableFactory__sv_instance = 0:i64
# jsig ItemPaintableFactory__sget_instance -> i64
fn ItemPaintableFactory__sget_instance ()
    returning i64
    (ItemPaintableFactory__clinit)
    return (deref ItemPaintableFactory__sv_instance)
# jsig ItemPaintableFactory__sset_instance i64 -> i64
fn ItemPaintableFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (ItemPaintableFactory__clinit)
    ItemPaintableFactory__sv_instance = v
    return v
# jsig ItemPaintableFactory__clinit -> i64
fn ItemPaintableFactory__clinit ()
    returning i64
    if ((deref ItemPaintableFactory__sinit) != 0:i64)
        return 0:i64
    ItemPaintableFactory__sinit = 1:i64
    (ItemPaintable__clinit)
    ItemPaintableFactory__sv_instance = (ItemPaintableFactory__new_0)
    return 0:i64
# jsig ItemPaintableFactory__initFields i64 -> i64
fn ItemPaintableFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ItemPaintableFactory__init_0 i64 -> i64
fn ItemPaintableFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (ItemPaintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ItemPaintableFactory__initFields this)
# jsig ItemPaintableFactory__new_0 -> i64
fn ItemPaintableFactory__new_0 ()
    returning i64
    (ItemPaintableFactory__clinit)
    local this : i64 = (jnew (deref jcid_ItemPaintableFactory) (deref jsize_ItemPaintableFactory))
    (ItemPaintableFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ItemPaintableFactory__s_getInstance_0 -> i64
fn ItemPaintableFactory__s_getInstance_0 ()
    returning i64
    (ItemPaintableFactory__clinit)
    return (ItemPaintableFactory__sget_instance)
# jsig ItemPaintableFactory__m_getInstanceItemPaintable_1__pO__xPaintableForm i64 i64 -> i64
fn ItemPaintableFactory__m_getInstanceItemPaintable_1__pO__xPaintableForm (this p_paintableForm)
    returning i64
    let this = (jI this)
    let p_paintableForm = (jI p_paintableForm)
    local l_paintableForm : i64 = p_paintableForm
    return (ItemPaintableFactory__sget_instance)

