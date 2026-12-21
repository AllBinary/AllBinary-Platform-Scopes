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
# jpackage org.allbinary
# jclass PostGameCommandFactory extends Object
global PostGameCommandFactory__sinit = 0:i64
global PostGameCommandFactory__sv_instance = 0:i64
# jsig PostGameCommandFactory__sget_instance -> i64
fn PostGameCommandFactory__sget_instance ()
    returning i64
    (PostGameCommandFactory__clinit)
    return (deref PostGameCommandFactory__sv_instance)
# jsig PostGameCommandFactory__sset_instance i64 -> i64
fn PostGameCommandFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (PostGameCommandFactory__clinit)
    PostGameCommandFactory__sv_instance = v
    return v
# jsig PostGameCommandFactory__clinit -> i64
fn PostGameCommandFactory__clinit ()
    returning i64
    if ((deref PostGameCommandFactory__sinit) != 0:i64)
        return 0:i64
    PostGameCommandFactory__sinit = 1:i64
    (Object__clinit)
    PostGameCommandFactory__sv_instance = (PostGameCommandFactory__new_0)
    return 0:i64
# jsig PostGameCommandFactory__initFields i64 -> i64
fn PostGameCommandFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PostGameCommandFactory__init_0 i64 -> i64
fn PostGameCommandFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PostGameCommandFactory__initFields this)
# jsig PostGameCommandFactory__new_0 -> i64
fn PostGameCommandFactory__new_0 ()
    returning i64
    (PostGameCommandFactory__clinit)
    local this : i64 = (jnew (deref jcid_PostGameCommandFactory) (deref jsize_PostGameCommandFactory))
    (PostGameCommandFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PostGameCommandFactory__s_getInstance_0 -> i64
fn PostGameCommandFactory__s_getInstance_0 ()
    returning i64
    (PostGameCommandFactory__clinit)
    return (PostGameCommandFactory__sget_instance)
# jsig PostGameCommandFactory__m_addCommands_1__pO__xMyCanvas i64 i64 -> i64
fn PostGameCommandFactory__m_addCommands_1__pO__xMyCanvas (this p_canvas)
    returning i64
    let this = (jI this)
    let p_canvas = (jI p_canvas)
    local l_canvas : i64 = p_canvas
    local l_operatingSystemInterface : i64 = (jm_getOperatingSystemInstance_0 (OperatingSystemFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameCommandsFactory : i64 = (GameCommandsFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jnot (jm_isOverScan_0 (deref l_operatingSystemInterface))))
        (jm_addCommand_1__hU (deref l_canvas) (jgetf_TOGGLE_KEYBOARD (deref l_gameCommandsFactory)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_addCommands_1__hO__xMyCanvas (MultiPlayerGameFeatureFactory__s_getInstance_0) (deref l_canvas))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

