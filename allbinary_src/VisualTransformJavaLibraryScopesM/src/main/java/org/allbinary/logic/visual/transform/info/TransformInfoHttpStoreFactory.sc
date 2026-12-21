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
# jclass TransformInfoHttpStoreFactory extends Object implements TransformInfoFactoryInterface
global TransformInfoHttpStoreFactory__sinit = 0:i64
global TransformInfoHttpStoreFactory__sv_instance = 0:i64
# jsig TransformInfoHttpStoreFactory__sget_instance -> i64
fn TransformInfoHttpStoreFactory__sget_instance ()
    returning i64
    (TransformInfoHttpStoreFactory__clinit)
    return (deref TransformInfoHttpStoreFactory__sv_instance)
# jsig TransformInfoHttpStoreFactory__sset_instance i64 -> i64
fn TransformInfoHttpStoreFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (TransformInfoHttpStoreFactory__clinit)
    TransformInfoHttpStoreFactory__sv_instance = v
    return v
# jsig TransformInfoHttpStoreFactory__clinit -> i64
fn TransformInfoHttpStoreFactory__clinit ()
    returning i64
    if ((deref TransformInfoHttpStoreFactory__sinit) != 0:i64)
        return 0:i64
    TransformInfoHttpStoreFactory__sinit = 1:i64
    (Object__clinit)
    TransformInfoHttpStoreFactory__sv_instance = (TransformInfoHttpStoreFactory__new_0)
    return 0:i64
# jsig TransformInfoHttpStoreFactory__initFields i64 -> i64
fn TransformInfoHttpStoreFactory__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig TransformInfoHttpStoreFactory__s_getInstance_0 -> i64
fn TransformInfoHttpStoreFactory__s_getInstance_0 ()
    returning i64
    (TransformInfoHttpStoreFactory__clinit)
    return (TransformInfoHttpStoreFactory__sget_instance)
# jsig TransformInfoHttpStoreFactory__init_0 i64 -> i64
fn TransformInfoHttpStoreFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TransformInfoHttpStoreFactory__initFields this)
    return 0:i64
# jsig TransformInfoHttpStoreFactory__new_0 -> i64
fn TransformInfoHttpStoreFactory__new_0 ()
    returning i64
    (TransformInfoHttpStoreFactory__clinit)
    local this : i64 = (jnew (deref jcid_TransformInfoHttpStoreFactory) (deref jsize_TransformInfoHttpStoreFactory))
    (TransformInfoHttpStoreFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TransformInfoHttpStoreFactory__m_getInstance_3__pOOO__xHashMap_HashMap_PageContext i64 i64 i64 i64 -> i64
fn TransformInfoHttpStoreFactory__m_getInstance_3__pOOO__xHashMap_HashMap_PageContext (this p_databaseHashMap p_propertiesHashMap p_pageContext)
    returning i64
    let this = (jI this)
    let p_databaseHashMap = (jI p_databaseHashMap)
    let p_propertiesHashMap = (jI p_propertiesHashMap)
    let p_pageContext = (jI p_pageContext)
    local l_databaseHashMap : i64 = p_databaseHashMap
    local l_propertiesHashMap : i64 = p_propertiesHashMap
    local l_pageContext : i64 = p_pageContext
    return (TransformInfoHttpStore__new_3 (deref l_databaseHashMap) (deref l_propertiesHashMap) (deref l_pageContext))

