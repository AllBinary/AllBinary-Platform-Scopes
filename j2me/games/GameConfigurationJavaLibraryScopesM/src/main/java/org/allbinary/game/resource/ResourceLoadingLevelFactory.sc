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
# jclass ResourceLoadingLevelFactory extends Object
# jfield ResourceLoadingLevelFactory LOAD_EARLY LOAD_TOUCH LOAD_GAME LEVEL MAX_LEVEL LOAD_ALL RESOURCE_LOADING_LEVEL_ARRAY
global ResourceLoadingLevelFactory__sinit = 0:i64
global ResourceLoadingLevelFactory__sv_instance = 0:i64
# jsig ResourceLoadingLevelFactory__sget_instance -> i64
fn ResourceLoadingLevelFactory__sget_instance ()
    returning i64
    (ResourceLoadingLevelFactory__clinit)
    return (deref ResourceLoadingLevelFactory__sv_instance)
# jsig ResourceLoadingLevelFactory__sset_instance i64 -> i64
fn ResourceLoadingLevelFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (ResourceLoadingLevelFactory__clinit)
    ResourceLoadingLevelFactory__sv_instance = v
    return v
# jsig ResourceLoadingLevelFactory__clinit -> i64
fn ResourceLoadingLevelFactory__clinit ()
    returning i64
    if ((deref ResourceLoadingLevelFactory__sinit) != 0:i64)
        return 0:i64
    ResourceLoadingLevelFactory__sinit = 1:i64
    (Object__clinit)
    ResourceLoadingLevelFactory__sv_instance = (ResourceLoadingLevelFactory__new_0)
    return 0:i64
# jsig ResourceLoadingLevelFactory__initFields i64 -> i64
fn ResourceLoadingLevelFactory__initFields (this)
    returning i64
    let this = (jI this)
    (ResourceLoadingLevelFactory__uset_LOAD_EARLY this (ResourceLoadingLevel__new_2 (jr_str "Load Early") (Integer__sget_MAX_VALUE)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ResourceLoadingLevelFactory__uset_LOAD_TOUCH this (ResourceLoadingLevel__new_2 (jr_str "Load Touch") (ji ((Integer__sget_MAX_VALUE) - 1:i64))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ResourceLoadingLevelFactory__uset_LOAD_GAME this (ResourceLoadingLevel__new_2 (jr_str "Load Game") (ji ((Integer__sget_MAX_VALUE) - 2:i64))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ResourceLoadingLevelFactory__uset_LEVEL this (ResourceLoadingLevel__new_2 (jr_str "Level") (ji ((Integer__sget_MAX_VALUE) - 99:i64))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ResourceLoadingLevelFactory__uset_MAX_LEVEL this (ResourceLoadingLevel__new_2 (jr_str "Max Level") (ji ((Integer__sget_MAX_VALUE) - 100:i64))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ResourceLoadingLevelFactory__uset_LOAD_ALL this (ResourceLoadingLevel__new_2 (jr_str "Load All") -1:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ResourceLoadingLevelFactory__uset_RESOURCE_LOADING_LEVEL_ARRAY this (do (let ja1 = (jr_newArray 6:i64)) (jr_aput ja1 0:i64 (ResourceLoadingLevelFactory__uget_LOAD_ALL this)) (jr_aput ja1 1:i64 (ResourceLoadingLevelFactory__uget_MAX_LEVEL this)) (jr_aput ja1 2:i64 (ResourceLoadingLevelFactory__uget_LEVEL this)) (jr_aput ja1 3:i64 (ResourceLoadingLevelFactory__uget_LOAD_GAME this)) (jr_aput ja1 4:i64 (ResourceLoadingLevelFactory__uget_LOAD_TOUCH this)) (jr_aput ja1 5:i64 (ResourceLoadingLevelFactory__uget_LOAD_EARLY this)) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ResourceLoadingLevelFactory__init_0 i64 -> i64
fn ResourceLoadingLevelFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (ResourceLoadingLevelFactory__initFields this)
# jsig ResourceLoadingLevelFactory__new_0 -> i64
fn ResourceLoadingLevelFactory__new_0 ()
    returning i64
    (ResourceLoadingLevelFactory__clinit)
    local this : i64 = (jnew (deref jcid_ResourceLoadingLevelFactory) (deref jsize_ResourceLoadingLevelFactory))
    (ResourceLoadingLevelFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ResourceLoadingLevelFactory__s_getInstance_0 -> i64
fn ResourceLoadingLevelFactory__s_getInstance_0 ()
    returning i64
    (ResourceLoadingLevelFactory__clinit)
    return (ResourceLoadingLevelFactory__sget_instance)
# jsig ResourceLoadingLevelFactory__m_getLevelString_1__pI i64 i64 -> i64
fn ResourceLoadingLevelFactory__m_getLevelString_1__pI (this p_level)
    returning i64
    let this = (jI this)
    let p_level = (jI p_level)
    local l_level : i64 = p_level
    local l_index : i64 = 0:i64
    local jfirst_N66737 : bool = true
    loop ()
        if (not (deref jfirst_N66737))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N66737 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (ResourceLoadingLevelFactory__uget_RESOURCE_LOADING_LEVEL_ARRAY this))))))
            break;
        if (jt (jb ((deref l_level) == (jm_getLevel_0 (jr_aget (ResourceLoadingLevelFactory__uget_RESOURCE_LOADING_LEVEL_ARRAY this) (deref l_index))))))
            return (jm_getName_0 (jr_aget (ResourceLoadingLevelFactory__uget_RESOURCE_LOADING_LEVEL_ARRAY this) (deref l_index)))
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jr_strOfLong (deref l_level))

