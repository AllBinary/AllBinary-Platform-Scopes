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
# jclass NullJ2SEControl extends SoundControl
global NullJ2SEControl__sinit = 0:i64
# jsig NullJ2SEControl__clinit -> i64
fn NullJ2SEControl__clinit ()
    returning i64
    if ((deref NullJ2SEControl__sinit) != 0:i64)
        return 0:i64
    NullJ2SEControl__sinit = 1:i64
    (SoundControl__clinit)
    return 0:i64
# jsig NullJ2SEControl__initFields i64 -> i64
fn NullJ2SEControl__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullJ2SEControl__init_1 i64 i64 -> i64
fn NullJ2SEControl__init_1 (this p_type)
    returning i64
    let this = (jI this)
    let p_type = (jI p_type)
    local l_type : i64 = p_type
    (SoundControl__init_1 this (deref l_type))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (NullJ2SEControl__initFields this)
    return 0:i64
# jsig NullJ2SEControl__new_1 i64 -> i64
fn NullJ2SEControl__new_1 (p_type)
    returning i64
    let p_type = (jI p_type)
    (NullJ2SEControl__clinit)
    local this : i64 = (jnew (deref jcid_NullJ2SEControl) (deref jsize_NullJ2SEControl))
    (NullJ2SEControl__init_1 (deref this) p_type)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

