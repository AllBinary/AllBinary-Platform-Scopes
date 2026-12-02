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
# jpackage org.allbinary.graphics
# jclass GPointCircularPool extends BaseCircularPool
global GPointCircularPool__sinit = 0:i64
# jsig GPointCircularPool__clinit -> i64
fn GPointCircularPool__clinit ()
    returning i64
    if ((deref GPointCircularPool__sinit) != 0:i64)
        return 0:i64
    GPointCircularPool__sinit = 1:i64
    (BaseCircularPool__clinit)
    return 0:i64
# jsig GPointCircularPool__initFields i64 -> i64
fn GPointCircularPool__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GPointCircularPool__init_1 i64 i64 -> i64
fn GPointCircularPool__init_1 (this p_size)
    returning i64
    let this = (jI this)
    let p_size = (jI p_size)
    local l_size : i64 = p_size
    (BaseCircularPool__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GPointCircularPool__initFields this)
    (GPointCircularPool__uset_circularIndexUtil this (CircularIndexUtil__s_createInstance_1__hI (deref l_size)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GPointCircularPool__uset_OBJECT_ARRAY this (jr_newArray (deref l_size)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = (ji ((deref l_size) - 1:i64))
    local jfirst_N66444 : bool = true
    loop ()
        if (not (deref jfirst_N66444))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N66444 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        (jr_aset (GPointCircularPool__uget_OBJECT_ARRAY this) (deref l_index) (CustomGPoint__s_getInstance3_2__hII 0:i64 0:i64))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GPointCircularPool__new_1 i64 -> i64
fn GPointCircularPool__new_1 (p_size)
    returning i64
    let p_size = (jI p_size)
    (GPointCircularPool__clinit)
    local this : i64 = (jnew (deref jcid_GPointCircularPool) (deref jsize_GPointCircularPool))
    (GPointCircularPool__init_1 (deref this) p_size)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)

