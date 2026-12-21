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
# jpackage org.allbinary.media.graphics.geography.map.racetrack
# jclass RaceTracksPathPrinter extends Object
global RaceTracksPathPrinter__sinit = 0:i64
# jsig RaceTracksPathPrinter__clinit -> i64
fn RaceTracksPathPrinter__clinit ()
    returning i64
    if ((deref RaceTracksPathPrinter__sinit) != 0:i64)
        return 0:i64
    RaceTracksPathPrinter__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig RaceTracksPathPrinter__initFields i64 -> i64
fn RaceTracksPathPrinter__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig RaceTracksPathPrinter__init_0 i64 -> i64
fn RaceTracksPathPrinter__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (RaceTracksPathPrinter__initFields this)
# jsig RaceTracksPathPrinter__new_0 -> i64
fn RaceTracksPathPrinter__new_0 ()
    returning i64
    (RaceTracksPathPrinter__clinit)
    local this : i64 = (jnew (deref jcid_RaceTracksPathPrinter) (deref jsize_RaceTracksPathPrinter))
    (RaceTracksPathPrinter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RaceTracksPathPrinter__m_printPath_1__pO__xBasicArrayList i64 i64 -> i64
fn RaceTracksPathPrinter__m_printPath_1__pO__xBasicArrayList (this p_list)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    local l_list : i64 = p_list
    local l_size : i64 = (jm_size_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N67053 : bool = true
    loop ()
        if (not (deref jfirst_N67053))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N67053 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_anyType : i64 = (jm_get_1__hI (deref l_list) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "pathList.add(cellPositionFactory.getInstance")) (jm_toString_0 (deref l_anyType))) (jr_str ");"))) this (jr_str "printPath"))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RaceTracksPathPrinter__m_printPaths_1__pO__xBasicArrayList i64 i64 -> i64
fn RaceTracksPathPrinter__m_printPaths_1__pO__xBasicArrayList (this p_list)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    local l_list : i64 = p_list
    local l_size : i64 = (jm_size_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N67383 : bool = true
    loop ()
        if (not (deref jfirst_N67383))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N67383 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jr_println (jm_toString_0 (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jr_str " Path ")) (deref l_index)) (jgetf_COLON_SEP (CommonLabels__s_getInstance_0)))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_printPath_1__hO__xBasicArrayList this (jm_get_1__hI (deref l_list) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

