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
# jpackage org.allbinary.logic.java.character
# jclass CharacterSet extends Object
global CharacterSet__sinit = 0:i64
# jsig CharacterSet__clinit -> i64
fn CharacterSet__clinit ()
    returning i64
    if ((deref CharacterSet__sinit) != 0:i64)
        return 0:i64
    CharacterSet__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CharacterSet__initFields i64 -> i64
fn CharacterSet__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CharacterSet__init_0 i64 -> i64
fn CharacterSet__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CharacterSet__initFields this)
    return 0:i64
# jsig CharacterSet__new_0 -> i64
fn CharacterSet__new_0 ()
    returning i64
    (CharacterSet__clinit)
    local this : i64 = (jnew (deref jcid_CharacterSet) (deref jsize_CharacterSet))
    (CharacterSet__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CharacterSet__m_toString_0 i64 -> i64
fn CharacterSet__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jr_str "Default Character Set: Empty Implementation")

