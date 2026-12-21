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
# jpackage org.allbinary.graphics.displayable.screen
# jclass AboutCommandProcessor extends Object
global AboutCommandProcessor__sinit = 0:i64
global AboutCommandProcessor__sv_instance = 0:i64
# jsig AboutCommandProcessor__sget_instance -> i64
fn AboutCommandProcessor__sget_instance ()
    returning i64
    (AboutCommandProcessor__clinit)
    return (deref AboutCommandProcessor__sv_instance)
# jsig AboutCommandProcessor__sset_instance i64 -> i64
fn AboutCommandProcessor__sset_instance (v)
    returning i64
    let v = (jI v)
    (AboutCommandProcessor__clinit)
    AboutCommandProcessor__sv_instance = v
    return v
# jsig AboutCommandProcessor__clinit -> i64
fn AboutCommandProcessor__clinit ()
    returning i64
    if ((deref AboutCommandProcessor__sinit) != 0:i64)
        return 0:i64
    AboutCommandProcessor__sinit = 1:i64
    (Object__clinit)
    AboutCommandProcessor__sv_instance = (AboutCommandProcessor__new_0)
    return 0:i64
# jsig AboutCommandProcessor__initFields i64 -> i64
fn AboutCommandProcessor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AboutCommandProcessor__init_0 i64 -> i64
fn AboutCommandProcessor__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AboutCommandProcessor__initFields this)
# jsig AboutCommandProcessor__new_0 -> i64
fn AboutCommandProcessor__new_0 ()
    returning i64
    (AboutCommandProcessor__clinit)
    local this : i64 = (jnew (deref jcid_AboutCommandProcessor) (deref jsize_AboutCommandProcessor))
    (AboutCommandProcessor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AboutCommandProcessor__s_getInstance_0 -> i64
fn AboutCommandProcessor__s_getInstance_0 ()
    returning i64
    (AboutCommandProcessor__clinit)
    return (AboutCommandProcessor__sget_instance)
# jsig AboutCommandProcessor__m_process_3__pOOO__xCommandListener_Command_Canvas i64 i64 i64 i64 -> i64
fn AboutCommandProcessor__m_process_3__pOOO__xCommandListener_Command_Canvas (this p_midletCommandListener p_command p_canvas)
    returning i64
    let this = (jI this)
    let p_midletCommandListener = (jI p_midletCommandListener)
    let p_command = (jI p_command)
    let p_canvas = (jI p_canvas)
    local l_midletCommandListener : i64 = p_midletCommandListener
    local l_command : i64 = p_command
    local l_canvas : i64 = p_canvas
    (jm_commandAction_2__hOO__xCommand_Canvas (deref l_midletCommandListener) (deref l_command) (deref l_canvas))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

