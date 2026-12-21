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
# jpackage org.allbinary.game.layer
# jclass AllBinaryGameLayerManager extends AllBinaryLayerManager
# jfield AllBinaryGameLayerManager backgroundBasicColor foregroundBasicColor gameInfo playerGameInputCompositeInterface
global AllBinaryGameLayerManager__sinit = 0:i64
global AllBinaryGameLayerManager__sv_NULL_ALLBINARY_LAYER_MANAGER = 0:i64
# jsig AllBinaryGameLayerManager__sget_NULL_ALLBINARY_LAYER_MANAGER -> i64
fn AllBinaryGameLayerManager__sget_NULL_ALLBINARY_LAYER_MANAGER ()
    returning i64
    (AllBinaryGameLayerManager__clinit)
    return (deref AllBinaryGameLayerManager__sv_NULL_ALLBINARY_LAYER_MANAGER)
# jsig AllBinaryGameLayerManager__sset_NULL_ALLBINARY_LAYER_MANAGER i64 -> i64
fn AllBinaryGameLayerManager__sset_NULL_ALLBINARY_LAYER_MANAGER (v)
    returning i64
    let v = (jI v)
    (AllBinaryGameLayerManager__clinit)
    AllBinaryGameLayerManager__sv_NULL_ALLBINARY_LAYER_MANAGER = v
    return v
global AllBinaryGameLayerManager__sv_ID = 0:i64
# jsig AllBinaryGameLayerManager__sget_ID -> i64
fn AllBinaryGameLayerManager__sget_ID ()
    returning i64
    (AllBinaryGameLayerManager__clinit)
    return (deref AllBinaryGameLayerManager__sv_ID)
# jsig AllBinaryGameLayerManager__sset_ID i64 -> i64
fn AllBinaryGameLayerManager__sset_ID (v)
    returning i64
    let v = (jI v)
    (AllBinaryGameLayerManager__clinit)
    AllBinaryGameLayerManager__sv_ID = v
    return v
# jsig AllBinaryGameLayerManager__clinit -> i64
fn AllBinaryGameLayerManager__clinit ()
    returning i64
    if ((deref AllBinaryGameLayerManager__sinit) != 0:i64)
        return 0:i64
    AllBinaryGameLayerManager__sinit = 1:i64
    (AllBinaryLayerManager__clinit)
    AllBinaryGameLayerManager__sv_NULL_ALLBINARY_LAYER_MANAGER = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    AllBinaryGameLayerManager__sv_ID = (jm_getAt_1__hI (SmallIntegerSingletonFactory__s_getInstance_0) 22:i64)
    return 0:i64
# jsig AllBinaryGameLayerManager__initFields i64 -> i64
fn AllBinaryGameLayerManager__initFields (this)
    returning i64
    let this = (jI this)
    (AllBinaryGameLayerManager__uset_playerGameInputCompositeInterface this (NullPlayerGameInputComposite__sget_NULL_PLAYER_GAME_INPUT_COMPOSITE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameLayerManager__s_getNullInstance_0 -> i64
fn AllBinaryGameLayerManager__s_getNullInstance_0 ()
    returning i64
    (AllBinaryGameLayerManager__clinit)
    if (jt (jb ((AllBinaryGameLayerManager__sget_NULL_ALLBINARY_LAYER_MANAGER) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (AllBinaryGameLayerManager__sset_NULL_ALLBINARY_LAYER_MANAGER (AllBinaryGameLayerManager__new_3 (jgetf_BLACK (BasicColorFactory__s_getInstance_0)) (jgetf_WHITE (BasicColorFactory__s_getInstance_0)) (GameInfo__sget_NONE)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (AllBinaryGameLayerManager__sget_NULL_ALLBINARY_LAYER_MANAGER)
# jsig AllBinaryGameLayerManager__init_3 i64 i64 i64 i64 -> i64
fn AllBinaryGameLayerManager__init_3 (this p_backgroundBasicColor p_foregroundBasicColor p_gameInfo)
    returning i64
    let this = (jI this)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    let p_gameInfo = (jI p_gameInfo)
    local l_backgroundBasicColor : i64 = p_backgroundBasicColor
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    local l_gameInfo : i64 = p_gameInfo
    (AllBinaryLayerManager__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameLayerManager__initFields this)
    (AllBinaryGameLayerManager__uset_backgroundBasicColor this (deref l_backgroundBasicColor))
    (AllBinaryGameLayerManager__uset_foregroundBasicColor this (deref l_foregroundBasicColor))
    local l_itemColorFactory : i64 = (ItemColorFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jsetf_INVERT_PAINT (deref l_itemColorFactory) (jm_intValue_0 (AllBinaryGameLayerManager__uget_backgroundBasicColor this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jsetf_PAINT (deref l_itemColorFactory) (jm_intValue_0 (AllBinaryGameLayerManager__uget_foregroundBasicColor this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (AllBinaryGameLayerManager__uset_gameInfo this (deref l_gameInfo))
    return 0:i64
# jsig AllBinaryGameLayerManager__new_3 i64 i64 i64 -> i64
fn AllBinaryGameLayerManager__new_3 (p_backgroundBasicColor p_foregroundBasicColor p_gameInfo)
    returning i64
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    let p_gameInfo = (jI p_gameInfo)
    (AllBinaryGameLayerManager__clinit)
    local this : i64 = (jnew (deref jcid_AllBinaryGameLayerManager) (deref jsize_AllBinaryGameLayerManager))
    (AllBinaryGameLayerManager__init_3 (deref this) p_backgroundBasicColor p_foregroundBasicColor p_gameInfo)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig AllBinaryGameLayerManager__m_getLayerManager_0 i64 -> i64
fn AllBinaryGameLayerManager__m_getLayerManager_0 (this)
    returning i64
    let this = (jI this)
    return this
# jsig AllBinaryGameLayerManager__m_init_0 i64 -> i64
fn AllBinaryGameLayerManager__m_init_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig AllBinaryGameLayerManager__m_getBackgroundBasicColor_0 i64 -> i64
fn AllBinaryGameLayerManager__m_getBackgroundBasicColor_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameLayerManager__uget_backgroundBasicColor this)
# jsig AllBinaryGameLayerManager__m_setBackgroundBasicColor_1__pO__xBasicColor i64 i64 -> i64
fn AllBinaryGameLayerManager__m_setBackgroundBasicColor_1__pO__xBasicColor (this p_backgroundBasicColor)
    returning i64
    let this = (jI this)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    local l_backgroundBasicColor : i64 = p_backgroundBasicColor
    (AllBinaryGameLayerManager__uset_backgroundBasicColor this (deref l_backgroundBasicColor))
    (jsetf_INVERT_PAINT (ItemColorFactory__s_getInstance_0) (jm_intValue_0 (AllBinaryGameLayerManager__uget_backgroundBasicColor this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameLayerManager__m_getForegroundBasicColor_0 i64 -> i64
fn AllBinaryGameLayerManager__m_getForegroundBasicColor_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameLayerManager__uget_foregroundBasicColor this)
# jsig AllBinaryGameLayerManager__m_setForegroundBasicColor_1__pO__xBasicColor i64 i64 -> i64
fn AllBinaryGameLayerManager__m_setForegroundBasicColor_1__pO__xBasicColor (this p_foregroundBasicColor)
    returning i64
    let this = (jI this)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    (AllBinaryGameLayerManager__uset_foregroundBasicColor this (deref l_foregroundBasicColor))
    (jsetf_PAINT (ItemColorFactory__s_getInstance_0) (jm_intValue_0 (AllBinaryGameLayerManager__uget_foregroundBasicColor this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameLayerManager__m_getGameInfo_0 i64 -> i64
fn AllBinaryGameLayerManager__m_getGameInfo_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameLayerManager__uget_gameInfo this)
# jsig AllBinaryGameLayerManager__m_setGameInfo_1__pO__xGameInfo i64 i64 -> i64
fn AllBinaryGameLayerManager__m_setGameInfo_1__pO__xGameInfo (this p_gameInfo)
    returning i64
    let this = (jI this)
    let p_gameInfo = (jI p_gameInfo)
    local l_gameInfo : i64 = p_gameInfo
    (AllBinaryGameLayerManager__uset_gameInfo this (deref l_gameInfo))
    return 0:i64
# jsig AllBinaryGameLayerManager__m_setLayerProcessorList_1__pO__xBasicArrayList i64 i64 -> i64
fn AllBinaryGameLayerManager__m_setLayerProcessorList_1__pO__xBasicArrayList (this p_list)
    returning i64
    let this = (jI this)
    let p_list = (jI p_list)
    local l_list : i64 = p_list
    local l_layerProcessorInterfaceArray : i64 = (jr_newArray (jm_size_0 (deref l_list)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_layerProcessorInterfaceArray))
    local l_index : i64 = 0:i64
    local jfirst_N71323 : bool = true
    loop ()
        if (not (deref jfirst_N71323))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N71323 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        (jr_aset (deref l_layerProcessorInterfaceArray) (deref l_index) (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayerProcessorArray_1__hA__xLayerProcessorA this (deref l_layerProcessorInterfaceArray))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig AllBinaryGameLayerManager__m_setPlayerGameInputCompositeInterface_1__pO__xPlayerGameInputCompositeInterface i64 i64 -> i64
fn AllBinaryGameLayerManager__m_setPlayerGameInputCompositeInterface_1__pO__xPlayerGameInputCompositeInterface (this p_playerGameInputCompositeInterface)
    returning i64
    let this = (jI this)
    let p_playerGameInputCompositeInterface = (jI p_playerGameInputCompositeInterface)
    local l_playerGameInputCompositeInterface : i64 = p_playerGameInputCompositeInterface
    (AllBinaryGameLayerManager__uset_playerGameInputCompositeInterface this (deref l_playerGameInputCompositeInterface))
    return 0:i64
# jsig AllBinaryGameLayerManager__m_getPlayerGameInputCompositeInterface_0 i64 -> i64
fn AllBinaryGameLayerManager__m_getPlayerGameInputCompositeInterface_0 (this)
    returning i64
    let this = (jI this)
    return (AllBinaryGameLayerManager__uget_playerGameInputCompositeInterface this)

