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
# jclass InputPersistance extends BasicPersitance
# jfield InputPersistance tsUtil hashtableUtil
global InputPersistance__sinit = 0:i64
# jsig InputPersistance__clinit -> i64
fn InputPersistance__clinit ()
    returning i64
    if ((deref InputPersistance__sinit) != 0:i64)
        return 0:i64
    InputPersistance__sinit = 1:i64
    (BasicPersitance__clinit)
    return 0:i64
# jsig InputPersistance__initFields i64 -> i64
fn InputPersistance__initFields (this)
    returning i64
    let this = (jI this)
    (InputPersistance__uset_tsUtil this (TsUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputPersistance__uset_hashtableUtil this (HashtableUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputPersistance__init_1 i64 i64 -> i64
fn InputPersistance__init_1 (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (BasicPersitance__init_1 this (deref l_name))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputPersistance__initFields this)
    return 0:i64
# jsig InputPersistance__new_1 i64 -> i64
fn InputPersistance__new_1 (p_name)
    returning i64
    let p_name = (jI p_name)
    (InputPersistance__clinit)
    local this : i64 = (jnew (deref jcid_InputPersistance) (deref jsize_InputPersistance))
    (InputPersistance__init_1 (deref this) p_name)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputPersistance__m_loadAll_1__pO__xAbeClientInformationInterface i64 i64 -> i64
fn InputPersistance__m_loadAll_1__pO__xAbeClientInformationInterface (this p_abeClientInformation)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_recordStore : i64 = (NullRecordStore__sget_NULL_RECORD_STORE)
    loop ()
        l_recordStore = (RecordStore__s_openRecordStore_2__hUZ (jm_getRecordId_1__hO__xAbeClientInformationInterface this (deref l_abeClientInformation)) 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_recordEnum : i64 = (jm_enumerateRecords_3__hUUZ (deref l_recordStore) (NullRecordFilter__sget_NULL_RECORD_FILTER) (NullRecordComparator__sget_NULL_RECORD_COMPARATOR) 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_gameActionInputId : i64 = 0:i64
        local l_inputId : i64 = 0:i64
        local l_gameActionInput : i64 = 0:i64
        local l_input : i64 = 0:i64
        local l_hashtable : i64 = 0:i64
        local l_gameKeyFactory : i64 = (GameKeyMappingFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_inputFactory : i64 = (InputFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_smallIntegerSingletonFactory : i64 = (SmallIntegerSingletonFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_stdUtil : i64 = (StdUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_recordAsBytes : i64 = 0:i64
        local l_byteArrayInputStream : i64 = 0:i64
        local l_inputStream : i64 = 0:i64
        loop ()
            if (jt (jm_hasNextElement_0 (deref l_recordEnum)))
                local l_id : i64 = (jm_nextRecordId_0 (deref l_recordEnum))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_putF_3__hSOS (InputPersistance__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (deref l_stringBuffer) (jgetf_LOADING_ID (InputPersistance__uget_persistanceStrings this))) (deref l_id))) this (jgetf_LOAD_ALL (InputPersistance__uget_persistanceStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                l_recordAsBytes = (jm_getRecord_2__hOI__xRecordStore_int (InputPersistance__uget_tsUtil this) (deref l_recordStore) (deref l_id))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((deref l_recordAsBytes) != 0:i64)))
                    l_byteArrayInputStream = (ByteArrayInputStream__new_1 (deref l_recordAsBytes))
                    if ((deref jexc) != 0:i64)
                        break;
                    l_inputStream = (DataInputStream__new_1 (deref l_byteArrayInputStream))
                    if ((deref jexc) != 0:i64)
                        break;
                    l_hashtable = (jm_createHashtable_0 (deref l_stdUtil))
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_value : i64 = 0:i64
                    loop ()
                        if (jt (jb ((jm_available_0 (deref l_inputStream)) > 0:i64)))
                            local l_gameActionInputIdAsString : i64 = (jm_readUTF_0 (deref l_inputStream))
                            if ((deref jexc) != 0:i64)
                                break;
                            l_value = (Integer__s_parseInt_1__hS (deref l_gameActionInputIdAsString))
                            if ((deref jexc) != 0:i64)
                                break;
                            l_gameActionInputId = (deref l_value)
                            (jm_readUTF_0 (deref l_inputStream))
                            if ((deref jexc) != 0:i64)
                                break;
                            l_value = (Integer__s_parseInt_1__hS (jm_readUTF_0 (deref l_inputStream)))
                            if ((deref jexc) != 0:i64)
                                break;
                            l_inputId = (deref l_value)
                            l_gameActionInput = (jm_getGameKey_1__hI (deref l_gameKeyFactory) (ji (deref l_gameActionInputId)))
                            if ((deref jexc) != 0:i64)
                                break;
                            l_input = (jm_getInstanceById_1__hI (deref l_inputFactory) (ji (deref l_inputId)))
                            if ((deref jexc) != 0:i64)
                                break;
                            if (jt (jb ((jt (jb ((deref l_input) == (jgetf_NO_INPUT (deref l_inputFactory))))) or (jt (jb ((deref l_gameActionInput) == 0:i64))))))
                                (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
                                if ((deref jexc) != 0:i64)
                                    break;
                                if (jt (jb ((deref l_input) == (jgetf_NO_INPUT (deref l_inputFactory)))))
                                    (jm_append_1__hS (deref l_stringBuffer) (jgetf_ERROR_LOADING_ID (InputPersistance__uget_persistanceStrings this)))
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    (jm_appendlong_1__hL (deref l_stringBuffer) (deref l_inputId))
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    (jm_append_1__hS (deref l_stringBuffer) (jgetf_GAME_ACTION_INPUT (InputPersistance__uget_persistanceStrings this)))
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    (jm_appendlong_1__hL (deref l_stringBuffer) (deref l_gameActionInputId))
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    (PreLogUtil__s_put_3__hSOS (jm_toString_0 (deref l_stringBuffer)) this (jgetf_LOAD_ALL (InputPersistance__uget_persistanceStrings this)))
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    _;
                                if (jt (jb ((deref l_gameActionInput) == 0:i64)))
                                    (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    (jm_append_1__hS (deref l_stringBuffer) (jgetf_ERROR_LOADING (InputPersistance__uget_persistanceStrings this)))
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    (jm_appendlong_1__hL (deref l_stringBuffer) (deref l_gameActionInputId))
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    (jm_append_1__hS (deref l_stringBuffer) (jgetf_ID (InputPersistance__uget_persistanceStrings this)))
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    (jm_appendlong_1__hL (deref l_stringBuffer) (deref l_inputId))
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    (PreLogUtil__s_put_3__hSOS (jm_toString_0 (deref l_stringBuffer)) this (jgetf_LOAD_ALL (InputPersistance__uget_persistanceStrings this)))
                                    if ((deref jexc) != 0:i64)
                                        break;
                                    _;
                                _;
                            else
                                _;
                            (jm_put_2__hOO__xInput_Input (deref l_hashtable) (deref l_input) (deref l_gameActionInput))
                            if ((deref jexc) != 0:i64)
                                break;
                            repeat;
                        else
                            break;
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_add_1__hO__xABHashtable (InputPersistance__uget_valueList this) (deref l_hashtable))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_add_1__hU (InputPersistance__uget_idList this) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) (deref l_id)))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    _;
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local jsave_N72892 : i64 = (deref jexc)
    jexc = 0:i64
    if (jt (jb ((deref l_recordStore) != 0:i64)))
        (PreLogUtil__s_put_3__hSOS (jgetf_CLOSING_RECORDSTORE (InputPersistance__uget_persistanceStrings this)) this (jgetf_LOAD_ALL (InputPersistance__uget_persistanceStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_closeRecordStore_0 (deref l_recordStore))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N72892)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputPersistance__m_save_2__pOO__xAbeClientInformationInterface_ABHashtable i64 i64 i64 -> i64
fn InputPersistance__m_save_2__pOO__xAbeClientInformationInterface_ABHashtable (this p_abeClientInformation p_hashtable)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_hashtable = (jI p_hashtable)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_hashtable : i64 = p_hashtable
    local l_recordStore : i64 = (NullRecordStore__sget_NULL_RECORD_STORE)
    loop ()
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (deref l_stringBuffer) (jgetf_SAVING (InputPersistance__uget_persistanceStrings this))) (jm_toString_1__hO__xABHashtable (StringUtil__s_getInstance_0) (deref l_hashtable)))) this (jgetf_SAVE (InputPersistance__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        l_recordStore = (RecordStore__s_openRecordStore_2__hUZ (jm_getRecordId_1__hO__xAbeClientInformationInterface this (deref l_abeClientInformation)) 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_byteArrayOutputStream : i64 = (ByteArrayOutputStream__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_outputStream : i64 = (DataOutputStream__new_1 (deref l_byteArrayOutputStream))
        if ((deref jexc) != 0:i64)
            break;
        local l_gameActionInput : i64 = 0:i64
        local l_list : i64 = 0:i64
        local l_input : i64 = 0:i64
        local l_savedGameBytes : i64 = 0:i64
        local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_smallIntegerSingletonFactory : i64 = (SmallIntegerSingletonFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_inputObjectArray : i64 = (jm_getKeysAsArray_1__hO__xABHashtable (InputPersistance__uget_hashtableUtil this) (deref l_hashtable))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jr_alen (deref l_inputObjectArray))
        local l_index : i64 = 0:i64
        local jfirst_N76198 : bool = true
        loop ()
            if (not (deref jfirst_N76198))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N76198 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            l_gameActionInput = (jr_aget (deref l_inputObjectArray) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            l_list = (jm_get_1__hO__xAny (deref l_hashtable) (jr_aget (deref l_inputObjectArray) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            local l_index2 : i64 = 0:i64
            local jfirst_N76335 : bool = true
            loop ()
                if (not (deref jfirst_N76335))
                    l_index2 = (ji ((deref l_index2) + 1:i64))
                    _;
                jfirst_N76335 = false
                if (not (jt (jb ((deref l_index2) < (jm_size_0 (deref l_list))))))
                    break;
                local l_gameActionInputIdAsString : i64 = (jm_toString_0 (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) (jm_getId_0 (deref l_gameActionInput))))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_writeUTF_1__hS (deref l_outputStream) (deref l_gameActionInputIdAsString))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_writeUTF_1__hS (deref l_outputStream) (jgetf_EQUALS (deref l_commonSeps)))
                if ((deref jexc) != 0:i64)
                    break;
                l_input = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index2))
                if ((deref jexc) != 0:i64)
                    break;
                local l_inputIdAsString : i64 = (jm_toString_0 (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) (jm_getId_0 (deref l_input))))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_writeUTF_1__hS (deref l_outputStream) (deref l_inputIdAsString))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        l_savedGameBytes = (jm_toByteArray_0 (deref l_byteArrayOutputStream))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addRecord_3__hAII__xbyteA_int_int (deref l_recordStore) (deref l_savedGameBytes) 0:i64 (jr_alen (deref l_savedGameBytes)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local jsave_N75410 : i64 = (deref jexc)
    jexc = 0:i64
    if (jt (jb ((deref l_recordStore) != 0:i64)))
        (PreLogUtil__s_put_3__hSOS (jgetf_CLOSING_RECORDSTORE (InputPersistance__uget_persistanceStrings this)) this (jgetf_SAVE (InputPersistance__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_closeRecordStore_0 (deref l_recordStore))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N75410)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

