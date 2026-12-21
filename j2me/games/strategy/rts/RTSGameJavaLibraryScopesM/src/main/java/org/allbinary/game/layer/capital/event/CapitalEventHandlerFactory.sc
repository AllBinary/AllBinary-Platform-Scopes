#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2003 AllBinary 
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
# jpackage org.allbinary.game.layer.capital.event
# jclass CapitalEventHandlerFactory extends Object
global CapitalEventHandlerFactory__sinit = 0:i64
global CapitalEventHandlerFactory__sv_capitalEventHandlerArray = 0:i64
# jsig CapitalEventHandlerFactory__sget_capitalEventHandlerArray -> i64
fn CapitalEventHandlerFactory__sget_capitalEventHandlerArray ()
    returning i64
    (CapitalEventHandlerFactory__clinit)
    return (deref CapitalEventHandlerFactory__sv_capitalEventHandlerArray)
# jsig CapitalEventHandlerFactory__sset_capitalEventHandlerArray i64 -> i64
fn CapitalEventHandlerFactory__sset_capitalEventHandlerArray (v)
    returning i64
    let v = (jI v)
    (CapitalEventHandlerFactory__clinit)
    CapitalEventHandlerFactory__sv_capitalEventHandlerArray = v
    return v
# jsig CapitalEventHandlerFactory__clinit -> i64
fn CapitalEventHandlerFactory__clinit ()
    returning i64
    if ((deref CapitalEventHandlerFactory__sinit) != 0:i64)
        return 0:i64
    CapitalEventHandlerFactory__sinit = 1:i64
    (Object__clinit)
    CapitalEventHandlerFactory__sv_capitalEventHandlerArray = (jr_newArray 10:i64)
    local l_index : i64 = (ji ((jr_alen (CapitalEventHandlerFactory__sget_capitalEventHandlerArray)) - 1:i64))
    local jfirst_N68855 : bool = true
    loop ()
        if (not (deref jfirst_N68855))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N68855 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        (jr_aset (CapitalEventHandlerFactory__sget_capitalEventHandlerArray) (deref l_index) (CapitalEventHandler__new_0))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CapitalEventHandlerFactory__initFields i64 -> i64
fn CapitalEventHandlerFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CapitalEventHandlerFactory__init_0 i64 -> i64
fn CapitalEventHandlerFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CapitalEventHandlerFactory__initFields this)
# jsig CapitalEventHandlerFactory__new_0 -> i64
fn CapitalEventHandlerFactory__new_0 ()
    returning i64
    (CapitalEventHandlerFactory__clinit)
    local this : i64 = (jnew (deref jcid_CapitalEventHandlerFactory) (deref jsize_CapitalEventHandlerFactory))
    (CapitalEventHandlerFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CapitalEventHandlerFactory__s_getInstance_1__pO i64 -> i64
fn CapitalEventHandlerFactory__s_getInstance_1__pO (p_groupInterface)
    returning i64
    let p_groupInterface = (jI p_groupInterface)
    (CapitalEventHandlerFactory__clinit)
    local l_groupInterface : i64 = p_groupInterface
    local l_groupId : i64 = (jm_getGroupId_0 (deref l_groupInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jr_aget (CapitalEventHandlerFactory__sget_capitalEventHandlerArray) (deref l_groupId))
# jsig CapitalEventHandlerFactory__s_removeAll_0 -> i64
fn CapitalEventHandlerFactory__s_removeAll_0 ()
    returning i64
    (CapitalEventHandlerFactory__clinit)
    local l_index : i64 = (ji ((jr_alen (CapitalEventHandlerFactory__sget_capitalEventHandlerArray)) - 1:i64))
    local jfirst_N69154 : bool = true
    loop ()
        if (not (deref jfirst_N69154))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N69154 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        (jm_removeAllListeners_0 (jr_aget (CapitalEventHandlerFactory__sget_capitalEventHandlerArray) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

