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
# jpackage org.allbinary.game.configuration.persistance
# jclass GamePersistanceStrings extends Object
# jfield GamePersistanceStrings SAVED_GAME_RECORD_ID SAVED_GAME_CONFIGURATION_RECORD_ID DEFAULT_INPUT_MAPPING_RECORD_ID SAVED_INPUT_CONFIGURATION_RECORD_ID
global GamePersistanceStrings__sinit = 0:i64
global GamePersistanceStrings__sv_instance = 0:i64
# jsig GamePersistanceStrings__sget_instance -> i64
fn GamePersistanceStrings__sget_instance ()
    returning i64
    (GamePersistanceStrings__clinit)
    return (deref GamePersistanceStrings__sv_instance)
# jsig GamePersistanceStrings__sset_instance i64 -> i64
fn GamePersistanceStrings__sset_instance (v)
    returning i64
    let v = (jI v)
    (GamePersistanceStrings__clinit)
    GamePersistanceStrings__sv_instance = v
    return v
# jsig GamePersistanceStrings__clinit -> i64
fn GamePersistanceStrings__clinit ()
    returning i64
    if ((deref GamePersistanceStrings__sinit) != 0:i64)
        return 0:i64
    GamePersistanceStrings__sinit = 1:i64
    (Object__clinit)
    GamePersistanceStrings__sv_instance = (GamePersistanceStrings__new_0)
    return 0:i64
# jsig GamePersistanceStrings__initFields i64 -> i64
fn GamePersistanceStrings__initFields (this)
    returning i64
    let this = (jI this)
    (GamePersistanceStrings__uset_SAVED_GAME_RECORD_ID this (jr_str "_SG"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GamePersistanceStrings__uset_SAVED_GAME_CONFIGURATION_RECORD_ID this (jr_str "_SGC"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GamePersistanceStrings__uset_DEFAULT_INPUT_MAPPING_RECORD_ID this (jr_str "_DIM"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GamePersistanceStrings__uset_SAVED_INPUT_CONFIGURATION_RECORD_ID this (jr_str "_SIC"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GamePersistanceStrings__init_0 i64 -> i64
fn GamePersistanceStrings__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GamePersistanceStrings__initFields this)
# jsig GamePersistanceStrings__new_0 -> i64
fn GamePersistanceStrings__new_0 ()
    returning i64
    (GamePersistanceStrings__clinit)
    local this : i64 = (jnew (deref jcid_GamePersistanceStrings) (deref jsize_GamePersistanceStrings))
    (GamePersistanceStrings__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GamePersistanceStrings__s_getInstance_0 -> i64
fn GamePersistanceStrings__s_getInstance_0 ()
    returning i64
    (GamePersistanceStrings__clinit)
    return (GamePersistanceStrings__sget_instance)

