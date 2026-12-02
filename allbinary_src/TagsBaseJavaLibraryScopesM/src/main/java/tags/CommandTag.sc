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
# jpackage tags
# jclass CommandTag extends CustomTagSupport
# jfield CommandTag tagStrings command
global CommandTag__sinit = 0:i64
# jsig CommandTag__clinit -> i64
fn CommandTag__clinit ()
    returning i64
    if ((deref CommandTag__sinit) != 0:i64)
        return 0:i64
    CommandTag__sinit = 1:i64
    (CustomTagSupport__clinit)
    return 0:i64
# jsig CommandTag__initFields i64 -> i64
fn CommandTag__initFields (this)
    returning i64
    let this = (jI this)
    (CommandTag__uset_tagStrings this (TagStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CommandTag__init_0 i64 -> i64
fn CommandTag__init_0 (this)
    returning i64
    let this = (jI this)
    (CustomTagSupport__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommandTag__initFields this)
    return 0:i64
# jsig CommandTag__new_0 -> i64
fn CommandTag__new_0 ()
    returning i64
    (CommandTag__clinit)
    local this : i64 = (jnew (deref jcid_CommandTag) (deref jsize_CommandTag))
    (CommandTag__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CommandTag__m_setCommand_1__pS i64 i64 -> i64
fn CommandTag__m_setCommand_1__pS (this p_command)
    returning i64
    let this = (jI this)
    let p_command = (jI p_command)
    local l_command : i64 = p_command
    (CommandTag__uset_command this (deref l_command))
    return 0:i64
# jsig CommandTag__m_getCommand_0 i64 -> i64
fn CommandTag__m_getCommand_0 (this)
    returning i64
    let this = (jI this)
    return (CommandTag__uget_command this)

