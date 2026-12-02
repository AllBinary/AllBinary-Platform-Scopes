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
# jclass StatePaintable extends Paintable implements StateControlledInterface
global StatePaintable__sinit = 0:i64
# jsig StatePaintable__clinit -> i64
fn StatePaintable__clinit ()
    returning i64
    if ((deref StatePaintable__sinit) != 0:i64)
        return 0:i64
    StatePaintable__sinit = 1:i64
    (Paintable__clinit)
    return 0:i64
# jsig StatePaintable__initFields i64 -> i64
fn StatePaintable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig StatePaintable__init_0 i64 -> i64
fn StatePaintable__init_0 (this)
    returning i64
    let this = (jI this)
    (Paintable__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StatePaintable__initFields this)
    return 0:i64
# jsig StatePaintable__new_0 -> i64
fn StatePaintable__new_0 ()
    returning i64
    (StatePaintable__clinit)
    local this : i64 = (jnew (deref jcid_StatePaintable) (deref jsize_StatePaintable))
    (StatePaintable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StatePaintable__m_setState_1__pI i64 i64 -> i64
fn StatePaintable__m_setState_1__pI (this p_state)
    returning i64
    let this = (jI this)
    let p_state = (jI p_state)
    local l_state : i64 = p_state
    return 0:i64

