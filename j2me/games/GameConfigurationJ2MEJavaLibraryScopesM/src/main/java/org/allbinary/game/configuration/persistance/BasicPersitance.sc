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
# jclass BasicPersitance extends Object
# jfield BasicPersitance logUtil commonStrings persistanceStrings platformRecordIdUtil recordId valueList idList
global BasicPersitance__sinit = 0:i64
# jsig BasicPersitance__clinit -> i64
fn BasicPersitance__clinit ()
    returning i64
    if ((deref BasicPersitance__sinit) != 0:i64)
        return 0:i64
    BasicPersitance__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BasicPersitance__initFields i64 -> i64
fn BasicPersitance__initFields (this)
    returning i64
    let this = (jI this)
    (BasicPersitance__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicPersitance__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicPersitance__uset_persistanceStrings this (PersistanceStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicPersitance__uset_platformRecordIdUtil this (PlatformRecordIdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicPersitance__uset_valueList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicPersitance__uset_idList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicPersitance__init_1 i64 i64 -> i64
fn BasicPersitance__init_1 (this p_recordId)
    returning i64
    let this = (jI this)
    let p_recordId = (jI p_recordId)
    local l_recordId : i64 = p_recordId
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicPersitance__initFields this)
    (BasicPersitance__uset_recordId this (deref l_recordId))
    return 0:i64
# jsig BasicPersitance__new_1 i64 -> i64
fn BasicPersitance__new_1 (p_recordId)
    returning i64
    let p_recordId = (jI p_recordId)
    (BasicPersitance__clinit)
    local this : i64 = (jnew (deref jcid_BasicPersitance) (deref jsize_BasicPersitance))
    (BasicPersitance__init_1 (deref this) p_recordId)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicPersitance__m_deleteRecoreStore_1__pO__xAbeClientInformationInterface i64 i64 -> i64
fn BasicPersitance__m_deleteRecoreStore_1__pO__xAbeClientInformationInterface (this p_abeClientInformation)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    local l_abeClientInformation : i64 = p_abeClientInformation
    (RecordStore__s_deleteRecordStore_1__hO (jm_getRecordId_1__hO__xAbeClientInformationInterface this (deref l_abeClientInformation)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicPersitance__m_deleteAll_1__pO__xAbeClientInformationInterface i64 i64 -> i64
fn BasicPersitance__m_deleteAll_1__pO__xAbeClientInformationInterface (this p_abeClientInformation)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_size : i64 = (jm_size_0 (BasicPersitance__uget_idList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N69509 : bool = true
    loop ()
        if (not (deref jfirst_N69509))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N69509 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_integer : i64 = (jr_aget (jgetf_objectArray (BasicPersitance__uget_idList this)) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_delete_2__hOI__xAbeClientInformationInterface_int this (deref l_abeClientInformation) (jm_intValue_0 (deref l_integer)))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicPersitance__m_delete_2__pOI__xAbeClientInformationInterface_int i64 i64 i64 -> i64
fn BasicPersitance__m_delete_2__pOI__xAbeClientInformationInterface_int (this p_abeClientInformation p_deleteId)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    let p_deleteId = (jI p_deleteId)
    local l_abeClientInformation : i64 = p_abeClientInformation
    local l_deleteId : i64 = p_deleteId
    local l_recordStore : i64 = (NullRecordStore__sget_NULL_RECORD_STORE)
    loop ()
        (jm_putF_3__hSOS (BasicPersitance__uget_logUtil this) (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (StringMaker__new_0) (jgetf_DELETING_WITH_ID (BasicPersitance__uget_persistanceStrings this))) (deref l_deleteId))) this (jgetf_delete (BasicPersitance__uget_commonStrings this)))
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
    local jsave_N69820 : i64 = (deref jexc)
    jexc = 0:i64
    if (jt (jb ((deref l_recordStore) != 0:i64)))
        (PreLogUtil__s_put_3__hSOS (jgetf_CLOSING_RECORDSTORE (BasicPersitance__uget_persistanceStrings this)) this (jgetf_delete (BasicPersitance__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_closeRecordStore_0 (deref l_recordStore))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) == 0:i64)
        jexc = (deref jsave_N69820)
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicPersitance__m_getRecordId_1__pO__xAbeClientInformationInterface i64 i64 -> i64
fn BasicPersitance__m_getRecordId_1__pO__xAbeClientInformationInterface (this p_abeClientInformation)
    returning i64
    let this = (jI this)
    let p_abeClientInformation = (jI p_abeClientInformation)
    local l_abeClientInformation : i64 = p_abeClientInformation
    return (jm_getRecordId_2__hOS__xAbeClientInformationInterface_String (BasicPersitance__uget_platformRecordIdUtil this) (deref l_abeClientInformation) (BasicPersitance__uget_recordId this))
# jsig BasicPersitance__m_getList_0 i64 -> i64
fn BasicPersitance__m_getList_0 (this)
    returning i64
    let this = (jI this)
    return (BasicPersitance__uget_valueList this)
# jsig BasicPersitance__m_getIds_0 i64 -> i64
fn BasicPersitance__m_getIds_0 (this)
    returning i64
    let this = (jI this)
    return (BasicPersitance__uget_idList this)
# jsig BasicPersitance__m_clear_0 i64 -> i64
fn BasicPersitance__m_clear_0 (this)
    returning i64
    let this = (jI this)
    (jm_clear_0 (BasicPersitance__uget_valueList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (BasicPersitance__uget_idList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

