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
# jpackage org.allbinary.game.input
# jclass DesktopGameInputMapping extends PCGameInputMapping
global DesktopGameInputMapping__sinit = 0:i64
# jsig DesktopGameInputMapping__clinit -> i64
fn DesktopGameInputMapping__clinit ()
    returning i64
    if ((deref DesktopGameInputMapping__sinit) != 0:i64)
        return 0:i64
    DesktopGameInputMapping__sinit = 1:i64
    (PCGameInputMapping__clinit)
    return 0:i64
# jsig DesktopGameInputMapping__initFields i64 -> i64
fn DesktopGameInputMapping__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DesktopGameInputMapping__init_0 i64 -> i64
fn DesktopGameInputMapping__init_0 (this)
    returning i64
    let this = (jI this)
    (PCGameInputMapping__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (DesktopGameInputMapping__initFields this)
# jsig DesktopGameInputMapping__new_0 -> i64
fn DesktopGameInputMapping__new_0 ()
    returning i64
    (DesktopGameInputMapping__clinit)
    local this : i64 = (jnew (deref jcid_DesktopGameInputMapping) (deref jsize_DesktopGameInputMapping))
    (DesktopGameInputMapping__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DesktopGameInputMapping__m_getDefault_0 i64 -> i64
fn DesktopGameInputMapping__m_getDefault_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getInputMapping_0 (DesktopDefaultGameInputMapping__new_0))

