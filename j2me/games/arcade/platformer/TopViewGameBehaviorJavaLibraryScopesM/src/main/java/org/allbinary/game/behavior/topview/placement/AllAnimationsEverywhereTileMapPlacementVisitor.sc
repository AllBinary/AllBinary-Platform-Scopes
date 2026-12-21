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
# jpackage org.allbinary.game.behavior.topview.placement
# jclass AllAnimationsEverywhereTileMapPlacementVisitor extends TileMapPlacementVisitor
global AllAnimationsEverywhereTileMapPlacementVisitor__sinit = 0:i64
# jsig AllAnimationsEverywhereTileMapPlacementVisitor__clinit -> i64
fn AllAnimationsEverywhereTileMapPlacementVisitor__clinit ()
    returning i64
    if ((deref AllAnimationsEverywhereTileMapPlacementVisitor__sinit) != 0:i64)
        return 0:i64
    AllAnimationsEverywhereTileMapPlacementVisitor__sinit = 1:i64
    (TileMapPlacementVisitor__clinit)
    return 0:i64
# jsig AllAnimationsEverywhereTileMapPlacementVisitor__initFields i64 -> i64
fn AllAnimationsEverywhereTileMapPlacementVisitor__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllAnimationsEverywhereTileMapPlacementVisitor__init_0 i64 -> i64
fn AllAnimationsEverywhereTileMapPlacementVisitor__init_0 (this)
    returning i64
    let this = (jI this)
    (TileMapPlacementVisitor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (AllAnimationsEverywhereTileMapPlacementVisitor__initFields this)
# jsig AllAnimationsEverywhereTileMapPlacementVisitor__new_0 -> i64
fn AllAnimationsEverywhereTileMapPlacementVisitor__new_0 ()
    returning i64
    (AllAnimationsEverywhereTileMapPlacementVisitor__clinit)
    local this : i64 = (jnew (deref jcid_AllAnimationsEverywhereTileMapPlacementVisitor) (deref jsize_AllAnimationsEverywhereTileMapPlacementVisitor))
    (AllAnimationsEverywhereTileMapPlacementVisitor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllAnimationsEverywhereTileMapPlacementVisitor__m_visit_2__pOA__xTiledMap_intAA i64 i64 i64 -> i64
fn AllAnimationsEverywhereTileMapPlacementVisitor__m_visit_2__pOA__xTiledMap_intAA (this p_lastMap p_mapData)
    returning i64
    let this = (jI this)
    let p_lastMap = (jI p_lastMap)
    let p_mapData = (jI p_mapData)
    local l_lastMap : i64 = p_lastMap
    local l_mapData : i64 = p_mapData
    local l_size : i64 = (jr_alen (deref l_mapData))
    local l_size2 : i64 = (ji ((jr_alen (jr_aget (deref l_mapData) 0:i64)) - 7:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N67648 : bool = true
    loop ()
        if (not (deref jfirst_N67648))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N67648 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_index2 : i64 = 0:i64
        local jfirst_N67656 : bool = true
        loop ()
            if (not (deref jfirst_N67656))
                l_index2 = (ji ((deref l_index2) + 7:i64))
                _;
            jfirst_N67656 = false
            if (not (jt (jb ((deref l_index2) < (deref l_size2)))))
                break;
            (jr_aset (jr_aget (deref l_mapData) (deref l_index)) (deref l_index2) 1:i64)
            if ((deref jexc) != 0:i64)
                break;
            (jr_aset (jr_aget (deref l_mapData) (deref l_index)) (ji ((deref l_index2) + 1:i64)) 17:i64)
            if ((deref jexc) != 0:i64)
                break;
            (jr_aset (jr_aget (deref l_mapData) (deref l_index)) (ji ((deref l_index2) + 2:i64)) 33:i64)
            if ((deref jexc) != 0:i64)
                break;
            (jr_aset (jr_aget (deref l_mapData) (deref l_index)) (ji ((deref l_index2) + 3:i64)) 49:i64)
            if ((deref jexc) != 0:i64)
                break;
            (jr_aset (jr_aget (deref l_mapData) (deref l_index)) (ji ((deref l_index2) + 4:i64)) 65:i64)
            if ((deref jexc) != 0:i64)
                break;
            (jr_aset (jr_aget (deref l_mapData) (deref l_index)) (ji ((deref l_index2) + 5:i64)) 81:i64)
            if ((deref jexc) != 0:i64)
                break;
            (jr_aset (jr_aget (deref l_mapData) (deref l_index)) (ji ((deref l_index2) + 6:i64)) 97:i64)
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

