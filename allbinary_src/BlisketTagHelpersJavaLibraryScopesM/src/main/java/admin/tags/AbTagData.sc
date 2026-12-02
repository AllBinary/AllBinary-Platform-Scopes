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
# jpackage admin.tags
# jclass AbTagData extends Object
global AbTagData__sinit = 0:i64
global AbTagData__sv_PARENT = 0:i64
# jsig AbTagData__sget_PARENT -> i64
fn AbTagData__sget_PARENT ()
    returning i64
    (AbTagData__clinit)
    return (deref AbTagData__sv_PARENT)
# jsig AbTagData__sset_PARENT i64 -> i64
fn AbTagData__sset_PARENT (v)
    returning i64
    let v = (jI v)
    (AbTagData__clinit)
    AbTagData__sv_PARENT = v
    return v
# jsig AbTagData__clinit -> i64
fn AbTagData__clinit ()
    returning i64
    if ((deref AbTagData__sinit) != 0:i64)
        return 0:i64
    AbTagData__sinit = 1:i64
    (Object__clinit)
    AbTagData__sv_PARENT = (jr_str "TAG_PARENT")
    return 0:i64
# jsig AbTagData__initFields i64 -> i64
fn AbTagData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AbTagData__init_0 i64 -> i64
fn AbTagData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AbTagData__initFields this)
    return 0:i64
# jsig AbTagData__new_0 -> i64
fn AbTagData__new_0 ()
    returning i64
    (AbTagData__clinit)
    local this : i64 = (jnew (deref jcid_AbTagData) (deref jsize_AbTagData))
    (AbTagData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

