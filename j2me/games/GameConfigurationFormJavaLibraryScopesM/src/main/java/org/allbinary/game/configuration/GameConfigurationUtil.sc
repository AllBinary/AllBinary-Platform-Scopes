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
# jpackage org.allbinary.game.configuration
# jclass GameConfigurationUtil extends Object
# jfield GameConfigurationUtil logUtil commonStrings GAUGE_UPDATE FROM TO COMPETITION_VALUE
global GameConfigurationUtil__sinit = 0:i64
global GameConfigurationUtil__sv_instance = 0:i64
# jsig GameConfigurationUtil__sget_instance -> i64
fn GameConfigurationUtil__sget_instance ()
    returning i64
    (GameConfigurationUtil__clinit)
    return (deref GameConfigurationUtil__sv_instance)
# jsig GameConfigurationUtil__sset_instance i64 -> i64
fn GameConfigurationUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (GameConfigurationUtil__clinit)
    GameConfigurationUtil__sv_instance = v
    return v
# jsig GameConfigurationUtil__clinit -> i64
fn GameConfigurationUtil__clinit ()
    returning i64
    if ((deref GameConfigurationUtil__sinit) != 0:i64)
        return 0:i64
    GameConfigurationUtil__sinit = 1:i64
    (Object__clinit)
    GameConfigurationUtil__sv_instance = (GameConfigurationUtil__new_0)
    return 0:i64
# jsig GameConfigurationUtil__initFields i64 -> i64
fn GameConfigurationUtil__initFields (this)
    returning i64
    let this = (jI this)
    (GameConfigurationUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameConfigurationUtil__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameConfigurationUtil__uset_GAUGE_UPDATE this (jr_str "Gauge Update: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameConfigurationUtil__uset_FROM this (jr_str " from: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameConfigurationUtil__uset_TO this (jr_str " to: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameConfigurationUtil__uset_COMPETITION_VALUE this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameConfigurationUtil__init_0 i64 -> i64
fn GameConfigurationUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (GameConfigurationUtil__initFields this)
# jsig GameConfigurationUtil__new_0 -> i64
fn GameConfigurationUtil__new_0 ()
    returning i64
    (GameConfigurationUtil__clinit)
    local this : i64 = (jnew (deref jcid_GameConfigurationUtil) (deref jsize_GameConfigurationUtil))
    (GameConfigurationUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameConfigurationUtil__s_getInstance_0 -> i64
fn GameConfigurationUtil__s_getInstance_0 ()
    returning i64
    (GameConfigurationUtil__clinit)
    return (GameConfigurationUtil__sget_instance)
# jsig GameConfigurationUtil__m_change_2__pOO__xGameOptionsForm_GameConfigurationGauge i64 i64 i64 -> i64
fn GameConfigurationUtil__m_change_2__pOO__xGameOptionsForm_GameConfigurationGauge (this p_gameOptionsForm p_gauge)
    returning i64
    let this = (jI this)
    let p_gameOptionsForm = (jI p_gameOptionsForm)
    let p_gauge = (jI p_gauge)
    local l_gameOptionsForm : i64 = p_gameOptionsForm
    local l_gauge : i64 = p_gauge
    (jm_update_1__hO__xGameConfigurationGauge this (deref l_gauge))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameConfigurationSingleton : i64 = (GameConfigurationSingleton__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameConfiguration : i64 = (jm_getInstanceByName_1__hS (deref l_gameConfigurationSingleton) (jm_getLabel_0 (deref l_gauge)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateChallange_2__hOO__xGameOptionsForm_GameConfiguration this (deref l_gameOptionsForm) (deref l_gameConfiguration))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameConfigurationUtil__m_update_1__pO__xGameConfigurationGauge i64 i64 -> i64
fn GameConfigurationUtil__m_update_1__pO__xGameConfigurationGauge (this p_gauge)
    returning i64
    let this = (jI this)
    let p_gauge = (jI p_gauge)
    local l_gauge : i64 = p_gauge
    local l_gameConfigurationSingleton : i64 = (GameConfigurationSingleton__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameConfiguration : i64 = (jm_getInstanceByName_1__hS (deref l_gameConfigurationSingleton) (jm_getLabel_0 (deref l_gauge)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_smallIntegerSingletonFactory : i64 = (SmallIntegerSingletonFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_value : i64 = (jm_getAt_1__hU (deref l_smallIntegerSingletonFactory) (ji ((jm_getValue_0 (deref l_gauge)) + (jm_intValue_0 (jm_getMinValue_0 (deref l_gameConfiguration))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (GameConfigurationUtil__uget_GAUGE_UPDATE this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_gameConfiguration)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (GameConfigurationUtil__uget_FROM this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_intValue_0 (jm_getValue_0 (deref l_gameConfiguration))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (GameConfigurationUtil__uget_TO this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_intValue_0 (deref l_value)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (GameConfigurationUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_UPDATE (GameConfigurationUtil__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setValue_1__hO__xInteger (deref l_gameConfiguration) (deref l_value))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameConfigurationUtil__m_setDefault_1__pO__xGameConfigurationGauge i64 i64 -> i64
fn GameConfigurationUtil__m_setDefault_1__pO__xGameConfigurationGauge (this p_gauge)
    returning i64
    let this = (jI this)
    let p_gauge = (jI p_gauge)
    local l_gauge : i64 = p_gauge
    local l_gameConfigurationSingleton : i64 = (GameConfigurationSingleton__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameConfiguration : i64 = (jm_getInstanceByName_1__hS (deref l_gameConfigurationSingleton) (jm_getLabel_0 (deref l_gauge)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "Gauge Default: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (deref l_gameConfiguration)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (GameConfigurationUtil__uget_TO this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_intValue_0 (jm_getDefaultValue_0 (deref l_gameConfiguration))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (GameConfigurationUtil__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jr_str "setDefault"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setValue_1__hI (deref l_gauge) (ji ((jm_intValue_0 (jm_getDefaultValue_0 (deref l_gameConfiguration))) - (jm_intValue_0 (jm_getMinValue_0 (deref l_gameConfiguration))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setValue_1__hU (deref l_gameConfiguration) (jm_getDefaultValue_0 (deref l_gameConfiguration)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameConfigurationUtil__m_updateChallange_2__pOO__xGameOptionsForm_GameConfiguration i64 i64 i64 -> i64
fn GameConfigurationUtil__m_updateChallange_2__pOO__xGameOptionsForm_GameConfiguration (this p_gameOptionsForm p_gameConfiguration)
    returning i64
    let this = (jI this)
    let p_gameOptionsForm = (jI p_gameOptionsForm)
    let p_gameConfiguration = (jI p_gameConfiguration)
    local l_gameOptionsForm : i64 = p_gameOptionsForm
    local l_gameConfiguration : i64 = p_gameConfiguration
    local l_gameConfigurationSingleton : i64 = (GameConfigurationSingleton__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameConfigurationCentral : i64 = (GameConfigurationCentral__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_gameConfiguration) == (jgetf_CHALLENGE_LEVEL (deref l_gameConfigurationCentral)))))
        (jm_putF_3__hSOS (GameConfigurationUtil__uget_logUtil this) (jgetf_START (GameConfigurationUtil__uget_commonStrings this)) this (jr_str "updateChallange"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setValue_1__hU (jgetf_COLLIDE_DAMAGE (deref l_gameConfigurationCentral)) (jm_getValue_0 (deref l_gameConfiguration)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setValue_1__hU (jgetf_ATTACK_CHALLENGE_LEVEL (deref l_gameConfigurationCentral)) (jm_getValue_0 (deref l_gameConfiguration)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setValue_1__hU (jgetf_DURABILITY_CHALLENGE_LEVEL (deref l_gameConfigurationCentral)) (jm_getValue_0 (deref l_gameConfiguration)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setValue_1__hU (jgetf_SPEED_CHALLENGE_LEVEL (deref l_gameConfigurationCentral)) (jm_getValue_0 (deref l_gameConfiguration)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_size : i64 = (jm_size_0 (deref l_gameOptionsForm))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N81035 : bool = true
        loop ()
            if (not (deref jfirst_N81035))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N81035 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_item : i64 = (jm_get_1__hI (deref l_gameOptionsForm) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb (jisa (jclass (deref l_item)) (deref jcid_GameConfigurationGauge))))
                local l_gauge : i64 = (deref l_item)
                local l_name : i64 = (jm_getLabel_0 (deref l_item))
                if ((deref jexc) != 0:i64)
                    break;
                local l_nextGameConfiguration : i64 = (jm_getInstanceByName_1__hS (deref l_gameConfigurationSingleton) (deref l_name))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((deref l_nextGameConfiguration) == (jgetf_COLLIDE_DAMAGE (deref l_gameConfigurationCentral)))))
                    (jm_setValue_1__hI (deref l_gauge) (ji ((jm_intValue_0 (jm_getValue_0 (jgetf_COLLIDE_DAMAGE (deref l_gameConfigurationCentral)))) - (jm_intValue_0 (jm_getMinValue_0 (deref l_gameConfiguration))))))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    if (jt (jb ((deref l_nextGameConfiguration) == (jgetf_DURABILITY_CHALLENGE_LEVEL (deref l_gameConfigurationCentral)))))
                        (jm_setValue_1__hI (deref l_gauge) (ji ((jm_intValue_0 (jm_getValue_0 (jgetf_DURABILITY_CHALLENGE_LEVEL (deref l_gameConfigurationCentral)))) - (jm_intValue_0 (jm_getMinValue_0 (deref l_gameConfiguration))))))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    else
                        if (jt (jb ((deref l_nextGameConfiguration) == (jgetf_ATTACK_CHALLENGE_LEVEL (deref l_gameConfigurationCentral)))))
                            (jm_setValue_1__hI (deref l_gauge) (ji ((jm_intValue_0 (jm_getValue_0 (jgetf_ATTACK_CHALLENGE_LEVEL (deref l_gameConfigurationCentral)))) - (jm_intValue_0 (jm_getMinValue_0 (deref l_gameConfiguration))))))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        else
                            if (jt (jb ((deref l_nextGameConfiguration) == (jgetf_SPEED_CHALLENGE_LEVEL (deref l_gameConfigurationCentral)))))
                                (jm_setValue_1__hI (deref l_gauge) (ji ((jm_intValue_0 (jm_getValue_0 (jgetf_SPEED_CHALLENGE_LEVEL (deref l_gameConfigurationCentral)))) - (jm_intValue_0 (jm_getMinValue_0 (deref l_gameConfiguration))))))
                                if ((deref jexc) != 0:i64)
                                    break;
                                _;
                            _;
                        _;
                    _;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig GameConfigurationUtil__m_updateCompetitionValue_0 i64 -> i64
fn GameConfigurationUtil__m_updateCompetitionValue_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (GameConfigurationUtil__uget_logUtil this) (jgetf_START (GameConfigurationUtil__uget_commonStrings this)) this (jr_str "updateCompetitionValue"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameConfigurationCentral : i64 = (GameConfigurationCentral__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameConfigurationUtil__uset_COMPETITION_VALUE this (ji ((ji ((ji ((jm_intValue_0 (jm_getValue_0 (jgetf_COLLIDE_DAMAGE (deref l_gameConfigurationCentral)))) + (jm_intValue_0 (jm_getValue_0 (jgetf_ATTACK_CHALLENGE_LEVEL (deref l_gameConfigurationCentral)))))) + (jm_intValue_0 (jm_getValue_0 (jgetf_DURABILITY_CHALLENGE_LEVEL (deref l_gameConfigurationCentral)))))) + (jm_intValue_0 (jm_getValue_0 (jgetf_SPEED_CHALLENGE_LEVEL (deref l_gameConfigurationCentral)))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameConfigurationUtil__uset_COMPETITION_VALUE this (jishr (GameConfigurationUtil__uget_COMPETITION_VALUE this) 2:i64))
    return 0:i64
# jsig GameConfigurationUtil__m_getCompetitionValue_0 i64 -> i64
fn GameConfigurationUtil__m_getCompetitionValue_0 (this)
    returning i64
    let this = (jI this)
    return (GameConfigurationUtil__uget_COMPETITION_VALUE this)

