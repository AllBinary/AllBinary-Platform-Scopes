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
# jclass CommonButtons extends Object
# jfield CommonButtons STANDARD_BUTTON_SIZE NORMAL_BUTTON LARGE_BUTTON
global CommonButtons__sinit = 0:i64
global CommonButtons__sv_instance = 0:i64
# jsig CommonButtons__sget_instance -> i64
fn CommonButtons__sget_instance ()
    returning i64
    (CommonButtons__clinit)
    return (deref CommonButtons__sv_instance)
# jsig CommonButtons__sset_instance i64 -> i64
fn CommonButtons__sset_instance (v)
    returning i64
    let v = (jI v)
    (CommonButtons__clinit)
    CommonButtons__sv_instance = v
    return v
# jsig CommonButtons__clinit -> i64
fn CommonButtons__clinit ()
    returning i64
    if ((deref CommonButtons__sinit) != 0:i64)
        return 0:i64
    CommonButtons__sinit = 1:i64
    (Object__clinit)
    CommonButtons__sv_instance = (CommonButtons__new_0)
    return 0:i64
# jsig CommonButtons__initFields i64 -> i64
fn CommonButtons__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig CommonButtons__s_getInstance_0 -> i64
fn CommonButtons__s_getInstance_0 ()
    returning i64
    (CommonButtons__clinit)
    return (CommonButtons__sget_instance)
# jsig CommonButtons__init_0 i64 -> i64
fn CommonButtons__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonButtons__initFields this)
    local l_displayInfo : i64 = (DisplayInfoSingleton__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonButtonSize : i64 = 128:i64
    loop ()
        if (jt (jb ((deref l_commonButtonSize) > 64:i64)))
            local l_totalColumns : i64 = (jidiv (jm_getLastWidth_0 (deref l_displayInfo)) (deref l_commonButtonSize))
            if ((deref jexc) != 0:i64)
                break;
            local l_totalRows : i64 = (jidiv (jm_getLastHeight_0 (deref l_displayInfo)) (deref l_commonButtonSize))
            if ((deref jexc) != 0:i64)
                break;
            local l_max : i64 = (deref l_totalColumns)
            if (jt (jb ((deref l_totalRows) > (deref l_max))))
                l_max = (deref l_totalRows)
                _;
            if (jt (jb ((deref l_max) > 9:i64)))
                break;
            l_commonButtonSize = (jishr (deref l_commonButtonSize) 1:i64)
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonButtons__uset_STANDARD_BUTTON_SIZE this (deref l_commonButtonSize))
    (CommonButtons__uset_NORMAL_BUTTON this (Rectangle__new_3 (jgetf_ZERO_ZERO (PointFactory__s_getInstance_0)) (CommonButtons__uget_STANDARD_BUTTON_SIZE this) (CommonButtons__uget_STANDARD_BUTTON_SIZE this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (CommonButtons__uset_LARGE_BUTTON this (Rectangle__new_3 (jgetf_ZERO_ZERO (PointFactory__s_getInstance_0)) (jishl (CommonButtons__uget_STANDARD_BUTTON_SIZE this) 1:i64) (jishl (CommonButtons__uget_STANDARD_BUTTON_SIZE this) 1:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig CommonButtons__new_0 -> i64
fn CommonButtons__new_0 ()
    returning i64
    (CommonButtons__clinit)
    local this : i64 = (jnew (deref jcid_CommonButtons) (deref jsize_CommonButtons))
    (CommonButtons__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

