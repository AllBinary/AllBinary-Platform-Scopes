#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2026 AllBinary 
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
# jpackage org.allbinary.java.runtime.process.git
# jclass GitProcessHelper extends Object
# jfield GitProcessHelper trackedStrings
global GitProcessHelper__sinit = 0:i64
global GitProcessHelper__sv_instance = 0:i64
# jsig GitProcessHelper__sget_instance -> i64
fn GitProcessHelper__sget_instance ()
    returning i64
    (GitProcessHelper__clinit)
    return (deref GitProcessHelper__sv_instance)
# jsig GitProcessHelper__sset_instance i64 -> i64
fn GitProcessHelper__sset_instance (v)
    returning i64
    let v = (jI v)
    (GitProcessHelper__clinit)
    GitProcessHelper__sv_instance = v
    return v
# jsig GitProcessHelper__clinit -> i64
fn GitProcessHelper__clinit ()
    returning i64
    if ((deref GitProcessHelper__sinit) != 0:i64)
        return 0:i64
    GitProcessHelper__sinit = 1:i64
    (Object__clinit)
    GitProcessHelper__sv_instance = (GitProcessHelper__new_0)
    return 0:i64
# jsig GitProcessHelper__initFields i64 -> i64
fn GitProcessHelper__initFields (this)
    returning i64
    let this = (jI this)
    (GitProcessHelper__uset_trackedStrings this (TrackedStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GitProcessHelper__s_getInstance_0 -> i64
fn GitProcessHelper__s_getInstance_0 ()
    returning i64
    (GitProcessHelper__clinit)
    return (GitProcessHelper__sget_instance)
# jsig GitProcessHelper__init_0 i64 -> i64
fn GitProcessHelper__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (GitProcessHelper__initFields this)
    local l_logUtil : i64 = (LogUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_THIS_IS_SLOW : i64 = (jr_str "This is slow consider path exclusion instead")
    (jm_putF_3__hSOS (deref l_logUtil) (deref l_THIS_IS_SLOW) this (jgetf_CONSTRUCTOR (deref l_commonStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig GitProcessHelper__new_0 -> i64
fn GitProcessHelper__new_0 ()
    returning i64
    (GitProcessHelper__clinit)
    local this : i64 = (jnew (deref jcid_GitProcessHelper) (deref jsize_GitProcessHelper))
    (GitProcessHelper__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig GitProcessHelper__m_trackedFiles_2__pSS i64 i64 i64 -> i64
fn GitProcessHelper__m_trackedFiles_2__pSS (this p_rootAsString p_pathspec)
    returning i64
    let this = (jI this)
    let p_rootAsString = (jI p_rootAsString)
    let p_pathspec = (jI p_pathspec)
    local l_rootAsString : i64 = p_rootAsString
    local l_pathspec : i64 = p_pathspec
    return (jm_trackedFiles_3__hSSS this (deref l_rootAsString) (deref l_pathspec) (jr_str ".java"))
# jsig GitProcessHelper__m_trackedFiles_3__pSSS i64 i64 i64 i64 -> i64
fn GitProcessHelper__m_trackedFiles_3__pSSS (this p_rootAsString p_pathspec p_suffix)
    returning i64
    let this = (jI this)
    let p_rootAsString = (jI p_rootAsString)
    let p_pathspec = (jI p_pathspec)
    let p_suffix = (jI p_suffix)
    local l_rootAsString : i64 = p_rootAsString
    local l_pathspec : i64 = p_pathspec
    local l_suffix : i64 = p_suffix
    local l_process : i64 = (jm_start_0 (jm_redirectError_1__hU (ProcessBuilder__new_7 (jgetf_GIT_COMMAND (GitProcessHelper__uget_trackedStrings this)) (jgetf_CHANGE_DIRECTORY_OPTION (GitProcessHelper__uget_trackedStrings this)) (deref l_rootAsString) (jgetf_LIST_FILES_COMMAND (GitProcessHelper__uget_trackedStrings this)) (jgetf_SEP_BY_NULL_CHAR_INSTEAD_OF_NEW_LINE (GitProcessHelper__uget_trackedStrings this)) (jgetf_PATHSPEC_SEPARATOR (GitProcessHelper__uget_trackedStrings this)) (deref l_pathspec)) (jgetf_INHERIT (ProcessBuilder__sget_Redirect))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_output : i64 = (jm_readAllBytes_0 (jm_getInputStream_0 (deref l_process)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_exitCode : i64 = (jm_waitFor_0 (deref l_process))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_exitCode) != 0:i64)))
        (jthrow (IllegalStateException__new_1 (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jr_str "git ls-files failed for ")) (deref l_rootAsString)) (jr_str " with exit code ")) (deref l_exitCode)))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_files : i64 = (ArrayList__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_start : i64 = 0:i64
    local l_relativePath : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N78436 : bool = true
    loop ()
        if (not (deref jfirst_N78436))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N78436 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_output))))))
            break;
        if (jt (jb ((jr_aget (deref l_output) (deref l_index)) == 0:i64)))
            l_relativePath = (jr_newString1 (deref l_output))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_endsWith_1__hS (deref l_relativePath) (deref l_suffix)))
                (jm_add_1__hS (deref l_files) (deref l_relativePath))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            l_start = (ji ((deref l_index) + 1:i64))
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_files)
# jsig GitProcessHelper__m_isTracked_1__pO__xAbFile i64 i64 -> i64
fn GitProcessHelper__m_isTracked_1__pO__xAbFile (this p_file)
    returning i64
    let this = (jI this)
    let p_file = (jI p_file)
    local l_file : i64 = p_file
    loop ()
        local l_nativeFile : i64 = (AbFileNativeUtil__s_get_1__hO__xAbFile (deref l_file))
        if ((deref jexc) != 0:i64)
            break;
        local l_parentFile : i64 = (jm_getParentFile_0 (deref l_nativeFile))
        if ((deref jexc) != 0:i64)
            break;
        local l_process : i64 = (jm_start_0 (jm_redirectErrorStream_1__hZ (ProcessBuilder__new_7 (jgetf_GIT_COMMAND (GitProcessHelper__uget_trackedStrings this)) (jgetf_CHANGE_DIRECTORY_OPTION (GitProcessHelper__uget_trackedStrings this)) (jm_getPath_0 (deref l_parentFile)) (jgetf_LIST_FILES_COMMAND (GitProcessHelper__uget_trackedStrings this)) (jgetf_ERROR_UNMATCH_OPTION (GitProcessHelper__uget_trackedStrings this)) (jgetf_PATHSPEC_SEPARATOR (GitProcessHelper__uget_trackedStrings this)) (jm_getName_0 (deref l_nativeFile))) 1:i64))
        if ((deref jexc) != 0:i64)
            break;
        (jm_readAllBytes_0 (jm_getInputStream_0 (deref l_process)))
        if ((deref jexc) != 0:i64)
            break;
        return (jb ((jm_waitFor_0 (deref l_process)) == 0:i64))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

