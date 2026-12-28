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
# jclass RecordStoreHighScores extends HighScores
# jfield RecordStoreHighScores lockObject logUtil commonStrings platformRecordIdUtil tsUtil RECORD_ID MAXHIGHSCORES gameInfo abeClientInformation recordComparatorInterface
global RecordStoreHighScores__sinit = 0:i64
global RecordStoreHighScores__sv_CLASS_LOCK_OBJECT = 0:i64
# jsig RecordStoreHighScores__sget_CLASS_LOCK_OBJECT -> i64
fn RecordStoreHighScores__sget_CLASS_LOCK_OBJECT ()
    returning i64
    (RecordStoreHighScores__clinit)
    return (deref RecordStoreHighScores__sv_CLASS_LOCK_OBJECT)
# jsig RecordStoreHighScores__sset_CLASS_LOCK_OBJECT i64 -> i64
fn RecordStoreHighScores__sset_CLASS_LOCK_OBJECT (v)
    returning i64
    let v = (jI v)
    (RecordStoreHighScores__clinit)
    RecordStoreHighScores__sv_CLASS_LOCK_OBJECT = v
    return v
global RecordStoreHighScores__sv_hashTable = 0:i64
# jsig RecordStoreHighScores__sget_hashTable -> i64
fn RecordStoreHighScores__sget_hashTable ()
    returning i64
    (RecordStoreHighScores__clinit)
    return (deref RecordStoreHighScores__sv_hashTable)
# jsig RecordStoreHighScores__sset_hashTable i64 -> i64
fn RecordStoreHighScores__sset_hashTable (v)
    returning i64
    let v = (jI v)
    (RecordStoreHighScores__clinit)
    RecordStoreHighScores__sv_hashTable = v
    return v
# jsig RecordStoreHighScores__clinit -> i64
fn RecordStoreHighScores__clinit ()
    returning i64
    if ((deref RecordStoreHighScores__sinit) != 0:i64)
        return 0:i64
    RecordStoreHighScores__sinit = 1:i64
    (HighScores__clinit)
    RecordStoreHighScores__sv_CLASS_LOCK_OBJECT = (SynchObject__new_0)
    RecordStoreHighScores__sv_hashTable = (jm_createHashtable_0 (StdUtil__s_getInstance_0))
    return 0:i64
# jsig RecordStoreHighScores__initFields i64 -> i64
fn RecordStoreHighScores__initFields (this)
    returning i64
    let this = (jI this)
    (RecordStoreHighScores__uset_lockObject this (SynchObject__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RecordStoreHighScores__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RecordStoreHighScores__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RecordStoreHighScores__uset_platformRecordIdUtil this (PlatformRecordIdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RecordStoreHighScores__uset_tsUtil this (TsUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RecordStoreHighScores__uset_RECORD_ID this (jr_str "_HS"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RecordStoreHighScores__uset_MAXHIGHSCORES this 100:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RecordStoreHighScores__init_6 i64 i64 i64 i64 i64 i64 i64 -> i64
fn RecordStoreHighScores__init_6 (this p_abeClientInformation p_gameInfo p_name p_heading p_columnTwoHeading p_recordComparatorInterface)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_gameInfo = (jI p_gameInfo)
    let p_name = (jI p_name)
    let p_heading = (jI p_heading)
    let p_columnTwoHeading = (jI p_columnTwoHeading)
    let p_recordComparatorInterface = (jI p_recordComparatorInterface)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_gameInfo : i64 = p_gameInfo
    local l_name : i64 = p_name
    local l_heading : i64 = p_heading
    local l_columnTwoHeading : i64 = p_columnTwoHeading
    local l_recordComparatorInterface : i64 = p_recordComparatorInterface
    (HighScores__init_3 this (deref l_name) (deref l_heading) (deref l_columnTwoHeading))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RecordStoreHighScores__initFields this)
    (RecordStoreHighScores__uset_abeClientInformation this (deref l_abeClientInformation))
    (RecordStoreHighScores__uset_gameInfo this (deref l_gameInfo))
    (RecordStoreHighScores__uset_recordComparatorInterface this (deref l_recordComparatorInterface))
    (jm_load_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RecordStoreHighScores__new_6 i64 i64 i64 i64 i64 i64 -> i64
fn RecordStoreHighScores__new_6 (p_abeClientInformation p_gameInfo p_name p_heading p_columnTwoHeading p_recordComparatorInterface)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_gameInfo = (jI p_gameInfo)
    let p_name = (jI p_name)
    let p_heading = (jI p_heading)
    let p_columnTwoHeading = (jI p_columnTwoHeading)
    let p_recordComparatorInterface = (jI p_recordComparatorInterface)
    (RecordStoreHighScores__clinit)
    local this : i64 = (jnew (deref jcid_RecordStoreHighScores) (deref jsize_RecordStoreHighScores))
    (RecordStoreHighScores__init_6 (deref this) p_abeClientInformation p_gameInfo p_name p_heading p_columnTwoHeading p_recordComparatorInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RecordStoreHighScores__s_getInstance_6__pOOSSSO i64 i64 i64 i64 i64 i64 -> i64
fn RecordStoreHighScores__s_getInstance_6__pOOSSSO (p_abeClientInformation p_gameInfo p_highScoreName p_heading p_columnTwoHeading p_recordComparatorInterface)
    returning i64
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_gameInfo = (jI p_gameInfo)
    let p_highScoreName = (jI p_highScoreName)
    let p_heading = (jI p_heading)
    let p_columnTwoHeading = (jI p_columnTwoHeading)
    let p_recordComparatorInterface = (jI p_recordComparatorInterface)
    (RecordStoreHighScores__clinit)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_gameInfo : i64 = p_gameInfo
    local l_highScoreName : i64 = p_highScoreName
    local l_heading : i64 = p_heading
    local l_columnTwoHeading : i64 = p_columnTwoHeading
    local l_recordComparatorInterface : i64 = p_recordComparatorInterface
    local l_highScoresCanBeNull : i64 = (jm_get_1__hO__xAny (RecordStoreHighScores__sget_hashTable) (deref l_highScoreName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_highScoresCanBeNull) == 0:i64)))
        local l_highScores : i64 = (RecordStoreHighScores__new_6 (deref l_abeClientInformation) (deref l_gameInfo) (deref l_highScoreName) (deref l_heading) (deref l_columnTwoHeading) (deref l_recordComparatorInterface))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_2__hSO__xString_HighScores (RecordStoreHighScores__sget_hashTable) (jm_getName_0 (deref l_highScores)) (deref l_highScores))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (deref l_highScores)
    return (deref l_highScoresCanBeNull)
# jsig RecordStoreHighScores__m_getRecordId_1__pO__xAbeClientInformationInterface i64 i64 -> i64
fn RecordStoreHighScores__m_getRecordId_1__pO__xAbeClientInformationInterface (this p_abeClientInformation)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    local l_abeClientInformation : i64 = p_abeClientInformation
    return (jm_getRecordId_2__hOS__xAbeClientInformationInterface_String (RecordStoreHighScores__uget_platformRecordIdUtil this) (deref l_abeClientInformation) (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jgetf_UNDERSCORE (CommonSeps__s_getInstance_0))) (jm_getName_0 this)) (RecordStoreHighScores__uget_RECORD_ID this))))
# jsig RecordStoreHighScores__m_addHighScore_1__pO__xHighScore i64 i64 -> i64
fn RecordStoreHighScores__m_addHighScore_1__pO__xHighScore (this p_newHighScore)
    returning i64
    let this = (jI this)
    let p_newHighScore = (jI p_newHighScore)
    local l_newHighScore : i64 = p_newHighScore
    local l_recordStore : i64 = (NullRecordStore__sget_NULL_RECORD_STORE)
    loop ()
        (jm_putF_3__hSOS (RecordStoreHighScores__uget_logUtil this) (jm_toString_0 (jm_appendlong_1__hL (jm_append_1__hS (StringMaker__new_0) (jr_str "Adding HighScore: ")) (jm_getScore_0 (deref l_newHighScore)))) this (jgetf_ADD (RecordStoreHighScores__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isTooManyHighScores_0 this))
            (jm_putF_3__hSOS (RecordStoreHighScores__uget_logUtil this) (jr_str "Removing Lowest Score") this (jgetf_ADD (RecordStoreHighScores__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_removeLowestHighScore_0 this)
            if ((deref jexc) != 0:i64)
                break;
            _;
        l_recordStore = (RecordStore__s_openRecordStore_2__hOZ (jm_getRecordId_1__hO this (RecordStoreHighScores__uget_abeClientInformation this)) 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_highScoreBytes : i64 = (jm_getAsBytes_0 (deref l_newHighScore))
        if ((deref jexc) != 0:i64)
            break;
        local l_recordId : i64 = (jm_addRecord_3__hAII__xbyteA_int_int (deref l_recordStore) (deref l_highScoreBytes) 0:i64 (jr_alen (deref l_highScoreBytes)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_load_0 this)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_RecordStoreException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (RecordStoreHighScores__uget_logUtil this) (jgetf_EXCEPTION (RecordStoreHighScores__uget_commonStrings this)) this (jgetf_ADD (RecordStoreHighScores__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_IOException)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (jm_put_4__hSOSU (RecordStoreHighScores__uget_logUtil this) (jgetf_EXCEPTION (RecordStoreHighScores__uget_commonStrings this)) this (jgetf_ADD (RecordStoreHighScores__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
                local l_e : i64 = (deref jexc)
                jexc = 0:i64
                (jm_put_4__hSOSU (RecordStoreHighScores__uget_logUtil this) (jgetf_EXCEPTION (RecordStoreHighScores__uget_commonStrings this)) this (jgetf_ADD (RecordStoreHighScores__uget_commonStrings this)) (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            _;
        _;
    local jsave_N70537 : i64 = (deref jexc)
    jexc = 0:i64
    loop ()
        if (jt (jb ((deref l_recordStore) != 0:i64)))
            (PreLogUtil__s_put_3__hSOS (jr_str "Closing RecordStore") this (jgetf_ADD (RecordStoreHighScores__uget_commonStrings this)))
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
        (jm_put_4__hSOSU (RecordStoreHighScores__uget_logUtil this) (jgetf_EXCEPTION (RecordStoreHighScores__uget_commonStrings this)) this (jgetf_ADD (RecordStoreHighScores__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N70537)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RecordStoreHighScores__m_removeLowestHighScore_0 i64 -> i64
fn RecordStoreHighScores__m_removeLowestHighScore_0 (this)
    returning i64
    let this = (jI this)
    local l_recordStore : i64 = (NullRecordStore__sget_NULL_RECORD_STORE)
    loop ()
        l_recordStore = (RecordStore__s_openRecordStore_2__hOZ (jm_getRecordId_1__hO this (RecordStoreHighScores__uget_abeClientInformation this)) 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_recordEnum : i64 = (jm_enumerateRecords_3__hUUZ (deref l_recordStore) (NullRecordFilter__sget_NULL_RECORD_FILTER) (NullRecordComparator__sget_NULL_RECORD_COMPARATOR) 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_scoreComparator : i64 = (RecordStoreHighScores__uget_recordComparatorInterface this)
        local l_bestHighScore : i64 = (HighScore__new_4 -1:i64 (jr_str "none") (GameInfo__sget_NONE) (jm_getBestScore_0 (deref l_scoreComparator)))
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
                l_recordAsBytes = (jm_getRecord_2__hOI__xRecordStore_int (RecordStoreHighScores__uget_tsUtil this) (deref l_recordStore) (deref l_id))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((deref l_recordAsBytes) != 0:i64)))
                    l_byteArrayInputStream = (ByteArrayInputStream__new_1 (deref l_recordAsBytes))
                    if ((deref jexc) != 0:i64)
                        break;
                    l_inputStream = (DataInputStream__new_1 (deref l_byteArrayInputStream))
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_name : i64 = (jm_readUTF_0 (deref l_inputStream))
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_nextScore : i64 = (jm_readLong_0 (deref l_inputStream))
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_nextCurrentHighScore : i64 = (HighScore__new_4 (deref l_id) (deref l_name) (GameInfo__sget_NONE) (deref l_nextScore))
                    if ((deref jexc) != 0:i64)
                        break;
                    if (jt (jb ((jm_compare_2__hUU__xbyteA_byteA (RecordStoreHighScores__uget_recordComparatorInterface this) (jm_getAsBytes_0 (deref l_nextCurrentHighScore)) (jm_getAsBytes_0 (deref l_bestHighScore))) == (RecordComparator__sget_FOLLOWS))))
                        l_bestHighScore = (deref l_nextCurrentHighScore)
                        _;
                    _;
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_getId_0 (deref l_bestHighScore)) != -1:i64)))
            (jm_putF_3__hSOS (RecordStoreHighScores__uget_logUtil this) (jm_toString_0 (jm_appendlong_1__hL (jm_append_1__hS (StringMaker__new_0) (jr_str "Removing Lowest HighScore: ")) (jm_getScore_0 (deref l_bestHighScore)))) this (jgetf_LOAD (RecordStoreHighScores__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_deleteRecord_1__hI (deref l_recordStore) (jm_getId_0 (deref l_bestHighScore)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_RecordStoreException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (RecordStoreHighScores__uget_logUtil this) (jgetf_EXCEPTION (RecordStoreHighScores__uget_commonStrings this)) this (jr_str "removeLowestHighScore") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (jm_put_4__hSOSU (RecordStoreHighScores__uget_logUtil this) (jgetf_EXCEPTION (RecordStoreHighScores__uget_commonStrings this)) this (jr_str "removeLowestHighScore") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    local jsave_N71629 : i64 = (deref jexc)
    jexc = 0:i64
    loop ()
        if (jt (jb ((deref l_recordStore) != 0:i64)))
            (PreLogUtil__s_put_3__hSOS (jr_str "Closing RecordStore") this (jr_str "removeLowestHighScore"))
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
        (jm_put_4__hSOSU (RecordStoreHighScores__uget_logUtil this) (jgetf_EXCEPTION (RecordStoreHighScores__uget_commonStrings this)) this (jr_str "removeLowestHighScore") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N71629)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RecordStoreHighScores__m_load_0 i64 -> i64
fn RecordStoreHighScores__m_load_0 (this)
    returning i64
    let this = (jI this)
    local l_recordStore : i64 = (NullRecordStore__sget_NULL_RECORD_STORE)
    loop ()
        l_recordStore = (RecordStore__s_openRecordStore_2__hOZ (jm_getRecordId_1__hO this (RecordStoreHighScores__uget_abeClientInformation this)) 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        (jm_setList_1__hO__xBasicArrayListD this (BasicArrayListD__new_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_recordEnum : i64 = (jm_enumerateRecords_3__hUUZ (deref l_recordStore) (NullRecordFilter__sget_NULL_RECORD_FILTER) (NullRecordComparator__sget_NULL_RECORD_COMPARATOR) 1:i64)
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
                l_recordAsBytes = (jm_getRecord_2__hOI__xRecordStore_int (RecordStoreHighScores__uget_tsUtil this) (deref l_recordStore) (deref l_id))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((deref l_recordAsBytes) != 0:i64)))
                    l_byteArrayInputStream = (ByteArrayInputStream__new_1 (deref l_recordAsBytes))
                    if ((deref jexc) != 0:i64)
                        break;
                    l_inputStream = (DataInputStream__new_1 (deref l_byteArrayInputStream))
                    if ((deref jexc) != 0:i64)
                        break;
                    loop ()
                        local l_name : i64 = (jm_readUTF_0 (deref l_inputStream))
                        if ((deref jexc) != 0:i64)
                            break;
                        local l_score : i64 = (jm_readLong_0 (deref l_inputStream))
                        if ((deref jexc) != 0:i64)
                            break;
                        local l_newHighScore : i64 = (HighScore__new_4 (deref l_id) (deref l_name) (GameInfo__sget_NONE) (deref l_score))
                        if ((deref jexc) != 0:i64)
                            break;
                        local l_list : i64 = (jm_getList_0 this)
                        if ((deref jexc) != 0:i64)
                            break;
                        local l_size : i64 = (jm_size_0 (deref l_list))
                        if ((deref jexc) != 0:i64)
                            break;
                        local l_lastIndex : i64 = (deref l_size)
                        local l_index : i64 = 0:i64
                        local jfirst_N74223 : bool = true
                        loop ()
                            if (not (deref jfirst_N74223))
                                l_index = (ji ((deref l_index) + 1:i64))
                                _;
                            jfirst_N74223 = false
                            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                                break;
                            local l_highScore : i64 = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index))
                            if ((deref jexc) != 0:i64)
                                break;
                            if (jt (jb ((jm_compare_2__hUU__xbyteA_byteA (RecordStoreHighScores__uget_recordComparatorInterface this) (jm_getAsBytes_0 (deref l_newHighScore)) (jm_getAsBytes_0 (deref l_highScore))) == (RecordComparator__sget_PRECEDES))))
                                l_lastIndex = (deref l_index)
                                break;
                            repeat;
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_addAt_2__hIO__xint_HighScore (deref l_list) (deref l_lastIndex) (deref l_newHighScore))
                        if ((deref jexc) != 0:i64)
                            break;
                        break;
                    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_EOFException)))
                        local l_e : i64 = (deref jexc)
                        jexc = 0:i64
                        (jm_put_4__hSOSU (RecordStoreHighScores__uget_logUtil this) (jr_str "EOF") this (jgetf_LOAD (RecordStoreHighScores__uget_commonStrings this)) (deref l_e))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jthrow (deref l_e))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_RecordStoreNotFoundException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (RecordStoreHighScores__uget_logUtil this) (jr_str "No High Scores") this (jgetf_LOAD (RecordStoreHighScores__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_RecordStoreException)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            (jm_put_4__hSOSU (RecordStoreHighScores__uget_logUtil this) (jgetf_UNKNOWN (RecordStoreHighScores__uget_commonStrings this)) this (jgetf_LOAD (RecordStoreHighScores__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_IOException)))
                local l_e : i64 = (deref jexc)
                jexc = 0:i64
                (jm_put_4__hSOSU (RecordStoreHighScores__uget_logUtil this) (jgetf_UNKNOWN (RecordStoreHighScores__uget_commonStrings this)) this (jgetf_LOAD (RecordStoreHighScores__uget_commonStrings this)) (deref l_e))
                if ((deref jexc) != 0:i64)
                    return 0:i64
                _;
            else
                if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
                    local l_e : i64 = (deref jexc)
                    jexc = 0:i64
                    (jm_put_4__hSOSU (RecordStoreHighScores__uget_logUtil this) (jgetf_UNKNOWN (RecordStoreHighScores__uget_commonStrings this)) this (jgetf_LOAD (RecordStoreHighScores__uget_commonStrings this)) (deref l_e))
                    if ((deref jexc) != 0:i64)
                        return 0:i64
                    _;
                _;
            _;
        _;
    local jsave_N73192 : i64 = (deref jexc)
    jexc = 0:i64
    loop ()
        if (jt (jb ((deref l_recordStore) != 0:i64)))
            (PreLogUtil__s_put_3__hSOS (jr_str "Closing RecordStore") this (jgetf_LOAD (RecordStoreHighScores__uget_commonStrings this)))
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
        (jm_put_4__hSOSU (RecordStoreHighScores__uget_logUtil this) (jgetf_EXCEPTION (RecordStoreHighScores__uget_commonStrings this)) this (jgetf_LOAD (RecordStoreHighScores__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N73192)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RecordStoreHighScores__m_isTooManyHighScores_0 i64 -> i64
fn RecordStoreHighScores__m_isTooManyHighScores_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jt (jb ((jm_getList_0 this) != 0:i64))) and (jt (jb ((jm_size_0 (jm_getList_0 this)) < (RecordStoreHighScores__uget_MAXHIGHSCORES this)))))))
        return 0:i64
    else
        (jm_putF_3__hSOS (RecordStoreHighScores__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jr_str "HighScores RecordStore Max Reached: ")) (RecordStoreHighScores__uget_MAXHIGHSCORES this))) this (jr_str "isTooManyHighScores"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return 1:i64
# jsig RecordStoreHighScores__m_isBestScore_1__pO__xHighScore i64 i64 -> i64
fn RecordStoreHighScores__m_isBestScore_1__pO__xHighScore (this p_newHighScore)
    returning i64
    let this = (jI this)
    let p_newHighScore = (jI p_newHighScore)
    local l_newHighScore : i64 = p_newHighScore
    loop ()
        if (jt (jnot (jm_isTooManyHighScores_0 this)))
            (jm_putF_3__hSOS (RecordStoreHighScores__uget_logUtil this) (jr_str "Slot Available for a High Score") this (jr_str "isBestScore"))
            if ((deref jexc) != 0:i64)
                break;
            return 1:i64
        else
            local l_list : i64 = (jm_getList_0 this)
            if ((deref jexc) != 0:i64)
                break;
            local l_size : i64 = (jm_size_0 (deref l_list))
            if ((deref jexc) != 0:i64)
                break;
            local l_index : i64 = 0:i64
            local jfirst_N75454 : bool = true
            loop ()
                if (not (deref jfirst_N75454))
                    l_index = (ji ((deref l_index) + 1:i64))
                    _;
                jfirst_N75454 = false
                if (not (jt (jb ((deref l_index) < (deref l_size)))))
                    break;
                local l_highScore : i64 = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((jm_compare_2__hUU__xbyteA_byteA (RecordStoreHighScores__uget_recordComparatorInterface this) (jm_getAsBytes_0 (deref l_newHighScore)) (jm_getAsBytes_0 (deref l_highScore))) == (RecordComparator__sget_FOLLOWS))))
                    (jm_putF_3__hSOS (RecordStoreHighScores__uget_logUtil this) (jr_str "Obtained a High Score") this (jr_str "isBestScore"))
                    if ((deref jexc) != 0:i64)
                        break;
                    return 1:i64
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_putF_3__hSOS (RecordStoreHighScores__uget_logUtil this) (jr_str "Not a High Score") this (jr_str "isBestScore"))
        if ((deref jexc) != 0:i64)
            break;
        return 0:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (RecordStoreHighScores__uget_logUtil this) (jgetf_EXCEPTION (RecordStoreHighScores__uget_commonStrings this)) this (jgetf_ADD (RecordStoreHighScores__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jthrow (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RecordStoreHighScores__m_toString_0 i64 -> i64
fn RecordStoreHighScores__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (HighScores__m_toString_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_list : i64 = (jm_getList_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N76215 : bool = true
    loop ()
        if (not (deref jfirst_N76215))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N76215 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_highScore : i64 = (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jm_getScoreString_0 (deref l_highScore)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_COMMA_SEP (CommonSeps__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

