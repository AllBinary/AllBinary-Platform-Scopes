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
# jpackage org.allbinary.graphics
# jclass Anchor extends Object
global Anchor__sinit = 0:i64
global Anchor__sv_TOP_LEFT = 0:i64
# jsig Anchor__sget_TOP_LEFT -> i64
fn Anchor__sget_TOP_LEFT ()
    returning i64
    (Anchor__clinit)
    return (deref Anchor__sv_TOP_LEFT)
# jsig Anchor__sset_TOP_LEFT i64 -> i64
fn Anchor__sset_TOP_LEFT (v)
    returning i64
    let v = (jI v)
    (Anchor__clinit)
    Anchor__sv_TOP_LEFT = v
    return v
# jsig Anchor__clinit -> i64
fn Anchor__clinit ()
    returning i64
    if ((deref Anchor__sinit) != 0:i64)
        return 0:i64
    Anchor__sinit = 1:i64
    (Object__clinit)
    Anchor__sv_TOP_LEFT = ((Graphics__sget_TOP) & (Graphics__sget_LEFT))
    return 0:i64
# jsig Anchor__initFields i64 -> i64
fn Anchor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Anchor__init_0 i64 -> i64
fn Anchor__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (Anchor__initFields this)
# jsig Anchor__new_0 -> i64
fn Anchor__new_0 ()
    returning i64
    (Anchor__clinit)
    local this : i64 = (jnew (deref jcid_Anchor) (deref jsize_Anchor))
    (Anchor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

