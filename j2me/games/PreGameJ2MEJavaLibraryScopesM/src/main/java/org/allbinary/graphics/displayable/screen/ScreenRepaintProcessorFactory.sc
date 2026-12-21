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
# jpackage org.allbinary.graphics.displayable.screen
# jclass ScreenRepaintProcessorFactory extends Object
global ScreenRepaintProcessorFactory__sinit = 0:i64
global ScreenRepaintProcessorFactory__sv_instance = 0:i64
# jsig ScreenRepaintProcessorFactory__sget_instance -> i64
fn ScreenRepaintProcessorFactory__sget_instance ()
    returning i64
    (ScreenRepaintProcessorFactory__clinit)
    return (deref ScreenRepaintProcessorFactory__sv_instance)
# jsig ScreenRepaintProcessorFactory__sset_instance i64 -> i64
fn ScreenRepaintProcessorFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (ScreenRepaintProcessorFactory__clinit)
    ScreenRepaintProcessorFactory__sv_instance = v
    return v
# jsig ScreenRepaintProcessorFactory__clinit -> i64
fn ScreenRepaintProcessorFactory__clinit ()
    returning i64
    if ((deref ScreenRepaintProcessorFactory__sinit) != 0:i64)
        return 0:i64
    ScreenRepaintProcessorFactory__sinit = 1:i64
    (Object__clinit)
    ScreenRepaintProcessorFactory__sv_instance = (ScreenRepaintProcessorFactory__new_0)
    return 0:i64
# jsig ScreenRepaintProcessorFactory__initFields i64 -> i64
fn ScreenRepaintProcessorFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ScreenRepaintProcessorFactory__s_getInstance_0 -> i64
fn ScreenRepaintProcessorFactory__s_getInstance_0 ()
    returning i64
    (ScreenRepaintProcessorFactory__clinit)
    return (ScreenRepaintProcessorFactory__sget_instance)
# jsig ScreenRepaintProcessorFactory__init_0 i64 -> i64
fn ScreenRepaintProcessorFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScreenRepaintProcessorFactory__initFields this)
    return 0:i64
# jsig ScreenRepaintProcessorFactory__new_0 -> i64
fn ScreenRepaintProcessorFactory__new_0 ()
    returning i64
    (ScreenRepaintProcessorFactory__clinit)
    local this : i64 = (jnew (deref jcid_ScreenRepaintProcessorFactory) (deref jsize_ScreenRepaintProcessorFactory))
    (ScreenRepaintProcessorFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ScreenRepaintProcessorFactory__m_create_1__pO__xDisplayable i64 i64 -> i64
fn ScreenRepaintProcessorFactory__m_create_1__pO__xDisplayable (this p_displayable)
    returning i64
    let this = (jI this)
    let p_displayable = (jI p_displayable)
    local l_displayable : i64 = p_displayable
    if (jt (jnot (J2MEUtil__s_isJ2ME_0)))
        return (ScreenRepaintProcessor__new_1 (deref l_displayable))
    else
        return (Processor__s_getInstance_0)

