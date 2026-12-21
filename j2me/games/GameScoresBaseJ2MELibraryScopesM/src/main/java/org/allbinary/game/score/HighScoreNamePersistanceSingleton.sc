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
# jpackage org.allbinary.game.score
# jclass HighScoreNamePersistanceSingleton extends Object
# jfield HighScoreNamePersistanceSingleton logUtil tsUtil commonStrings platformRecordIdUtil RECORD_ID name nameBasicArrayList
global HighScoreNamePersistanceSingleton__sinit = 0:i64
global HighScoreNamePersistanceSingleton__sv_SINGLETON = 0:i64
# jsig HighScoreNamePersistanceSingleton__sget_SINGLETON -> i64
fn HighScoreNamePersistanceSingleton__sget_SINGLETON ()
    returning i64
    (HighScoreNamePersistanceSingleton__clinit)
    return (deref HighScoreNamePersistanceSingleton__sv_SINGLETON)
# jsig HighScoreNamePersistanceSingleton__sset_SINGLETON i64 -> i64
fn HighScoreNamePersistanceSingleton__sset_SINGLETON (v)
    returning i64
    let v = (jI v)
    (HighScoreNamePersistanceSingleton__clinit)
    HighScoreNamePersistanceSingleton__sv_SINGLETON = v
    return v
# jsig HighScoreNamePersistanceSingleton__clinit -> i64
fn HighScoreNamePersistanceSingleton__clinit ()
    returning i64
    if ((deref HighScoreNamePersistanceSingleton__sinit) != 0:i64)
        return 0:i64
    HighScoreNamePersistanceSingleton__sinit = 1:i64
    (Object__clinit)
    HighScoreNamePersistanceSingleton__sv_SINGLETON = (HighScoreNamePersistanceSingleton__new_0)
    return 0:i64
# jsig HighScoreNamePersistanceSingleton__initFields i64 -> i64
fn HighScoreNamePersistanceSingleton__initFields (this)
    returning i64
    let this = (jI this)
    (HighScoreNamePersistanceSingleton__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoreNamePersistanceSingleton__uset_tsUtil this (TsUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoreNamePersistanceSingleton__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoreNamePersistanceSingleton__uset_platformRecordIdUtil this (PlatformRecordIdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoreNamePersistanceSingleton__uset_RECORD_ID this (jr_str "_SN"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoreNamePersistanceSingleton__uset_name this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (HighScoreNamePersistanceSingleton__uset_nameBasicArrayList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoreNamePersistanceSingleton__init_0 i64 -> i64
fn HighScoreNamePersistanceSingleton__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (HighScoreNamePersistanceSingleton__initFields this)
# jsig HighScoreNamePersistanceSingleton__new_0 -> i64
fn HighScoreNamePersistanceSingleton__new_0 ()
    returning i64
    (HighScoreNamePersistanceSingleton__clinit)
    local this : i64 = (jnew (deref jcid_HighScoreNamePersistanceSingleton) (deref jsize_HighScoreNamePersistanceSingleton))
    (HighScoreNamePersistanceSingleton__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig HighScoreNamePersistanceSingleton__s_getInstance_0 -> i64
fn HighScoreNamePersistanceSingleton__s_getInstance_0 ()
    returning i64
    (HighScoreNamePersistanceSingleton__clinit)
    return (HighScoreNamePersistanceSingleton__sget_SINGLETON)
# jsig HighScoreNamePersistanceSingleton__m_clear_0 i64 -> i64
fn HighScoreNamePersistanceSingleton__m_clear_0 (this)
    returning i64
    let this = (jI this)
    (HighScoreNamePersistanceSingleton__uset_name this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoreNamePersistanceSingleton__m_deleteAll_2__pOO__xAbeClientInformationInterface_GameInfo i64 i64 i64 -> i64
fn HighScoreNamePersistanceSingleton__m_deleteAll_2__pOO__xAbeClientInformationInterface_GameInfo (this p_abeClientInformation p_gameInfo)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_gameInfo = (jI p_gameInfo)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_gameInfo : i64 = p_gameInfo
    local l_size : i64 = (jm_size_0 (HighScoreNamePersistanceSingleton__uget_nameBasicArrayList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N72793 : bool = true
    loop ()
        if (not (deref jfirst_N72793))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N72793 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_integer : i64 = (jr_aget (jgetf_objectArray (HighScoreNamePersistanceSingleton__uget_nameBasicArrayList this)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_delete_3__hOOI__xAbeClientInformationInterface_GameInfo_int this (deref l_abeClientInformation) (deref l_gameInfo) (jm_intValue_0 (deref l_integer)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoreNamePersistanceSingleton__m_getRecordId_1__pO__xAbeClientInformationInterface i64 i64 -> i64
fn HighScoreNamePersistanceSingleton__m_getRecordId_1__pO__xAbeClientInformationInterface (this p_abeClientInformation)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    local l_abeClientInformation : i64 = p_abeClientInformation
    return (jm_getRecordId_2__hOS__xAbeClientInformationInterface_String (HighScoreNamePersistanceSingleton__uget_platformRecordIdUtil this) (deref l_abeClientInformation) (HighScoreNamePersistanceSingleton__uget_RECORD_ID this))
# jsig HighScoreNamePersistanceSingleton__m_delete_3__pOOI__xAbeClientInformationInterface_GameInfo_int i64 i64 i64 i64 -> i64
fn HighScoreNamePersistanceSingleton__m_delete_3__pOOI__xAbeClientInformationInterface_GameInfo_int (this p_abeClientInformation p_gameInfo p_deleteId)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_gameInfo = (jI p_gameInfo)
    let p_deleteId = (jI p_deleteId)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_gameInfo : i64 = p_gameInfo
    local l_deleteId : i64 = p_deleteId
    local l_recordStore : i64 = (NullRecordStore__sget_NULL_RECORD_STORE)
    loop ()
        (jm_putF_3__hSOS (HighScoreNamePersistanceSingleton__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jr_str "Deleting: ")) (deref l_deleteId))) this (jgetf_delete (HighScoreNamePersistanceSingleton__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        l_recordStore = (RecordStore__s_openRecordStore_2__hOZ (jm_getRecordId_1__hO__xAbeClientInformationInterface this (deref l_abeClientInformation)) 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        (jm_deleteRecord_1__hI (deref l_recordStore) (deref l_deleteId))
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
    local jsave_N73241 : i64 = (deref jexc)
    jexc = 0:i64
    if (jt (jb ((deref l_recordStore) != 0:i64)))
        (PreLogUtil__s_put_3__hSOS (jr_str "Closing RecordStore") this (jgetf_delete (HighScoreNamePersistanceSingleton__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_closeRecordStore_0 (deref l_recordStore))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N73241)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig HighScoreNamePersistanceSingleton__m_getIds_0 i64 -> i64
fn HighScoreNamePersistanceSingleton__m_getIds_0 (this)
    returning i64
    let this = (jI this)
    return (HighScoreNamePersistanceSingleton__uget_nameBasicArrayList this)
# jsig HighScoreNamePersistanceSingleton__m_load_2__pOO__xAbeClientInformationInterface_GameInfo i64 i64 i64 -> i64
fn HighScoreNamePersistanceSingleton__m_load_2__pOO__xAbeClientInformationInterface_GameInfo (this p_abeClientInformation p_gameInfo)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_gameInfo = (jI p_gameInfo)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_gameInfo : i64 = p_gameInfo
    local l_recordStore : i64 = (NullRecordStore__sget_NULL_RECORD_STORE)
    loop ()
        if (jt (jb ((HighScoreNamePersistanceSingleton__uget_name this) == (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))))
            local l_LOADING_ID : i64 = (jr_str "Loading id: ")
            l_recordStore = (RecordStore__s_openRecordStore_2__hOZ (jm_getRecordId_1__hO__xAbeClientInformationInterface this (deref l_abeClientInformation)) 1:i64)
            if ((deref jexc) != 0:i64)
                break;
            local l_recordEnum : i64 = (jm_enumerateRecords_3__hUUZ (deref l_recordStore) (NullRecordFilter__sget_NULL_RECORD_FILTER) (NullRecordComparator__sget_NULL_RECORD_COMPARATOR) 1:i64)
            if ((deref jexc) != 0:i64)
                break;
            local l_smallIntegerSingletonFactory : i64 = (SmallIntegerSingletonFactory__s_getInstance_0)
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
                    (jm_putF_3__hSOS (HighScoreNamePersistanceSingleton__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (deref l_LOADING_ID)) (deref l_id))) this (jgetf_LOAD (HighScoreNamePersistanceSingleton__uget_commonStrings this)))
                    if ((deref jexc) != 0:i64)
                        break;
                    l_recordAsBytes = (jm_getRecord_2__hOI__xRecordStore_int (HighScoreNamePersistanceSingleton__uget_tsUtil this) (deref l_recordStore) (deref l_id))
                    if ((deref jexc) != 0:i64)
                        break;
                    l_byteArrayInputStream = (ByteArrayInputStream__new_1 (deref l_recordAsBytes))
                    if ((deref jexc) != 0:i64)
                        break;
                    l_inputStream = (DataInputStream__new_1 (deref l_byteArrayInputStream))
                    if ((deref jexc) != 0:i64)
                        break;
                    loop ()
                        if (jt (jb ((jm_available_0 (deref l_inputStream)) > 0:i64)))
                            (HighScoreNamePersistanceSingleton__uset_name this (jm_readUTF_0 (deref l_inputStream)))
                            if ((deref jexc) != 0:i64)
                                break;
                            repeat;
                        else
                            break;
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_add_1__hU (HighScoreNamePersistanceSingleton__uget_nameBasicArrayList this) (jm_getAt_1__hI (deref l_smallIntegerSingletonFactory) (deref l_id)))
                    if ((deref jexc) != 0:i64)
                        break;
                    repeat;
                else
                    break;
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_save_3__hOOS__xAbeClientInformationInterface_GameInfo_String this (deref l_abeClientInformation) (deref l_gameInfo) (HighScoreNamePersistanceSingleton__uget_name this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (HighScoreNamePersistanceSingleton__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_EXCEPTION_LABEL (HighScoreNamePersistanceSingleton__uget_commonStrings this))) (jm_getStackTrace_1__hU (ExceptionUtil__s_getInstance_0) (deref l_e)))) this (jgetf_LOAD (HighScoreNamePersistanceSingleton__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local jsave_N73788 : i64 = (deref jexc)
    jexc = 0:i64
    loop ()
        if (jt (jb ((deref l_recordStore) != 0:i64)))
            (PreLogUtil__s_put_3__hSOS (jr_str "Closing RecordStore") this (jgetf_LOAD (HighScoreNamePersistanceSingleton__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_closeRecordStore_0 (deref l_recordStore))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_RecordStoreException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (HighScoreNamePersistanceSingleton__uget_logUtil this) (jgetf_EXCEPTION (HighScoreNamePersistanceSingleton__uget_commonStrings this)) this (jgetf_LOAD (HighScoreNamePersistanceSingleton__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N73788)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (HighScoreNamePersistanceSingleton__uget_name this)
# jsig HighScoreNamePersistanceSingleton__m_save_3__pOOS__xAbeClientInformationInterface_GameInfo_String i64 i64 i64 i64 -> i64
fn HighScoreNamePersistanceSingleton__m_save_3__pOOS__xAbeClientInformationInterface_GameInfo_String (this p_abeClientInformation p_gameInfo p_name)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_gameInfo = (jI p_gameInfo)
    let p_name = (jI p_name)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_gameInfo : i64 = p_gameInfo
    local l_name : i64 = p_name
    local l_recordStore : i64 = (NullRecordStore__sget_NULL_RECORD_STORE)
    loop ()
        (jm_putF_3__hSOS (HighScoreNamePersistanceSingleton__uget_logUtil this) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "Saving: ")) (deref l_name))) this (jgetf_SAVE (HighScoreNamePersistanceSingleton__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        l_recordStore = (RecordStore__s_openRecordStore_2__hOZ (jm_getRecordId_1__hO__xAbeClientInformationInterface this (deref l_abeClientInformation)) 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_byteArrayOutputStream : i64 = (ByteArrayOutputStream__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_outputStream : i64 = (DataOutputStream__new_1 (deref l_byteArrayOutputStream))
        if ((deref jexc) != 0:i64)
            break;
        (jm_writeUTF_1__hS (deref l_outputStream) (deref l_name))
        if ((deref jexc) != 0:i64)
            break;
        local l_savedGameBytes : i64 = (jm_toByteArray_0 (deref l_byteArrayOutputStream))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addRecord_3__hAII__xbyteA_int_int (deref l_recordStore) (deref l_savedGameBytes) 0:i64 (jr_alen (deref l_savedGameBytes)))
        if ((deref jexc) != 0:i64)
            break;
        (HighScoreNamePersistanceSingleton__uset_name this (deref l_name))
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (HighScoreNamePersistanceSingleton__uget_logUtil this) (jgetf_EXCEPTION (HighScoreNamePersistanceSingleton__uget_commonStrings this)) this (jgetf_SAVE (HighScoreNamePersistanceSingleton__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local jsave_N75197 : i64 = (deref jexc)
    jexc = 0:i64
    loop ()
        if (jt (jb ((deref l_recordStore) != 0:i64)))
            (PreLogUtil__s_put_3__hSOS (jr_str "Closing RecordStore") this (jgetf_SAVE (HighScoreNamePersistanceSingleton__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_closeRecordStore_0 (deref l_recordStore))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_RecordStoreException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (HighScoreNamePersistanceSingleton__uget_logUtil this) (jgetf_EXCEPTION (HighScoreNamePersistanceSingleton__uget_commonStrings this)) this (jgetf_SAVE (HighScoreNamePersistanceSingleton__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N75197)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

