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
# jclass TransformInfoData extends Object
# jfield TransformInfoData PARENT MAPPED NAME DESCRIPTION CATEGORY OBJECTFILENAME OBJECT OBJECTCONFIGFILENAME OBJECTCONFIG TEMPLATEFILENAME TEMPLATE DATAFILENAME DATA LABEL OWNER PARTIAL
global TransformInfoData__sinit = 0:i64
global TransformInfoData__sv_instance = 0:i64
# jsig TransformInfoData__sget_instance -> i64
fn TransformInfoData__sget_instance ()
    returning i64
    (TransformInfoData__clinit)
    return (deref TransformInfoData__sv_instance)
# jsig TransformInfoData__sset_instance i64 -> i64
fn TransformInfoData__sset_instance (v)
    returning i64
    let v = (jI v)
    (TransformInfoData__clinit)
    TransformInfoData__sv_instance = v
    return v
# jsig TransformInfoData__clinit -> i64
fn TransformInfoData__clinit ()
    returning i64
    if ((deref TransformInfoData__sinit) != 0:i64)
        return 0:i64
    TransformInfoData__sinit = 1:i64
    (Object__clinit)
    TransformInfoData__sv_instance = (TransformInfoData__new_0)
    return 0:i64
# jsig TransformInfoData__initFields i64 -> i64
fn TransformInfoData__initFields (this)
    returning i64
    let this = (jI this)
    (TransformInfoData__uset_PARENT this (jr_str "TRANSFORM_INFO_PARENT"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoData__uset_MAPPED this (jr_str "TRANSFORM_INFO_MAPPED"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoData__uset_NAME this (jr_str "TRANSFORM_INFO_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoData__uset_DESCRIPTION this (jr_str "TRANSFORM_INFO_DESCRIPTION"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoData__uset_CATEGORY this (jr_str "TRANSFORM_INFO_CATEGORY"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoData__uset_OBJECTFILENAME this (jr_str "TRANSFORM_INFO_OBJECTFILENAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoData__uset_OBJECT this (jr_str "TRANSFORM_INFO_OBJECT"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoData__uset_OBJECTCONFIGFILENAME this (jr_str "TRANSFORM_INFO_OBJECTCONFIGFILENAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoData__uset_OBJECTCONFIG this (jr_str "TRANSFORM_INFO_OBJECTCONFIG"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoData__uset_TEMPLATEFILENAME this (jr_str "TRANSFORM_INFO_TEMPLATEFILENAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoData__uset_TEMPLATE this (jr_str "TRANSFORM_INFO_TEMPLATE"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoData__uset_DATAFILENAME this (jr_str "TRANSFORM_INFO_DATAFILENAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoData__uset_DATA this (jr_str "TRANSFORM_INFO_DATA"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoData__uset_LABEL this (jr_str "TRANSFORM_INFO_LABEL"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoData__uset_OWNER this (jr_concat (jr_str "OWNER_") (TransformInfoData__uget_NAME this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoData__uset_PARTIAL this (jr_concat (jr_str "PARTIAL_") (TransformInfoData__uget_NAME this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoData__s_getInstance_0 -> i64
fn TransformInfoData__s_getInstance_0 ()
    returning i64
    (TransformInfoData__clinit)
    return (TransformInfoData__sget_instance)
# jsig TransformInfoData__init_0 i64 -> i64
fn TransformInfoData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoData__initFields this)
    return 0:i64
# jsig TransformInfoData__new_0 -> i64
fn TransformInfoData__new_0 ()
    returning i64
    (TransformInfoData__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoData) (deref jsize_TransformInfoData))
    (TransformInfoData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

