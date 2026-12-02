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
# jpackage org.allbinary.graphics.paint
# jclass ProcessPaintable extends Paintable
global ProcessPaintable__sinit = 0:i64
# jsig ProcessPaintable__clinit -> i64
fn ProcessPaintable__clinit ()
    returning i64
    if ((deref ProcessPaintable__sinit) != 0:i64)
        return 0:i64
    ProcessPaintable__sinit = 1:i64
    (Paintable__clinit)
    return 0:i64
# jsig ProcessPaintable__initFields i64 -> i64
fn ProcessPaintable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ProcessPaintable__init_0 i64 -> i64
fn ProcessPaintable__init_0 (this)
    returning i64
    let this = (jI this)
    (Paintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ProcessPaintable__initFields this)
# jsig ProcessPaintable__new_0 -> i64
fn ProcessPaintable__new_0 ()
    returning i64
    (ProcessPaintable__clinit)
    local this : i64 = (jnew (deref jcid_ProcessPaintable) (deref jsize_ProcessPaintable))
    (ProcessPaintable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ProcessPaintable__m_process_0 i64 -> i64
fn ProcessPaintable__m_process_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

