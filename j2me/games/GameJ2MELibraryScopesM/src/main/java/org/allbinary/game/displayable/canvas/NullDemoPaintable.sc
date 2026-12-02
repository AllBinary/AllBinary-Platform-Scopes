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
# jpackage org.allbinary.game.displayable.canvas
# jclass NullDemoPaintable extends Object implements DemoPaintableInterface
global NullDemoPaintable__sinit = 0:i64
global NullDemoPaintable__sv_NULL_DEMO_PAINTABLE = 0:i64
# jsig NullDemoPaintable__sget_NULL_DEMO_PAINTABLE -> i64
fn NullDemoPaintable__sget_NULL_DEMO_PAINTABLE ()
    returning i64
    (NullDemoPaintable__clinit)
    return (deref NullDemoPaintable__sv_NULL_DEMO_PAINTABLE)
# jsig NullDemoPaintable__sset_NULL_DEMO_PAINTABLE i64 -> i64
fn NullDemoPaintable__sset_NULL_DEMO_PAINTABLE (v)
    returning i64
    let v = (jI v)
    (NullDemoPaintable__clinit)
    NullDemoPaintable__sv_NULL_DEMO_PAINTABLE = v
    return v
# jsig NullDemoPaintable__clinit -> i64
fn NullDemoPaintable__clinit ()
    returning i64
    if ((deref NullDemoPaintable__sinit) != 0:i64)
        return 0:i64
    NullDemoPaintable__sinit = 1:i64
    (Object__clinit)
    NullDemoPaintable__sv_NULL_DEMO_PAINTABLE = (NullDemoPaintable__new_0)
    return 0:i64
# jsig NullDemoPaintable__initFields i64 -> i64
fn NullDemoPaintable__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullDemoPaintable__init_0 i64 -> i64
fn NullDemoPaintable__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullDemoPaintable__initFields this)
# jsig NullDemoPaintable__new_0 -> i64
fn NullDemoPaintable__new_0 ()
    returning i64
    (NullDemoPaintable__clinit)
    local this : i64 = (jnew (deref jcid_NullDemoPaintable) (deref jsize_NullDemoPaintable))
    (NullDemoPaintable__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullDemoPaintable__m_showGamePaintable_0 i64 -> i64
fn NullDemoPaintable__m_showGamePaintable_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

