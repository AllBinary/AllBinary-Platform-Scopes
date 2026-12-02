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
# jpackage org.allbinary.logic.java.characters
# jclass CharacterSetData extends Object
# jfield CharacterSetData US_ASCII ISO_8859_1 UTF_8 UTF_16 UTF_16BE UTF_16LE
global CharacterSetData__sinit = 0:i64
global CharacterSetData__sv_instance = 0:i64
# jsig CharacterSetData__sget_instance -> i64
fn CharacterSetData__sget_instance ()
    returning i64
    (CharacterSetData__clinit)
    return (deref CharacterSetData__sv_instance)
# jsig CharacterSetData__sset_instance i64 -> i64
fn CharacterSetData__sset_instance (v)
    returning i64
    let v = (jI v)
    (CharacterSetData__clinit)
    CharacterSetData__sv_instance = v
    return v
# jsig CharacterSetData__clinit -> i64
fn CharacterSetData__clinit ()
    returning i64
    if ((deref CharacterSetData__sinit) != 0:i64)
        return 0:i64
    CharacterSetData__sinit = 1:i64
    (Object__clinit)
    CharacterSetData__sv_instance = (CharacterSetData__new_0)
    return 0:i64
# jsig CharacterSetData__initFields i64 -> i64
fn CharacterSetData__initFields (this)
    returning i64
    let this = (jI this)
    (CharacterSetData__uset_US_ASCII this (jr_str "US-ASCII"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CharacterSetData__uset_ISO_8859_1 this (jr_str "ISO-8859-1"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CharacterSetData__uset_UTF_8 this (jr_str "UTF-8"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CharacterSetData__uset_UTF_16 this (jr_str "UTF-16"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CharacterSetData__uset_UTF_16BE this (jr_str "UTF-16BE"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CharacterSetData__uset_UTF_16LE this (jr_str "UTF-16LE"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CharacterSetData__s_getInstance_0 -> i64
fn CharacterSetData__s_getInstance_0 ()
    returning i64
    (CharacterSetData__clinit)
    return (CharacterSetData__sget_instance)
# jsig CharacterSetData__init_0 i64 -> i64
fn CharacterSetData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CharacterSetData__initFields this)
    return 0:i64
# jsig CharacterSetData__new_0 -> i64
fn CharacterSetData__new_0 ()
    returning i64
    (CharacterSetData__clinit)
    local this : i64 = (jnew (deref jcid_CharacterSetData) (deref jsize_CharacterSetData))
    (CharacterSetData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

