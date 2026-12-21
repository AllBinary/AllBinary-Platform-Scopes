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
# jclass PropsTileMapPlacementVisitor extends TileMapPlacementVisitor
# jfield PropsTileMapPlacementVisitor logUtil randomFactory
global PropsTileMapPlacementVisitor__sinit = 0:i64
# jsig PropsTileMapPlacementVisitor__clinit -> i64
fn PropsTileMapPlacementVisitor__clinit ()
    returning i64
    if ((deref PropsTileMapPlacementVisitor__sinit) != 0:i64)
        return 0:i64
    PropsTileMapPlacementVisitor__sinit = 1:i64
    (TileMapPlacementVisitor__clinit)
    return 0:i64
# jsig PropsTileMapPlacementVisitor__initFields i64 -> i64
fn PropsTileMapPlacementVisitor__initFields (this)
    returning i64
    let this = (jI this)
    (PropsTileMapPlacementVisitor__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PropsTileMapPlacementVisitor__uset_randomFactory this (MyRandomFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PropsTileMapPlacementVisitor__init_0 i64 -> i64
fn PropsTileMapPlacementVisitor__init_0 (this)
    returning i64
    let this = (jI this)
    (TileMapPlacementVisitor__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PropsTileMapPlacementVisitor__initFields this)
# jsig PropsTileMapPlacementVisitor__new_0 -> i64
fn PropsTileMapPlacementVisitor__new_0 ()
    returning i64
    (PropsTileMapPlacementVisitor__clinit)
    local this : i64 = (jnew (deref jcid_PropsTileMapPlacementVisitor) (deref jsize_PropsTileMapPlacementVisitor))
    (PropsTileMapPlacementVisitor__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PropsTileMapPlacementVisitor__m_visit_2__pOA__xTiledMap_intAA i64 i64 i64 -> i64
fn PropsTileMapPlacementVisitor__m_visit_2__pOA__xTiledMap_intAA (this p_lastMap p_mapData)
    returning i64
    let this = (jI this)
    let p_lastMap = (jI p_lastMap)
    let p_mapData = (jI p_mapData)
    local l_lastMap : i64 = p_lastMap
    local l_mapData : i64 = p_mapData
    local l_layerIndex : i64 = 0:i64
    local l_tileLayer : i64 = (jm_getLayer_1__hI (deref l_lastMap) (deref l_layerIndex))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_mapArray : i64 = (jm_getMapArray_0 (deref l_tileLayer))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_mapData))
    local l_size2 : i64 = (jr_alen (jr_aget (deref l_mapData) 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N70367 : bool = true
    loop ()
        if (not (deref jfirst_N70367))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70367 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_index2 : i64 = 0:i64
        local jfirst_N70375 : bool = true
        loop ()
            if (not (deref jfirst_N70375))
                l_index2 = (ji ((deref l_index2) + 1:i64))
                _;
            jfirst_N70375 = false
            if (not (jt (jb ((deref l_index2) < (deref l_size2)))))
                break;
            if (jt (jb ((jr_aget (jr_aget (deref l_mapArray) (deref l_index)) (deref l_index2)) == 14:i64)))
                _;
            else
                (jm_visit2_4__hAAII__xintAA_intAA_int_int this (deref l_mapArray) (deref l_mapData) (deref l_index) (deref l_index2))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            if (jt (jb ((jirem (deref l_index) 7:i64) == 0:i64)))
                if (jt (jb ((jr_aget (jr_aget (deref l_mapArray) (deref l_index)) (deref l_index2)) == 19:i64)))
                    local l_randomInt : i64 = (jm_getAbsoluteNextIntAllowZero_1__hI (PropsTileMapPlacementVisitor__uget_randomFactory this) 3:i64)
                    if ((deref jexc) != 0:i64)
                        break;
                    if (jt (jb ((deref l_randomInt) == 0:i64)))
                        (jr_aset (jr_aget (deref l_mapData) (deref l_index)) (deref l_index2) 1:i64)
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    else
                        if (jt (jb ((deref l_randomInt) == 1:i64)))
                            (jr_aset (jr_aget (deref l_mapData) (deref l_index)) (deref l_index2) 81:i64)
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        else
                            if (jt (jb ((deref l_randomInt) == 2:i64)))
                                (jr_aset (jr_aget (deref l_mapData) (deref l_index)) (deref l_index2) 97:i64)
                                if ((deref jexc) != 0:i64)
                                    break;
                                _;
                            _;
                        _;
                    _;
                else
                    if (jt (jb ((jr_aget (jr_aget (deref l_mapArray) (deref l_index)) (deref l_index2)) == 17:i64)))
                        local l_randomInt : i64 = (jm_getAbsoluteNextIntAllowZero_1__hI (PropsTileMapPlacementVisitor__uget_randomFactory this) 3:i64)
                        if ((deref jexc) != 0:i64)
                            break;
                        if (jt (jb ((deref l_randomInt) == 0:i64)))
                            (jr_aset (jr_aget (deref l_mapData) (deref l_index)) (deref l_index2) 17:i64)
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        else
                            if (jt (jb ((deref l_randomInt) == 1:i64)))
                                (jr_aset (jr_aget (deref l_mapData) (deref l_index)) (deref l_index2) 81:i64)
                                if ((deref jexc) != 0:i64)
                                    break;
                                _;
                            else
                                if (jt (jb ((deref l_randomInt) == 2:i64)))
                                    (jr_aset (jr_aget (deref l_mapData) (deref l_index)) (deref l_index2) 97:i64)
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    _;
                                _;
                            _;
                        _;
                    _;
                _;
            if (jt (jb ((jirem (deref l_index2) 7:i64) == 0:i64)))
                if (jt (jb ((jr_aget (jr_aget (deref l_mapArray) (deref l_index)) (deref l_index2)) == 34:i64)))
                    local l_randomInt : i64 = (jm_getAbsoluteNextIntAllowZero_1__hI (PropsTileMapPlacementVisitor__uget_randomFactory this) 4:i64)
                    if ((deref jexc) != 0:i64)
                        break;
                    if (jt (jb ((deref l_randomInt) == 0:i64)))
                        (jr_aset (jr_aget (deref l_mapData) (deref l_index)) (deref l_index2) 33:i64)
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    else
                        if (jt (jb ((deref l_randomInt) == 1:i64)))
                            (jr_aset (jr_aget (deref l_mapData) (deref l_index)) (deref l_index2) 65:i64)
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        else
                            if (jt (jb ((deref l_randomInt) == 2:i64)))
                                (jr_aset (jr_aget (deref l_mapData) (deref l_index)) (deref l_index2) 81:i64)
                                if ((deref jexc) != 0:i64)
                                    break;
                                _;
                            else
                                if (jt (jb ((deref l_randomInt) == 3:i64)))
                                    (jr_aset (jr_aget (deref l_mapData) (deref l_index)) (deref l_index2) 97:i64)
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    _;
                                _;
                            _;
                        _;
                    _;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PropsTileMapPlacementVisitor__m_visit2_4__pAAII__xintAA_intAA_int_int i64 i64 i64 i64 i64 -> i64
fn PropsTileMapPlacementVisitor__m_visit2_4__pAAII__xintAA_intAA_int_int (this p_mapArray p_mapData p_index p_index2)
    returning i64
    let this = (jI this)
    let p_mapArray = (jI p_mapArray)
    let p_mapData = (jI p_mapData)
    let p_index = (jI p_index)
    let p_index2 = (jI p_index2)
    local l_mapArray : i64 = p_mapArray
    local l_mapData : i64 = p_mapData
    local l_index : i64 = p_index
    local l_index2 : i64 = p_index2
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_countX : i64 = 0:i64
    local l_countY : i64 = 0:i64
    local l_index3 : i64 = (ji ((deref l_index) - 1:i64))
    local l_index4 : i64 = (ji ((deref l_index2) - 1:i64))
    local jfirst_N71989 : bool = true
    loop ()
        if (not (deref jfirst_N71989))
            l_index4 = (ji ((deref l_index4) - 1:i64))
            _;
        jfirst_N71989 = false
        if (not (jt (jb ((deref l_index4) > 0:i64))))
            break;
        l_index3 = (ji ((deref l_index3) - 1:i64))
        if (jt (jb ((jt (jb ((deref l_index3) < 0:i64))) or (jt (jb ((deref l_index4) < 0:i64))))))
            return 0:i64
        if (jt (jb ((jt (jb ((jr_aget (jr_aget (deref l_mapArray) (deref l_index3)) (deref l_index4)) != 14:i64))) or (jt (jb ((jr_aget (jr_aget (deref l_mapData) (deref l_index3)) (deref l_index4)) != 0:i64))))))
            if (jt (jb ((jt (jb ((deref l_countX) > 10:i64))) and (jt (jb ((deref l_countY) > 10:i64))))))
                local l_index5 : i64 = (ji ((deref l_index3) + 1:i64))
                local jfirst_N72209 : bool = true
                loop ()
                    if (not (deref jfirst_N72209))
                        l_index5 = (ji ((deref l_index5) + 1:i64))
                        _;
                    jfirst_N72209 = false
                    if (not (jt (jb ((deref l_index5) < (ji ((deref l_index) - 1:i64))))))
                        break;
                    local l_index6 : i64 = (ji ((deref l_index4) + 1:i64))
                    local jfirst_N72217 : bool = true
                    loop ()
                        if (not (deref jfirst_N72217))
                            l_index6 = (ji ((deref l_index6) + 1:i64))
                            _;
                        jfirst_N72217 = false
                        if (not (jt (jb ((deref l_index6) < (ji ((deref l_index2) - 1:i64))))))
                            break;
                        if (jt (jb ((jt (jb ((jr_aget (jr_aget (deref l_mapArray) (deref l_index5)) (deref l_index6)) != 14:i64))) or (jt (jb ((jr_aget (jr_aget (deref l_mapData) (deref l_index5)) (deref l_index6)) != 0:i64))))))
                            return 0:i64
                        repeat;
                    if ((deref jexc) != 0:i64)
                        break;
                    repeat;
                if ((deref jexc) != 0:i64)
                    break;
                local l_x : i64 = (ji ((deref l_index) - (jidiv (deref l_countX) 2:i64)))
                local l_y : i64 = (ji ((deref l_index2) - (jidiv (deref l_countY) 2:i64)))
                if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((deref l_x) >= 0:i64))) and (jt (jb ((deref l_y) >= 0:i64)))))) and (jt (jb ((deref l_x) < (jr_alen (deref l_mapData)))))))) and (jt (jb ((deref l_y) < (jr_alen (jr_aget (deref l_mapData) 0:i64))))))))
                    _;
                _;
            return 0:i64
        l_countY = (ji ((deref l_countY) + 1:i64))
        l_countX = (ji ((deref l_countX) + 1:i64))
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

