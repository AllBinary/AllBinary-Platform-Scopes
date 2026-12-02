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
# jpackage org.allbinary.game.graphics.hud
# jclass BasicHudFactory extends Object
# jfield BasicHudFactory DIRECTION_EXCEPTION VERTICAL HORIZONTAL BOTTOMLEFT BOTTOMRIGHT TOPLEFT TOPRIGHT BOTTOMCENTER TOPCENTER ABSOLUTE
global BasicHudFactory__sinit = 0:i64
global BasicHudFactory__sv_instance = 0:i64
# jsig BasicHudFactory__sget_instance -> i64
fn BasicHudFactory__sget_instance ()
    returning i64
    (BasicHudFactory__clinit)
    return (deref BasicHudFactory__sv_instance)
# jsig BasicHudFactory__sset_instance i64 -> i64
fn BasicHudFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (BasicHudFactory__clinit)
    BasicHudFactory__sv_instance = v
    return v
# jsig BasicHudFactory__clinit -> i64
fn BasicHudFactory__clinit ()
    returning i64
    if ((deref BasicHudFactory__sinit) != 0:i64)
        return 0:i64
    BasicHudFactory__sinit = 1:i64
    (Object__clinit)
    BasicHudFactory__sv_instance = (BasicHudFactory__new_0)
    return 0:i64
# jsig BasicHudFactory__initFields i64 -> i64
fn BasicHudFactory__initFields (this)
    returning i64
    let this = (jI this)
    (BasicHudFactory__uset_DIRECTION_EXCEPTION this (jr_str "Only Horizontal Direction is Allowed Currently"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicHudFactory__uset_VERTICAL this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicHudFactory__uset_HORIZONTAL this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicHudFactory__uset_BOTTOMLEFT this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicHudFactory__uset_BOTTOMRIGHT this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicHudFactory__uset_TOPLEFT this 2:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicHudFactory__uset_TOPRIGHT this 3:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicHudFactory__uset_BOTTOMCENTER this 4:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicHudFactory__uset_TOPCENTER this 5:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicHudFactory__uset_ABSOLUTE this 6:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicHudFactory__s_getInstance_0 -> i64
fn BasicHudFactory__s_getInstance_0 ()
    returning i64
    (BasicHudFactory__clinit)
    return (BasicHudFactory__sget_instance)
# jsig BasicHudFactory__init_0 i64 -> i64
fn BasicHudFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicHudFactory__initFields this)
    return 0:i64
# jsig BasicHudFactory__new_0 -> i64
fn BasicHudFactory__new_0 ()
    returning i64
    (BasicHudFactory__clinit)
    local this : i64 = (jnew (deref jcid_BasicHudFactory) (deref jsize_BasicHudFactory))
    (BasicHudFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

