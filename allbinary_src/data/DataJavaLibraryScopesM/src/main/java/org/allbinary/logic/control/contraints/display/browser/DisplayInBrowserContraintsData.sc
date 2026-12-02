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
# jclass DisplayInBrowserContraintsData extends Object
global DisplayInBrowserContraintsData__sinit = 0:i64
global DisplayInBrowserContraintsData__sv_NAME = 0:i64
# jsig DisplayInBrowserContraintsData__sget_NAME -> i64
fn DisplayInBrowserContraintsData__sget_NAME ()
    returning i64
    (DisplayInBrowserContraintsData__clinit)
    return (deref DisplayInBrowserContraintsData__sv_NAME)
# jsig DisplayInBrowserContraintsData__sset_NAME i64 -> i64
fn DisplayInBrowserContraintsData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (DisplayInBrowserContraintsData__clinit)
    DisplayInBrowserContraintsData__sv_NAME = v
    return v
global DisplayInBrowserContraintsData__sv_FRAMEABLE = 0:i64
# jsig DisplayInBrowserContraintsData__sget_FRAMEABLE -> i64
fn DisplayInBrowserContraintsData__sget_FRAMEABLE ()
    returning i64
    (DisplayInBrowserContraintsData__clinit)
    return (deref DisplayInBrowserContraintsData__sv_FRAMEABLE)
# jsig DisplayInBrowserContraintsData__sset_FRAMEABLE i64 -> i64
fn DisplayInBrowserContraintsData__sset_FRAMEABLE (v)
    returning i64
    let v = (jI v)
    (DisplayInBrowserContraintsData__clinit)
    DisplayInBrowserContraintsData__sv_FRAMEABLE = v
    return v
global DisplayInBrowserContraintsData__sv_MOUNTABLE = 0:i64
# jsig DisplayInBrowserContraintsData__sget_MOUNTABLE -> i64
fn DisplayInBrowserContraintsData__sget_MOUNTABLE ()
    returning i64
    (DisplayInBrowserContraintsData__clinit)
    return (deref DisplayInBrowserContraintsData__sv_MOUNTABLE)
# jsig DisplayInBrowserContraintsData__sset_MOUNTABLE i64 -> i64
fn DisplayInBrowserContraintsData__sset_MOUNTABLE (v)
    returning i64
    let v = (jI v)
    (DisplayInBrowserContraintsData__clinit)
    DisplayInBrowserContraintsData__sv_MOUNTABLE = v
    return v
global DisplayInBrowserContraintsData__sv_QUICKFRAMEABLE = 0:i64
# jsig DisplayInBrowserContraintsData__sget_QUICKFRAMEABLE -> i64
fn DisplayInBrowserContraintsData__sget_QUICKFRAMEABLE ()
    returning i64
    (DisplayInBrowserContraintsData__clinit)
    return (deref DisplayInBrowserContraintsData__sv_QUICKFRAMEABLE)
# jsig DisplayInBrowserContraintsData__sset_QUICKFRAMEABLE i64 -> i64
fn DisplayInBrowserContraintsData__sset_QUICKFRAMEABLE (v)
    returning i64
    let v = (jI v)
    (DisplayInBrowserContraintsData__clinit)
    DisplayInBrowserContraintsData__sv_QUICKFRAMEABLE = v
    return v
global DisplayInBrowserContraintsData__sv_MOUNTABLELINK = 0:i64
# jsig DisplayInBrowserContraintsData__sget_MOUNTABLELINK -> i64
fn DisplayInBrowserContraintsData__sget_MOUNTABLELINK ()
    returning i64
    (DisplayInBrowserContraintsData__clinit)
    return (deref DisplayInBrowserContraintsData__sv_MOUNTABLELINK)
# jsig DisplayInBrowserContraintsData__sset_MOUNTABLELINK i64 -> i64
fn DisplayInBrowserContraintsData__sset_MOUNTABLELINK (v)
    returning i64
    let v = (jI v)
    (DisplayInBrowserContraintsData__clinit)
    DisplayInBrowserContraintsData__sv_MOUNTABLELINK = v
    return v
# jsig DisplayInBrowserContraintsData__clinit -> i64
fn DisplayInBrowserContraintsData__clinit ()
    returning i64
    if ((deref DisplayInBrowserContraintsData__sinit) != 0:i64)
        return 0:i64
    DisplayInBrowserContraintsData__sinit = 1:i64
    (Object__clinit)
    DisplayInBrowserContraintsData__sv_NAME = (jr_str "DISPLAYBROWSERCONSTRAINTS_NAME")
    DisplayInBrowserContraintsData__sv_FRAMEABLE = (jr_str "DISPLAYBROWSERCONSTRAINTS_FRAMEABLE")
    DisplayInBrowserContraintsData__sv_MOUNTABLE = (jr_str "DISPLAYBROWSERCONSTRAINTS_MOUNTABLE")
    DisplayInBrowserContraintsData__sv_QUICKFRAMEABLE = (jr_str "DISPLAYBROWSERCONSTRAINTS_QUICKFRAMEABLE")
    DisplayInBrowserContraintsData__sv_MOUNTABLELINK = (jr_str "DISPLAYBROWSERCONSTRAINTS_MOUNTABLELINK")
    return 0:i64
# jsig DisplayInBrowserContraintsData__initFields i64 -> i64
fn DisplayInBrowserContraintsData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DisplayInBrowserContraintsData__init_0 i64 -> i64
fn DisplayInBrowserContraintsData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DisplayInBrowserContraintsData__initFields this)
    return 0:i64
# jsig DisplayInBrowserContraintsData__new_0 -> i64
fn DisplayInBrowserContraintsData__new_0 ()
    returning i64
    (DisplayInBrowserContraintsData__clinit)
    local this : i64 = (jnew (deref jcid_DisplayInBrowserContraintsData) (deref jsize_DisplayInBrowserContraintsData))
    (DisplayInBrowserContraintsData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

