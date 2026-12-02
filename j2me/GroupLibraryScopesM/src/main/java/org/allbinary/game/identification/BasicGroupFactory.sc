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
# jclass BasicGroupFactory extends Object
# jfield BasicGroupFactory NAME NO_SUCH_GROUP GOOD ENEMY ENEMY_ON_LEVEL NONE GOOD_ARRAY ENEMY_ARRAY ENEMY_ON_LEVEL_ARRAY NONE_ARRAY
global BasicGroupFactory__sinit = 0:i64
global BasicGroupFactory__sv_instance = 0:i64
# jsig BasicGroupFactory__sget_instance -> i64
fn BasicGroupFactory__sget_instance ()
    returning i64
    (BasicGroupFactory__clinit)
    return (deref BasicGroupFactory__sv_instance)
# jsig BasicGroupFactory__sset_instance i64 -> i64
fn BasicGroupFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (BasicGroupFactory__clinit)
    BasicGroupFactory__sv_instance = v
    return v
# jsig BasicGroupFactory__clinit -> i64
fn BasicGroupFactory__clinit ()
    returning i64
    if ((deref BasicGroupFactory__sinit) != 0:i64)
        return 0:i64
    BasicGroupFactory__sinit = 1:i64
    (Object__clinit)
    BasicGroupFactory__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig BasicGroupFactory__initFields i64 -> i64
fn BasicGroupFactory__initFields (this)
    returning i64
    let this = (jI this)
    (BasicGroupFactory__uset_NAME this (jr_str "GROUP_NAME"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGroupFactory__uset_NO_SUCH_GROUP this (jr_str "No Such Group: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGroupFactory__uset_GOOD this (Group__new_2 (jr_str "Good Guys") (jr_i16 0:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGroupFactory__uset_ENEMY this (Group__new_2 (jr_str "Bad Guys") (jr_i16 1:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGroupFactory__uset_ENEMY_ON_LEVEL this (Group__new_2 (jr_str "Bad Guys on Level") (jr_i16 2:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGroupFactory__uset_NONE this (Group__new_2 (jr_str "Not On A Team") (jr_i16 3:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGroupFactory__uset_GOOD_ARRAY this (do (let ja1 = (jr_newArray 1:i64)) (jr_aput ja1 0:i64 (BasicGroupFactory__uget_GOOD this)) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGroupFactory__uset_ENEMY_ARRAY this (do (let ja2 = (jr_newArray 1:i64)) (jr_aput ja2 0:i64 (BasicGroupFactory__uget_ENEMY this)) ja2))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGroupFactory__uset_ENEMY_ON_LEVEL_ARRAY this (do (let ja3 = (jr_newArray 2:i64)) (jr_aput ja3 0:i64 (BasicGroupFactory__uget_ENEMY this)) (jr_aput ja3 1:i64 (BasicGroupFactory__uget_ENEMY_ON_LEVEL this)) ja3))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicGroupFactory__uset_NONE_ARRAY this (do (let ja4 = (jr_newArray 1:i64)) (jr_aput ja4 0:i64 (BasicGroupFactory__uget_NONE this)) ja4))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicGroupFactory__init_0 i64 -> i64
fn BasicGroupFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BasicGroupFactory__initFields this)
# jsig BasicGroupFactory__new_0 -> i64
fn BasicGroupFactory__new_0 ()
    returning i64
    (BasicGroupFactory__clinit)
    local this : i64 = (jnew (deref jcid_BasicGroupFactory) (deref jsize_BasicGroupFactory))
    (BasicGroupFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicGroupFactory__s_getInstance_0 -> i64
fn BasicGroupFactory__s_getInstance_0 ()
    returning i64
    (BasicGroupFactory__clinit)
    if (jt (jb ((BasicGroupFactory__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (BasicGroupFactory__sset_instance (BasicGroupFactory__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (BasicGroupFactory__sget_instance)

