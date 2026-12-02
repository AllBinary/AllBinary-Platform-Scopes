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
# jpackage org.allbinary.logic.visual.transform.info
# jclass TransformInfosData extends Object
# jfield TransformInfosData NAME GROUP ALL PREVIEW SMALL_PREVIEW
global TransformInfosData__sinit = 0:i64
global TransformInfosData__sv_instance = 0:i64
# jsig TransformInfosData__sget_instance -> i64
fn TransformInfosData__sget_instance ()
    returning i64
    (TransformInfosData__clinit)
    return (deref TransformInfosData__sv_instance)
# jsig TransformInfosData__sset_instance i64 -> i64
fn TransformInfosData__sset_instance (v)
    returning i64
    let v = (jI v)
    (TransformInfosData__clinit)
    TransformInfosData__sv_instance = v
    return v
# jsig TransformInfosData__clinit -> i64
fn TransformInfosData__clinit ()
    returning i64
    if ((deref TransformInfosData__sinit) != 0:i64)
        return 0:i64
    TransformInfosData__sinit = 1:i64
    (Object__clinit)
    TransformInfosData__sv_instance = (TransformInfosData__new_0)
    return 0:i64
# jsig TransformInfosData__initFields i64 -> i64
fn TransformInfosData__initFields (this)
    returning i64
    let this = (jI this)
    (TransformInfosData__uset_NAME this (jr_str "TRANSFORM_INFOS_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfosData__uset_GROUP this (jr_str "TRANSFORM_INFOS_GROUP"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfosData__uset_ALL this (jr_str "TRANSFORM_INFOS_ALL"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfosData__uset_PREVIEW this (jr_str "TRANSFORM_INFOS_PREVIEW"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfosData__uset_SMALL_PREVIEW this (jr_str "TRANSFORM_INFOS_SMALL_PREVIEW"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfosData__init_0 i64 -> i64
fn TransformInfosData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfosData__initFields this)
    return 0:i64
# jsig TransformInfosData__new_0 -> i64
fn TransformInfosData__new_0 ()
    returning i64
    (TransformInfosData__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfosData) (deref jsize_TransformInfosData))
    (TransformInfosData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfosData__s_getInstance_0 -> i64
fn TransformInfosData__s_getInstance_0 ()
    returning i64
    (TransformInfosData__clinit)
    return (TransformInfosData__sget_instance)

