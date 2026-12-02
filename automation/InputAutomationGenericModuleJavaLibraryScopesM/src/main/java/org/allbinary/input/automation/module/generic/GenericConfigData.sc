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
# jpackage org.allbinary.input.automation.module.generic
# jclass GenericConfigData extends Object
global GenericConfigData__sinit = 0:i64
global GenericConfigData__sv_RELATIVE_PATH = 0:i64
# jsig GenericConfigData__sget_RELATIVE_PATH -> i64
fn GenericConfigData__sget_RELATIVE_PATH ()
    returning i64
    (GenericConfigData__clinit)
    return (deref GenericConfigData__sv_RELATIVE_PATH)
# jsig GenericConfigData__sset_RELATIVE_PATH i64 -> i64
fn GenericConfigData__sset_RELATIVE_PATH (v)
    returning i64
    let v = (jI v)
    (GenericConfigData__clinit)
    GenericConfigData__sv_RELATIVE_PATH = v
    return v
global GenericConfigData__sv_CONFIG_PATH = 0:i64
# jsig GenericConfigData__sget_CONFIG_PATH -> i64
fn GenericConfigData__sget_CONFIG_PATH ()
    returning i64
    (GenericConfigData__clinit)
    return (deref GenericConfigData__sv_CONFIG_PATH)
# jsig GenericConfigData__sset_CONFIG_PATH i64 -> i64
fn GenericConfigData__sset_CONFIG_PATH (v)
    returning i64
    let v = (jI v)
    (GenericConfigData__clinit)
    GenericConfigData__sv_CONFIG_PATH = v
    return v
global GenericConfigData__sv_MODULE_RELATIVE_PATH = 0:i64
# jsig GenericConfigData__sget_MODULE_RELATIVE_PATH -> i64
fn GenericConfigData__sget_MODULE_RELATIVE_PATH ()
    returning i64
    (GenericConfigData__clinit)
    return (deref GenericConfigData__sv_MODULE_RELATIVE_PATH)
# jsig GenericConfigData__sset_MODULE_RELATIVE_PATH i64 -> i64
fn GenericConfigData__sset_MODULE_RELATIVE_PATH (v)
    returning i64
    let v = (jI v)
    (GenericConfigData__clinit)
    GenericConfigData__sv_MODULE_RELATIVE_PATH = v
    return v
global GenericConfigData__sv_GAME_MODULE_RELATIVE_PATH = 0:i64
# jsig GenericConfigData__sget_GAME_MODULE_RELATIVE_PATH -> i64
fn GenericConfigData__sget_GAME_MODULE_RELATIVE_PATH ()
    returning i64
    (GenericConfigData__clinit)
    return (deref GenericConfigData__sv_GAME_MODULE_RELATIVE_PATH)
# jsig GenericConfigData__sset_GAME_MODULE_RELATIVE_PATH i64 -> i64
fn GenericConfigData__sset_GAME_MODULE_RELATIVE_PATH (v)
    returning i64
    let v = (jI v)
    (GenericConfigData__clinit)
    GenericConfigData__sv_GAME_MODULE_RELATIVE_PATH = v
    return v
global GenericConfigData__sv_MMO_GAME_MODULE_RELATIVE_PATH = 0:i64
# jsig GenericConfigData__sget_MMO_GAME_MODULE_RELATIVE_PATH -> i64
fn GenericConfigData__sget_MMO_GAME_MODULE_RELATIVE_PATH ()
    returning i64
    (GenericConfigData__clinit)
    return (deref GenericConfigData__sv_MMO_GAME_MODULE_RELATIVE_PATH)
# jsig GenericConfigData__sset_MMO_GAME_MODULE_RELATIVE_PATH i64 -> i64
fn GenericConfigData__sset_MMO_GAME_MODULE_RELATIVE_PATH (v)
    returning i64
    let v = (jI v)
    (GenericConfigData__clinit)
    GenericConfigData__sv_MMO_GAME_MODULE_RELATIVE_PATH = v
    return v
global GenericConfigData__sv_FREE_MMO_GAME_MODULE_RELATIVE_PATH = 0:i64
# jsig GenericConfigData__sget_FREE_MMO_GAME_MODULE_RELATIVE_PATH -> i64
fn GenericConfigData__sget_FREE_MMO_GAME_MODULE_RELATIVE_PATH ()
    returning i64
    (GenericConfigData__clinit)
    return (deref GenericConfigData__sv_FREE_MMO_GAME_MODULE_RELATIVE_PATH)
# jsig GenericConfigData__sset_FREE_MMO_GAME_MODULE_RELATIVE_PATH i64 -> i64
fn GenericConfigData__sset_FREE_MMO_GAME_MODULE_RELATIVE_PATH (v)
    returning i64
    let v = (jI v)
    (GenericConfigData__clinit)
    GenericConfigData__sv_FREE_MMO_GAME_MODULE_RELATIVE_PATH = v
    return v
# jsig GenericConfigData__clinit -> i64
fn GenericConfigData__clinit ()
    returning i64
    if ((deref GenericConfigData__sinit) != 0:i64)
        return 0:i64
    GenericConfigData__sinit = 1:i64
    (Object__clinit)
    GenericConfigData__sv_RELATIVE_PATH = (jr_str "./")
    GenericConfigData__sv_CONFIG_PATH = (jr_str "modules/configs/")
    GenericConfigData__sv_MODULE_RELATIVE_PATH = (jr_concat (jr_concat (GenericConfigData__sget_RELATIVE_PATH) (GenericConfigData__sget_CONFIG_PATH)) (jr_str "allbinary/input/automation/module/"))
    GenericConfigData__sv_GAME_MODULE_RELATIVE_PATH = (jr_concat (GenericConfigData__sget_MODULE_RELATIVE_PATH) (jr_str "game/"))
    GenericConfigData__sv_MMO_GAME_MODULE_RELATIVE_PATH = (jr_concat (GenericConfigData__sget_GAME_MODULE_RELATIVE_PATH) (jr_str "mmog/"))
    GenericConfigData__sv_FREE_MMO_GAME_MODULE_RELATIVE_PATH = (jr_str "free/")
    return 0:i64
# jsig GenericConfigData__initFields i64 -> i64
fn GenericConfigData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GenericConfigData__init_0 i64 -> i64
fn GenericConfigData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GenericConfigData__initFields this)
    return 0:i64
# jsig GenericConfigData__new_0 -> i64
fn GenericConfigData__new_0 ()
    returning i64
    (GenericConfigData__clinit)
    local this : i64 = (jnew (deref jcid_GenericConfigData) (deref jsize_GenericConfigData))
    (GenericConfigData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

