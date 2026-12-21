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
# jclass CompositeGroup extends Object
# jfield CompositeGroup logUtil groupInterface list
global CompositeGroup__sinit = 0:i64
# jsig CompositeGroup__clinit -> i64
fn CompositeGroup__clinit ()
    returning i64
    if ((deref CompositeGroup__sinit) != 0:i64)
        return 0:i64
    CompositeGroup__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig CompositeGroup__initFields i64 -> i64
fn CompositeGroup__initFields (this)
    returning i64
    let this = (jI this)
    (CompositeGroup__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CompositeGroup__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CompositeGroup__init_1 i64 i64 -> i64
fn CompositeGroup__init_1 (this p_groupInterface)
    returning i64
    let this = (jI this)
    let p_groupInterface = (jI p_groupInterface)
    local l_groupInterface : i64 = p_groupInterface
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CompositeGroup__initFields this)
    (CompositeGroup__uset_groupInterface this (deref l_groupInterface))
    return 0:i64
# jsig CompositeGroup__new_1 i64 -> i64
fn CompositeGroup__new_1 (p_groupInterface)
    returning i64
    let p_groupInterface = (jI p_groupInterface)
    (CompositeGroup__clinit)
    local this : i64 = (jnew (deref jcid_CompositeGroup) (deref jsize_CompositeGroup))
    (CompositeGroup__init_1 (deref this) p_groupInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CompositeGroup__m_clear_0 i64 -> i64
fn CompositeGroup__m_clear_0 (this)
    returning i64
    let this = (jI this)
    (jm_clear_0 (CompositeGroup__uget_list this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CompositeGroup__m_add_1__pO__xGroup i64 i64 -> i64
fn CompositeGroup__m_add_1__pO__xGroup (this p_groupInterface)
    returning i64
    let this = (jI this)
    let p_groupInterface = (jI p_groupInterface)
    local l_groupInterface : i64 = p_groupInterface
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_groupCommonFactory : i64 = (GroupCommonFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_ADDING_LABEL (deref l_groupCommonFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (deref l_groupInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_TO_LABEL (deref l_groupCommonFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hO (StringUtil__s_getInstance_0) (CompositeGroup__uget_groupInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (CompositeGroup__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_ADD (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xGroup (CompositeGroup__uget_list this) (deref l_groupInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CompositeGroup__m_isInGroup_1__pO__xGroup i64 i64 -> i64
fn CompositeGroup__m_isInGroup_1__pO__xGroup (this p_groupInterface)
    returning i64
    let this = (jI this)
    let p_groupInterface = (jI p_groupInterface)
    local l_groupInterface : i64 = p_groupInterface
    if (jt (jm_contains_1__hO__xGroup (CompositeGroup__uget_list this) (deref l_groupInterface)))
        return 1:i64
    else
        return 0:i64
# jsig CompositeGroup__m_getGroup_0 i64 -> i64
fn CompositeGroup__m_getGroup_0 (this)
    returning i64
    let this = (jI this)
    return (CompositeGroup__uget_groupInterface this)

