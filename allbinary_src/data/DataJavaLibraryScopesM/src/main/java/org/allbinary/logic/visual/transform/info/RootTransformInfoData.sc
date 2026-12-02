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
# jclass RootTransformInfoData extends Object
global RootTransformInfoData__sinit = 0:i64
global RootTransformInfoData__sv_NAME = 0:i64
# jsig RootTransformInfoData__sget_NAME -> i64
fn RootTransformInfoData__sget_NAME ()
    returning i64
    (RootTransformInfoData__clinit)
    return (deref RootTransformInfoData__sv_NAME)
# jsig RootTransformInfoData__sset_NAME i64 -> i64
fn RootTransformInfoData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (RootTransformInfoData__clinit)
    RootTransformInfoData__sv_NAME = v
    return v
# jsig RootTransformInfoData__clinit -> i64
fn RootTransformInfoData__clinit ()
    returning i64
    if ((deref RootTransformInfoData__sinit) != 0:i64)
        return 0:i64
    RootTransformInfoData__sinit = 1:i64
    (Object__clinit)
    RootTransformInfoData__sv_NAME = (jr_str "ROOT_TRANSFORM_INFO_NAME")
    return 0:i64
# jsig RootTransformInfoData__initFields i64 -> i64
fn RootTransformInfoData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RootTransformInfoData__init_0 i64 -> i64
fn RootTransformInfoData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RootTransformInfoData__initFields this)
    return 0:i64
# jsig RootTransformInfoData__new_0 -> i64
fn RootTransformInfoData__new_0 ()
    returning i64
    (RootTransformInfoData__clinit)
    local this : i64 = (jnew (deref jcid_RootTransformInfoData) (deref jsize_RootTransformInfoData))
    (RootTransformInfoData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

