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
# jpackage org.allbinary.graphics.form.item
# jclass CommandTextItem extends ABTextItem
# jfield CommandTextItem command
global CommandTextItem__sinit = 0:i64
# jsig CommandTextItem__clinit -> i64
fn CommandTextItem__clinit ()
    returning i64
    if ((deref CommandTextItem__sinit) != 0:i64)
        return 0:i64
    CommandTextItem__sinit = 1:i64
    (ABTextItem__clinit)
    return 0:i64
# jsig CommandTextItem__initFields i64 -> i64
fn CommandTextItem__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CommandTextItem__init_5 i64 i64 i64 i64 i64 i64 -> i64
fn CommandTextItem__init_5 (this p_command p_layout p_altText p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let this = (jI this)
    let p_command = (jI p_command)
    let p_layout = (jI p_layout)
    let p_altText = (jI p_altText)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    local l_command : i64 = p_command
    local l_layout : i64 = p_layout
    local l_altText : i64 = p_altText
    local l_backgroundBasicColor : i64 = p_backgroundBasicColor
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    (ABTextItem__init_5 this (jm_getLabel_0 (deref l_command)) (deref l_layout) (deref l_altText) (deref l_backgroundBasicColor) (deref l_foregroundBasicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommandTextItem__initFields this)
    (CommandTextItem__uset_command this (deref l_command))
    return 0:i64
# jsig CommandTextItem__new_5 i64 i64 i64 i64 i64 -> i64
fn CommandTextItem__new_5 (p_command p_layout p_altText p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let p_command = (jI p_command)
    let p_layout = (jI p_layout)
    let p_altText = (jI p_altText)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    (CommandTextItem__clinit)
    local this : i64 = (jnew (deref jcid_CommandTextItem) (deref jsize_CommandTextItem))
    (CommandTextItem__init_5 (deref this) p_command p_layout p_altText p_backgroundBasicColor p_foregroundBasicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CommandTextItem__m_isFocusable_0 i64 -> i64
fn CommandTextItem__m_isFocusable_0 (this)
    returning i64
    let this = (jI this)
    return 1:i64
# jsig CommandTextItem__m_getCommand_0 i64 -> i64
fn CommandTextItem__m_getCommand_0 (this)
    returning i64
    let this = (jI this)
    return (CommandTextItem__uget_command this)

