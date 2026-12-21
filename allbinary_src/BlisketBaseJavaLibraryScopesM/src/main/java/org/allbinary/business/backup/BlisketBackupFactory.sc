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
# jpackage org.allbinary.business.backup
# jclass BlisketBackupFactory extends Object
# jfield BlisketBackupFactory logUtil stringUtil commonStrings directory
global BlisketBackupFactory__sinit = 0:i64
global BlisketBackupFactory__sv_instance = 0:i64
# jsig BlisketBackupFactory__sget_instance -> i64
fn BlisketBackupFactory__sget_instance ()
    returning i64
    (BlisketBackupFactory__clinit)
    return (deref BlisketBackupFactory__sv_instance)
# jsig BlisketBackupFactory__sset_instance i64 -> i64
fn BlisketBackupFactory__sset_instance (v)
    returning i64
    let v = (jI v)
    (BlisketBackupFactory__clinit)
    BlisketBackupFactory__sv_instance = v
    return v
# jsig BlisketBackupFactory__clinit -> i64
fn BlisketBackupFactory__clinit ()
    returning i64
    if ((deref BlisketBackupFactory__sinit) != 0:i64)
        return 0:i64
    BlisketBackupFactory__sinit = 1:i64
    (Object__clinit)
    BlisketBackupFactory__sv_instance = (BlisketBackupFactory__new_0)
    return 0:i64
# jsig BlisketBackupFactory__initFields i64 -> i64
fn BlisketBackupFactory__initFields (this)
    returning i64
    let this = (jI this)
    (BlisketBackupFactory__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BlisketBackupFactory__uset_stringUtil this (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BlisketBackupFactory__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BlisketBackupFactory__uset_directory this (Directory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BlisketBackupFactory__init_0 i64 -> i64
fn BlisketBackupFactory__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BlisketBackupFactory__initFields this)
# jsig BlisketBackupFactory__new_0 -> i64
fn BlisketBackupFactory__new_0 ()
    returning i64
    (BlisketBackupFactory__clinit)
    local this : i64 = (jnew (deref jcid_BlisketBackupFactory) (deref jsize_BlisketBackupFactory))
    (BlisketBackupFactory__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BlisketBackupFactory__s_getInstance_0 -> i64
fn BlisketBackupFactory__s_getInstance_0 ()
    returning i64
    (BlisketBackupFactory__clinit)
    return (BlisketBackupFactory__sget_instance)
# jsig BlisketBackupFactory__m_getFileBasicArrayList_1__pS i64 i64 -> i64
fn BlisketBackupFactory__m_getFileBasicArrayList_1__pS (this p_pathString)
    returning i64
    let this = (jI this)
    let p_pathString = (jI p_pathString)
    local l_pathString : i64 = p_pathString
    local l_path : i64 = (AbPath__new_2 (deref l_pathString) (jgetf_EMPTY_STRING (BlisketBackupFactory__uget_stringUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_file : i64 = (AbFile__s_createAbFileFromAbPath_1__hO__xAbPath (deref l_path))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_search_2__hOZ__xAbFile_boolean (BlisketBackupFactory__uget_directory this) (deref l_file) 1:i64)
# jsig BlisketBackupFactory__m_backup_0 i64 -> i64
fn BlisketBackupFactory__m_backup_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_putF_3__hSOS (BlisketBackupFactory__uget_logUtil this) (jgetf_START (BlisketBackupFactory__uget_commonStrings this)) this (jr_str "backup()"))
        if ((deref jexc) != 0:i64)
            break;
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (URLGLOBALS__s_getWebappPath_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_BACKUP_PATH (PATH_GLOBALS__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        local l_backupPath : i64 = (jm_toString_0 (deref l_stringBuffer))
        if ((deref jexc) != 0:i64)
            break;
        local l_path : i64 = (AbPath__new_2 (deref l_backupPath) (jgetf_EMPTY_STRING (BlisketBackupFactory__uget_stringUtil this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_fileBasicArrayList : i64 = (jm_getFileBasicArrayList_1__hS this (deref l_backupPath))
        if ((deref jexc) != 0:i64)
            break;
        (jm_backup_2__hOS__xBasicArrayList_String this (deref l_fileBasicArrayList) (jr_concat (jm_toFileSystemString_0 (deref l_path)) (jr_str "backup.zip")))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (BlisketBackupFactory__uget_logUtil this) (jgetf_EXCEPTION (BlisketBackupFactory__uget_commonStrings this)) this (jr_str "backup()") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BlisketBackupFactory__m_backupViews_0 i64 -> i64
fn BlisketBackupFactory__m_backupViews_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_putF_3__hSOS (BlisketBackupFactory__uget_logUtil this) (jgetf_START (BlisketBackupFactory__uget_commonStrings this)) this (jr_str "backupViews()"))
        if ((deref jexc) != 0:i64)
            break;
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (URLGLOBALS__s_getWebappPath_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_BACKUP_PATH (PATH_GLOBALS__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        local l_backupPath : i64 = (jm_toString_0 (deref l_stringBuffer))
        if ((deref jexc) != 0:i64)
            break;
        local l_path : i64 = (AbPath__new_2 (deref l_backupPath) (jgetf_EMPTY_STRING (BlisketBackupFactory__uget_stringUtil this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_fileBasicArrayList : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_storeFrontsEntity : i64 = (jm_getStoreFrontsEntityInstance_0 (StoreFrontsEntityFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_storeFrontNamesBasicArrayList : i64 = (jm_getStoreFrontNames_0 (deref l_storeFrontsEntity))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jm_size_0 (deref l_storeFrontNamesBasicArrayList))
        if ((deref jexc) != 0:i64)
            break;
        local l_nextStore : i64 = 0:i64
        local l_viewsPath : i64 = 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N75444 : bool = true
        loop ()
            if (not (deref jfirst_N75444))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N75444 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            l_nextStore = (jm_get_1__hI (deref l_storeFrontNamesBasicArrayList) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (URLGLOBALS__s_getWebappPath_0))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_VIEWS_PATH (PATH_GLOBALS__s_getInstance_0)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (deref l_nextStore))
            if ((deref jexc) != 0:i64)
                break;
            l_viewsPath = (jm_toString_0 (deref l_stringBuffer))
            if ((deref jexc) != 0:i64)
                break;
            (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Backup Store Views: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (deref l_nextStore))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " from: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (deref l_viewsPath))
            if ((deref jexc) != 0:i64)
                break;
            (PreLogUtil__s_put_3__hSOS (jm_toString_0 (deref l_stringBuffer)) this (jr_str "backupViews()"))
            if ((deref jexc) != 0:i64)
                break;
            (jm_addAllList_1__hO (deref l_fileBasicArrayList) (jm_getFileBasicArrayList_1__hS this (deref l_viewsPath)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        (jm_backup_2__hOS__xBasicArrayList_String this (deref l_fileBasicArrayList) (jr_concat (jm_toFileSystemString_0 (deref l_path)) (jr_str "backupViews.zip")))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (BlisketBackupFactory__uget_logUtil this) (jgetf_EXCEPTION (BlisketBackupFactory__uget_commonStrings this)) this (jr_str "backupViews()") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BlisketBackupFactory__m_backupResources_0 i64 -> i64
fn BlisketBackupFactory__m_backupResources_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_putF_3__hSOS (BlisketBackupFactory__uget_logUtil this) (jgetf_START (BlisketBackupFactory__uget_commonStrings this)) this (jr_str "backupResources()"))
        if ((deref jexc) != 0:i64)
            break;
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (URLGLOBALS__s_getWebappPath_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_BACKUP_PATH (PATH_GLOBALS__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        local l_backupPath : i64 = (jm_toString_0 (deref l_stringBuffer))
        if ((deref jexc) != 0:i64)
            break;
        local l_path : i64 = (AbPath__new_2 (deref l_backupPath) (jgetf_EMPTY_STRING (BlisketBackupFactory__uget_stringUtil this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_fileBasicArrayList : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_storeFrontsEntity : i64 = (jm_getStoreFrontsEntityInstance_0 (StoreFrontsEntityFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_storeFrontNamesBasicArrayList : i64 = (jm_getStoreFrontNames_0 (deref l_storeFrontsEntity))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jm_size_0 (deref l_storeFrontNamesBasicArrayList))
        if ((deref jexc) != 0:i64)
            break;
        local l_nextStore : i64 = 0:i64
        local l_storeFrontInterface : i64 = 0:i64
        local l_resourcesPath : i64 = 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N76794 : bool = true
        loop ()
            if (not (deref jfirst_N76794))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N76794 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            l_nextStore = (jm_get_1__hI (deref l_storeFrontNamesBasicArrayList) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            l_storeFrontInterface = (jm_getStoreFrontInterface_1__hS (deref l_storeFrontsEntity) (deref l_nextStore))
            if ((deref jexc) != 0:i64)
                break;
            (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (URLGLOBALS__s_getWebappPath_0))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_getCurrentHostNamePath_0 (deref l_storeFrontInterface)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_getCategoryPath_0 (deref l_storeFrontInterface)))
            if ((deref jexc) != 0:i64)
                break;
            l_resourcesPath = (jm_toString_0 (deref l_stringBuffer))
            if ((deref jexc) != 0:i64)
                break;
            (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Backup Store Resrouces: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (deref l_nextStore))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " from: "))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (deref l_resourcesPath))
            if ((deref jexc) != 0:i64)
                break;
            (PreLogUtil__s_put_3__hSOS (jm_toString_0 (deref l_stringBuffer)) this (jr_str "backupResources()"))
            if ((deref jexc) != 0:i64)
                break;
            (jm_addAllList_1__hO (deref l_fileBasicArrayList) (jm_getFileBasicArrayList_1__hS this (deref l_resourcesPath)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        (jm_backup_2__hOS__xBasicArrayList_String this (deref l_fileBasicArrayList) (jr_concat (jm_toFileSystemString_0 (deref l_path)) (jr_str "backupResources.zip")))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (BlisketBackupFactory__uget_logUtil this) (jgetf_EXCEPTION (BlisketBackupFactory__uget_commonStrings this)) this (jr_str "backupResources()") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BlisketBackupFactory__m_backupJsps_0 i64 -> i64
fn BlisketBackupFactory__m_backupJsps_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_putF_3__hSOS (BlisketBackupFactory__uget_logUtil this) (jgetf_START (BlisketBackupFactory__uget_commonStrings this)) this (jr_str "backupJsps()"))
        if ((deref jexc) != 0:i64)
            break;
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (URLGLOBALS__s_getWebappPath_0))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_BACKUP_PATH (PATH_GLOBALS__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        local l_backupPath : i64 = (jm_toString_0 (deref l_stringBuffer))
        if ((deref jexc) != 0:i64)
            break;
        local l_path : i64 = (AbPath__new_2 (deref l_backupPath) (jgetf_EMPTY_STRING (BlisketBackupFactory__uget_stringUtil this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_fileBasicArrayList : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_storeFrontsEntity : i64 = (jm_getStoreFrontsEntityInstance_0 (StoreFrontsEntityFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_storeFrontNamesBasicArrayList : i64 = (jm_getStoreFrontNames_0 (deref l_storeFrontsEntity))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jm_size_0 (deref l_storeFrontNamesBasicArrayList))
        if ((deref jexc) != 0:i64)
            break;
        local l_nextStore : i64 = 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N78134 : bool = true
        loop ()
            if (not (deref jfirst_N78134))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N78134 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            l_nextStore = (jm_get_1__hI (deref l_storeFrontNamesBasicArrayList) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            (PreLogUtil__s_put_3__hSOS (jr_concat (jr_str "Backup Store Jsps: ") (deref l_nextStore)) this (jr_str "backupJsps()"))
            if ((deref jexc) != 0:i64)
                break;
            (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (URLGLOBALS__s_getWebappPath_0))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (deref l_nextStore))
            if ((deref jexc) != 0:i64)
                break;
            (jm_addAllList_1__hO (deref l_fileBasicArrayList) (jm_getFileBasicArrayList_1__hS this (jm_toString_0 (deref l_stringBuffer))))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        (jm_backup_2__hOS__xBasicArrayList_String this (deref l_fileBasicArrayList) (jr_concat (jm_toFileSystemString_0 (deref l_path)) (jr_str "backupJsps.zip")))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (BlisketBackupFactory__uget_logUtil this) (jgetf_EXCEPTION (BlisketBackupFactory__uget_commonStrings this)) this (jr_str "backupJsps()") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BlisketBackupFactory__m_backup_2__pOS__xBasicArrayList_String i64 i64 i64 -> i64
fn BlisketBackupFactory__m_backup_2__pOS__xBasicArrayList_String (this p_fileBasicArrayList p_zipFile)
    returning i64
    let this = (jI this)
    let p_fileBasicArrayList = (jI p_fileBasicArrayList)
    let p_zipFile = (jI p_zipFile)
    local l_fileBasicArrayList : i64 = p_fileBasicArrayList
    local l_zipFile : i64 = p_zipFile
    loop ()
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_delete_2__hII (deref l_stringBuffer) 0:i64 (jm_length_0 (deref l_stringBuffer)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "ZipFile: "))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (deref l_zipFile))
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " BasicArrayList: "))
        if ((deref jexc) != 0:i64)
            break;
        (jm_appendint_1__hI (deref l_stringBuffer) (jm_size_0 (deref l_fileBasicArrayList)))
        if ((deref jexc) != 0:i64)
            break;
        (PreLogUtil__s_put_3__hSOS (jr_concat (jr_str "Creating Backup Zip File: ") (jm_toString_0 (deref l_stringBuffer))) this (jr_str "backup()"))
        if ((deref jexc) != 0:i64)
            break;
        (jm_create_2__hSO__xString_BasicArrayList (ZipFileUtil__s_getInstance_0) (deref l_zipFile) (deref l_fileBasicArrayList))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (BlisketBackupFactory__uget_logUtil this) (jr_str "Created Backup Zip File") this (jr_str "backup()"))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (BlisketBackupFactory__uget_logUtil this) (jgetf_EXCEPTION (BlisketBackupFactory__uget_commonStrings this)) this (jr_str "backup()") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

