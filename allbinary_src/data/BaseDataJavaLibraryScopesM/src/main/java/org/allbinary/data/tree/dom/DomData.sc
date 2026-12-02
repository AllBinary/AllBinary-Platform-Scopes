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
# jpackage org.allbinary.data.tree.dom
# jclass DomData extends Object
global DomData__sinit = 0:i64
global DomData__sv_ID = 0:i64
# jsig DomData__sget_ID -> i64
fn DomData__sget_ID ()
    returning i64
    (DomData__clinit)
    return (deref DomData__sv_ID)
# jsig DomData__sset_ID i64 -> i64
fn DomData__sset_ID (v)
    returning i64
    let v = (jI v)
    (DomData__clinit)
    DomData__sv_ID = v
    return v
global DomData__sv_CHILD = 0:i64
# jsig DomData__sget_CHILD -> i64
fn DomData__sget_CHILD ()
    returning i64
    (DomData__clinit)
    return (deref DomData__sv_CHILD)
# jsig DomData__sset_CHILD i64 -> i64
fn DomData__sset_CHILD (v)
    returning i64
    let v = (jI v)
    (DomData__clinit)
    DomData__sv_CHILD = v
    return v
global DomData__sv_NAME = 0:i64
# jsig DomData__sget_NAME -> i64
fn DomData__sget_NAME ()
    returning i64
    (DomData__clinit)
    return (deref DomData__sv_NAME)
# jsig DomData__sset_NAME i64 -> i64
fn DomData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (DomData__clinit)
    DomData__sv_NAME = v
    return v
global DomData__sv_VALUE = 0:i64
# jsig DomData__sget_VALUE -> i64
fn DomData__sget_VALUE ()
    returning i64
    (DomData__clinit)
    return (deref DomData__sv_VALUE)
# jsig DomData__sset_VALUE i64 -> i64
fn DomData__sset_VALUE (v)
    returning i64
    let v = (jI v)
    (DomData__clinit)
    DomData__sv_VALUE = v
    return v
global DomData__sv_INDEX = 0:i64
# jsig DomData__sget_INDEX -> i64
fn DomData__sget_INDEX ()
    returning i64
    (DomData__clinit)
    return (deref DomData__sv_INDEX)
# jsig DomData__sset_INDEX i64 -> i64
fn DomData__sset_INDEX (v)
    returning i64
    let v = (jI v)
    (DomData__clinit)
    DomData__sv_INDEX = v
    return v
# jsig DomData__clinit -> i64
fn DomData__clinit ()
    returning i64
    if ((deref DomData__sinit) != 0:i64)
        return 0:i64
    DomData__sinit = 1:i64
    (Object__clinit)
    DomData__sv_ID = (jr_str "id")
    DomData__sv_CHILD = (jr_str "child")
    DomData__sv_NAME = (jr_str "name")
    DomData__sv_VALUE = (jr_str "value")
    DomData__sv_INDEX = (jr_str "index")
    return 0:i64
# jsig DomData__initFields i64 -> i64
fn DomData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig DomData__init_0 i64 -> i64
fn DomData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DomData__initFields this)
    return 0:i64
# jsig DomData__new_0 -> i64
fn DomData__new_0 ()
    returning i64
    (DomData__clinit)
    local this : i64 = (jnew (deref jcid_DomData) (deref jsize_DomData))
    (DomData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

