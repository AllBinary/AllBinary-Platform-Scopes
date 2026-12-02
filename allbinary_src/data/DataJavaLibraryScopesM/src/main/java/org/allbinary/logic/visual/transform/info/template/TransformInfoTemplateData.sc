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
# jpackage org.allbinary.logic.visual.transform.info.template
# jclass TransformInfoTemplateData extends Object
# jfield TransformInfoTemplateData UNCRYPTED_EXTENSION ENCRYPTED_EXTENSION
global TransformInfoTemplateData__sinit = 0:i64
global TransformInfoTemplateData__sv_instance = 0:i64
# jsig TransformInfoTemplateData__sget_instance -> i64
fn TransformInfoTemplateData__sget_instance ()
    returning i64
    (TransformInfoTemplateData__clinit)
    return (deref TransformInfoTemplateData__sv_instance)
# jsig TransformInfoTemplateData__sset_instance i64 -> i64
fn TransformInfoTemplateData__sset_instance (v)
    returning i64
    let v = (jI v)
    (TransformInfoTemplateData__clinit)
    TransformInfoTemplateData__sv_instance = v
    return v
# jsig TransformInfoTemplateData__clinit -> i64
fn TransformInfoTemplateData__clinit ()
    returning i64
    if ((deref TransformInfoTemplateData__sinit) != 0:i64)
        return 0:i64
    TransformInfoTemplateData__sinit = 1:i64
    (Object__clinit)
    TransformInfoTemplateData__sv_instance = (TransformInfoTemplateData__new_0)
    return 0:i64
# jsig TransformInfoTemplateData__initFields i64 -> i64
fn TransformInfoTemplateData__initFields (this)
    returning i64
    let this = (jI this)
    (TransformInfoTemplateData__uset_UNCRYPTED_EXTENSION this (jr_str "xsl"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoTemplateData__uset_ENCRYPTED_EXTENSION this (jr_str "abv"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TransformInfoTemplateData__s_getInstance_0 -> i64
fn TransformInfoTemplateData__s_getInstance_0 ()
    returning i64
    (TransformInfoTemplateData__clinit)
    return (TransformInfoTemplateData__sget_instance)
# jsig TransformInfoTemplateData__init_0 i64 -> i64
fn TransformInfoTemplateData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoTemplateData__initFields this)
    return 0:i64
# jsig TransformInfoTemplateData__new_0 -> i64
fn TransformInfoTemplateData__new_0 ()
    returning i64
    (TransformInfoTemplateData__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoTemplateData) (deref jsize_TransformInfoTemplateData))
    (TransformInfoTemplateData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

