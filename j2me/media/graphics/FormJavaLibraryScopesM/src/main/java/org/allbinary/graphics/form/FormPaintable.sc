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
# jclass FormPaintable extends Paintable
# jfield FormPaintable form
global FormPaintable__sinit = 0:i64
# jsig FormPaintable__clinit -> i64
fn FormPaintable__clinit ()
    returning i64
    if ((deref FormPaintable__sinit) != 0:i64)
        return 0:i64
    FormPaintable__sinit = 1:i64
    (Paintable__clinit)
    return 0:i64
# jsig FormPaintable__initFields i64 -> i64
fn FormPaintable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig FormPaintable__init_1 i64 i64 -> i64
fn FormPaintable__init_1 (this p_form)
    returning i64
    let this = (jI this)
    let p_form = (jI p_form)
    local l_form : i64 = p_form
    (Paintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (FormPaintable__initFields this)
    (FormPaintable__uset_form this (deref l_form))
    return 0:i64
# jsig FormPaintable__new_1 i64 -> i64
fn FormPaintable__new_1 (p_form)
    returning i64
    let p_form = (jI p_form)
    (FormPaintable__clinit)
    local this : i64 = (jnew (deref jcid_FormPaintable) (deref jsize_FormPaintable))
    (FormPaintable__init_1 (deref this) p_form)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FormPaintable__m_paint_1__pO__xGraphics i64 i64 -> i64
fn FormPaintable__m_paint_1__pO__xGraphics (this p_graphics)
    returning i64
    let this = (jI this)
    let p_graphics = (jI p_graphics)
    local l_graphics : i64 = p_graphics
    (jm_paint_1__hO__xGraphics (FormPaintable__uget_form this) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FormPaintable__m_getForm_0 i64 -> i64
fn FormPaintable__m_getForm_0 (this)
    returning i64
    let this = (jI this)
    return (FormPaintable__uget_form this)

