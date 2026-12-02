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
# jpackage org.allbinary.logic.util.cache
# jclass KeylessBasicArrayListCache extends IndexedBasicArrayListCache
# jfield KeylessBasicArrayListCache logUtil basicArrayListUtil
global KeylessBasicArrayListCache__sinit = 0:i64
# jsig KeylessBasicArrayListCache__clinit -> i64
fn KeylessBasicArrayListCache__clinit ()
    returning i64
    if ((deref KeylessBasicArrayListCache__sinit) != 0:i64)
        return 0:i64
    KeylessBasicArrayListCache__sinit = 1:i64
    (IndexedBasicArrayListCache__clinit)
    return 0:i64
# jsig KeylessBasicArrayListCache__initFields i64 -> i64
fn KeylessBasicArrayListCache__initFields (this)
    returning i64
    let this = (jI this)
    (KeylessBasicArrayListCache__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (KeylessBasicArrayListCache__uset_basicArrayListUtil this (BasicArrayListUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig KeylessBasicArrayListCache__init_0 i64 -> i64
fn KeylessBasicArrayListCache__init_0 (this)
    returning i64
    let this = (jI this)
    (IndexedBasicArrayListCache__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (KeylessBasicArrayListCache__initFields this)
    return 0:i64
# jsig KeylessBasicArrayListCache__new_0 -> i64
fn KeylessBasicArrayListCache__new_0 ()
    returning i64
    (KeylessBasicArrayListCache__clinit)
    local this : i64 = (jnew (deref jcid_KeylessBasicArrayListCache) (deref jsize_KeylessBasicArrayListCache))
    (KeylessBasicArrayListCache__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig KeylessBasicArrayListCache__m_get_0 i64 -> i64
fn KeylessBasicArrayListCache__m_get_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jb ((KeylessBasicArrayListCache__uget_index this) >= (jm_size_0 (KeylessBasicArrayListCache__uget_list this)))))
            (jm_addDefault_0 this)
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_list : i64 = (jm_getAt_1__hU this (ji ((KeylessBasicArrayListCache__uset_index this (ji ((KeylessBasicArrayListCache__uget_index this) + 1:i64))) - 1:i64)))
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_list)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (KeylessBasicArrayListCache__uget_logUtil this) (jgetf_EXCEPTION (KeylessBasicArrayListCache__uget_commonStrings this)) this (jgetf_GET (KeylessBasicArrayListCache__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (jm_getImmutableInstance_0 (KeylessBasicArrayListCache__uget_basicArrayListUtil this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig KeylessBasicArrayListCache__m_clear_0 i64 -> i64
fn KeylessBasicArrayListCache__m_clear_0 (this)
    returning i64
    let this = (jI this)
    (IndexedBasicArrayListCache__m_clear_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_basicArrayList : i64 = 0:i64
    local l_index : i64 = (ji ((jm_size_0 (KeylessBasicArrayListCache__uget_list this)) - 1:i64))
    local jfirst_N68422 : bool = true
    loop ()
        if (not (deref jfirst_N68422))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N68422 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        l_basicArrayList = (jr_aget (jgetf_objectArray (KeylessBasicArrayListCache__uget_list this)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_clear_0 (deref l_basicArrayList))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig KeylessBasicArrayListCache__m_log_0 i64 -> i64
fn KeylessBasicArrayListCache__m_log_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "S: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_size_0 (KeylessBasicArrayListCache__uget_list this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_S_LABEL : i64 = (jr_str " s: ")
    local l_basicArrayList : i64 = 0:i64
    local l_index : i64 = (ji ((jm_size_0 (KeylessBasicArrayListCache__uget_list this)) - 1:i64))
    local jfirst_N68816 : bool = true
    loop ()
        if (not (deref jfirst_N68816))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N68816 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_S_LABEL))
        if ((deref jexc) != 0:i64)
            break;
        l_basicArrayList = (jr_aget (jgetf_objectArray (KeylessBasicArrayListCache__uget_list this)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendint_1__hI (deref l_stringBuffer) (jm_size_0 (deref l_basicArrayList)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

