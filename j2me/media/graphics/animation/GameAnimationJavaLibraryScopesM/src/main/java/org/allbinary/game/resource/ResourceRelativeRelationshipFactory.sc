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
# jpackage org.allbinary.game.resource
# jclass ResourceRelativeRelationshipFactory extends Object implements ResourceRelativeRelationshipFactoryInterface
# jfield ResourceRelativeRelationshipFactory basicArrayListUtil hashtable initialized
global ResourceRelativeRelationshipFactory__sinit = 0:i64
# jsig ResourceRelativeRelationshipFactory__clinit -> i64
fn ResourceRelativeRelationshipFactory__clinit ()
    returning i64
    if ((deref ResourceRelativeRelationshipFactory__sinit) != 0:i64)
        return 0:i64
    ResourceRelativeRelationshipFactory__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ResourceRelativeRelationshipFactory__initFields i64 -> i64
fn ResourceRelativeRelationshipFactory__initFields (this)
    returning i64
    let this = (jI this)
    (ResourceRelativeRelationshipFactory__uset_basicArrayListUtil this (BasicArrayListUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ResourceRelativeRelationshipFactory__uset_hashtable this (jm_createHashtable_0 (StdUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ResourceRelativeRelationshipFactory__init_0 i64 -> i64
fn ResourceRelativeRelationshipFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ResourceRelativeRelationshipFactory__initFields this)
# jsig ResourceRelativeRelationshipFactory__new_0 -> i64
fn ResourceRelativeRelationshipFactory__new_0 ()
    returning i64
    (ResourceRelativeRelationshipFactory__clinit)
    local this : i64 = (jnew (deref jcid_ResourceRelativeRelationshipFactory) (deref jsize_ResourceRelativeRelationshipFactory))
    (ResourceRelativeRelationshipFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ResourceRelativeRelationshipFactory__m_init_1__pI i64 i64 -> i64
fn ResourceRelativeRelationshipFactory__m_init_1__pI (this p_level)
    returning i64
    let this = (jI this)
    let p_level = (jI p_level)
    local l_level : i64 = p_level
    (jm_setInitialized_1__hZ this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ResourceRelativeRelationshipFactory__m_getResourceRelativeRelationshipList_1__pS i64 i64 -> i64
fn ResourceRelativeRelationshipFactory__m_getResourceRelativeRelationshipList_1__pS (this p_resource)
    returning i64
    let this = (jI this)
    let p_resource = (jI p_resource)
    local l_resource : i64 = p_resource
    local l_listCanBeNull : i64 = (jm_get_1__hS (ResourceRelativeRelationshipFactory__uget_hashtable this) (deref l_resource))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_listCanBeNull) == 0:i64)))
        return (jm_getImmutableInstance_0 (ResourceRelativeRelationshipFactory__uget_basicArrayListUtil this))
    return (deref l_listCanBeNull)
# jsig ResourceRelativeRelationshipFactory__m_addResourceRelativeRelationship_2__pSO__xString_RelativeRelationship i64 i64 i64 -> i64
fn ResourceRelativeRelationshipFactory__m_addResourceRelativeRelationship_2__pSO__xString_RelativeRelationship (this p_resource p_hardPoint)
    returning i64
    let this = (jI this)
    let p_resource = (jI p_resource)
    let p_hardPoint = (jI p_hardPoint)
    local l_resource : i64 = p_resource
    local l_hardPoint : i64 = p_hardPoint
    local l_list : i64 = (jm_getResourceRelativeRelationshipList_1__hS this (deref l_resource))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_list) == (jm_getImmutableInstance_0 (ResourceRelativeRelationshipFactory__uget_basicArrayListUtil this)))))
        l_list = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_add_1__hO__xRelativeRelationship (deref l_list) (deref l_hardPoint))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSO__xString_BasicArrayList (ResourceRelativeRelationshipFactory__uget_hashtable this) (deref l_resource) (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ResourceRelativeRelationshipFactory__m_isLoadingLevel_1__pI i64 i64 -> i64
fn ResourceRelativeRelationshipFactory__m_isLoadingLevel_1__pI (this p_level)
    returning i64
    let this = (jI this)
    let p_level = (jI p_level)
    local l_level : i64 = p_level
    return 0:i64
# jsig ResourceRelativeRelationshipFactory__m_isFeature_0 i64 -> i64
fn ResourceRelativeRelationshipFactory__m_isFeature_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ResourceRelativeRelationshipFactory__m_setInitialized_1__pZ i64 i64 -> i64
fn ResourceRelativeRelationshipFactory__m_setInitialized_1__pZ (this p_initialized)
    returning i64
    let this = (jI this)
    let p_initialized = (jI p_initialized)
    local l_initialized : i64 = p_initialized
    (ResourceRelativeRelationshipFactory__uset_initialized this (deref l_initialized))
    return 0:i64
# jsig ResourceRelativeRelationshipFactory__m_isInitialized_0 i64 -> i64
fn ResourceRelativeRelationshipFactory__m_isInitialized_0 (this)
    returning i64
    let this = (jI this)
    return (ResourceRelativeRelationshipFactory__uget_initialized this)

