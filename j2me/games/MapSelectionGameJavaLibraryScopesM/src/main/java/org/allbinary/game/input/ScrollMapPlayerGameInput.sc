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
# jclass ScrollMapPlayerGameInput extends PlayerGameInput
# jfield ScrollMapPlayerGameInput inputProcessorArray border inputList isSingleKeyProcessing geographicMapInterface maxBottom maxRight scrollMapEvent
global ScrollMapPlayerGameInput__sinit = 0:i64
# jsig ScrollMapPlayerGameInput__clinit -> i64
fn ScrollMapPlayerGameInput__clinit ()
    returning i64
    if ((deref ScrollMapPlayerGameInput__sinit) != 0:i64)
        return 0:i64
    ScrollMapPlayerGameInput__sinit = 1:i64
    (PlayerGameInput__clinit)
    return 0:i64
# jsig ScrollMapPlayerGameInput__initFields i64 -> i64
fn ScrollMapPlayerGameInput__initFields (this)
    returning i64
    let this = (jI this)
    (ScrollMapPlayerGameInput__uset_inputProcessorArray this (jr_newArray (jgetf_MAX (InputFactory__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScrollMapPlayerGameInput__uset_border this 150:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScrollMapPlayerGameInput__uset_isSingleKeyProcessing this (jb ((jt (jm_isFeature_1__hU (Features__s_getInstance_0) (jgetf_SINGLE_KEY_REPEAT_PRESS (InputFeatureFactory__s_getInstance_0)))) or (jt (jm_isFeature_1__hU (Features__s_getInstance_0) (jgetf_SINGLE_KEY_PRESS (InputFeatureFactory__s_getInstance_0)))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScrollMapPlayerGameInput__uset_scrollMapEvent this (ScrollMapEvent__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ScrollMapPlayerGameInput__init_3 i64 i64 i64 i64 -> i64
fn ScrollMapPlayerGameInput__init_3 (this p_geographicMapInterface p_list p_playerInputId)
    returning i64
    let this = (jI this)
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    let p_list = (jI p_list)
    let p_playerInputId = (jI p_playerInputId)
    local l_geographicMapInterface : i64 = p_geographicMapInterface
    local l_list : i64 = p_list
    local l_playerInputId : i64 = p_playerInputId
    (PlayerGameInput__init_3 this (deref l_list) (BasicArrayListD__new_0) (deref l_playerInputId))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScrollMapPlayerGameInput__initFields this)
    (jm_initInputProcessors_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScrollMapPlayerGameInput__uset_geographicMapInterface this (deref l_geographicMapInterface))
    (ScrollMapPlayerGameInput__uset_inputList this (deref l_list))
    (jm_init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ScrollMapPlayerGameInput__new_3 i64 i64 i64 -> i64
fn ScrollMapPlayerGameInput__new_3 (p_geographicMapInterface p_list p_playerInputId)
    returning i64
    let p_geographicMapInterface = (jI p_geographicMapInterface)
    let p_list = (jI p_list)
    let p_playerInputId = (jI p_playerInputId)
    (ScrollMapPlayerGameInput__clinit)
    local this : i64 = (jnew (deref jcid_ScrollMapPlayerGameInput) (deref jsize_ScrollMapPlayerGameInput))
    (ScrollMapPlayerGameInput__init_3 (deref this) p_geographicMapInterface p_list p_playerInputId)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ScrollMapPlayerGameInput__m_move_2__pII i64 i64 i64 -> i64
fn ScrollMapPlayerGameInput__m_move_2__pII (this p_dx p_dy)
    returning i64
    let this = (jI this)
    let p_dx = (jI p_dx)
    let p_dy = (jI p_dy)
    local l_dx : i64 = p_dx
    local l_dy : i64 = p_dy
    local l_terrainTiledLayer : i64 = (jm_getAllBinaryTiledLayer_0 (ScrollMapPlayerGameInput__uget_geographicMapInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_moveDXY_2__hII (deref l_terrainTiledLayer) (ji (0:i64 - (deref l_dx))) (ji (0:i64 - (deref l_dy))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setDxDy_2__hII (ScrollMapPlayerGameInput__uget_scrollMapEvent this) (ji (0:i64 - (deref l_dx))) (ji (0:i64 - (deref l_dy))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fireEvent_1__hO (ScrollMapEventHandler__s_getInstance_0) (ScrollMapPlayerGameInput__uget_scrollMapEvent this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ScrollMapPlayerGameInput__m_init_0 i64 -> i64
fn ScrollMapPlayerGameInput__m_init_0 (this)
    returning i64
    let this = (jI this)
    (ScrollMapPlayerGameInput__uset_maxBottom this (jm_getSpecialHeight_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ScrollMapPlayerGameInput__uset_maxRight this (jm_getSpecialWidth_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ScrollMapPlayerGameInput__m_scrollMiddleX_0 i64 -> i64
fn ScrollMapPlayerGameInput__m_scrollMiddleX_0 (this)
    returning i64
    let this = (jI this)
    local l_terrainTiledLayer : i64 = (jm_getAllBinaryTiledLayer_0 (ScrollMapPlayerGameInput__uget_geographicMapInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_displayInfo : i64 = (DisplayInfoSingleton__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_move_2__hII this (ji (0:i64 - (jm_getXP_0 (deref l_terrainTiledLayer)))) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getWidth_0 (deref l_terrainTiledLayer)) < (jm_getLastWidth_0 (deref l_displayInfo)))))
        local l_diffX : i64 = (jishr (ji ((jm_getLastWidth_0 (deref l_displayInfo)) - (jm_getWidth_0 (deref l_terrainTiledLayer)))) 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_move_2__hII this (ji (0:i64 - (deref l_diffX))) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        local l_diffX : i64 = (jishr (ji ((jm_getWidth_0 (deref l_terrainTiledLayer)) - (jm_getLastWidth_0 (deref l_displayInfo)))) 1:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_move_2__hII this (deref l_diffX) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ScrollMapPlayerGameInput__m_scrollY_1__pI i64 i64 -> i64
fn ScrollMapPlayerGameInput__m_scrollY_1__pI (this p_anchor)
    returning i64
    let this = (jI this)
    let p_anchor = (jI p_anchor)
    local l_anchor : i64 = p_anchor
    local l_terrainTiledLayer : i64 = (jm_getAllBinaryTiledLayer_0 (ScrollMapPlayerGameInput__uget_geographicMapInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_displayInfo : i64 = (DisplayInfoSingleton__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_anchor) == (Graphics__sget_TOP))))
        (jm_putF_3__hSOS (ScrollMapPlayerGameInput__uget_logUtil this) (jr_str "Top") this (jr_str "scrollY"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((deref l_anchor) == (Graphics__sget_BOTTOM))))
            (jm_putF_3__hSOS (ScrollMapPlayerGameInput__uget_logUtil this) (jr_str "Bottom") this (jr_str "scrollY"))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_diffY : i64 = (ji ((jm_getHeight_0 (deref l_terrainTiledLayer)) - (jm_getLastHeight_0 (deref l_displayInfo))))
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_move_2__hII this 0:i64 (deref l_diffY))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (jt (jb ((deref l_anchor) == (Graphics__sget_VCENTER))))
                (jm_putF_3__hSOS (ScrollMapPlayerGameInput__uget_logUtil this) (jr_str "Center") this (jr_str "scrollY"))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                local l_diffY : i64 = (jidiv (ji ((jm_getHeight_0 (deref l_terrainTiledLayer)) - (jm_getLastHeight_0 (deref l_displayInfo)))) 2:i64)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                (jm_move_2__hII this 0:i64 (deref l_diffY))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                (jthrow (Exception__new_1 (jr_str "No Such Anchor Supported")))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    return 0:i64
# jsig ScrollMapPlayerGameInput__m_up_0 i64 -> i64
fn ScrollMapPlayerGameInput__m_up_0 (this)
    returning i64
    let this = (jI this)
    local l_y : i64 = (ji ((jm_getYP_0 (jm_getAllBinaryTiledLayer_0 (ScrollMapPlayerGameInput__uget_geographicMapInterface this))) - 10:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_keepOnMapMinY_1__hI this (deref l_y)))
        (jm_move_2__hII this 0:i64 -10:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ScrollMapPlayerGameInput__m_down_0 i64 -> i64
fn ScrollMapPlayerGameInput__m_down_0 (this)
    returning i64
    let this = (jI this)
    local l_y : i64 = (ji ((ji (0:i64 - (jm_getYP_0 (jm_getAllBinaryTiledLayer_0 (ScrollMapPlayerGameInput__uget_geographicMapInterface this))))) + 10:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_keepOnMapMaxY_1__hI this (deref l_y)))
        (jm_move_2__hII this 0:i64 10:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ScrollMapPlayerGameInput__m_right_0 i64 -> i64
fn ScrollMapPlayerGameInput__m_right_0 (this)
    returning i64
    let this = (jI this)
    local l_x : i64 = (ji ((jm_getYP_0 (jm_getAllBinaryTiledLayer_0 (ScrollMapPlayerGameInput__uget_geographicMapInterface this))) + 10:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_keepOnMapMinX_1__hI this (deref l_x)))
        (jm_move_2__hII this 10:i64 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ScrollMapPlayerGameInput__m_left_0 i64 -> i64
fn ScrollMapPlayerGameInput__m_left_0 (this)
    returning i64
    let this = (jI this)
    local l_x : i64 = (ji ((ji (0:i64 - (jm_getYP_0 (jm_getAllBinaryTiledLayer_0 (ScrollMapPlayerGameInput__uget_geographicMapInterface this))))) - 10:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_keepOnMapMaxX_1__hI this (deref l_x)))
        (jm_move_2__hII this -10:i64 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ScrollMapPlayerGameInput__m_initInputProcessors_0 i64 -> i64
fn ScrollMapPlayerGameInput__m_initInputProcessors_0 (this)
    returning i64
    let this = (jI this)
    (jr_aset (ScrollMapPlayerGameInput__uget_inputProcessorArray this) (Canvas__sget_UP) (ScrollMapUpGameInputProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (ScrollMapPlayerGameInput__uget_inputProcessorArray this) (Canvas__sget_DOWN) (ScrollMapDownGameInputProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (ScrollMapPlayerGameInput__uget_inputProcessorArray this) (Canvas__sget_KEY_NUM9) (ScrollMapRightGameInputProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_aset (ScrollMapPlayerGameInput__uget_inputProcessorArray this) (Canvas__sget_KEY_NUM7) (ScrollMapLeftGameInputProcessor__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameInputProcessorUtil__s_init_1__hA (ScrollMapPlayerGameInput__uget_inputProcessorArray this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ScrollMapPlayerGameInput__m_processInputKey_1__pI i64 i64 -> i64
fn ScrollMapPlayerGameInput__m_processInputKey_1__pI (this p_key)
    returning i64
    let this = (jI this)
    let p_key = (jI p_key)
    local l_key : i64 = p_key
    (jm_processEvent_2__hUU (jr_aget (ScrollMapPlayerGameInput__uget_inputProcessorArray this) (deref l_key)) (AllBinaryGameLayerManager__s_getNullInstance_0) (GameKeyEvent__sget_NONE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ScrollMapPlayerGameInput__m_processInput_1__pO__xAllBinaryLayerManager i64 i64 -> i64
fn ScrollMapPlayerGameInput__m_processInput_1__pO__xAllBinaryLayerManager (this p_layerManager)
    returning i64
    let this = (jI this)
    let p_layerManager = (jI p_layerManager)
    local l_layerManager : i64 = p_layerManager
    loop ()
        local l_size : i64 = (jm_size_0 (ScrollMapPlayerGameInput__uget_inputList this))
        if ((deref jexc) != 0:i64)
            break;
        local l_key : i64 = 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N82018 : bool = true
        loop ()
            if (not (deref jfirst_N82018))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N82018 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_gameKeyEvent : i64 = (jm_get_1__hI (ScrollMapPlayerGameInput__uget_inputList this) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            l_key = (jm_getKey_0 (deref l_gameKeyEvent))
            if ((deref jexc) != 0:i64)
                break;
            (jm_processInputKey_1__hI this (deref l_key))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        if (jt (ScrollMapPlayerGameInput__uget_isSingleKeyProcessing this))
            (jm_clear_0 this)
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_update_0 this)
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (ScrollMapPlayerGameInput__uget_logUtil this) (jgetf_EXCEPTION (ScrollMapPlayerGameInput__uget_commonStrings this)) this (jgetf_PROCESS_INPUT (ScrollMapPlayerGameInput__uget_gameInputStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ScrollMapPlayerGameInput__m_getSpecialHeight_0 i64 -> i64
fn ScrollMapPlayerGameInput__m_getSpecialHeight_0 (this)
    returning i64
    let this = (jI this)
    local l_terrainTiledLayer : i64 = (jm_getAllBinaryTiledLayer_0 (ScrollMapPlayerGameInput__uget_geographicMapInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_displayInfo : i64 = (DisplayInfoSingleton__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getHeight_0 (deref l_terrainTiledLayer)) > (jm_getLastHeight_0 (deref l_displayInfo)))))
        return (ji ((jm_getHeight_0 (deref l_terrainTiledLayer)) - (jm_getLastHeight_0 (deref l_displayInfo))))
    else
        return (ji ((ji ((jm_getLastHeight_0 (deref l_displayInfo)) - (jm_getHeight_0 (deref l_terrainTiledLayer)))) + (jm_getCellHeight_0 (deref l_terrainTiledLayer))))
# jsig ScrollMapPlayerGameInput__m_getSpecialWidth_0 i64 -> i64
fn ScrollMapPlayerGameInput__m_getSpecialWidth_0 (this)
    returning i64
    let this = (jI this)
    local l_terrainTiledLayer : i64 = (jm_getAllBinaryTiledLayer_0 (ScrollMapPlayerGameInput__uget_geographicMapInterface this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_displayInfo : i64 = (DisplayInfoSingleton__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getWidth_0 (deref l_terrainTiledLayer)) > (jm_getLastWidth_0 (deref l_displayInfo)))))
        return (ji ((jm_getWidth_0 (deref l_terrainTiledLayer)) - (jm_getLastWidth_0 (deref l_displayInfo))))
    else
        return (ji ((ji ((jm_getLastWidth_0 (deref l_displayInfo)) - (jm_getWidth_0 (deref l_terrainTiledLayer)))) + (jm_getCellWidth_0 (deref l_terrainTiledLayer))))
# jsig ScrollMapPlayerGameInput__m_keepOnMapMaxY_1__pI i64 i64 -> i64
fn ScrollMapPlayerGameInput__m_keepOnMapMaxY_1__pI (this p_newY)
    returning i64
    let this = (jI this)
    let p_newY = (jI p_newY)
    local l_newY : i64 = p_newY
    local l_y : i64 = (jm_getYP_0 (jm_getAllBinaryTiledLayer_0 (ScrollMapPlayerGameInput__uget_geographicMapInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_y) > (ji ((ScrollMapPlayerGameInput__uget_maxBottom this) + (ScrollMapPlayerGameInput__uget_border this))))))
        return 0:i64
    else
        return 1:i64
# jsig ScrollMapPlayerGameInput__m_keepOnMapMinY_1__pI i64 i64 -> i64
fn ScrollMapPlayerGameInput__m_keepOnMapMinY_1__pI (this p_newY)
    returning i64
    let this = (jI this)
    let p_newY = (jI p_newY)
    local l_newY : i64 = p_newY
    local l_y : i64 = (jm_getYP_0 (jm_getAllBinaryTiledLayer_0 (ScrollMapPlayerGameInput__uget_geographicMapInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_y) < (ji (0:i64 - (ScrollMapPlayerGameInput__uget_border this))))))
        return 0:i64
    else
        return 1:i64
# jsig ScrollMapPlayerGameInput__m_keepOnMapMaxX_1__pI i64 i64 -> i64
fn ScrollMapPlayerGameInput__m_keepOnMapMaxX_1__pI (this p_newX)
    returning i64
    let this = (jI this)
    let p_newX = (jI p_newX)
    local l_newX : i64 = p_newX
    local l_x : i64 = (jm_getXP_0 (jm_getAllBinaryTiledLayer_0 (ScrollMapPlayerGameInput__uget_geographicMapInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_x) < (ji ((ji (0:i64 - (ScrollMapPlayerGameInput__uget_maxRight this))) - (ScrollMapPlayerGameInput__uget_border this))))))
        return 0:i64
    else
        return 1:i64
# jsig ScrollMapPlayerGameInput__m_keepOnMapMinX_1__pI i64 i64 -> i64
fn ScrollMapPlayerGameInput__m_keepOnMapMinX_1__pI (this p_newX)
    returning i64
    let this = (jI this)
    let p_newX = (jI p_newX)
    local l_newX : i64 = p_newX
    local l_x : i64 = (jm_getXP_0 (jm_getAllBinaryTiledLayer_0 (ScrollMapPlayerGameInput__uget_geographicMapInterface this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_x) > (ScrollMapPlayerGameInput__uget_border this))))
        return 0:i64
    else
        return 1:i64

