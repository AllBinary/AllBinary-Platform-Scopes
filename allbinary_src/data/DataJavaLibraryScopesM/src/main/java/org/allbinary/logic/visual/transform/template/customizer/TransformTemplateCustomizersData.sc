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
# jclass TransformTemplateCustomizersData extends Object
global TransformTemplateCustomizersData__sinit = 0:i64
global TransformTemplateCustomizersData__sv_NAME = 0:i64
# jsig TransformTemplateCustomizersData__sget_NAME -> i64
fn TransformTemplateCustomizersData__sget_NAME ()
    returning i64
    (TransformTemplateCustomizersData__clinit)
    return (deref TransformTemplateCustomizersData__sv_NAME)
# jsig TransformTemplateCustomizersData__sset_NAME i64 -> i64
fn TransformTemplateCustomizersData__sset_NAME (v)
    returning i64
    let v = (jI v)
    (TransformTemplateCustomizersData__clinit)
    TransformTemplateCustomizersData__sv_NAME = v
    return v
# jsig TransformTemplateCustomizersData__clinit -> i64
fn TransformTemplateCustomizersData__clinit ()
    returning i64
    if ((deref TransformTemplateCustomizersData__sinit) != 0:i64)
        return 0:i64
    TransformTemplateCustomizersData__sinit = 1:i64
    (Object__clinit)
    TransformTemplateCustomizersData__sv_NAME = (jr_str "TEMPLATE_CUSTOMIZERS_NAME")
    return 0:i64
# jsig TransformTemplateCustomizersData__initFields i64 -> i64
fn TransformTemplateCustomizersData__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TransformTemplateCustomizersData__init_0 i64 -> i64
fn TransformTemplateCustomizersData__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformTemplateCustomizersData__initFields this)
    return 0:i64
# jsig TransformTemplateCustomizersData__new_0 -> i64
fn TransformTemplateCustomizersData__new_0 ()
    returning i64
    (TransformTemplateCustomizersData__clinit)
    local this : i64 = (jnew (deref jcid_TransformTemplateCustomizersData) (deref jsize_TransformTemplateCustomizersData))
    (TransformTemplateCustomizersData__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

