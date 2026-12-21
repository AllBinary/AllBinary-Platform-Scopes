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
# jpackage org.allbinary.game.input.mapping
# jclass PersistentInputMapping extends Object
# jfield PersistentInputMapping logUtil commonStrings enumerationUtil inputMapping inputMappingEventListenerInterface inputPersistance inputMappingEvent
global PersistentInputMapping__sinit = 0:i64
global PersistentInputMapping__sv_instance = 0:i64
# jsig PersistentInputMapping__sget_instance -> i64
fn PersistentInputMapping__sget_instance ()
    returning i64
    (PersistentInputMapping__clinit)
    return (deref PersistentInputMapping__sv_instance)
# jsig PersistentInputMapping__sset_instance i64 -> i64
fn PersistentInputMapping__sset_instance (v)
    returning i64
    let v = (jI v)
    (PersistentInputMapping__clinit)
    PersistentInputMapping__sv_instance = v
    return v
# jsig PersistentInputMapping__clinit -> i64
fn PersistentInputMapping__clinit ()
    returning i64
    if ((deref PersistentInputMapping__sinit) != 0:i64)
        return 0:i64
    PersistentInputMapping__sinit = 1:i64
    (Object__clinit)
    PersistentInputMapping__sv_instance = (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0))
    return 0:i64
# jsig PersistentInputMapping__initFields i64 -> i64
fn PersistentInputMapping__initFields (this)
    returning i64
    let this = (jI this)
    (PersistentInputMapping__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PersistentInputMapping__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PersistentInputMapping__uset_enumerationUtil this (EnumerationUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PersistentInputMapping__uset_inputMapping this (InputToGameKeyMapping__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PersistentInputMapping__uset_inputMappingEventListenerInterface this (NullInputMappingEventListener__sget_NULL_INPUT_MAPPING_EVENT_LISTENER))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PersistentInputMapping__uset_inputMappingEvent this (InputMappingEvent__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PersistentInputMapping__s_getNullInstance_0 -> i64
fn PersistentInputMapping__s_getNullInstance_0 ()
    returning i64
    (PersistentInputMapping__clinit)
    if (jt (jb ((PersistentInputMapping__sget_instance) == (jgetf_NULL_OBJECT (NullUtil__s_getInstance_0)))))
        (PersistentInputMapping__sset_instance (PersistentInputMapping__new_1 (jgetf_SAVED_INPUT_CONFIGURATION_RECORD_ID (GamePersistanceStrings__s_getInstance_0))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (PersistentInputMapping__sget_instance)
# jsig PersistentInputMapping__init_1 i64 i64 -> i64
fn PersistentInputMapping__init_1 (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PersistentInputMapping__initFields this)
    (PersistentInputMapping__uset_inputPersistance this (InputPersistance__new_1 (deref l_name)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PersistentInputMapping__new_1 i64 -> i64
fn PersistentInputMapping__new_1 (p_name)
    returning i64
    let p_name = (jI p_name)
    (PersistentInputMapping__clinit)
    local this : i64 = (jnew (deref jcid_PersistentInputMapping) (deref jsize_PersistentInputMapping))
    (PersistentInputMapping__init_1 (deref this) p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PersistentInputMapping__m_getTotalMapped_0 i64 -> i64
fn PersistentInputMapping__m_getTotalMapped_0 (this)
    returning i64
    let this = (jI this)
    return (jm_size_0 (jm_getHashtable_0 (jm_getInputMapping_0 this)))
# jsig PersistentInputMapping__m_isDefaultNew_0 i64 -> i64
fn PersistentInputMapping__m_isDefaultNew_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PersistentInputMapping__m_getDefault_0 i64 -> i64
fn PersistentInputMapping__m_getDefault_0 (this)
    returning i64
    let this = (jI this)
    return (InputToGameKeyMapping__s_getNullInstance_0)
# jsig PersistentInputMapping__m_setDefault_1__pO__xAbeClientInformationInterface i64 i64 -> i64
fn PersistentInputMapping__m_setDefault_1__pO__xAbeClientInformationInterface (this p_abeClientInformation)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    local l_abeClientInformation : i64 = p_abeClientInformation
    (jm_removeAll_0 (jm_getInputMapping_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addMapping_1__hO (jm_getInputMapping_0 this) (jm_getDefault_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_save_1__hO__xAbeClientInformationInterface this (deref l_abeClientInformation))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PersistentInputMapping__m_update_1__pO__xAbeClientInformationInterface i64 i64 -> i64
fn PersistentInputMapping__m_update_1__pO__xAbeClientInformationInterface (this p_abeClientInformation)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    local l_abeClientInformation : i64 = p_abeClientInformation
    (jm_deleteAll_1__hO__xAbeClientInformationInterface (PersistentInputMapping__uget_inputPersistance this) (deref l_abeClientInformation))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_save_1__hO__xAbeClientInformationInterface this (deref l_abeClientInformation))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PersistentInputMapping__m_save_1__pO__xAbeClientInformationInterface i64 i64 -> i64
fn PersistentInputMapping__m_save_1__pO__xAbeClientInformationInterface (this p_abeClientInformation)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    local l_abeClientInformation : i64 = p_abeClientInformation
    (jm_save_2__hOU (PersistentInputMapping__uget_inputPersistance this) (deref l_abeClientInformation) (jm_getHashtable_0 (jm_getInputMapping_0 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setInputToGameKeyMapping_1__hO (PersistentInputMapping__uget_inputMappingEvent this) (jm_getInputMapping_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_getInputMappingEventListenerInterface_0 this) != 0:i64)))
        (jm_onInputMappingEvent_1__hO (jm_getInputMappingEventListenerInterface_0 this) (PersistentInputMapping__uget_inputMappingEvent this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig PersistentInputMapping__m_init_1__pO__xAbeClientInformationInterface i64 i64 -> i64
fn PersistentInputMapping__m_init_1__pO__xAbeClientInformationInterface (this p_abeClientInformation)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    local l_abeClientInformation : i64 = p_abeClientInformation
    (jm_putF_3__hSOS (PersistentInputMapping__uget_logUtil this) (jgetf_START (PersistentInputMapping__uget_commonStrings this)) this (jgetf_INIT (PersistentInputMapping__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        (jm_loadAll_1__hO__xAbeClientInformationInterface (PersistentInputMapping__uget_inputPersistance this) (deref l_abeClientInformation))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (PreLogUtil__s_putOE_4__hSOSU (jgetf_EXCEPTION (PersistentInputMapping__uget_commonStrings this)) this (jgetf_INIT (PersistentInputMapping__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_deleteRecoreStore_1__hO__xAbeClientInformationInterface (PersistentInputMapping__uget_inputPersistance this) (deref l_abeClientInformation))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setDefault_1__hO__xAbeClientInformationInterface this (deref l_abeClientInformation))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_loadAll_1__hO__xAbeClientInformationInterface (PersistentInputMapping__uget_inputPersistance this) (deref l_abeClientInformation))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_list : i64 = (jm_getList_0 (PersistentInputMapping__uget_inputPersistance this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_totalMappedTo : i64 = 0:i64
    local l_size : i64 = (jm_size_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashtable : i64 = 0:i64
    local l_enumeration : i64 = 0:i64
    local l_mappedToInput : i64 = 0:i64
    local l_gameActionInput : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N72090 : bool = true
    loop ()
        if (not (deref jfirst_N72090))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N72090 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_hashtable = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        l_enumeration = (jm_keys_0 (deref l_hashtable))
        if ((deref jexc) != 0:i64)
            break;
        loop ()
            if (jt (jm_hasMoreElements_1__hO__xEnumeration (PersistentInputMapping__uget_enumerationUtil this) (deref l_enumeration)))
                l_mappedToInput = (jm_nextElement_1__hO__xEnumeration (PersistentInputMapping__uget_enumerationUtil this) (deref l_enumeration))
                if ((deref jexc) != 0:i64)
                    break;
                l_gameActionInput = (jm_get_1__hO__xInput (deref l_hashtable) (deref l_mappedToInput))
                if ((deref jexc) != 0:i64)
                    break;
                l_totalMappedTo = (ji ((deref l_totalMappedTo) + 1:i64))
                (jm_add_2__hOO__xInput_Input (jm_getInputMapping_0 this) (deref l_gameActionInput) (deref l_mappedToInput))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "End - Total Loaded Keys Mapped: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (jm_getTotalMapped_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " to: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (deref l_totalMappedTo))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (PersistentInputMapping__uget_logUtil this) (jm_toString_0 (deref l_stringBuffer)) this (jgetf_INIT (PersistentInputMapping__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PersistentInputMapping__m_setInputMappingEventListenerInterface_1__pO__xInputMappingEventListenerInterface i64 i64 -> i64
fn PersistentInputMapping__m_setInputMappingEventListenerInterface_1__pO__xInputMappingEventListenerInterface (this p_inputMappingEventListenerInterface)
    returning i64
    let this = (jI this)
    let p_inputMappingEventListenerInterface = (jI p_inputMappingEventListenerInterface)
    local l_inputMappingEventListenerInterface : i64 = p_inputMappingEventListenerInterface
    (PersistentInputMapping__uset_inputMappingEventListenerInterface this (deref l_inputMappingEventListenerInterface))
    return 0:i64
# jsig PersistentInputMapping__m_getInputMappingEventListenerInterface_0 i64 -> i64
fn PersistentInputMapping__m_getInputMappingEventListenerInterface_0 (this)
    returning i64
    let this = (jI this)
    return (PersistentInputMapping__uget_inputMappingEventListenerInterface this)
# jsig PersistentInputMapping__m_getInputMapping_0 i64 -> i64
fn PersistentInputMapping__m_getInputMapping_0 (this)
    returning i64
    let this = (jI this)
    return (PersistentInputMapping__uget_inputMapping this)
# jsig PersistentInputMapping__m_isDelete_1__pO__xInput i64 i64 -> i64
fn PersistentInputMapping__m_isDelete_1__pO__xInput (this p_input)
    returning i64
    let this = (jI this)
    let p_input = (jI p_input)
    local l_input : i64 = p_input
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (PersistentInputMapping__uget_commonStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PersistentInputMapping__m_isSystemInput_1__pO__xInput i64 i64 -> i64
fn PersistentInputMapping__m_isSystemInput_1__pO__xInput (this p_input)
    returning i64
    let this = (jI this)
    let p_input = (jI p_input)
    local l_input : i64 = p_input
    (jthrow (Exception__new_1 (jgetf_NOT_IMPLEMENTED (PersistentInputMapping__uget_commonStrings this))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

