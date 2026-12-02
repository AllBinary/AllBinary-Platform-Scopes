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
# jpackage org.allbinary.game.identification
# jclass Group extends Object implements GroupInterface
# jfield Group name teamId string
global Group__sinit = 0:i64
# jsig Group__clinit -> i64
fn Group__clinit ()
    returning i64
    if ((deref Group__sinit) != 0:i64)
        return 0:i64
    Group__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Group__initFields i64 -> i64
fn Group__initFields (this)
    returning i64
    let this = (jI this)
    (Group__uset_name this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Group__uset_string this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Group__init_2 i64 i64 i64 -> i64
fn Group__init_2 (this p_teamName p_teamId)
    returning i64
    let this = (jI this)
    let p_teamName = (jI p_teamName)
    let p_teamId = (jI p_teamId)
    local l_teamName : i64 = p_teamName
    local l_teamId : i64 = p_teamId
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Group__initFields this)
    (Group__uset_teamId this (deref l_teamId))
    (jm_setName_1__hS this (deref l_teamName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Group__new_2 i64 i64 -> i64
fn Group__new_2 (p_teamName p_teamId)
    returning i64
    let p_teamName = (jI p_teamName)
    let p_teamId = (jI p_teamId)
    (Group__clinit)
    local this : i64 = (jnew (deref jcid_Group) (deref jsize_Group))
    (Group__init_2 (deref this) p_teamName p_teamId)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Group__m_getGroupName_0 i64 -> i64
fn Group__m_getGroupName_0 (this)
    returning i64
    let this = (jI this)
    return (Group__uget_name this)
# jsig Group__m_setName_1__pS i64 i64 -> i64
fn Group__m_setName_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (Group__uset_name this (deref l_name))
    local l_groupCommonFactory : i64 = (GroupCommonFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_GROUP_NAME_LABEL (deref l_groupCommonFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (Group__uget_name this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_ID_LABEL (deref l_groupCommonFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendshort_1__hI (deref l_stringBuffer) (Group__uget_teamId this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Group__uset_string this (jm_toString_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig Group__m_getGroupId_0 i64 -> i64
fn Group__m_getGroupId_0 (this)
    returning i64
    let this = (jI this)
    return (Group__uget_teamId this)
# jsig Group__m_toString_0 i64 -> i64
fn Group__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (Group__uget_string this)

