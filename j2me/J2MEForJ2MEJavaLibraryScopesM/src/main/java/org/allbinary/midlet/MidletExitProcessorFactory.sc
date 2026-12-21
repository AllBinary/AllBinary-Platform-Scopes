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
# jpackage org.allbinary.midlet
# jclass MidletExitProcessorFactory extends Object
global MidletExitProcessorFactory__sinit = 0:i64
global MidletExitProcessorFactory__sv_instance = 0:i64
# jsig MidletExitProcessorFactory__sget_instance -> i64
fn MidletExitProcessorFactory__sget_instance ()
    returning i64
    (MidletExitProcessorFactory__clinit)
    return (deref MidletExitProcessorFactory__sv_instance)
# jsig MidletExitProcessorFactory__sset_instance i64 -> i64
fn MidletExitProcessorFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (MidletExitProcessorFactory__clinit)
    MidletExitProcessorFactory__sv_instance = v
    return v
# jsig MidletExitProcessorFactory__clinit -> i64
fn MidletExitProcessorFactory__clinit ()
    returning i64
    if ((deref MidletExitProcessorFactory__sinit) != 0:i64)
        return 0:i64
    MidletExitProcessorFactory__sinit = 1:i64
    (Object__clinit)
    MidletExitProcessorFactory__sv_instance = (MidletExitProcessorFactory__new_0)
    return 0:i64
# jsig MidletExitProcessorFactory__initFields i64 -> i64
fn MidletExitProcessorFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig MidletExitProcessorFactory__init_0 i64 -> i64
fn MidletExitProcessorFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (MidletExitProcessorFactory__initFields this)
# jsig MidletExitProcessorFactory__new_0 -> i64
fn MidletExitProcessorFactory__new_0 ()
    returning i64
    (MidletExitProcessorFactory__clinit)
    local this : i64 = (jnew (deref jcid_MidletExitProcessorFactory) (deref jsize_MidletExitProcessorFactory))
    (MidletExitProcessorFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig MidletExitProcessorFactory__s_getInstance_0 -> i64
fn MidletExitProcessorFactory__s_getInstance_0 ()
    returning i64
    (MidletExitProcessorFactory__clinit)
    return (MidletExitProcessorFactory__sget_instance)
# jsig MidletExitProcessorFactory__m_getExitInstance_1__pO__xMIDlet i64 i64 -> i64
fn MidletExitProcessorFactory__m_getExitInstance_1__pO__xMIDlet (this p_midlet)
    returning i64
    let this = (jI this)
    let p_midlet = (jI p_midlet)
    local l_midlet : i64 = p_midlet
    if (jt (jb ((jt (AppletUtil__s_isAppletLoader_1__hO__xMIDlet (deref l_midlet))) or (jt (J2MEUtil__s_isJ2ME_0)))))
        return (Processor__s_getInstance_0)
    else
        return (MidletExitProcessor__new_1 (deref l_midlet))

