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
# jclass GameOptionsForm extends CommandForm
# jfield GameOptionsForm meUtil
global GameOptionsForm__sinit = 0:i64
# jsig GameOptionsForm__clinit -> i64
fn GameOptionsForm__clinit ()
    returning i64
    if ((deref GameOptionsForm__sinit) != 0:i64)
        return 0:i64
    GameOptionsForm__sinit = 1:i64
    (CommandForm__clinit)
    return 0:i64
# jsig GameOptionsForm__initFields i64 -> i64
fn GameOptionsForm__initFields (this)
    returning i64
    let this = (jI this)
    (GameOptionsForm__uset_meUtil this (MIDPUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameOptionsForm__init_4 i64 i64 i64 i64 i64 -> i64
fn GameOptionsForm__init_4 (this p_commandListener p_title p_backgrounBasicColor p_foregroundBasicColor)
    returning i64
    let this = (jI this)
    let p_commandListener = (jI p_commandListener)
    let p_title = (jI p_title)
    let p_backgrounBasicColor = (jI p_backgrounBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    local l_commandListener : i64 = p_commandListener
    local l_title : i64 = p_title
    local l_backgrounBasicColor : i64 = p_backgrounBasicColor
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    (CommandForm__init_4 this (deref l_commandListener) (deref l_title) (deref l_backgrounBasicColor) (deref l_foregroundBasicColor))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GameOptionsForm__initFields this)
    (jm_putF_3__hSOS (GameOptionsForm__uget_logUtil this) (jgetf_START (GameOptionsForm__uget_commonStrings this)) this (jgetf_CONSTRUCTOR (GameOptionsForm__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addConfiguration_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameFeatureFormUtil : i64 = (GameFeatureFormUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addChoiceGroup_3__hOUI (deref l_gameFeatureFormUtil) this (jm_get_0 (GameFeatureChoiceGroups__s_getExclusiveInstance_0)) (Choice__sget_EXCLUSIVE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addChoiceGroup_3__hOUI (deref l_gameFeatureFormUtil) this (jm_get_0 (GameFeatureChoiceGroups__s_getMultipleInstance_0)) (Choice__sget_MULTIPLE))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_initCommands_1__hO__xCommandListener this (deref l_commandListener))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setItemStateListener_1__hO__xGameFeatureItemStateListener this (GameFeatureItemStateListener__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addTextFieldsIfSimulated_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameOptionsForm__new_4 i64 i64 i64 i64 -> i64
fn GameOptionsForm__new_4 (p_commandListener p_title p_backgrounBasicColor p_foregroundBasicColor)
    returning i64
    let p_commandListener = (jI p_commandListener)
    let p_title = (jI p_title)
    let p_backgrounBasicColor = (jI p_backgrounBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    (GameOptionsForm__clinit)
    local this : i64 = (jnew (deref jcid_GameOptionsForm) (deref jsize_GameOptionsForm))
    (GameOptionsForm__init_4 (deref this) p_commandListener p_title p_backgrounBasicColor p_foregroundBasicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GameOptionsForm__m_closeClientInformation_1__pO__xAbeClientInformationInterface i64 i64 -> i64
fn GameOptionsForm__m_closeClientInformation_1__pO__xAbeClientInformationInterface (this p_abeClientInformation)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    local l_abeClientInformation : i64 = p_abeClientInformation
    (CommandForm__m_close_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_save_1__hO__xAbeClientInformationInterface this (deref l_abeClientInformation))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameOptionsForm__m_addTextFieldsIfSimulated_0 i64 -> i64
fn GameOptionsForm__m_addTextFieldsIfSimulated_0 (this)
    returning i64
    let this = (jI this)
    local l_key : i64 = (jgetf_ORIENTATION_SENSOR_INPUT (OrientationData__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashtable : i64 = (jm_get_0 (GameFeatureChoiceGroups__s_getExclusiveInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_hashtable) != 0:i64)))
        local l_listCanBeNull : i64 = (jm_get_1__hS (deref l_hashtable) (deref l_key))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_listCanBeNull) != 0:i64)))
            local l_list : i64 = (deref l_listCanBeNull)
            if (jt (jm_contains_1__hU (deref l_list) (jgetf_SIMULATED_ORIENTATION_SENSORS (SensorFeatureFactory__s_getInstance_0))))
                (jm_addTextFields_0 this)
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    return 0:i64
# jsig GameOptionsForm__m_addTextFields_0 i64 -> i64
fn GameOptionsForm__m_addTextFields_0 (this)
    returning i64
    let this = (jI this)
    local l_hashtable : i64 = (GameConfigurationTextInput__s_getHashtable_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_hashtable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_objectArray : i64 = (jm_getKeysAsArray_1__hO__xABHashtable (HashtableUtil__s_getInstance_0) (deref l_hashtable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameConfigurationTextInput : i64 = 0:i64
    local l_textField : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N83527 : bool = true
    loop ()
        if (not (deref jfirst_N83527))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N83527 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_gameConfigurationTextInput = (jm_get_1__hO__xAny (deref l_hashtable) (jr_aget (deref l_objectArray) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        l_textField = (TextField__new_4 (jm_getLabel_0 (deref l_gameConfigurationTextInput)) (jm_getText_0 (deref l_gameConfigurationTextInput)) 30:i64 (TextField__sget_ANY))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendItem_2__hOO (GameOptionsForm__uget_meUtil this) this (deref l_textField))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameOptionsForm__m_addConfiguration_0 i64 -> i64
fn GameOptionsForm__m_addConfiguration_0 (this)
    returning i64
    let this = (jI this)
    local l_METHOD_NAME : i64 = (jr_str "addConfiguration")
    local l_NAME : i64 = (jr_str "Name: ")
    local l_list : i64 = (jm_getOptionsBasicArrayList_0 (GameConfigurationSingleton__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_GAUGE_CHANGE : i64 = (jgetf_GAUGE_CHANGE (MyCommandsFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringMaker : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_gameConfiguration : i64 = 0:i64
    local l_gauge : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N84165 : bool = true
    loop ()
        if (not (deref jfirst_N84165))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N84165 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_gameConfiguration = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_delete_2__hII (deref l_stringMaker) 0:i64 (jm_length_0 (deref l_stringMaker)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (GameOptionsForm__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (deref l_stringMaker) (deref l_NAME)) (jm_toString_0 (deref l_gameConfiguration)))) this (deref l_METHOD_NAME))
        if ((deref jexc) != 0:i64)
            break;
        l_gauge = (GameConfigurationGauge__new_1 (deref l_gameConfiguration))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setDefaultCommand_1__hO__xCommand (deref l_gauge) (deref l_GAUGE_CHANGE))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setItemCommandListener_1__hO__xGameFeatureItemCommandListener (deref l_gauge) (GameFeatureItemCommandListener__new_1 this))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendItem_2__hOO (GameOptionsForm__uget_meUtil this) this (deref l_gauge))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameOptionsForm__m_initCommands_1__pO__xCommandListener i64 i64 -> i64
fn GameOptionsForm__m_initCommands_1__pO__xCommandListener (this p_cmdListener)
    returning i64
    let this = (jI this)
    let p_cmdListener = (jI p_cmdListener)
    local l_cmdListener : i64 = p_cmdListener
    local l_gameCommandsFactory : i64 = (GameCommandsFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_removeAllCommands_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addCommand_1__hU this (jgetf_CLOSE_OPTIONS (deref l_gameCommandsFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addCommand_1__hU this (jgetf_DEFAULT_OPTIONS (deref l_gameCommandsFactory)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setCommandListener_1__hO__xCommandListener this (deref l_cmdListener))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GameOptionsForm__m_save_1__pO__xAbeClientInformationInterface i64 i64 -> i64
fn GameOptionsForm__m_save_1__pO__xAbeClientInformationInterface (this p_abeClientInformation)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_size : i64 = (jm_size_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_item : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N84906 : bool = true
    loop ()
        if (not (deref jfirst_N84906))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N84906 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_item = (jm_get_1__hI this (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb (jisa (jclass (deref l_item)) (deref jcid_GameConfigurationGauge))))
            (jm_update_1__hO__xGameConfigurationGauge (GameConfigurationUtil__s_getInstance_0) (deref l_item))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            if (jt (jb (jisa (jclass (deref l_item)) (deref jcid_TextField))))
                (GameConfigurationTextInput__s_update_1__hO__xTextField (deref l_item))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateCompetitionValue_0 (GameConfigurationUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashtable : i64 = (jm_createHashtable_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_SCALE : i64 = (jgetf_SCALE (GameConfigurationCentral__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashtable) (jm_getName_0 (deref l_SCALE)) (jr_strOfLong (jm_intValue_0 (jm_getValue_0 (deref l_SCALE)))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_keyValuePersistance : i64 = (GameConfigurationPersistanceSingleton__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (deref l_keyValuePersistance))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_loadAll_1__hO__xAbeClientInformationInterface (deref l_keyValuePersistance) (deref l_abeClientInformation))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_list : i64 = (jm_getIds_0 (deref l_keyValuePersistance))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_save_2__hOO__xAbeClientInformationInterface_ABHashtable (deref l_keyValuePersistance) (deref l_abeClientInformation) (deref l_hashtable))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size2 : i64 = (jm_size_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_integer : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N85683 : bool = true
    loop ()
        if (not (deref jfirst_N85683))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N85683 = false
        if (not (jt (jb ((deref l_index) < (deref l_size2)))))
            break;
        l_integer = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_delete_2__hOI__xAbeClientInformationInterface_int (deref l_keyValuePersistance) (deref l_abeClientInformation) (jm_intValue_0 (deref l_integer)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

