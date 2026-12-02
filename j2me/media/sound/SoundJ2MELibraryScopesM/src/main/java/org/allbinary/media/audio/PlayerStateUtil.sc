#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jpackage org.allbinary.media.audio
# jclass PlayerStateUtil extends Object
# jfield PlayerStateUtil commonStrings UNREALIZED REALIZED PREFETCHED STARTED CLOSED
global PlayerStateUtil__sinit = 0:i64
global PlayerStateUtil__sv_instance = 0:i64
# jsig PlayerStateUtil__sget_instance -> i64
fn PlayerStateUtil__sget_instance ()
    returning i64
    (PlayerStateUtil__clinit)
    return (deref PlayerStateUtil__sv_instance)
# jsig PlayerStateUtil__sset_instance i64 -> i64
fn PlayerStateUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (PlayerStateUtil__clinit)
    PlayerStateUtil__sv_instance = v
    return v
# jsig PlayerStateUtil__clinit -> i64
fn PlayerStateUtil__clinit ()
    returning i64
    if ((deref PlayerStateUtil__sinit) != 0:i64)
        return 0:i64
    PlayerStateUtil__sinit = 1:i64
    (Object__clinit)
    PlayerStateUtil__sv_instance = (PlayerStateUtil__new_0)
    return 0:i64
# jsig PlayerStateUtil__initFields i64 -> i64
fn PlayerStateUtil__initFields (this)
    returning i64
    let this = (jI this)
    (PlayerStateUtil__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PlayerStateUtil__uset_UNREALIZED this (jr_str "UNREALIZED"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PlayerStateUtil__uset_REALIZED this (jr_str "REALIZED"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PlayerStateUtil__uset_PREFETCHED this (jr_str "PREFETCHED"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PlayerStateUtil__uset_STARTED this (jr_str "STARTED"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PlayerStateUtil__uset_CLOSED this (jr_str "CLOSED"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlayerStateUtil__init_0 i64 -> i64
fn PlayerStateUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PlayerStateUtil__initFields this)
# jsig PlayerStateUtil__new_0 -> i64
fn PlayerStateUtil__new_0 ()
    returning i64
    (PlayerStateUtil__clinit)
    local this : i64 = (jnew (deref jcid_PlayerStateUtil) (deref jsize_PlayerStateUtil))
    (PlayerStateUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PlayerStateUtil__s_getInstance_0 -> i64
fn PlayerStateUtil__s_getInstance_0 ()
    returning i64
    (PlayerStateUtil__clinit)
    return (PlayerStateUtil__sget_instance)
# jsig PlayerStateUtil__m_convert_1__pI i64 i64 -> i64
fn PlayerStateUtil__m_convert_1__pI (this p_state)
    returning i64
    let this = (jI this)
    let p_state = (jI p_state)
    local l_state : i64 = p_state
    if (jt (jb ((deref l_state) == (Player__sget_UNREALIZED))))
        return (PlayerStateUtil__uget_UNREALIZED this)
    else
        if (jt (jb ((deref l_state) == (Player__sget_REALIZED))))
            return (PlayerStateUtil__uget_REALIZED this)
        else
            if (jt (jb ((deref l_state) == (Player__sget_PREFETCHED))))
                return (PlayerStateUtil__uget_PREFETCHED this)
            else
                if (jt (jb ((deref l_state) == (Player__sget_STARTED))))
                    return (PlayerStateUtil__uget_STARTED this)
                else
                    if (jt (jb ((deref l_state) == (Player__sget_CLOSED))))
                        return (PlayerStateUtil__uget_CLOSED this)
                    _;
                _;
            _;
        _;
    return (jgetf_UNKNOWN (PlayerStateUtil__uget_commonStrings this))

