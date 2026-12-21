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
# jpackage org.allbinary.game.configuration.feature
# jclass GameFeatureItemStateListener extends Object implements ItemStateListener
# jfield GameFeatureItemStateListener logUtil gameOptionsForm
global GameFeatureItemStateListener__sinit = 0:i64
global GameFeatureItemStateListener__sv_toggleList = 0:i64
# jsig GameFeatureItemStateListener__sget_toggleList -> i64
fn GameFeatureItemStateListener__sget_toggleList ()
    returning i64
    (GameFeatureItemStateListener__clinit)
    return (deref GameFeatureItemStateListener__sv_toggleList)
# jsig GameFeatureItemStateListener__sset_toggleList i64 -> i64
fn GameFeatureItemStateListener__sset_toggleList (v)
    returning i64
    let v = (jI v)
    (GameFeatureItemStateListener__clinit)
    GameFeatureItemStateListener__sv_toggleList = v
    return v
# jsig GameFeatureItemStateListener__clinit -> i64
fn GameFeatureItemStateListener__clinit ()
    returning i64
    if ((deref GameFeatureItemStateListener__sinit) != 0:i64)
        return 0:i64
    GameFeatureItemStateListener__sinit = 1:i64
    (Object__clinit)
    GameFeatureItemStateListener__sv_toggleList = (BasicArrayListD__new_0)
    return 0:i64
# jsig GameFeatureItemStateListener__initFields i64 -> i64
fn GameFeatureItemStateListener__initFields (this)
    returning i64
    let this = (jI this)
    (GameFeatureItemStateListener__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameFeatureItemStateListener__init_1 i64 i64 -> i64
fn GameFeatureItemStateListener__init_1 (this p_gameOptionsForm)
    returning i64
    let this = (jI this)
    let p_gameOptionsForm = (jI p_gameOptionsForm)
    local l_gameOptionsForm : i64 = p_gameOptionsForm
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameFeatureItemStateListener__initFields this)
    (GameFeatureItemStateListener__uset_gameOptionsForm this (deref l_gameOptionsForm))
    local l_gameFeatureFactory : i64 = (GameFeatureFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameFeatureItemStateListener__s_add_1__hU (jgetf_ARTIFICIAL_INTELLEGENCE_PROCESSOR (deref l_gameFeatureFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameFeatureItemStateListener__s_add_1__hU (jgetf_COLLIDABLE_INTERFACE_LAYER_PROCESSOR (deref l_gameFeatureFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameFeatureItemStateListener__s_add_1__hU (jgetf_DAMAGE_FLOATERS (deref l_gameFeatureFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameFeatureItemStateListener__s_add_1__hU (jgetf_DROPPED_ITEMS (deref l_gameFeatureFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameFeatureItemStateListener__s_add_1__hU (jgetf_GAME_INPUT_LAYER_PROCESSOR (deref l_gameFeatureFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameFeatureItemStateListener__s_add_1__hU (jgetf_HEALTH_BARS (deref l_gameFeatureFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameFeatureItemStateListener__s_add_1__hU (jgetf_SOUND (deref l_gameFeatureFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameFeatureItemStateListener__s_add_1__hU (jgetf_TICKABLE_LAYER_PROCESSOR (deref l_gameFeatureFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameFeatureItemStateListener__new_1 i64 -> i64
fn GameFeatureItemStateListener__new_1 (p_gameOptionsForm)
    returning i64
    let p_gameOptionsForm = (jI p_gameOptionsForm)
    (GameFeatureItemStateListener__clinit)
    local this : i64 = (jnew (deref jcid_GameFeatureItemStateListener) (deref jsize_GameFeatureItemStateListener))
    (GameFeatureItemStateListener__init_1 (deref this) p_gameOptionsForm)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameFeatureItemStateListener__s_add_1__pO i64 -> i64
fn GameFeatureItemStateListener__s_add_1__pO (p_gameFeature)
    returning i64
    let p_gameFeature = (jI p_gameFeature)
    (GameFeatureItemStateListener__clinit)
    local l_gameFeature : i64 = p_gameFeature
    if (jt (jnot (jm_contains_1__hO__xGameFeature (GameFeatureItemStateListener__sget_toggleList) (deref l_gameFeature))))
        (jm_add_1__hO__xGameFeature (GameFeatureItemStateListener__sget_toggleList) (deref l_gameFeature))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig GameFeatureItemStateListener__m_itemStateChanged_1__pO__xLcduiItem i64 i64 -> i64
fn GameFeatureItemStateListener__m_itemStateChanged_1__pO__xLcduiItem (this p_item)
    returning i64
    let this = (jI this)
    let p_item = (jI p_item)
    local l_item : i64 = p_item
    loop ()
        local l_itemLabel : i64 = (jm_getLabel_0 (deref l_item))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (GameFeatureItemStateListener__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_ITEM_LABEL (CommonLabels__s_getInstance_0))) (deref l_itemLabel))) this (jr_str "itemStateChanged"))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb (jisa (jclass (deref l_item)) (deref jcid_GameConfigurationGauge))))
            (jm_change_2__hOO (GameConfigurationUtil__s_getInstance_0) (GameFeatureItemStateListener__uget_gameOptionsForm this) (deref l_item))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            if (jt (jb (jisa (jclass (deref l_item)) (deref jcid_ChoiceGroup))))
                local l_gameFeatureUtil : i64 = (GameFeatureUtil__s_getInstance_0)
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jm_isExclusive_1__hS (deref l_gameFeatureUtil) (deref l_itemLabel)))
                    (jm_updateExclusiveForChoiceGroup_1__hO__xChoiceGroup (deref l_gameFeatureUtil) (deref l_item))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    (jm_updateMultiple_1__hO__xChoiceGroup (deref l_gameFeatureUtil) (deref l_item))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (GameFeatureItemStateListener__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jr_str "itemStateChanged") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

