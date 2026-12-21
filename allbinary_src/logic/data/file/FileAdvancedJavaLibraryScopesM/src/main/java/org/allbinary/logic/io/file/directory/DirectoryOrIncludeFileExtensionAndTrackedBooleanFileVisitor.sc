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
# jpackage org.allbinary.logic.io.file.directory
# jclass DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor extends IncludeFileExtensionsBooleanFileVisitor
# jfield DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor trackedStrings gitProcessHelper includesString
global DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__sinit = 0:i64
# jsig DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__clinit -> i64
fn DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__clinit ()
    returning i64
    if ((deref DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__sinit) != 0:i64)
        return 0:i64
    DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__sinit = 1:i64
    (IncludeFileExtensionsBooleanFileVisitor__clinit)
    return 0:i64
# jsig DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__initFields i64 -> i64
fn DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__initFields (this)
    returning i64
    let this = (jI this)
    (DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__uset_trackedStrings this (TrackedStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__uset_gitProcessHelper this (GitProcessHelper__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__init_1 i64 i64 -> i64
fn DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__init_1 (this p_filterStringBasicArrayList)
    returning i64
    let this = (jI this)
    let p_filterStringBasicArrayList = (jI p_filterStringBasicArrayList)
    local l_filterStringBasicArrayList : i64 = p_filterStringBasicArrayList
    (IncludeFileExtensionsBooleanFileVisitor__init_1 this (deref l_filterStringBasicArrayList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__initFields this)
    (DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__uset_includesString this 0:i64)
    return 0:i64
# jsig DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__new_1 i64 -> i64
fn DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__new_1 (p_filterStringBasicArrayList)
    returning i64
    let p_filterStringBasicArrayList = (jI p_filterStringBasicArrayList)
    (DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__clinit)
    local this : i64 = (jnew (deref jcid_DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor) (deref jsize_DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor))
    (DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__init_1 (deref this) p_filterStringBasicArrayList)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__init_2 i64 i64 i64 -> i64
fn DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__init_2 (this p_filterStringBasicArrayList p_includesString)
    returning i64
    let this = (jI this)
    let p_filterStringBasicArrayList = (jI p_filterStringBasicArrayList)
    let p_includesString = (jI p_includesString)
    local l_filterStringBasicArrayList : i64 = p_filterStringBasicArrayList
    local l_includesString : i64 = p_includesString
    (IncludeFileExtensionsBooleanFileVisitor__init_1 this (deref l_filterStringBasicArrayList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__initFields this)
    (DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__uset_includesString this (deref l_includesString))
    return 0:i64
# jsig DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__new_2 i64 i64 -> i64
fn DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__new_2 (p_filterStringBasicArrayList p_includesString)
    returning i64
    let p_filterStringBasicArrayList = (jI p_filterStringBasicArrayList)
    let p_includesString = (jI p_includesString)
    (DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__clinit)
    local this : i64 = (jnew (deref jcid_DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor) (deref jsize_DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor))
    (DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__init_2 (deref this) p_filterStringBasicArrayList p_includesString)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__m_visit_1__pO__xAbFile i64 i64 -> i64
fn DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__m_visit_1__pO__xAbFile (this p_file)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    local l_file : i64 = p_file
    if (jt (jm_isDirectory_0 (deref l_file)))
        return 1:i64
    if (jt (jb ((jt (jb ((DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__uget_includesString this) == 0:i64))) or (jt (jb ((jm_indexOf_1__hS (jm_getAbsolutePath_0 (deref l_file)) (DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__uget_includesString this)) >= 0:i64))))))
        return (IncludeFileExtensionsBooleanFileVisitor__m_visit_1__hO__xAbFile this (deref l_file))
    else
        return 0:i64
# jsig DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__m_visit_2__pOS__xAbFile_String i64 i64 i64 -> i64
fn DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__m_visit_2__pOS__xAbFile_String (this p_file p_fileNameString)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    let p_fileNameString = (jI p_fileNameString)
    local l_file : i64 = p_file
    local l_fileNameString : i64 = p_fileNameString
    local l_filePath : i64 = (jm_getPath_0 (deref l_file))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (IncludeFileExtensionsBooleanFileVisitor__m_visit_2__hOS__xAbFile_String this (deref l_file) (deref l_fileNameString)))
        if (jt (jnot (jb ((jt (jb ((jt (jm_contains_1__hS (deref l_filePath) (jgetf_APPLICATION (DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__uget_trackedStrings this)))) or (jt (jm_contains_1__hS (deref l_filePath) (jgetf_APP (DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__uget_trackedStrings this))))))) or (jt (jm_contains_1__hS (deref l_filePath) (jgetf_HTML_TEMP (DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__uget_trackedStrings this))))))))
            if (jt (jnot (jb ((jt (jm_contains_1__hS (deref l_filePath) (jgetf_TARGET_PATH_WINDOWS (DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__uget_trackedStrings this)))) or (jt (jm_contains_1__hS (deref l_filePath) (jgetf_TARGET_PATH_UNIX (DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__uget_trackedStrings this))))))))
                if (jt (jm_isTracked_1__hO__xAbFile (DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__uget_gitProcessHelper this) (deref l_file)))
                    return 1:i64
                else
                    _;
                _;
            else
                _;
            _;
        else
            _;
        _;
    return 0:i64
# jsig DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__s_main_1__pA i64 -> i64
fn DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__s_main_1__pA (p_args)
    returning i64
    let p_args = (jI p_args)
    (DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__clinit)
    local l_args : i64 = p_args
    local l_commonFileStrings : i64 = (CommonDataFileStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_list : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_list) (jgetf_JAVA (deref l_commonFileStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_filePath : i64 = (jr_str "G:\\mnt\\bc\\mydev\\games\\ZeptoRacer\\platform\\j2se\\ZeptoRacerStaticPathsJ2SEM\\target\\dependency\\org\\allbinary\\logic\\system\\security\\licensing\\ZeptoRacerPCClientInformation.java")
    local l_result : i64 = (jm_visit_1__hU (DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor__new_1 (deref l_list)) (AbFile__s_createAbFileFromRawPath_1__hS (deref l_filePath)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_println (jr_concat (jr_concat (deref l_filePath) (jr_str " is Tracked: ")) (jr_strOfBool (deref l_result))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

