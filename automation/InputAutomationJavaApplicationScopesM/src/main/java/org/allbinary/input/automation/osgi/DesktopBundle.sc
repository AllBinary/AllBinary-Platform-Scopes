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
# jpackage org.allbinary.input.automation.osgi
# jclass DesktopBundle extends Object
# jfield DesktopBundle bundle
global DesktopBundle__sinit = 0:i64
global DesktopBundle__sv_DESKTOP_SYMBOLIC_NAME = 0:i64
# jsig DesktopBundle__sget_DESKTOP_SYMBOLIC_NAME -> i64
fn DesktopBundle__sget_DESKTOP_SYMBOLIC_NAME ()
    returning i64
    (DesktopBundle__clinit)
    return (deref DesktopBundle__sv_DESKTOP_SYMBOLIC_NAME)
# jsig DesktopBundle__sset_DESKTOP_SYMBOLIC_NAME i64 -> i64
fn DesktopBundle__sset_DESKTOP_SYMBOLIC_NAME (v)
    returning i64
    let v = (jI v)
    (DesktopBundle__clinit)
    DesktopBundle__sv_DESKTOP_SYMBOLIC_NAME = v
    return v
# jsig DesktopBundle__clinit -> i64
fn DesktopBundle__clinit ()
    returning i64
    if ((deref DesktopBundle__sinit) != 0:i64)
        return 0:i64
    DesktopBundle__sinit = 1:i64
    (Object__clinit)
    DesktopBundle__sv_DESKTOP_SYMBOLIC_NAME = (jr_str "org.knopflerfish.bundle.desktop")
    return 0:i64
# jsig DesktopBundle__initFields i64 -> i64
fn DesktopBundle__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DesktopBundle__init_0 i64 -> i64
fn DesktopBundle__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DesktopBundle__initFields this)
    local l_bundleContext : i64 = (InputAutomationBundleActivator__s_getBundleContext_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_bundleContext) != 0:i64)))
        local l_bundleArray : i64 = (jm_getBundles_0 (deref l_bundleContext))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N67271 : bool = true
        loop ()
            if (not (deref jfirst_N67271))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N67271 = false
            if (not (jt (jb ((deref l_index) < (jr_alen (deref l_bundleArray))))))
                break;
            local l_bundle : i64 = (jr_aget (deref l_bundleArray) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            local l_symbolicName : i64 = (jm_getSymbolicName_0 (deref l_bundle))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jm_compareTo_1__hS (deref l_symbolicName) (DesktopBundle__sget_DESKTOP_SYMBOLIC_NAME)) == 0:i64)))
                (DesktopBundle__uset_bundle this (deref l_bundle))
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        local l_textJDialog : i64 = (BasicTextJDialog__new_1 (jr_str "BundlContext is Null"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setVisible_1__hZ (deref l_textJDialog) 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig DesktopBundle__new_0 -> i64
fn DesktopBundle__new_0 ()
    returning i64
    (DesktopBundle__clinit)
    local this : i64 = (jnew (deref jcid_DesktopBundle) (deref jsize_DesktopBundle))
    (DesktopBundle__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DesktopBundle__m_start_0 i64 -> i64
fn DesktopBundle__m_start_0 (this)
    returning i64
    let this = (jI this)
    (jm_start_0 (DesktopBundle__uget_bundle this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

