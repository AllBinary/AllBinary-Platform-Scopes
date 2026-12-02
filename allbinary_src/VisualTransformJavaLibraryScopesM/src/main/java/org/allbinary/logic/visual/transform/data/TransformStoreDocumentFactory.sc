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
# jclass TransformStoreDocumentFactory extends Object
global TransformStoreDocumentFactory__sinit = 0:i64
# jsig TransformStoreDocumentFactory__clinit -> i64
fn TransformStoreDocumentFactory__clinit ()
    returning i64
    if ((deref TransformStoreDocumentFactory__sinit) != 0:i64)
        return 0:i64
    TransformStoreDocumentFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TransformStoreDocumentFactory__initFields i64 -> i64
fn TransformStoreDocumentFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TransformStoreDocumentFactory__init_0 i64 -> i64
fn TransformStoreDocumentFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformStoreDocumentFactory__initFields this)
    return 0:i64
# jsig TransformStoreDocumentFactory__new_0 -> i64
fn TransformStoreDocumentFactory__new_0 ()
    returning i64
    (TransformStoreDocumentFactory__clinit)
    local this : i64 = (jnew (deref jcid_TransformStoreDocumentFactory) (deref jsize_TransformStoreDocumentFactory))
    (TransformStoreDocumentFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformStoreDocumentFactory__s_getInstance_2__pOO i64 i64 -> i64
fn TransformStoreDocumentFactory__s_getInstance_2__pOO (p_pageContext p_weblisketSession)
    returning i64
    let p_pageContext = (jI p_pageContext)
    let p_weblisketSession = (jI p_weblisketSession)
    (TransformStoreDocumentFactory__clinit)
    local l_pageContext : i64 = p_pageContext
    local l_weblisketSession : i64 = p_weblisketSession
    return (TransformStoreDocument__new_2 (deref l_pageContext) (deref l_weblisketSession))
# jsig TransformStoreDocumentFactory__s_getInstance_1__pO i64 -> i64
fn TransformStoreDocumentFactory__s_getInstance_1__pO (p_searchRequest)
    returning i64
    let p_searchRequest = (jI p_searchRequest)
    (TransformStoreDocumentFactory__clinit)
    local l_searchRequest : i64 = p_searchRequest
    return (TransformStoreDocument__new_1 (deref l_searchRequest))

