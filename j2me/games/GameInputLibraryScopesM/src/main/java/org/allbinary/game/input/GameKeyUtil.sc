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
# jpackage org.allbinary.game.input
# jclass GameKeyUtil extends Object
global GameKeyUtil__sinit = 0:i64
global GameKeyUtil__sv_instance = 0:i64
# jsig GameKeyUtil__sget_instance -> i64
fn GameKeyUtil__sget_instance ()
    returning i64
    (GameKeyUtil__clinit)
    return (deref GameKeyUtil__sv_instance)
# jsig GameKeyUtil__sset_instance i64 -> i64
fn GameKeyUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (GameKeyUtil__clinit)
    GameKeyUtil__sv_instance = v
    return v
# jsig GameKeyUtil__clinit -> i64
fn GameKeyUtil__clinit ()
    returning i64
    if ((deref GameKeyUtil__sinit) != 0:i64)
        return 0:i64
    GameKeyUtil__sinit = 1:i64
    (Object__clinit)
    GameKeyUtil__sv_instance = (GameKeyUtil__new_0)
    return 0:i64
# jsig GameKeyUtil__initFields i64 -> i64
fn GameKeyUtil__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig GameKeyUtil__init_0 i64 -> i64
fn GameKeyUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GameKeyUtil__initFields this)
# jsig GameKeyUtil__new_0 -> i64
fn GameKeyUtil__new_0 ()
    returning i64
    (GameKeyUtil__clinit)
    local this : i64 = (jnew (deref jcid_GameKeyUtil) (deref jsize_GameKeyUtil))
    (GameKeyUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameKeyUtil__m_isDirectionKey_1__pI i64 i64 -> i64
fn GameKeyUtil__m_isDirectionKey_1__pI (this p_key)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    local l_key : i64 = p_key
    if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((deref l_key) == (Canvas__sget_UP)))) or (jt (jb ((deref l_key) == (Canvas__sget_DOWN))))))) or (jt (jb ((deref l_key) == (Canvas__sget_LEFT))))))) or (jt (jb ((deref l_key) == (Canvas__sget_RIGHT)))))))
        return 1:i64
    else
        return 0:i64
# jsig GameKeyUtil__s_getInstance_0 -> i64
fn GameKeyUtil__s_getInstance_0 ()
    returning i64
    (GameKeyUtil__clinit)
    return (GameKeyUtil__sget_instance)

