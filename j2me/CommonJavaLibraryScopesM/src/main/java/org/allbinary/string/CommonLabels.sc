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
# jpackage org.allbinary.string
# jclass CommonLabels extends Object
# jfield CommonLabels WIDTH_LABEL HEIGHT_LABEL END_LABEL TOTAL_LABEL INDEX_LABEL START_LABEL COMMAND_LABEL NAME_LABEL START ELAPSED CURRENT NEXT ITEM_LABEL RESULT_ COLON_SEP
global CommonLabels__sinit = 0:i64
global CommonLabels__sv_instance = 0:i64
# jsig CommonLabels__sget_instance -> i64
fn CommonLabels__sget_instance ()
    returning i64
    (CommonLabels__clinit)
    return (deref CommonLabels__sv_instance)
# jsig CommonLabels__sset_instance i64 -> i64
fn CommonLabels__sset_instance (v)
    returning i64
    let v = (jI v)
    (CommonLabels__clinit)
    CommonLabels__sv_instance = v
    return v
# jsig CommonLabels__clinit -> i64
fn CommonLabels__clinit ()
    returning i64
    if ((deref CommonLabels__sinit) != 0:i64)
        return 0:i64
    CommonLabels__sinit = 1:i64
    (Object__clinit)
    CommonLabels__sv_instance = (CommonLabels__new_0)
    return 0:i64
# jsig CommonLabels__initFields i64 -> i64
fn CommonLabels__initFields (this)
    returning i64
    let this = (jI this)
    (CommonLabels__uset_WIDTH_LABEL this (jr_str " Width: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonLabels__uset_HEIGHT_LABEL this (jr_str " Height: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonLabels__uset_END_LABEL this (jr_str "End: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonLabels__uset_TOTAL_LABEL this (jr_str "Total: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonLabels__uset_INDEX_LABEL this (jr_str "index: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonLabels__uset_START_LABEL this (jr_str "Start: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonLabels__uset_COMMAND_LABEL this (jr_str "Command: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonLabels__uset_NAME_LABEL this (jr_str "Name: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonLabels__uset_START this (CommonLabels__uget_START_LABEL this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonLabels__uset_ELAPSED this (jr_str " Elapsed: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonLabels__uset_CURRENT this (jr_str " Current: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonLabels__uset_NEXT this (jr_str "Next"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonLabels__uset_ITEM_LABEL this (jr_str "Item: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonLabels__uset_RESULT_ this (jr_str "Result: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonLabels__uset_COLON_SEP this (jr_str ": "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CommonLabels__init_0 i64 -> i64
fn CommonLabels__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CommonLabels__initFields this)
# jsig CommonLabels__new_0 -> i64
fn CommonLabels__new_0 ()
    returning i64
    (CommonLabels__clinit)
    local this : i64 = (jnew (deref jcid_CommonLabels) (deref jsize_CommonLabels))
    (CommonLabels__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CommonLabels__s_getInstance_0 -> i64
fn CommonLabels__s_getInstance_0 ()
    returning i64
    (CommonLabels__clinit)
    return (CommonLabels__sget_instance)

