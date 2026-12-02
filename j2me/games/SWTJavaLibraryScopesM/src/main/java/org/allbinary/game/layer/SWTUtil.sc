#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jpackage org.allbinary.game.layer
# jclass SWTUtil extends Object
global SWTUtil__sinit = 0:i64
global SWTUtil__sv_isSWT = 0:i64
# jsig SWTUtil__sget_isSWT -> i64
fn SWTUtil__sget_isSWT ()
    returning i64
    (SWTUtil__clinit)
    return (deref SWTUtil__sv_isSWT)
# jsig SWTUtil__sset_isSWT i64 -> i64
fn SWTUtil__sset_isSWT (v)
    returning i64
    let v = (jI v)
    (SWTUtil__clinit)
    SWTUtil__sv_isSWT = v
    return v
global SWTUtil__sv_SWT = 0:i64
# jsig SWTUtil__sget_SWT -> i64
fn SWTUtil__sget_SWT ()
    returning i64
    (SWTUtil__clinit)
    return (deref SWTUtil__sv_SWT)
# jsig SWTUtil__sset_SWT i64 -> i64
fn SWTUtil__sset_SWT (v)
    returning i64
    let v = (jI v)
    (SWTUtil__clinit)
    SWTUtil__sv_SWT = v
    return v
# jsig SWTUtil__clinit -> i64
fn SWTUtil__clinit ()
    returning i64
    if ((deref SWTUtil__sinit) != 0:i64)
        return 0:i64
    SWTUtil__sinit = 1:i64
    (Object__clinit)
    SWTUtil__sv_isSWT = 1:i64
    SWTUtil__sv_SWT = (jr_str "SWT")
    return 0:i64
# jsig SWTUtil__initFields i64 -> i64
fn SWTUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SWTUtil__init_0 i64 -> i64
fn SWTUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (SWTUtil__initFields this)
# jsig SWTUtil__new_0 -> i64
fn SWTUtil__new_0 ()
    returning i64
    (SWTUtil__clinit)
    local this : i64 = (jnew (deref jcid_SWTUtil) (deref jsize_SWTUtil))
    (SWTUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

