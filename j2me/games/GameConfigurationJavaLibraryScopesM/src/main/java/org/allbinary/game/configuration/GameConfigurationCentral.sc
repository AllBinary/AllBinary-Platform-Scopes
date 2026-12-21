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
# jclass GameConfigurationCentral extends Object
# jfield GameConfigurationCentral logUtil SCALE ORIENTATION SENSOR_UPDATE_RATE VIBRATION CHALLENGE_LEVEL COLLIDE_DAMAGE DURABILITY_CHALLENGE_LEVEL SPEED_CHALLENGE_LEVEL ATTACK_CHALLENGE_LEVEL CONTROL_LEVEL PLAYER_INPUT_WAIT SPEED SOUND_VOLUME MAX_GAME_OBJECTS MAX_LAYERS gameControlFidelity
global GameConfigurationCentral__sinit = 0:i64
global GameConfigurationCentral__sv_SINGLETON = 0:i64
# jsig GameConfigurationCentral__sget_SINGLETON -> i64
fn GameConfigurationCentral__sget_SINGLETON ()
    returning i64
    (GameConfigurationCentral__clinit)
    return (deref GameConfigurationCentral__sv_SINGLETON)
# jsig GameConfigurationCentral__sset_SINGLETON i64 -> i64
fn GameConfigurationCentral__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (GameConfigurationCentral__clinit)
    GameConfigurationCentral__sv_SINGLETON = v
    return v
# jsig GameConfigurationCentral__clinit -> i64
fn GameConfigurationCentral__clinit ()
    returning i64
    if ((deref GameConfigurationCentral__sinit) != 0:i64)
        return 0:i64
    GameConfigurationCentral__sinit = 1:i64
    (Object__clinit)
    GameConfigurationCentral__sv_SINGLETON = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig GameConfigurationCentral__initFields i64 -> i64
fn GameConfigurationCentral__initFields (this)
    returning i64
    let this = (jI this)
    (GameConfigurationCentral__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameConfigurationCentral__uset_gameControlFidelity this 36:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameConfigurationCentral__s_getInstance_0 -> i64
fn GameConfigurationCentral__s_getInstance_0 ()
    returning i64
    (GameConfigurationCentral__clinit)
    if (jt (jb ((GameConfigurationCentral__sget_SINGLETON) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (GameConfigurationCentral__sset_SINGLETON (GameConfigurationCentral__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (GameConfigurationCentral__sget_SINGLETON)
# jsig GameConfigurationCentral__init_0 i64 -> i64
fn GameConfigurationCentral__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameConfigurationCentral__initFields this)
    local l_smallIntegerSingletonFactory : i64 = (SmallIntegerSingletonFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameConfigurationCentral__uset_SCALE this (GameConfiguration__new_4 (jr_str "Scale") (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 2:i64) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 2:i64) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 3:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameConfigurationCentral__uset_ORIENTATION this (GameConfiguration__new_4 (jr_str "Orientation") (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 0:i64) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 0:i64) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 8:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameConfigurationCentral__uset_SENSOR_UPDATE_RATE this (GameConfiguration__new_4 (jr_str "Sensor Update Rate") (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 0:i64) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 0:i64) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 3:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameConfigurationCentral__uset_VIBRATION this (GameConfiguration__new_4 (jr_str "Vibration") (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 0:i64) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 0:i64) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 3:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameConfigurationCentral__uset_CHALLENGE_LEVEL this (GameConfiguration__new_4 (jr_str "Global Challenge Level") (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 3:i64) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 1:i64) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 10:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameConfigurationCentral__uset_COLLIDE_DAMAGE this (GameConfiguration__new_4 (jr_str "Collide Damage Challenge Level") (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 3:i64) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 1:i64) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 10:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameConfigurationCentral__uset_DURABILITY_CHALLENGE_LEVEL this (GameConfiguration__new_4 (jr_str "Enemy Durability Challenge Level") (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 3:i64) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 1:i64) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 10:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameConfigurationCentral__uset_SPEED_CHALLENGE_LEVEL this (GameConfiguration__new_4 (jr_str "Enemy Speed Challenge Level") (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 3:i64) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 1:i64) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 10:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameConfigurationCentral__uset_ATTACK_CHALLENGE_LEVEL this (GameConfiguration__new_4 (jr_str "Enemy Attack Challenge Level") (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 3:i64) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 1:i64) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 10:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameConfigurationCentral__uset_CONTROL_LEVEL this (GameConfiguration__new_4 (jr_str "Control Fidelity") (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 5:i64) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 1:i64) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 10:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameConfigurationCentral__uset_PLAYER_INPUT_WAIT this (GameConfiguration__new_4 (jr_str "Input Wait") (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 5:i64) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 1:i64) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 10:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameConfigurationCentral__uset_SPEED this (GameConfiguration__new_4 (jr_str "Game Speed (Device Specific)") (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 5:i64) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 1:i64) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 10:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameConfigurationCentral__uset_SOUND_VOLUME this (GameConfiguration__new_4 (jr_str "Sound Volume") (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 6:i64) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 0:i64) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 10:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameConfigurationCentral__uset_MAX_GAME_OBJECTS this (GameConfiguration__new_4 (jr_str "Max Game Objects") (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 20:i64) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 1:i64) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 50:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameConfigurationCentral__uset_MAX_LAYERS this (GameConfiguration__new_4 (jr_str "Max Layers") (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 20:i64) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 1:i64) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) 50:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameConfigurationCentral__new_0 -> i64
fn GameConfigurationCentral__new_0 ()
    returning i64
    (GameConfigurationCentral__clinit)
    local this : i64 = (jnew (deref jcid_GameConfigurationCentral) (deref jsize_GameConfigurationCentral))
    (GameConfigurationCentral__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameConfigurationCentral__m_load_1__pO__xAbeClientInformationInterface i64 i64 -> i64
fn GameConfigurationCentral__m_load_1__pO__xAbeClientInformationInterface (this p_abeClientInformation)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_smallIntegerSingletonFactory : i64 = (SmallIntegerSingletonFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_keyValuePersistance : i64 = (GameConfigurationPersistanceSingleton__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_clear_0 (deref l_keyValuePersistance))
        if ((deref jexc) != 0:i64)
            break;
        (jm_loadAll_1__hO__xAbeClientInformationInterface (deref l_keyValuePersistance) (deref l_abeClientInformation))
        if ((deref jexc) != 0:i64)
            break;
        local l_list : i64 = (jm_getIds_0 (deref l_keyValuePersistance))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_size_0 (deref l_list)) > 0:i64)))
            local l_hashtable : i64 = (jm_get_1__hI (deref l_keyValuePersistance) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            local l_anyType : i64 = (jm_getName_0 (GameConfigurationCentral__uget_SCALE this))
            if ((deref jexc) != 0:i64)
                break;
            local l_value : i64 = (jm_get_1__hO__xAny (deref l_hashtable) (deref l_anyType))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setValue_1__hU (GameConfigurationCentral__uget_SCALE this) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) (jm_intValue_0 (Integer__s_valueOfString_1 (deref l_value)))))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            (jm_putF_3__hSOS (GameConfigurationCentral__uget_logUtil this) (jr_str "No Game Configuration To Load") this (jgetf_LOAD (deref l_commonStrings)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (GameConfigurationCentral__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_LOAD (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameConfigurationCentral__m_setGameControlFidelity_1__pI i64 i64 -> i64
fn GameConfigurationCentral__m_setGameControlFidelity_1__pI (this p_gameControlFidelity)
    returning i64
    let this = (jI this)
    let p_gameControlFidelity = (jI p_gameControlFidelity)
    local l_gameControlFidelity : i64 = p_gameControlFidelity
    (GameConfigurationCentral__uset_gameControlFidelity this (deref l_gameControlFidelity))
    return 0:i64
# jsig GameConfigurationCentral__m_getGameControlFidelity_0 i64 -> i64
fn GameConfigurationCentral__m_getGameControlFidelity_0 (this)
    returning i64
    let this = (jI this)
    return (GameConfigurationCentral__uget_gameControlFidelity this)
# jsig GameConfigurationCentral__m_toString_0 i64 -> i64
fn GameConfigurationCentral__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonStrings : i64 = (CommonSeps__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_COMMA_SEP (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (GameConfigurationCentral__uget_SCALE this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_EQUALS (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_intValue_0 (jm_getValue_0 (GameConfigurationCentral__uget_SCALE this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_COMMA_SEP (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (GameConfigurationCentral__uget_ORIENTATION this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_EQUALS (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_intValue_0 (jm_getValue_0 (GameConfigurationCentral__uget_ORIENTATION this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_COMMA_SEP (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (GameConfigurationCentral__uget_SENSOR_UPDATE_RATE this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_EQUALS (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_intValue_0 (jm_getValue_0 (GameConfigurationCentral__uget_SENSOR_UPDATE_RATE this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_COMMA_SEP (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (GameConfigurationCentral__uget_VIBRATION this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_EQUALS (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_intValue_0 (jm_getValue_0 (GameConfigurationCentral__uget_VIBRATION this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_COMMA_SEP (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (GameConfigurationCentral__uget_CHALLENGE_LEVEL this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_EQUALS (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_intValue_0 (jm_getValue_0 (GameConfigurationCentral__uget_CHALLENGE_LEVEL this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_COMMA_SEP (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (GameConfigurationCentral__uget_COLLIDE_DAMAGE this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_EQUALS (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_intValue_0 (jm_getValue_0 (GameConfigurationCentral__uget_COLLIDE_DAMAGE this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_COMMA_SEP (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (GameConfigurationCentral__uget_DURABILITY_CHALLENGE_LEVEL this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_EQUALS (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_intValue_0 (jm_getValue_0 (GameConfigurationCentral__uget_DURABILITY_CHALLENGE_LEVEL this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_COMMA_SEP (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (GameConfigurationCentral__uget_SPEED_CHALLENGE_LEVEL this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_EQUALS (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_intValue_0 (jm_getValue_0 (GameConfigurationCentral__uget_SPEED_CHALLENGE_LEVEL this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_COMMA_SEP (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (GameConfigurationCentral__uget_ATTACK_CHALLENGE_LEVEL this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_EQUALS (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_intValue_0 (jm_getValue_0 (GameConfigurationCentral__uget_ATTACK_CHALLENGE_LEVEL this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_COMMA_SEP (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (GameConfigurationCentral__uget_CONTROL_LEVEL this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_EQUALS (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_intValue_0 (jm_getValue_0 (GameConfigurationCentral__uget_CONTROL_LEVEL this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_COMMA_SEP (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (GameConfigurationCentral__uget_SPEED this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_EQUALS (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_intValue_0 (jm_getValue_0 (GameConfigurationCentral__uget_SPEED this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_COMMA_SEP (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (GameConfigurationCentral__uget_MAX_GAME_OBJECTS this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_EQUALS (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_intValue_0 (jm_getValue_0 (GameConfigurationCentral__uget_MAX_GAME_OBJECTS this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_COMMA_SEP (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getName_0 (GameConfigurationCentral__uget_MAX_LAYERS this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_EQUALS (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_intValue_0 (jm_getValue_0 (GameConfigurationCentral__uget_MAX_LAYERS this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

