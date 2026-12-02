#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2026 AllBinary 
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
# jpackage org.allbinary.util
# jclass ABCharacter extends Object
global ABCharacter__sinit = 0:i64
# jsig ABCharacter__clinit -> i64
fn ABCharacter__clinit ()
    returning i64
    if ((deref ABCharacter__sinit) != 0:i64)
        return 0:i64
    ABCharacter__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ABCharacter__initFields i64 -> i64
fn ABCharacter__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ABCharacter__init_0 i64 -> i64
fn ABCharacter__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ABCharacter__initFields this)
# jsig ABCharacter__new_0 -> i64
fn ABCharacter__new_0 ()
    returning i64
    (ABCharacter__clinit)
    local this : i64 = (jnew (deref jcid_ABCharacter) (deref jsize_ABCharacter))
    (ABCharacter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ABCharacter__s_toString_1__pC i64 -> i64
fn ABCharacter__s_toString_1__pC (p_ch)
    returning i64
    let p_ch = (jI p_ch)
    (ABCharacter__clinit)
    local l_ch : i64 = p_ch
    return (jr_strOfChar (deref l_ch))

