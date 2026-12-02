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
# jpackage org.allbinary.logic.visual.transform.template.customizer
# jclass TransformTemplateCustomizerData extends Object
global TransformTemplateCustomizerData__sinit = 0:i64
global TransformTemplateCustomizerData__sv_NAME = 0:i64
# jsig TransformTemplateCustomizerData__sget_NAME -> i64
fn TransformTemplateCustomizerData__sget_NAME ()
    returning i64
    (TransformTemplateCustomizerData__clinit)
    return (deref TransformTemplateCustomizerData__sv_NAME)
# jsig TransformTemplateCustomizerData__sset_NAME i64 -> i64
fn TransformTemplateCustomizerData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (TransformTemplateCustomizerData__clinit)
    TransformTemplateCustomizerData__sv_NAME = v
    return v
# jsig TransformTemplateCustomizerData__clinit -> i64
fn TransformTemplateCustomizerData__clinit ()
    returning i64
    if ((deref TransformTemplateCustomizerData__sinit) != 0:i64)
        return 0:i64
    TransformTemplateCustomizerData__sinit = 1:i64
    (Object__clinit)
    TransformTemplateCustomizerData__sv_NAME = (jr_str "TEMPLATE_CUSTOMIZER_NAME")
    return 0:i64
# jsig TransformTemplateCustomizerData__initFields i64 -> i64
fn TransformTemplateCustomizerData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TransformTemplateCustomizerData__init_0 i64 -> i64
fn TransformTemplateCustomizerData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformTemplateCustomizerData__initFields this)
    return 0:i64
# jsig TransformTemplateCustomizerData__new_0 -> i64
fn TransformTemplateCustomizerData__new_0 ()
    returning i64
    (TransformTemplateCustomizerData__clinit)
    local this : i64 = (jnew (deref jcid_TransformTemplateCustomizerData) (deref jsize_TransformTemplateCustomizerData))
    (TransformTemplateCustomizerData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

