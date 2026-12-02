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
# jpackage org.allbinary.logic.visual.transform.info.viewObject
# jclass TransformInfoObjectData extends Object
# jfield TransformInfoObjectData UNCRYPTED_EXTENSION ENCRYPTED_EXTENSION
global TransformInfoObjectData__sinit = 0:i64
global TransformInfoObjectData__sv_instance = 0:i64
# jsig TransformInfoObjectData__sget_instance -> i64
fn TransformInfoObjectData__sget_instance ()
    returning i64
    (TransformInfoObjectData__clinit)
    return (deref TransformInfoObjectData__sv_instance)
# jsig TransformInfoObjectData__sset_instance i64 -> i64
fn TransformInfoObjectData__sset_instance (v)
    returning i64
    let v = (jI v)
    (TransformInfoObjectData__clinit)
    TransformInfoObjectData__sv_instance = v
    return v
# jsig TransformInfoObjectData__clinit -> i64
fn TransformInfoObjectData__clinit ()
    returning i64
    if ((deref TransformInfoObjectData__sinit) != 0:i64)
        return 0:i64
    TransformInfoObjectData__sinit = 1:i64
    (Object__clinit)
    TransformInfoObjectData__sv_instance = (TransformInfoObjectData__new_0)
    return 0:i64
# jsig TransformInfoObjectData__initFields i64 -> i64
fn TransformInfoObjectData__initFields (this)
    returning i64
    let this = (jI this)
    (TransformInfoObjectData__uset_UNCRYPTED_EXTENSION this (jr_str "class"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoObjectData__uset_ENCRYPTED_EXTENSION this (jr_str "abw"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoObjectData__s_getInstance_0 -> i64
fn TransformInfoObjectData__s_getInstance_0 ()
    returning i64
    (TransformInfoObjectData__clinit)
    return (TransformInfoObjectData__sget_instance)
# jsig TransformInfoObjectData__init_0 i64 -> i64
fn TransformInfoObjectData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoObjectData__initFields this)
    return 0:i64
# jsig TransformInfoObjectData__new_0 -> i64
fn TransformInfoObjectData__new_0 ()
    returning i64
    (TransformInfoObjectData__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoObjectData) (deref jsize_TransformInfoObjectData))
    (TransformInfoObjectData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

