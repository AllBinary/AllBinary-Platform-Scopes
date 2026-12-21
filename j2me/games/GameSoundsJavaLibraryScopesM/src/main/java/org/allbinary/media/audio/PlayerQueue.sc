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
# jpackage org.allbinary.media.audio
# jclass PlayerQueue extends Object
# jfield PlayerQueue commonStrings list max
global PlayerQueue__sinit = 0:i64
global PlayerQueue__sv_TOTAL = 0:i64
# jsig PlayerQueue__sget_TOTAL -> i64
fn PlayerQueue__sget_TOTAL ()
    returning i64
    (PlayerQueue__clinit)
    return (deref PlayerQueue__sv_TOTAL)
# jsig PlayerQueue__sset_TOTAL i64 -> i64
fn PlayerQueue__sset_TOTAL (v)
    returning i64
    let v = (jI v)
    (PlayerQueue__clinit)
    PlayerQueue__sv_TOTAL = v
    return v
# jsig PlayerQueue__clinit -> i64
fn PlayerQueue__clinit ()
    returning i64
    if ((deref PlayerQueue__sinit) != 0:i64)
        return 0:i64
    PlayerQueue__sinit = 1:i64
    (Object__clinit)
    PlayerQueue__sv_TOTAL = (jr_str "Sounds In Queue: ")
    return 0:i64
# jsig PlayerQueue__initFields i64 -> i64
fn PlayerQueue__initFields (this)
    returning i64
    let this = (jI this)
    (PlayerQueue__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PlayerQueue__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlayerQueue__init_1 i64 i64 -> i64
fn PlayerQueue__init_1 (this p_max)
    returning i64
    let this = (jI this)
    let p_max = (jI p_max)
    local l_max : i64 = p_max
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PlayerQueue__initFields this)
    (PlayerQueue__uset_max this (deref l_max))
    return 0:i64
# jsig PlayerQueue__new_1 i64 -> i64
fn PlayerQueue__new_1 (p_max)
    returning i64
    let p_max = (jI p_max)
    (PlayerQueue__clinit)
    local this : i64 = (jnew (deref jcid_PlayerQueue) (deref jsize_PlayerQueue))
    (PlayerQueue__init_1 (deref this) p_max)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PlayerQueue__m_add_1__pO__xSound i64 i64 -> i64
fn PlayerQueue__m_add_1__pO__xSound (this p_sound)
    returning i64
    let this = (jI this)
    let p_sound = (jI p_sound)
    local l_sound : i64 = p_sound
    loop ()
        if (jt (jnot (jm_contains_1__hO__xSound (PlayerQueue__uget_list this) (deref l_sound))))
            (jm_add_1__hO__xSound (PlayerQueue__uget_list this) (deref l_sound))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (PreLogUtil__s_put_3__hSOS (jgetf_EXCEPTION (PlayerQueue__uget_commonStrings this)) this (jgetf_ADD (PlayerQueue__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlayerQueue__m_process_0 i64 -> i64
fn PlayerQueue__m_process_0 (this)
    returning i64
    let this = (jI this)
    local l_sound : i64 = (NoSound__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_played : i64 = 0:i64
        if (jt (jb ((jm_size_0 (PlayerQueue__uget_list this)) > 0:i64)))
            l_sound = (jm_removeAt_1__hI (PlayerQueue__uget_list this) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_sound) != 0:i64)))
                (jm_start_0 (jm_getPlayerP_0 (deref l_sound)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            loop ()
                if (jt (jb ((jm_size_0 (PlayerQueue__uget_list this)) > (PlayerQueue__uget_max this))))
                    (jm_removeAt_1__hI (PlayerQueue__uget_list this) 0:i64)
                    if ((deref jexc) != 0:i64)
                        break;
                    repeat;
                else
                    break;
            if ((deref jexc) != 0:i64)
                break;
            l_played = 1:i64
            _;
        return (deref l_played)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_resource : i64 = (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_sound) != 0:i64)))
            l_resource = (jm_getResource_0 (deref l_sound))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_EXCEPTION_LABEL (PlayerQueue__uget_commonStrings this))) (deref l_resource))) this (jgetf_PROCESS (PlayerQueue__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlayerQueue__m_clear_0 i64 -> i64
fn PlayerQueue__m_clear_0 (this)
    returning i64
    let this = (jI this)
    (jm_clear_0 (PlayerQueue__uget_list this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PlayerQueue__m_toString_0 i64 -> i64
fn PlayerQueue__m_toString_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (PlayerQueue__sget_TOTAL)) (jm_size_0 (PlayerQueue__uget_list this))))

