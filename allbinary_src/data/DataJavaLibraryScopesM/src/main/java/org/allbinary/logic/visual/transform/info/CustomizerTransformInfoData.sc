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
# jclass CustomizerTransformInfoData extends Object
global CustomizerTransformInfoData__sinit = 0:i64
global CustomizerTransformInfoData__sv_NAME = 0:i64
# jsig CustomizerTransformInfoData__sget_NAME -> i64
fn CustomizerTransformInfoData__sget_NAME ()
    returning i64
    (CustomizerTransformInfoData__clinit)
    return (deref CustomizerTransformInfoData__sv_NAME)
# jsig CustomizerTransformInfoData__sset_NAME i64 -> i64
fn CustomizerTransformInfoData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (CustomizerTransformInfoData__clinit)
    CustomizerTransformInfoData__sv_NAME = v
    return v
# jsig CustomizerTransformInfoData__clinit -> i64
fn CustomizerTransformInfoData__clinit ()
    returning i64
    if ((deref CustomizerTransformInfoData__sinit) != 0:i64)
        return 0:i64
    CustomizerTransformInfoData__sinit = 1:i64
    (Object__clinit)
    CustomizerTransformInfoData__sv_NAME = (jr_str "CUSTOMIZER_TRANSFORM_INFO_NAME")
    return 0:i64
# jsig CustomizerTransformInfoData__initFields i64 -> i64
fn CustomizerTransformInfoData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CustomizerTransformInfoData__init_0 i64 -> i64
fn CustomizerTransformInfoData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CustomizerTransformInfoData__initFields this)
    return 0:i64
# jsig CustomizerTransformInfoData__new_0 -> i64
fn CustomizerTransformInfoData__new_0 ()
    returning i64
    (CustomizerTransformInfoData__clinit)
    local this : i64 = (jnew (deref jcid_CustomizerTransformInfoData) (deref jsize_CustomizerTransformInfoData))
    (CustomizerTransformInfoData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

