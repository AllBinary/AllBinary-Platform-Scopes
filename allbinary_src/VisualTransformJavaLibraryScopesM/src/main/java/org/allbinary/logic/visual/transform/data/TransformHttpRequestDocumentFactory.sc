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
# jclass TransformHttpRequestDocumentFactory extends Object
global TransformHttpRequestDocumentFactory__sinit = 0:i64
# jsig TransformHttpRequestDocumentFactory__clinit -> i64
fn TransformHttpRequestDocumentFactory__clinit ()
    returning i64
    if ((deref TransformHttpRequestDocumentFactory__sinit) != 0:i64)
        return 0:i64
    TransformHttpRequestDocumentFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig TransformHttpRequestDocumentFactory__initFields i64 -> i64
fn TransformHttpRequestDocumentFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TransformHttpRequestDocumentFactory__init_0 i64 -> i64
fn TransformHttpRequestDocumentFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformHttpRequestDocumentFactory__initFields this)
    return 0:i64
# jsig TransformHttpRequestDocumentFactory__new_0 -> i64
fn TransformHttpRequestDocumentFactory__new_0 ()
    returning i64
    (TransformHttpRequestDocumentFactory__clinit)
    local this : i64 = (jnew (deref jcid_TransformHttpRequestDocumentFactory) (deref jsize_TransformHttpRequestDocumentFactory))
    (TransformHttpRequestDocumentFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformHttpRequestDocumentFactory__s_getInstance_2__pOO i64 i64 -> i64
fn TransformHttpRequestDocumentFactory__s_getInstance_2__pOO (p_pageContext p_weblisketSession)
    returning i64
    let p_pageContext = (jI p_pageContext)
    let p_weblisketSession = (jI p_weblisketSession)
    (TransformHttpRequestDocumentFactory__clinit)
    local l_pageContext : i64 = p_pageContext
    local l_weblisketSession : i64 = p_weblisketSession
    return (TransformHttpRequestDocument__new_2 (deref l_pageContext) (deref l_weblisketSession))

