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
# jpackage org.allbinary.gui.dialog
# jclass ExitCloseListener extends Object implements CloseJDialogListenerInterface
global ExitCloseListener__sinit = 0:i64
# jsig ExitCloseListener__clinit -> i64
fn ExitCloseListener__clinit ()
    returning i64
    if ((deref ExitCloseListener__sinit) != 0:i64)
        return 0:i64
    ExitCloseListener__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ExitCloseListener__initFields i64 -> i64
fn ExitCloseListener__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ExitCloseListener__init_0 i64 -> i64
fn ExitCloseListener__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ExitCloseListener__initFields this)
    return 0:i64
# jsig ExitCloseListener__new_0 -> i64
fn ExitCloseListener__new_0 ()
    returning i64
    (ExitCloseListener__clinit)
    local this : i64 = (jnew (deref jcid_ExitCloseListener) (deref jsize_ExitCloseListener))
    (ExitCloseListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ExitCloseListener__m_onClose_0 i64 -> i64
fn ExitCloseListener__m_onClose_0 (this)
    returning i64
    let this = (jI this)
    (System__s_exit_1__hI -1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

