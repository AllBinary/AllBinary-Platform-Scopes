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
# jpackage org.allbinary.media.audio
# jclass NullControl extends Object implements Control
global NullControl__sinit = 0:i64
# jsig NullControl__clinit -> i64
fn NullControl__clinit ()
    returning i64
    if ((deref NullControl__sinit) != 0:i64)
        return 0:i64
    NullControl__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig NullControl__initFields i64 -> i64
fn NullControl__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullControl__init_0 i64 -> i64
fn NullControl__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullControl__initFields this)
# jsig NullControl__new_0 -> i64
fn NullControl__new_0 ()
    returning i64
    (NullControl__clinit)
    local this : i64 = (jnew (deref jcid_NullControl) (deref jsize_NullControl))
    (NullControl__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

