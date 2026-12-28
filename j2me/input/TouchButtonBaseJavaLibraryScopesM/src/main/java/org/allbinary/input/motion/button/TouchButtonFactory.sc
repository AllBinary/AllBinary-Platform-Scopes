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
# jpackage org.allbinary.input.motion.button
# jclass TouchButtonFactory extends Object
# jfield TouchButtonFactory lockObject LIST list savedList saved
global TouchButtonFactory__sinit = 0:i64
global TouchButtonFactory__sv_SINGLETON = 0:i64
# jsig TouchButtonFactory__sget_SINGLETON -> i64
fn TouchButtonFactory__sget_SINGLETON ()
    returning i64
    (TouchButtonFactory__clinit)
    return (deref TouchButtonFactory__sv_SINGLETON)
# jsig TouchButtonFactory__sset_SINGLETON i64 -> i64
fn TouchButtonFactory__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (TouchButtonFactory__clinit)
    TouchButtonFactory__sv_SINGLETON = v
    return v
# jsig TouchButtonFactory__clinit -> i64
fn TouchButtonFactory__clinit ()
    returning i64
    if ((deref TouchButtonFactory__sinit) != 0:i64)
        return 0:i64
    TouchButtonFactory__sinit = 1:i64
    (Object__clinit)
    TouchButtonFactory__sv_SINGLETON = (TouchButtonFactory__new_0)
    return 0:i64
# jsig TouchButtonFactory__initFields i64 -> i64
fn TouchButtonFactory__initFields (this)
    returning i64
    let this = (jI this)
    (TouchButtonFactory__uset_lockObject this (SynchObject__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonFactory__uset_LIST this (jm_getImmutableInstance_0 (BasicArrayListUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonFactory__uset_list this (TouchButtonFactory__uget_LIST this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonFactory__uset_savedList this (TouchButtonFactory__uget_LIST this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonFactory__uset_saved this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TouchButtonFactory__s_getInstance_0 -> i64
fn TouchButtonFactory__s_getInstance_0 ()
    returning i64
    (TouchButtonFactory__clinit)
    return (TouchButtonFactory__sget_SINGLETON)
# jsig TouchButtonFactory__init_0 i64 -> i64
fn TouchButtonFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (TouchButtonFactory__initFields this)
    return 0:i64
# jsig TouchButtonFactory__new_0 -> i64
fn TouchButtonFactory__new_0 ()
    returning i64
    (TouchButtonFactory__clinit)
    local this : i64 = (jnew (deref jcid_TouchButtonFactory) (deref jsize_TouchButtonFactory))
    (TouchButtonFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig TouchButtonFactory__m_defaultList_0 i64 -> i64
fn TouchButtonFactory__m_defaultList_0 (this)
    returning i64
    let this = (jI this)
    (TouchButtonFactory__uset_list this (TouchButtonFactory__uget_LIST this))
    (jm_toggle_2__hZO this 0:i64 (TouchButtonFactory__uget_LIST this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig TouchButtonFactory__m_toggle_2__pZO__xboolean_BasicArrayList i64 i64 i64 -> i64
fn TouchButtonFactory__m_toggle_2__pZO__xboolean_BasicArrayList (this p_save p_list)
    returning i64
    let this = (jI this)
    let p_save = (jI p_save)
    let p_list = (jI p_list)
    local l_save : i64 = p_save
    local l_list : i64 = p_list
    if (jt (jb ((deref l_list) != (jm_getImmutableInstance_0 (BasicArrayListUtil__s_getInstance_0)))))
        (TouchButtonFactory__uset_savedList this (deref l_list))
        if (jt (jnot (TouchButtonFactory__uget_saved this)))
            (TouchButtonFactory__uset_list this (TouchButtonFactory__uget_savedList this))
            _;
        _;
    else
        if (jt (deref l_save))
            if (jt (jnot (TouchButtonFactory__uget_saved this)))
                (TouchButtonFactory__uset_saved this 1:i64)
                (TouchButtonFactory__uset_savedList this (TouchButtonFactory__uget_list this))
                (TouchButtonFactory__uset_list this (TouchButtonFactory__uget_LIST this))
                _;
            else
                _;
            _;
        else
            (TouchButtonFactory__uset_list this (TouchButtonFactory__uget_savedList this))
            (TouchButtonFactory__uset_saved this 0:i64)
            _;
        _;
    return 0:i64
# jsig TouchButtonFactory__m_setList_1__pO__xBasicArrayList i64 i64 -> i64
fn TouchButtonFactory__m_setList_1__pO__xBasicArrayList (this p_list)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    local l_list : i64 = p_list
    if (jt (jb ((deref l_list) == 0:i64)))
        (jthrow (Exception__new_1 (jr_str "Null List")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (TouchButtonFactory__uset_list this (deref l_list))
    return 0:i64
# jsig TouchButtonFactory__m_getList_0 i64 -> i64
fn TouchButtonFactory__m_getList_0 (this)
    returning i64
    let this = (jI this)
    return (TouchButtonFactory__uget_list this)

