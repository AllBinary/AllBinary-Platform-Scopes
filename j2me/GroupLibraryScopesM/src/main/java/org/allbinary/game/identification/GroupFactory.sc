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
# jclass GroupFactory extends Object
# jfield GroupFactory logUtil NULL_GROUP_ARRAY list index
global GroupFactory__sinit = 0:i64
global GroupFactory__sv_instance = 0:i64
# jsig GroupFactory__sget_instance -> i64
fn GroupFactory__sget_instance ()
    returning i64
    (GroupFactory__clinit)
    return (deref GroupFactory__sv_instance)
# jsig GroupFactory__sset_instance i64 -> i64
fn GroupFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (GroupFactory__clinit)
    GroupFactory__sv_instance = v
    return v
# jsig GroupFactory__clinit -> i64
fn GroupFactory__clinit ()
    returning i64
    if ((deref GroupFactory__sinit) != 0:i64)
        return 0:i64
    GroupFactory__sinit = 1:i64
    (Object__clinit)
    GroupFactory__sv_instance = (GroupFactory__new_0)
    return 0:i64
# jsig GroupFactory__initFields i64 -> i64
fn GroupFactory__initFields (this)
    returning i64
    let this = (jI this)
    (GroupFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GroupFactory__uset_NULL_GROUP_ARRAY this (jr_newArray 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GroupFactory__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GroupFactory__uset_index this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GroupFactory__init_0 i64 -> i64
fn GroupFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GroupFactory__initFields this)
# jsig GroupFactory__new_0 -> i64
fn GroupFactory__new_0 ()
    returning i64
    (GroupFactory__clinit)
    local this : i64 = (jnew (deref jcid_GroupFactory) (deref jsize_GroupFactory))
    (GroupFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GroupFactory__s_getInstance_0 -> i64
fn GroupFactory__s_getInstance_0 ()
    returning i64
    (GroupFactory__clinit)
    return (GroupFactory__sget_instance)
# jsig GroupFactory__m_getNextGroup_0 i64 -> i64
fn GroupFactory__m_getNextGroup_0 (this)
    returning i64
    let this = (jI this)
    local l_group : i64 = (jr_aget (jgetf_objectArray (GroupFactory__uget_list this)) (GroupFactory__uget_index this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GroupFactory__uset_index this (ji ((GroupFactory__uget_index this) + 1:i64)))
    return (deref l_group)
# jsig GroupFactory__m_getNextGroupByName_1__pS i64 i64 -> i64
fn GroupFactory__m_getNextGroupByName_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    local l_group : i64 = (jm_getNextGroup_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setName_1__hS (deref l_group) (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_group)
# jsig GroupFactory__m_init_2__pIA__xshort_StringA i64 i64 i64 -> i64
fn GroupFactory__m_init_2__pIA__xshort_StringA (this p_groups p_nameArray)
    returning i64
    let this = (jI this)
    let p_groups = (jI p_groups)
    let p_nameArray = (jI p_nameArray)
    local l_groups : i64 = p_groups
    local l_nameArray : i64 = p_nameArray
    local l_stringMaker : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_TEAM : i64 = (jr_str "Team ")
    (jm_clear_0 (GroupFactory__uget_list this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GroupFactory__uset_index this 0:i64)
    local l_size : i64 = (jm_size_0 (GroupFactory__uget_list this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_name : i64 = 0:i64
    loop ()
        if (jt (jb ((deref l_size) < (deref l_groups))))
            l_name = (jgetf_EMPTY_STRING (deref l_stringUtil))
            if (jt (jb ((deref l_size) < (jr_alen (deref l_nameArray)))))
                l_name = (jr_aget (deref l_nameArray) (deref l_size))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                (jm_delete_2__hII (deref l_stringMaker) 0:i64 (jm_length_0 (deref l_stringMaker)))
                if ((deref jexc) != 0:i64)
                    break;
                l_name = (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (deref l_stringMaker) (deref l_TEAM)) (deref l_size)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            (jm_add_1__hO__xGroup (GroupFactory__uget_list this) (Group__new_2 (deref l_name) (jr_i16 (ji ((deref l_size) + 3:i64)))))
            if ((deref jexc) != 0:i64)
                break;
            l_size = (ji ((deref l_size) + 1:i64))
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

