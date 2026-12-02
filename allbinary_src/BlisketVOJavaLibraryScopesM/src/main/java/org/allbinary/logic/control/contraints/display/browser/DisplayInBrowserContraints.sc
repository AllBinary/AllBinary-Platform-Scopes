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
# jpackage org.allbinary.logic.control.contraints.display.browser
# jclass DisplayInBrowserContraints extends Object implements DisplayInBrowserContraintsInterface
# jfield DisplayInBrowserContraints frameable mountable quickFrameable mountedLink
global DisplayInBrowserContraints__sinit = 0:i64
# jsig DisplayInBrowserContraints__clinit -> i64
fn DisplayInBrowserContraints__clinit ()
    returning i64
    if ((deref DisplayInBrowserContraints__sinit) != 0:i64)
        return 0:i64
    DisplayInBrowserContraints__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig DisplayInBrowserContraints__initFields i64 -> i64
fn DisplayInBrowserContraints__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DisplayInBrowserContraints__init_1 i64 i64 -> i64
fn DisplayInBrowserContraints__init_1 (this p_node)
    returning i64
    let this = (jI this)
    let p_node = (jI p_node)
    local l_node : i64 = p_node
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayInBrowserContraints__initFields this)
    return 0:i64
# jsig DisplayInBrowserContraints__new_1 i64 -> i64
fn DisplayInBrowserContraints__new_1 (p_node)
    returning i64
    let p_node = (jI p_node)
    (DisplayInBrowserContraints__clinit)
    local this : i64 = (jnew (deref jcid_DisplayInBrowserContraints) (deref jsize_DisplayInBrowserContraints))
    (DisplayInBrowserContraints__init_1 (deref this) p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DisplayInBrowserContraints__m_isMountable_0 i64 -> i64
fn DisplayInBrowserContraints__m_isMountable_0 (this)
    returning i64
    let this = (jI this)
    return (DisplayInBrowserContraints__uget_mountable this)
# jsig DisplayInBrowserContraints__m_setMountable_1__pZ i64 i64 -> i64
fn DisplayInBrowserContraints__m_setMountable_1__pZ (this p_mountable)
    returning i64
    let this = (jI this)
    let p_mountable = (jI p_mountable)
    local l_mountable : i64 = p_mountable
    (DisplayInBrowserContraints__uset_mountable this (deref l_mountable))
    return 0:i64
# jsig DisplayInBrowserContraints__m_isFrameable_0 i64 -> i64
fn DisplayInBrowserContraints__m_isFrameable_0 (this)
    returning i64
    let this = (jI this)
    return (DisplayInBrowserContraints__uget_frameable this)
# jsig DisplayInBrowserContraints__m_setFrameable_1__pZ i64 i64 -> i64
fn DisplayInBrowserContraints__m_setFrameable_1__pZ (this p_frameable)
    returning i64
    let this = (jI this)
    let p_frameable = (jI p_frameable)
    local l_frameable : i64 = p_frameable
    (DisplayInBrowserContraints__uset_frameable this (deref l_frameable))
    return 0:i64
# jsig DisplayInBrowserContraints__m_isQuickFrameable_0 i64 -> i64
fn DisplayInBrowserContraints__m_isQuickFrameable_0 (this)
    returning i64
    let this = (jI this)
    return (DisplayInBrowserContraints__uget_quickFrameable this)
# jsig DisplayInBrowserContraints__m_setQuickFrameable_1__pZ i64 i64 -> i64
fn DisplayInBrowserContraints__m_setQuickFrameable_1__pZ (this p_quickFrameable)
    returning i64
    let this = (jI this)
    let p_quickFrameable = (jI p_quickFrameable)
    local l_quickFrameable : i64 = p_quickFrameable
    (DisplayInBrowserContraints__uset_quickFrameable this (deref l_quickFrameable))
    return 0:i64
# jsig DisplayInBrowserContraints__m_getMountedLink_0 i64 -> i64
fn DisplayInBrowserContraints__m_getMountedLink_0 (this)
    returning i64
    let this = (jI this)
    return (DisplayInBrowserContraints__uget_mountedLink this)
# jsig DisplayInBrowserContraints__m_setMountedLink_1__pS i64 i64 -> i64
fn DisplayInBrowserContraints__m_setMountedLink_1__pS (this p_mountedLink)
    returning i64
    let this = (jI this)
    let p_mountedLink = (jI p_mountedLink)
    local l_mountedLink : i64 = p_mountedLink
    (DisplayInBrowserContraints__uset_mountedLink this (deref l_mountedLink))
    return 0:i64

