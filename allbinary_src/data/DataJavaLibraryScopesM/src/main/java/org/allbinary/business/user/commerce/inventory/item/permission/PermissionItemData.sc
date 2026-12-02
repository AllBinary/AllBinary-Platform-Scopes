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
# jpackage org.allbinary.business.user.commerce.inventory.item.permission
# jclass PermissionItemData extends Object
global PermissionItemData__sinit = 0:i64
global PermissionItemData__sv_WHO = 0:i64
# jsig PermissionItemData__sget_WHO -> i64
fn PermissionItemData__sget_WHO ()
    returning i64
    (PermissionItemData__clinit)
    return (deref PermissionItemData__sv_WHO)
# jsig PermissionItemData__sset_WHO i64 -> i64
fn PermissionItemData__sset_WHO (v)
    returning i64
    let v = (jI v)
    (PermissionItemData__clinit)
    PermissionItemData__sv_WHO = v
    return v
global PermissionItemData__sv_WHAT = 0:i64
# jsig PermissionItemData__sget_WHAT -> i64
fn PermissionItemData__sget_WHAT ()
    returning i64
    (PermissionItemData__clinit)
    return (deref PermissionItemData__sv_WHAT)
# jsig PermissionItemData__sset_WHAT i64 -> i64
fn PermissionItemData__sset_WHAT (v)
    returning i64
    let v = (jI v)
    (PermissionItemData__clinit)
    PermissionItemData__sv_WHAT = v
    return v
global PermissionItemData__sv_TYPE = 0:i64
# jsig PermissionItemData__sget_TYPE -> i64
fn PermissionItemData__sget_TYPE ()
    returning i64
    (PermissionItemData__clinit)
    return (deref PermissionItemData__sv_TYPE)
# jsig PermissionItemData__sset_TYPE i64 -> i64
fn PermissionItemData__sset_TYPE (v)
    returning i64
    let v = (jI v)
    (PermissionItemData__clinit)
    PermissionItemData__sv_TYPE = v
    return v
global PermissionItemData__sv_START_TIME = 0:i64
# jsig PermissionItemData__sget_START_TIME -> i64
fn PermissionItemData__sget_START_TIME ()
    returning i64
    (PermissionItemData__clinit)
    return (deref PermissionItemData__sv_START_TIME)
# jsig PermissionItemData__sset_START_TIME i64 -> i64
fn PermissionItemData__sset_START_TIME (v)
    returning i64
    let v = (jI v)
    (PermissionItemData__clinit)
    PermissionItemData__sv_START_TIME = v
    return v
global PermissionItemData__sv_END_TIME = 0:i64
# jsig PermissionItemData__sget_END_TIME -> i64
fn PermissionItemData__sget_END_TIME ()
    returning i64
    (PermissionItemData__clinit)
    return (deref PermissionItemData__sv_END_TIME)
# jsig PermissionItemData__sset_END_TIME i64 -> i64
fn PermissionItemData__sset_END_TIME (v)
    returning i64
    let v = (jI v)
    (PermissionItemData__clinit)
    PermissionItemData__sv_END_TIME = v
    return v
global PermissionItemData__sv_REMOTE_ADDR = 0:i64
# jsig PermissionItemData__sget_REMOTE_ADDR -> i64
fn PermissionItemData__sget_REMOTE_ADDR ()
    returning i64
    (PermissionItemData__clinit)
    return (deref PermissionItemData__sv_REMOTE_ADDR)
# jsig PermissionItemData__sset_REMOTE_ADDR i64 -> i64
fn PermissionItemData__sset_REMOTE_ADDR (v)
    returning i64
    let v = (jI v)
    (PermissionItemData__clinit)
    PermissionItemData__sv_REMOTE_ADDR = v
    return v
# jsig PermissionItemData__clinit -> i64
fn PermissionItemData__clinit ()
    returning i64
    if ((deref PermissionItemData__sinit) != 0:i64)
        return 0:i64
    PermissionItemData__sinit = 1:i64
    (Object__clinit)
    PermissionItemData__sv_WHO = (jr_str "PERMISSIONSITEM_WHO")
    PermissionItemData__sv_WHAT = (jr_str "PERMISSIONSITEM_WHAT")
    PermissionItemData__sv_TYPE = (jr_str "PERMISSIONSITEM_TYPE")
    PermissionItemData__sv_START_TIME = (jr_str "PERMISSIONSITEM_START_TIME")
    PermissionItemData__sv_END_TIME = (jr_str "PERMISSIONSITEM_END_TIME")
    PermissionItemData__sv_REMOTE_ADDR = (jr_str "PERMISSIONSITEM_REMOTE_ADDR")
    return 0:i64
# jsig PermissionItemData__initFields i64 -> i64
fn PermissionItemData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PermissionItemData__init_0 i64 -> i64
fn PermissionItemData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PermissionItemData__initFields this)
# jsig PermissionItemData__new_0 -> i64
fn PermissionItemData__new_0 ()
    returning i64
    (PermissionItemData__clinit)
    local this : i64 = (jnew (deref jcid_PermissionItemData) (deref jsize_PermissionItemData))
    (PermissionItemData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

