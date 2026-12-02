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
# jpackage org.allbinary.data.tables.staticpages
# jclass StaticPagesEntityFactory extends Object
# jfield StaticPagesEntityFactory logUtil
global StaticPagesEntityFactory__sinit = 0:i64
global StaticPagesEntityFactory__sv_instance = 0:i64
# jsig StaticPagesEntityFactory__sget_instance -> i64
fn StaticPagesEntityFactory__sget_instance ()
    returning i64
    (StaticPagesEntityFactory__clinit)
    return (deref StaticPagesEntityFactory__sv_instance)
# jsig StaticPagesEntityFactory__sset_instance i64 -> i64
fn StaticPagesEntityFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (StaticPagesEntityFactory__clinit)
    StaticPagesEntityFactory__sv_instance = v
    return v
# jsig StaticPagesEntityFactory__clinit -> i64
fn StaticPagesEntityFactory__clinit ()
    returning i64
    if ((deref StaticPagesEntityFactory__sinit) != 0:i64)
        return 0:i64
    StaticPagesEntityFactory__sinit = 1:i64
    (Object__clinit)
    StaticPagesEntityFactory__sv_instance = (StaticPagesEntityFactory__new_0)
    return 0:i64
# jsig StaticPagesEntityFactory__initFields i64 -> i64
fn StaticPagesEntityFactory__initFields (this)
    returning i64
    let this = (jI this)
    (StaticPagesEntityFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StaticPagesEntityFactory__s_getInstance_0 -> i64
fn StaticPagesEntityFactory__s_getInstance_0 ()
    returning i64
    (StaticPagesEntityFactory__clinit)
    return (StaticPagesEntityFactory__sget_instance)
# jsig StaticPagesEntityFactory__init_0 i64 -> i64
fn StaticPagesEntityFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StaticPagesEntityFactory__initFields this)
    return 0:i64
# jsig StaticPagesEntityFactory__new_0 -> i64
fn StaticPagesEntityFactory__new_0 ()
    returning i64
    (StaticPagesEntityFactory__clinit)
    local this : i64 = (jnew (deref jcid_StaticPagesEntityFactory) (deref jsize_StaticPagesEntityFactory))
    (StaticPagesEntityFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StaticPagesEntityFactory__m_getStaticPagesEntityInstance_0 i64 -> i64
fn StaticPagesEntityFactory__m_getStaticPagesEntityInstance_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (StaticPagesEntity__new_0)

