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
# jpackage org.allbinary.logic.visual.transform.data
# jclass TransformDocumentFactory extends Object
global TransformDocumentFactory__sinit = 0:i64
# jsig TransformDocumentFactory__clinit -> i64
fn TransformDocumentFactory__clinit ()
    returning i64
    if ((deref TransformDocumentFactory__sinit) != 0:i64)
        return 0:i64
    TransformDocumentFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TransformDocumentFactory__initFields i64 -> i64
fn TransformDocumentFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TransformDocumentFactory__init_0 i64 -> i64
fn TransformDocumentFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformDocumentFactory__initFields this)
    return 0:i64
# jsig TransformDocumentFactory__new_0 -> i64
fn TransformDocumentFactory__new_0 ()
    returning i64
    (TransformDocumentFactory__clinit)
    local this : i64 = (jnew (deref jcid_TransformDocumentFactory) (deref jsize_TransformDocumentFactory))
    (TransformDocumentFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformDocumentFactory__s_getInstance_0 -> i64
fn TransformDocumentFactory__s_getInstance_0 ()
    returning i64
    (TransformDocumentFactory__clinit)
    return (TransformDocument__new_0)

