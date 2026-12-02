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
# jpackage org.eclipse.swt.widgets
# jclass EclipseDisplay extends Object
global EclipseDisplay__sinit = 0:i64
# jsig EclipseDisplay__clinit -> i64
fn EclipseDisplay__clinit ()
    returning i64
    if ((deref EclipseDisplay__sinit) != 0:i64)
        return 0:i64
    EclipseDisplay__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig EclipseDisplay__initFields i64 -> i64
fn EclipseDisplay__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig EclipseDisplay__init_0 i64 -> i64
fn EclipseDisplay__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (EclipseDisplay__initFields this)
# jsig EclipseDisplay__new_0 -> i64
fn EclipseDisplay__new_0 ()
    returning i64
    (EclipseDisplay__clinit)
    local this : i64 = (jnew (deref jcid_EclipseDisplay) (deref jsize_EclipseDisplay))
    (EclipseDisplay__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig EclipseDisplay__m_sleep_0 i64 -> i64
fn EclipseDisplay__m_sleep_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64

