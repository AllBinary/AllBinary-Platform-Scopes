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
# jpackage org.allbinary.game.configuration.persistance
# jclass KeyValuePersistance extends BasicPersitance
# jfield KeyValuePersistance tsUtil
global KeyValuePersistance__sinit = 0:i64
# jsig KeyValuePersistance__clinit -> i64
fn KeyValuePersistance__clinit ()
    returning i64
    if ((deref KeyValuePersistance__sinit) != 0:i64)
        return 0:i64
    KeyValuePersistance__sinit = 1:i64
    (BasicPersitance__clinit)
    return 0:i64
# jsig KeyValuePersistance__initFields i64 -> i64
fn KeyValuePersistance__initFields (this)
    returning i64
    let this = (jI this)
    (KeyValuePersistance__uset_tsUtil this (TsUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig KeyValuePersistance__init_1 i64 i64 -> i64
fn KeyValuePersistance__init_1 (this p_recordId)
    returning i64
    let this = (jI this)
    let p_recordId = (jI p_recordId)
    local l_recordId : i64 = p_recordId
    (BasicPersitance__init_1 this (deref l_recordId))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (KeyValuePersistance__initFields this)
    return 0:i64
# jsig KeyValuePersistance__new_1 i64 -> i64
fn KeyValuePersistance__new_1 (p_recordId)
    returning i64
    let p_recordId = (jI p_recordId)
    (KeyValuePersistance__clinit)
    local this : i64 = (jnew (deref jcid_KeyValuePersistance) (deref jsize_KeyValuePersistance))
    (KeyValuePersistance__init_1 (deref this) p_recordId)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig KeyValuePersistance__m_loadAll_1__pO__xAbeClientInformationInterface i64 i64 -> i64
fn KeyValuePersistance__m_loadAll_1__pO__xAbeClientInformationInterface (this p_abeClientInformation)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    local l_abeClientInformation : i64 = p_abeClientInformation
    (jm_loadAllSize_2__hOI__xAbeClientInformationInterface_int this (deref l_abeClientInformation) 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig KeyValuePersistance__m_loadAllSize_2__pOI__xAbeClientInformationInterface_int i64 i64 i64 -> i64
fn KeyValuePersistance__m_loadAllSize_2__pOI__xAbeClientInformationInterface_int (this p_abeClientInformation p_size)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_size = (jI p_size)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_size : i64 = p_size
    local l_recordStore : i64 = (NullRecordStore__sget_NULL_RECORD_STORE)
    loop ()
        l_recordStore = (RecordStore__s_openRecordStore_2__hUZ (jm_getRecordId_1__hO__xAbeClientInformationInterface this (deref l_abeClientInformation)) 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_recordEnum : i64 = (jm_enumerateRecords_3__hUUZ (deref l_recordStore) (NullRecordFilter__sget_NULL_RECORD_FILTER) (NullRecordComparator__sget_NULL_RECORD_COMPARATOR) 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_hashtable : i64 = 0:i64
        local l_name : i64 = 0:i64
        local l_value : i64 = 0:i64
        local l_smallIntegerSingletonFactory : i64 = (SmallIntegerSingletonFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_stringBuffer : i64 = (StringMaker__new_0)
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
                (jm_putF_3__hSOS (KeyValuePersistance__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (deref l_stringBuffer) (jgetf_LOADING_ID (KeyValuePersistance__uget_persistanceStrings this))) (deref l_id))) this (jgetf_LOAD_ALL (KeyValuePersistance__uget_persistanceStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                l_recordAsBytes = (jm_getRecord_2__hOI__xRecordStore_int (KeyValuePersistance__uget_tsUtil this) (deref l_recordStore) (deref l_id))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((deref l_recordAsBytes) != 0:i64)))
                    l_byteArrayInputStream = (ByteArrayInputStream__new_1 (deref l_recordAsBytes))
                    if ((deref jexc) != 0:i64)
                        break;
                    l_inputStream = (DataInputStream__new_1 (deref l_byteArrayInputStream))
                    if ((deref jexc) != 0:i64)
                        break;
                    l_hashtable = (ABHashtable__new_0)
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_index : i64 = 0:i64
                    local jfirst_N72872 : bool = true
                    loop ()
                        if (not (deref jfirst_N72872))
                            l_index = (ji ((deref l_index) + 1:i64))
                            _;
                        jfirst_N72872 = false
                        if (not (jt (jb ((deref l_index) < (deref l_size)))))
                            break;
                        l_name = (jm_readUTF_0 (deref l_inputStream))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_readUTF_0 (deref l_inputStream))
                        if ((deref jexc) != 0:i64)
                            break;
                        l_value = (jm_readUTF_0 (deref l_inputStream))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_put_2__hSS (deref l_hashtable) (deref l_name) (deref l_value))
                        if ((deref jexc) != 0:i64)
                            break;
                        repeat;
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_add_1__hO__xABHashtable (KeyValuePersistance__uget_valueList this) (deref l_hashtable))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_add_1__hU (KeyValuePersistance__uget_idList this) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) (deref l_id)))
                    if ((deref jexc) != 0:i64)
                        break;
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
    local jsave_N71900 : i64 = (deref jexc)
    jexc = 0:i64
    if (jt (jb ((deref l_recordStore) != 0:i64)))
        (PreLogUtil__s_put_3__hSOS (jgetf_CLOSING_RECORDSTORE (KeyValuePersistance__uget_persistanceStrings this)) this (jgetf_LOAD_ALL (KeyValuePersistance__uget_persistanceStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_closeRecordStore_0 (deref l_recordStore))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N71900)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig KeyValuePersistance__m_save_2__pOO__xAbeClientInformationInterface_ABHashtable i64 i64 i64 -> i64
fn KeyValuePersistance__m_save_2__pOO__xAbeClientInformationInterface_ABHashtable (this p_abeClientInformation p_hashtable)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_hashtable = (jI p_hashtable)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_hashtable : i64 = p_hashtable
    local l_recordStore : i64 = (NullRecordStore__sget_NULL_RECORD_STORE)
    loop ()
        (jm_putF_3__hSOS (KeyValuePersistance__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_SAVING (KeyValuePersistance__uget_persistanceStrings this))) (jm_toString_1__hO__xABHashtable (StringUtil__s_getInstance_0) (deref l_hashtable)))) this (jgetf_SAVE (KeyValuePersistance__uget_commonStrings this)))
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
        local l_value : i64 = 0:i64
        local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_objectArray : i64 = (jm_getKeysAsArray_1__hO__xABHashtable (HashtableUtil__s_getInstance_0) (deref l_hashtable))
        if ((deref jexc) != 0:i64)
            break;
        local l_anyType : i64 = 0:i64
        local l_size : i64 = (jr_alen (deref l_objectArray))
        local l_index : i64 = 0:i64
        local jfirst_N74004 : bool = true
        loop ()
            if (not (deref jfirst_N74004))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N74004 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            (jm_writeUTF_1__hO__xString (deref l_outputStream) (jr_aget (deref l_objectArray) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_writeUTF_1__hS (deref l_outputStream) (jgetf_EQUALS (deref l_commonSeps)))
            if ((deref jexc) != 0:i64)
                break;
            l_anyType = (jr_aget (deref l_objectArray) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            l_value = (jm_get_1__hO__xAny (deref l_hashtable) (deref l_anyType))
            if ((deref jexc) != 0:i64)
                break;
            (jm_writeUTF_1__hS (deref l_outputStream) (deref l_value))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        local l_tsUtil : i64 = (TsUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_savedGameBytes : i64 = (jm_getByteArray_1__hS (deref l_tsUtil) (jm_toString_0 (deref l_byteArrayOutputStream)))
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
    local jsave_N73345 : i64 = (deref jexc)
    jexc = 0:i64
    if (jt (jb ((deref l_recordStore) != 0:i64)))
        (PreLogUtil__s_put_3__hSOS (jgetf_CLOSING_RECORDSTORE (KeyValuePersistance__uget_persistanceStrings this)) this (jgetf_SAVE (KeyValuePersistance__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_closeRecordStore_0 (deref l_recordStore))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N73345)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig KeyValuePersistance__m_get_1__pI i64 i64 -> i64
fn KeyValuePersistance__m_get_1__pI (this p_index)
    returning i64
    let this = (jI this)
    let p_index = (jI p_index)
    local l_index : i64 = p_index
    local l_hashtable : i64 = (jr_aget (jgetf_objectArray (KeyValuePersistance__uget_valueList this)) (deref l_index))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashtable)

