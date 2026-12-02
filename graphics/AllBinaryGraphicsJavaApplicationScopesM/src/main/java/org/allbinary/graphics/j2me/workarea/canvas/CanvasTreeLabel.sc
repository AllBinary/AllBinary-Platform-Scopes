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
# jpackage org.allbinary.graphics.j2me.workarea.canvas
# jclass CanvasTreeLabel extends Object
# jfield CanvasTreeLabel label
global CanvasTreeLabel__sinit = 0:i64
# jsig CanvasTreeLabel__clinit -> i64
fn CanvasTreeLabel__clinit ()
    returning i64
    if ((deref CanvasTreeLabel__sinit) != 0:i64)
        return 0:i64
    CanvasTreeLabel__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CanvasTreeLabel__initFields i64 -> i64
fn CanvasTreeLabel__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CanvasTreeLabel__init_1 i64 i64 -> i64
fn CanvasTreeLabel__init_1 (this p_str)
    returning i64
    let this = (jI this)
    let p_str = (jI p_str)
    local l_str : i64 = p_str
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CanvasTreeLabel__initFields this)
    (CanvasTreeLabel__uset_label this (deref l_str))
    return 0:i64
# jsig CanvasTreeLabel__new_1 i64 -> i64
fn CanvasTreeLabel__new_1 (p_str)
    returning i64
    let p_str = (jI p_str)
    (CanvasTreeLabel__clinit)
    local this : i64 = (jnew (deref jcid_CanvasTreeLabel) (deref jsize_CanvasTreeLabel))
    (CanvasTreeLabel__init_1 (deref this) p_str)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CanvasTreeLabel__m_toString_0 i64 -> i64
fn CanvasTreeLabel__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (CanvasTreeLabel__uget_label this)

