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
# jpackage org.allbinary.logic.visual.transform.info.data
# jclass TransformInfoDataData extends Object
# jfield TransformInfoDataData UNCRYPTED_EXTENSION ENCRYPTED_EXTENSION
global TransformInfoDataData__sinit = 0:i64
global TransformInfoDataData__sv_instance = 0:i64
# jsig TransformInfoDataData__sget_instance -> i64
fn TransformInfoDataData__sget_instance ()
    returning i64
    (TransformInfoDataData__clinit)
    return (deref TransformInfoDataData__sv_instance)
# jsig TransformInfoDataData__sset_instance i64 -> i64
fn TransformInfoDataData__sset_instance (v)
    returning i64
    let v = (jI v)
    (TransformInfoDataData__clinit)
    TransformInfoDataData__sv_instance = v
    return v
# jsig TransformInfoDataData__clinit -> i64
fn TransformInfoDataData__clinit ()
    returning i64
    if ((deref TransformInfoDataData__sinit) != 0:i64)
        return 0:i64
    TransformInfoDataData__sinit = 1:i64
    (Object__clinit)
    TransformInfoDataData__sv_instance = (TransformInfoDataData__new_0)
    return 0:i64
# jsig TransformInfoDataData__initFields i64 -> i64
fn TransformInfoDataData__initFields (this)
    returning i64
    let this = (jI this)
    (TransformInfoDataData__uset_UNCRYPTED_EXTENSION this (jgetf_UNCRYPTED_EXTENSION (CommonDataFileStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoDataData__uset_ENCRYPTED_EXTENSION this (jgetf_ENCRYPTED_EXTENSION (CommonDataFileStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoDataData__s_getInstance_0 -> i64
fn TransformInfoDataData__s_getInstance_0 ()
    returning i64
    (TransformInfoDataData__clinit)
    return (TransformInfoDataData__sget_instance)
# jsig TransformInfoDataData__init_0 i64 -> i64
fn TransformInfoDataData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoDataData__initFields this)
    return 0:i64
# jsig TransformInfoDataData__new_0 -> i64
fn TransformInfoDataData__new_0 ()
    returning i64
    (TransformInfoDataData__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoDataData) (deref jsize_TransformInfoDataData))
    (TransformInfoDataData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

