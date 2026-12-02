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
# jpackage org.allbinary.math
# jclass PositionStrings extends Object
# jfield PositionStrings X Y X_LABEL Y_LABEL Z_LABEL DX_LABEL DY_LABEL DZ_LABEL
global PositionStrings__sinit = 0:i64
global PositionStrings__sv_instance = 0:i64
# jsig PositionStrings__sget_instance -> i64
fn PositionStrings__sget_instance ()
    returning i64
    (PositionStrings__clinit)
    return (deref PositionStrings__sv_instance)
# jsig PositionStrings__sset_instance i64 -> i64
fn PositionStrings__sset_instance (v)
    returning i64
    let v = (jI v)
    (PositionStrings__clinit)
    PositionStrings__sv_instance = v
    return v
# jsig PositionStrings__clinit -> i64
fn PositionStrings__clinit ()
    returning i64
    if ((deref PositionStrings__sinit) != 0:i64)
        return 0:i64
    PositionStrings__sinit = 1:i64
    (Object__clinit)
    PositionStrings__sv_instance = (PositionStrings__new_0)
    return 0:i64
# jsig PositionStrings__initFields i64 -> i64
fn PositionStrings__initFields (this)
    returning i64
    let this = (jI this)
    (PositionStrings__uset_X this (jr_str "x"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PositionStrings__uset_Y this (jr_str "y"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PositionStrings__uset_X_LABEL this (jr_str "x: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PositionStrings__uset_Y_LABEL this (jr_str "y: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PositionStrings__uset_Z_LABEL this (jr_str "z: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PositionStrings__uset_DX_LABEL this (jr_str "dx: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PositionStrings__uset_DY_LABEL this (jr_str "dy: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PositionStrings__uset_DZ_LABEL this (jr_str "dz: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PositionStrings__init_0 i64 -> i64
fn PositionStrings__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PositionStrings__initFields this)
# jsig PositionStrings__new_0 -> i64
fn PositionStrings__new_0 ()
    returning i64
    (PositionStrings__clinit)
    local this : i64 = (jnew (deref jcid_PositionStrings) (deref jsize_PositionStrings))
    (PositionStrings__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PositionStrings__s_getInstance_0 -> i64
fn PositionStrings__s_getInstance_0 ()
    returning i64
    (PositionStrings__clinit)
    return (PositionStrings__sget_instance)

