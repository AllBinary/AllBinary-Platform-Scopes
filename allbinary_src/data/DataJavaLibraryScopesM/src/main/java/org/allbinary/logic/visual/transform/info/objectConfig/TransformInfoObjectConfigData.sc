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
# jpackage org.allbinary.logic.visual.transform.info.objectConfig
# jclass TransformInfoObjectConfigData extends Object
# jfield TransformInfoObjectConfigData NAME VARKEY UNCRYPTED_EXTENSION ENCRYPTED_EXTENSION
global TransformInfoObjectConfigData__sinit = 0:i64
global TransformInfoObjectConfigData__sv_instance = 0:i64
# jsig TransformInfoObjectConfigData__sget_instance -> i64
fn TransformInfoObjectConfigData__sget_instance ()
    returning i64
    (TransformInfoObjectConfigData__clinit)
    return (deref TransformInfoObjectConfigData__sv_instance)
# jsig TransformInfoObjectConfigData__sset_instance i64 -> i64
fn TransformInfoObjectConfigData__sset_instance (v)
    returning i64
    let v = (jI v)
    (TransformInfoObjectConfigData__clinit)
    TransformInfoObjectConfigData__sv_instance = v
    return v
# jsig TransformInfoObjectConfigData__clinit -> i64
fn TransformInfoObjectConfigData__clinit ()
    returning i64
    if ((deref TransformInfoObjectConfigData__sinit) != 0:i64)
        return 0:i64
    TransformInfoObjectConfigData__sinit = 1:i64
    (Object__clinit)
    TransformInfoObjectConfigData__sv_instance = (TransformInfoObjectConfigData__new_0)
    return 0:i64
# jsig TransformInfoObjectConfigData__initFields i64 -> i64
fn TransformInfoObjectConfigData__initFields (this)
    returning i64
    let this = (jI this)
    (TransformInfoObjectConfigData__uset_NAME this (jr_str "OBJECTCONFIG_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoObjectConfigData__uset_VARKEY this (jr_str "$"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoObjectConfigData__uset_UNCRYPTED_EXTENSION this (jgetf_UNCRYPTED_EXTENSION (CommonDataFileStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoObjectConfigData__uset_ENCRYPTED_EXTENSION this (jgetf_ENCRYPTED_EXTENSION (CommonDataFileStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoObjectConfigData__s_getInstance_0 -> i64
fn TransformInfoObjectConfigData__s_getInstance_0 ()
    returning i64
    (TransformInfoObjectConfigData__clinit)
    return (TransformInfoObjectConfigData__sget_instance)
# jsig TransformInfoObjectConfigData__init_0 i64 -> i64
fn TransformInfoObjectConfigData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoObjectConfigData__initFields this)
    return 0:i64
# jsig TransformInfoObjectConfigData__new_0 -> i64
fn TransformInfoObjectConfigData__new_0 ()
    returning i64
    (TransformInfoObjectConfigData__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoObjectConfigData) (deref jsize_TransformInfoObjectConfigData))
    (TransformInfoObjectConfigData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

