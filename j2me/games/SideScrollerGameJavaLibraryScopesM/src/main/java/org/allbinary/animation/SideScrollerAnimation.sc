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
# jpackage org.allbinary.animation
# jclass SideScrollerAnimation extends Object
global SideScrollerAnimation__sinit = 0:i64
# jsig SideScrollerAnimation__clinit -> i64
fn SideScrollerAnimation__clinit ()
    returning i64
    if ((deref SideScrollerAnimation__sinit) != 0:i64)
        return 0:i64
    SideScrollerAnimation__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig SideScrollerAnimation__initFields i64 -> i64
fn SideScrollerAnimation__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SideScrollerAnimation__init_0 i64 -> i64
fn SideScrollerAnimation__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SideScrollerAnimation__initFields this)
    return 0:i64
# jsig SideScrollerAnimation__new_0 -> i64
fn SideScrollerAnimation__new_0 ()
    returning i64
    (SideScrollerAnimation__clinit)
    local this : i64 = (jnew (deref jcid_SideScrollerAnimation) (deref jsize_SideScrollerAnimation))
    (SideScrollerAnimation__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SideScrollerAnimation__m_jump_0 i64 -> i64
fn SideScrollerAnimation__m_jump_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SideScrollerAnimation__m_walk_0 i64 -> i64
fn SideScrollerAnimation__m_walk_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SideScrollerAnimation__m_run_0 i64 -> i64
fn SideScrollerAnimation__m_run_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SideScrollerAnimation__m_crouch_0 i64 -> i64
fn SideScrollerAnimation__m_crouch_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

