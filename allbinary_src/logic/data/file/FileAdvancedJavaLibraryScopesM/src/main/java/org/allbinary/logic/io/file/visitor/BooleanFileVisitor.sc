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
# jpackage org.allbinary.logic.io.file.visitor
# jclass BooleanFileVisitor extends Object implements VisitorInterface
# jfield BooleanFileVisitor commonStrings filterStringBasicArrayList
global BooleanFileVisitor__sinit = 0:i64
# jsig BooleanFileVisitor__clinit -> i64
fn BooleanFileVisitor__clinit ()
    returning i64
    if ((deref BooleanFileVisitor__sinit) != 0:i64)
        return 0:i64
    BooleanFileVisitor__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BooleanFileVisitor__initFields i64 -> i64
fn BooleanFileVisitor__initFields (this)
    returning i64
    let this = (jI this)
    (BooleanFileVisitor__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BooleanFileVisitor__init_1 i64 i64 -> i64
fn BooleanFileVisitor__init_1 (this p_filterStringBasicArrayList)
    returning i64
    let this = (jI this)
    let p_filterStringBasicArrayList = (jI p_filterStringBasicArrayList)
    local l_filterStringBasicArrayList : i64 = p_filterStringBasicArrayList
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BooleanFileVisitor__initFields this)
    (jm_setFilterStringBasicArrayList_1__hO__xBasicArrayList this (deref l_filterStringBasicArrayList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (PreLogUtil__s_put_3__hSOS (jr_concat (jr_str "Filter BasicArrayList: ") (jm_toString_0 (jm_getFilterStringBasicArrayList_0 this))) this (jgetf_CONSTRUCTOR (BooleanFileVisitor__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BooleanFileVisitor__new_1 i64 -> i64
fn BooleanFileVisitor__new_1 (p_filterStringBasicArrayList)
    returning i64
    let p_filterStringBasicArrayList = (jI p_filterStringBasicArrayList)
    (BooleanFileVisitor__clinit)
    local this : i64 = (jnew (deref jcid_BooleanFileVisitor) (deref jsize_BooleanFileVisitor))
    (BooleanFileVisitor__init_1 (deref this) p_filterStringBasicArrayList)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BooleanFileVisitor__m_visit_1__pO__xAny i64 i64 -> i64
fn BooleanFileVisitor__m_visit_1__pO__xAny (this p_anyType)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    local l_anyType : i64 = p_anyType
    return (jm_visit_1__hO__xAbFile this (deref l_anyType))
# jsig BooleanFileVisitor__m_visit_1__pO__xAbFile i64 i64 -> i64
fn BooleanFileVisitor__m_visit_1__pO__xAbFile (this p_file)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    local l_file : i64 = p_file
    local l_list : i64 = (jm_getFilterStringBasicArrayList_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_nextFileFilterString : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N68408 : bool = true
    loop ()
        if (not (deref jfirst_N68408))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N68408 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_nextFileFilterString = (jm_get_1__hI (deref l_list) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_booleanValue_0 (jm_visit_2__hOS__xAbFile_String this (deref l_file) (deref l_nextFileFilterString))))
            return 1:i64
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BooleanFileVisitor__m_getFilterStringBasicArrayList_0 i64 -> i64
fn BooleanFileVisitor__m_getFilterStringBasicArrayList_0 (this)
    returning i64
    let this = (jI this)
    return (BooleanFileVisitor__uget_filterStringBasicArrayList this)
# jsig BooleanFileVisitor__m_setFilterStringBasicArrayList_1__pO__xBasicArrayList i64 i64 -> i64
fn BooleanFileVisitor__m_setFilterStringBasicArrayList_1__pO__xBasicArrayList (this p_filterStringBasicArrayList)
    returning i64
    let this = (jI this)
    let p_filterStringBasicArrayList = (jI p_filterStringBasicArrayList)
    local l_filterStringBasicArrayList : i64 = p_filterStringBasicArrayList
    (BooleanFileVisitor__uset_filterStringBasicArrayList this (deref l_filterStringBasicArrayList))
    return 0:i64
# jsig BooleanFileVisitor__m_visit_2__pOS__xAbFile_String i64 i64 i64 -> i64
fn BooleanFileVisitor__m_visit_2__pOS__xAbFile_String (this p_file p_fileNameString)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    let p_fileNameString = (jI p_fileNameString)
    local l_file : i64 = p_file
    local l_fileNameString : i64 = p_fileNameString
    return 0:i64

