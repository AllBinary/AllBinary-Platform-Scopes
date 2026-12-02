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
# jclass PersistanceStrings extends Object
# jfield PersistanceStrings SAVING NUMBER_OF_RECORDS LOADING_ID LOAD_ALL DELETING_WITH_ID CLOSING_RECORDSTORE NOT_SAVING ERROR_LOADING ERROR_LOADING_ID ID GAME_ACTION_INPUT
global PersistanceStrings__sinit = 0:i64
global PersistanceStrings__sv_instance = 0:i64
# jsig PersistanceStrings__sget_instance -> i64
fn PersistanceStrings__sget_instance ()
    returning i64
    (PersistanceStrings__clinit)
    return (deref PersistanceStrings__sv_instance)
# jsig PersistanceStrings__sset_instance i64 -> i64
fn PersistanceStrings__sset_instance (v)
    returning i64
    let v = (jI v)
    (PersistanceStrings__clinit)
    PersistanceStrings__sv_instance = v
    return v
# jsig PersistanceStrings__clinit -> i64
fn PersistanceStrings__clinit ()
    returning i64
    if ((deref PersistanceStrings__sinit) != 0:i64)
        return 0:i64
    PersistanceStrings__sinit = 1:i64
    (Object__clinit)
    PersistanceStrings__sv_instance = (PersistanceStrings__new_0)
    return 0:i64
# jsig PersistanceStrings__initFields i64 -> i64
fn PersistanceStrings__initFields (this)
    returning i64
    let this = (jI this)
    (PersistanceStrings__uset_SAVING this (jr_str "Saving: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PersistanceStrings__uset_NUMBER_OF_RECORDS this (jr_str "Number of records: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PersistanceStrings__uset_LOADING_ID this (jr_str "Loading data with id: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PersistanceStrings__uset_LOAD_ALL this (jr_str "loadAll"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PersistanceStrings__uset_DELETING_WITH_ID this (jr_str "Deleting data with id: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PersistanceStrings__uset_CLOSING_RECORDSTORE this (jr_str "Closing RecordStore"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PersistanceStrings__uset_NOT_SAVING this (jr_str "Not Saving: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PersistanceStrings__uset_ERROR_LOADING this (jr_str "Error Loading gameActionInput: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PersistanceStrings__uset_ERROR_LOADING_ID this (jr_str "Error Loading id: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PersistanceStrings__uset_ID this (jr_str " id: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PersistanceStrings__uset_GAME_ACTION_INPUT this (jr_str " GameActionInput: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PersistanceStrings__init_0 i64 -> i64
fn PersistanceStrings__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PersistanceStrings__initFields this)
# jsig PersistanceStrings__new_0 -> i64
fn PersistanceStrings__new_0 ()
    returning i64
    (PersistanceStrings__clinit)
    local this : i64 = (jnew (deref jcid_PersistanceStrings) (deref jsize_PersistanceStrings))
    (PersistanceStrings__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PersistanceStrings__s_getInstance_0 -> i64
fn PersistanceStrings__s_getInstance_0 ()
    returning i64
    (PersistanceStrings__clinit)
    return (PersistanceStrings__sget_instance)

