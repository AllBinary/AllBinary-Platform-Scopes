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
# jclass CommonPhoneStrings extends Object
# jfield CommonPhoneStrings UP DOWN LEFT RIGHT ZERO ONE TWO THREE FOUR FIVE SIX SEVEN EIGHT NINE POUND STAR FIRE
global CommonPhoneStrings__sinit = 0:i64
global CommonPhoneStrings__sv_instance = 0:i64
# jsig CommonPhoneStrings__sget_instance -> i64
fn CommonPhoneStrings__sget_instance ()
    returning i64
    (CommonPhoneStrings__clinit)
    return (deref CommonPhoneStrings__sv_instance)
# jsig CommonPhoneStrings__sset_instance i64 -> i64
fn CommonPhoneStrings__sset_instance (v)
    returning i64
    let v = (jI v)
    (CommonPhoneStrings__clinit)
    CommonPhoneStrings__sv_instance = v
    return v
# jsig CommonPhoneStrings__clinit -> i64
fn CommonPhoneStrings__clinit ()
    returning i64
    if ((deref CommonPhoneStrings__sinit) != 0:i64)
        return 0:i64
    CommonPhoneStrings__sinit = 1:i64
    (Object__clinit)
    CommonPhoneStrings__sv_instance = (CommonPhoneStrings__new_0)
    return 0:i64
# jsig CommonPhoneStrings__initFields i64 -> i64
fn CommonPhoneStrings__initFields (this)
    returning i64
    let this = (jI this)
    (CommonPhoneStrings__uset_UP this (jr_str "UP"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonPhoneStrings__uset_DOWN this (jr_str "DOWN"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonPhoneStrings__uset_LEFT this (jr_str "LEFT"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonPhoneStrings__uset_RIGHT this (jr_str "RIGHT"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonPhoneStrings__uset_ZERO this (jr_str "0"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonPhoneStrings__uset_ONE this (jr_str "1"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonPhoneStrings__uset_TWO this (jr_str "2"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonPhoneStrings__uset_THREE this (jr_str "3"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonPhoneStrings__uset_FOUR this (jr_str "4"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonPhoneStrings__uset_FIVE this (jr_str "5"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonPhoneStrings__uset_SIX this (jr_str "6"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonPhoneStrings__uset_SEVEN this (jr_str "7"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonPhoneStrings__uset_EIGHT this (jr_str "8"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonPhoneStrings__uset_NINE this (jr_str "9"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonPhoneStrings__uset_POUND this (jr_str "#"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonPhoneStrings__uset_STAR this (jr_str "*"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonPhoneStrings__uset_FIRE this (jr_str "FIRE"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CommonPhoneStrings__init_0 i64 -> i64
fn CommonPhoneStrings__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (CommonPhoneStrings__initFields this)
# jsig CommonPhoneStrings__new_0 -> i64
fn CommonPhoneStrings__new_0 ()
    returning i64
    (CommonPhoneStrings__clinit)
    local this : i64 = (jnew (deref jcid_CommonPhoneStrings) (deref jsize_CommonPhoneStrings))
    (CommonPhoneStrings__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig CommonPhoneStrings__s_getInstance_0 -> i64
fn CommonPhoneStrings__s_getInstance_0 ()
    returning i64
    (CommonPhoneStrings__clinit)
    return (CommonPhoneStrings__sget_instance)

