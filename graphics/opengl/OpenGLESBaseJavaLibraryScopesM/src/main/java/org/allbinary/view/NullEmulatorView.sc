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
# jpackage org.allbinary.view
# jclass NullEmulatorView extends Object implements EmulatorViewInterface
global NullEmulatorView__sinit = 0:i64
global NullEmulatorView__sv_NULL_EMULATOR_VIEW = 0:i64
# jsig NullEmulatorView__sget_NULL_EMULATOR_VIEW -> i64
fn NullEmulatorView__sget_NULL_EMULATOR_VIEW ()
    returning i64
    (NullEmulatorView__clinit)
    return (deref NullEmulatorView__sv_NULL_EMULATOR_VIEW)
# jsig NullEmulatorView__sset_NULL_EMULATOR_VIEW i64 -> i64
fn NullEmulatorView__sset_NULL_EMULATOR_VIEW (v)
    returning i64
    let v = (jI v)
    (NullEmulatorView__clinit)
    NullEmulatorView__sv_NULL_EMULATOR_VIEW = v
    return v
# jsig NullEmulatorView__clinit -> i64
fn NullEmulatorView__clinit ()
    returning i64
    if ((deref NullEmulatorView__sinit) != 0:i64)
        return 0:i64
    NullEmulatorView__sinit = 1:i64
    (Object__clinit)
    NullEmulatorView__sv_NULL_EMULATOR_VIEW = (NullEmulatorView__new_0)
    return 0:i64
# jsig NullEmulatorView__initFields i64 -> i64
fn NullEmulatorView__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig NullEmulatorView__init_0 i64 -> i64
fn NullEmulatorView__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (NullEmulatorView__initFields this)
# jsig NullEmulatorView__new_0 -> i64
fn NullEmulatorView__new_0 ()
    returning i64
    (NullEmulatorView__clinit)
    local this : i64 = (jnew (deref jcid_NullEmulatorView) (deref jsize_NullEmulatorView))
    (NullEmulatorView__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig NullEmulatorView__m_setMidlet_1__pO__xMIDlet i64 i64 -> i64
fn NullEmulatorView__m_setMidlet_1__pO__xMIDlet (this p_midlet)
    returning i64
    let this = (jI this)
    let p_midlet = (jI p_midlet)
    local l_midlet : i64 = p_midlet
    return 0:i64
# jsig NullEmulatorView__m_onEmulatorInitComplete_1__pO__xAny i64 i64 -> i64
fn NullEmulatorView__m_onEmulatorInitComplete_1__pO__xAny (this p_midletActivity)
    returning i64
    let this = (jI this)
    let p_midletActivity = (jI p_midletActivity)
    local l_midletActivity : i64 = p_midletActivity
    return 0:i64
# jsig NullEmulatorView__m_onSetDisplayable_1__pO__xDisplayable i64 i64 -> i64
fn NullEmulatorView__m_onSetDisplayable_1__pO__xDisplayable (this p_displayable)
    returning i64
    let this = (jI this)
    let p_displayable = (jI p_displayable)
    local l_displayable : i64 = p_displayable
    return 0:i64

