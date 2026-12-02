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
# jclass GeneratorTransformInfoData extends Object
global GeneratorTransformInfoData__sinit = 0:i64
global GeneratorTransformInfoData__sv_NAME = 0:i64
# jsig GeneratorTransformInfoData__sget_NAME -> i64
fn GeneratorTransformInfoData__sget_NAME ()
    returning i64
    (GeneratorTransformInfoData__clinit)
    return (deref GeneratorTransformInfoData__sv_NAME)
# jsig GeneratorTransformInfoData__sset_NAME i64 -> i64
fn GeneratorTransformInfoData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (GeneratorTransformInfoData__clinit)
    GeneratorTransformInfoData__sv_NAME = v
    return v
# jsig GeneratorTransformInfoData__clinit -> i64
fn GeneratorTransformInfoData__clinit ()
    returning i64
    if ((deref GeneratorTransformInfoData__sinit) != 0:i64)
        return 0:i64
    GeneratorTransformInfoData__sinit = 1:i64
    (Object__clinit)
    GeneratorTransformInfoData__sv_NAME = (jr_str "GENERATOR_TRANSFORM_INFO_NAME")
    return 0:i64
# jsig GeneratorTransformInfoData__initFields i64 -> i64
fn GeneratorTransformInfoData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GeneratorTransformInfoData__init_0 i64 -> i64
fn GeneratorTransformInfoData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GeneratorTransformInfoData__initFields this)
    return 0:i64
# jsig GeneratorTransformInfoData__new_0 -> i64
fn GeneratorTransformInfoData__new_0 ()
    returning i64
    (GeneratorTransformInfoData__clinit)
    local this : i64 = (jnew (deref jcid_GeneratorTransformInfoData) (deref jsize_GeneratorTransformInfoData))
    (GeneratorTransformInfoData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

