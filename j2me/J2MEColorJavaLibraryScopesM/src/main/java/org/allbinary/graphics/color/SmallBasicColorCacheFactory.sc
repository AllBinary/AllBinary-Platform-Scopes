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
# jpackage org.allbinary.graphics.color
# jclass SmallBasicColorCacheFactory extends Object
# jfield SmallBasicColorCacheFactory SIZE INDEX_TO_COLOR BASIC_COLOR_ARRAY colorIndex
global SmallBasicColorCacheFactory__sinit = 0:i64
global SmallBasicColorCacheFactory__sv_instance = 0:i64
# jsig SmallBasicColorCacheFactory__sget_instance -> i64
fn SmallBasicColorCacheFactory__sget_instance ()
    returning i64
    (SmallBasicColorCacheFactory__clinit)
    return (deref SmallBasicColorCacheFactory__sv_instance)
# jsig SmallBasicColorCacheFactory__sset_instance i64 -> i64
fn SmallBasicColorCacheFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (SmallBasicColorCacheFactory__clinit)
    SmallBasicColorCacheFactory__sv_instance = v
    return v
# jsig SmallBasicColorCacheFactory__clinit -> i64
fn SmallBasicColorCacheFactory__clinit ()
    returning i64
    if ((deref SmallBasicColorCacheFactory__sinit) != 0:i64)
        return 0:i64
    SmallBasicColorCacheFactory__sinit = 1:i64
    (Object__clinit)
    SmallBasicColorCacheFactory__sv_instance = (SmallBasicColorCacheFactory__new_0)
    return 0:i64
# jsig SmallBasicColorCacheFactory__initFields i64 -> i64
fn SmallBasicColorCacheFactory__initFields (this)
    returning i64
    let this = (jI this)
    (SmallBasicColorCacheFactory__uset_SIZE this 255:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SmallBasicColorCacheFactory__uset_INDEX_TO_COLOR this (jr_newArray (SmallBasicColorCacheFactory__uget_SIZE this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SmallBasicColorCacheFactory__uset_BASIC_COLOR_ARRAY this (jr_newArray (SmallBasicColorCacheFactory__uget_SIZE this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SmallBasicColorCacheFactory__uset_colorIndex this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SmallBasicColorCacheFactory__s_getInstance_0 -> i64
fn SmallBasicColorCacheFactory__s_getInstance_0 ()
    returning i64
    (SmallBasicColorCacheFactory__clinit)
    return (SmallBasicColorCacheFactory__sget_instance)
# jsig SmallBasicColorCacheFactory__init_0 i64 -> i64
fn SmallBasicColorCacheFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SmallBasicColorCacheFactory__initFields this)
    return 0:i64
# jsig SmallBasicColorCacheFactory__new_0 -> i64
fn SmallBasicColorCacheFactory__new_0 ()
    returning i64
    (SmallBasicColorCacheFactory__clinit)
    local this : i64 = (jnew (deref jcid_SmallBasicColorCacheFactory) (deref jsize_SmallBasicColorCacheFactory))
    (SmallBasicColorCacheFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SmallBasicColorCacheFactory__m_add_1__pO__xBasicColor i64 i64 -> i64
fn SmallBasicColorCacheFactory__m_add_1__pO__xBasicColor (this p_basicDefaultColor)
    returning i64
    let this = (jI this)
    let p_basicDefaultColor = (jI p_basicDefaultColor)
    local l_basicDefaultColor : i64 = p_basicDefaultColor
    (jr_aset (SmallBasicColorCacheFactory__uget_BASIC_COLOR_ARRAY this) (SmallBasicColorCacheFactory__uget_colorIndex this) (deref l_basicDefaultColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (SmallBasicColorCacheFactory__uget_INDEX_TO_COLOR this) (SmallBasicColorCacheFactory__uget_colorIndex this) (jm_intValue_0 (deref l_basicDefaultColor)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SmallBasicColorCacheFactory__uset_colorIndex this (ji ((SmallBasicColorCacheFactory__uget_colorIndex this) + 1:i64)))
    return 0:i64
# jsig SmallBasicColorCacheFactory__m_getAndOrCreate_1__pI i64 i64 -> i64
fn SmallBasicColorCacheFactory__m_getAndOrCreate_1__pI (this p_colorAsInt)
    returning i64
    let this = (jI this)
    let p_colorAsInt = (jI p_colorAsInt)
    local l_colorAsInt : i64 = p_colorAsInt
    local l_basicColor : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N66862 : bool = true
    loop ()
        if (not (deref jfirst_N66862))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N66862 = false
        if (not (jt (jb ((deref l_index) < (SmallBasicColorCacheFactory__uget_SIZE this)))))
            break;
        if (jt (jb ((jr_aget (SmallBasicColorCacheFactory__uget_INDEX_TO_COLOR this) (deref l_index)) == (deref l_colorAsInt))))
            return (jr_aget (SmallBasicColorCacheFactory__uget_BASIC_COLOR_ARRAY this) (deref l_index))
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_ALPHA_MASK : i64 = (ji 4278190080:i64)
    l_basicColor = (jm_createInstanceAN_3__hIIS (BasicColorFactory__s_getInstance_0) ((deref l_colorAsInt) & (deref l_ALPHA_MASK)) ((deref l_colorAsInt) & 16777215:i64) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xBasicColor this (deref l_basicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_basicColor)

