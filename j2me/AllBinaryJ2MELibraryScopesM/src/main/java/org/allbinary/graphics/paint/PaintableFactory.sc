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
# jclass PaintableFactory extends Object
global PaintableFactory__sinit = 0:i64
# jsig PaintableFactory__clinit -> i64
fn PaintableFactory__clinit ()
    returning i64
    if ((deref PaintableFactory__sinit) != 0:i64)
        return 0:i64
    PaintableFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig PaintableFactory__initFields i64 -> i64
fn PaintableFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PaintableFactory__init_0 i64 -> i64
fn PaintableFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PaintableFactory__initFields this)
# jsig PaintableFactory__new_0 -> i64
fn PaintableFactory__new_0 ()
    returning i64
    (PaintableFactory__clinit)
    local this : i64 = (jnew (deref jcid_PaintableFactory) (deref jsize_PaintableFactory))
    (PaintableFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PaintableFactory__m_getInstance_0 i64 -> i64
fn PaintableFactory__m_getInstance_0 (this)
    returning i64
    let this = (jI this)
    return (NullPaintable__s_getInstance_0)

