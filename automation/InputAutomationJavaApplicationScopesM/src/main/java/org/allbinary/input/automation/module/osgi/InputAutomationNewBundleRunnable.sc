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
# jpackage org.allbinary.input.automation.module.osgi
# jclass InputAutomationNewBundleRunnable extends Object implements RunnableInterface
# jfield InputAutomationNewBundleRunnable logUtil commonStrings inputAutomationBundleActivator running fileBasicArrayList
global InputAutomationNewBundleRunnable__sinit = 0:i64
global InputAutomationNewBundleRunnable__sv_FILE = 0:i64
# jsig InputAutomationNewBundleRunnable__sget_FILE -> i64
fn InputAutomationNewBundleRunnable__sget_FILE ()
    returning i64
    (InputAutomationNewBundleRunnable__clinit)
    return (deref InputAutomationNewBundleRunnable__sv_FILE)
# jsig InputAutomationNewBundleRunnable__sset_FILE i64 -> i64
fn InputAutomationNewBundleRunnable__sset_FILE (v)
    returning i64
    let v = (jI v)
    (InputAutomationNewBundleRunnable__clinit)
    InputAutomationNewBundleRunnable__sv_FILE = v
    return v
global InputAutomationNewBundleRunnable__sv_JAR_DIR_PROP = 0:i64
# jsig InputAutomationNewBundleRunnable__sget_JAR_DIR_PROP -> i64
fn InputAutomationNewBundleRunnable__sget_JAR_DIR_PROP ()
    returning i64
    (InputAutomationNewBundleRunnable__clinit)
    return (deref InputAutomationNewBundleRunnable__sv_JAR_DIR_PROP)
# jsig InputAutomationNewBundleRunnable__sset_JAR_DIR_PROP i64 -> i64
fn InputAutomationNewBundleRunnable__sset_JAR_DIR_PROP (v)
    returning i64
    let v = (jI v)
    (InputAutomationNewBundleRunnable__clinit)
    InputAutomationNewBundleRunnable__sv_JAR_DIR_PROP = v
    return v
global InputAutomationNewBundleRunnable__sv_INPUT_AUTMATION_MODULE_BUNDLE_JAR_PATH = 0:i64
# jsig InputAutomationNewBundleRunnable__sget_INPUT_AUTMATION_MODULE_BUNDLE_JAR_PATH -> i64
fn InputAutomationNewBundleRunnable__sget_INPUT_AUTMATION_MODULE_BUNDLE_JAR_PATH ()
    returning i64
    (InputAutomationNewBundleRunnable__clinit)
    return (deref InputAutomationNewBundleRunnable__sv_INPUT_AUTMATION_MODULE_BUNDLE_JAR_PATH)
# jsig InputAutomationNewBundleRunnable__sset_INPUT_AUTMATION_MODULE_BUNDLE_JAR_PATH i64 -> i64
fn InputAutomationNewBundleRunnable__sset_INPUT_AUTMATION_MODULE_BUNDLE_JAR_PATH (v)
    returning i64
    let v = (jI v)
    (InputAutomationNewBundleRunnable__clinit)
    InputAutomationNewBundleRunnable__sv_INPUT_AUTMATION_MODULE_BUNDLE_JAR_PATH = v
    return v
global InputAutomationNewBundleRunnable__sv_MODULES_START_LEVEL = 0:i64
# jsig InputAutomationNewBundleRunnable__sget_MODULES_START_LEVEL -> i64
fn InputAutomationNewBundleRunnable__sget_MODULES_START_LEVEL ()
    returning i64
    (InputAutomationNewBundleRunnable__clinit)
    return (deref InputAutomationNewBundleRunnable__sv_MODULES_START_LEVEL)
# jsig InputAutomationNewBundleRunnable__sset_MODULES_START_LEVEL i64 -> i64
fn InputAutomationNewBundleRunnable__sset_MODULES_START_LEVEL (v)
    returning i64
    let v = (jI v)
    (InputAutomationNewBundleRunnable__clinit)
    InputAutomationNewBundleRunnable__sv_MODULES_START_LEVEL = v
    return v
# jsig InputAutomationNewBundleRunnable__clinit -> i64
fn InputAutomationNewBundleRunnable__clinit ()
    returning i64
    if ((deref InputAutomationNewBundleRunnable__sinit) != 0:i64)
        return 0:i64
    InputAutomationNewBundleRunnable__sinit = 1:i64
    (Object__clinit)
    InputAutomationNewBundleRunnable__sv_FILE = (jr_str "file:")
    InputAutomationNewBundleRunnable__sv_JAR_DIR_PROP = (jr_str "org.knopflerfish.gosg.jars")
    InputAutomationNewBundleRunnable__sv_INPUT_AUTMATION_MODULE_BUNDLE_JAR_PATH = (jr_str "ia/auto")
    InputAutomationNewBundleRunnable__sv_MODULES_START_LEVEL = 8:i64
    return 0:i64
# jsig InputAutomationNewBundleRunnable__initFields i64 -> i64
fn InputAutomationNewBundleRunnable__initFields (this)
    returning i64
    let this = (jI this)
    (InputAutomationNewBundleRunnable__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationNewBundleRunnable__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationNewBundleRunnable__init_1 i64 i64 -> i64
fn InputAutomationNewBundleRunnable__init_1 (this p_inputAutomationBundleActivator)
    returning i64
    let this = (jI this)
    let p_inputAutomationBundleActivator = (jI p_inputAutomationBundleActivator)
    local l_inputAutomationBundleActivator : i64 = p_inputAutomationBundleActivator
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (InputAutomationNewBundleRunnable__initFields this)
    (InputAutomationNewBundleRunnable__uset_inputAutomationBundleActivator this (deref l_inputAutomationBundleActivator))
    (InputAutomationNewBundleRunnable__uset_fileBasicArrayList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationNewBundleRunnable__new_1 i64 -> i64
fn InputAutomationNewBundleRunnable__new_1 (p_inputAutomationBundleActivator)
    returning i64
    let p_inputAutomationBundleActivator = (jI p_inputAutomationBundleActivator)
    (InputAutomationNewBundleRunnable__clinit)
    local this : i64 = (jnew (deref jcid_InputAutomationNewBundleRunnable) (deref jsize_InputAutomationNewBundleRunnable))
    (InputAutomationNewBundleRunnable__init_1 (deref this) p_inputAutomationBundleActivator)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig InputAutomationNewBundleRunnable__m_setThread_1__pO__xThread i64 i64 -> i64
fn InputAutomationNewBundleRunnable__m_setThread_1__pO__xThread (this p_thread)
    returning i64
    let this = (jI this)
    let p_thread = (jI p_thread)
    local l_thread : i64 = p_thread
    return 0:i64
# jsig InputAutomationNewBundleRunnable__m_isRunning_0 i64 -> i64
fn InputAutomationNewBundleRunnable__m_isRunning_0 (this)
    returning i64
    let this = (jI this)
    return (InputAutomationNewBundleRunnable__uget_running this)
# jsig InputAutomationNewBundleRunnable__m_setRunning_1__pZ i64 i64 -> i64
fn InputAutomationNewBundleRunnable__m_setRunning_1__pZ (this p_running)
    returning i64
    let this = (jI this)
    let p_running = (jI p_running)
    local l_running : i64 = p_running
    (InputAutomationNewBundleRunnable__uset_running this (deref l_running))
    return 0:i64
# jsig InputAutomationNewBundleRunnable__m_updateModules_0 i64 -> i64
fn InputAutomationNewBundleRunnable__m_updateModules_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (InputAutomationNewBundleRunnable__uget_logUtil this) (jgetf_START (InputAutomationNewBundleRunnable__uget_commonStrings this)) this (jr_str "updateModules"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_list : i64 = (jm_findNewModules_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_bundle : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N73647 : bool = true
    loop ()
        if (not (deref jfirst_N73647))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N73647 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_bundle = (jm_install_1__hO__xURL this (jm_get_1__hI (deref l_list) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_bundle) != 0:i64)))
            (jm_start_1__hI (deref l_bundle) (InputAutomationNewBundleRunnable__sget_MODULES_START_LEVEL))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationNewBundleRunnable__m_getAllJarSymbolicNameHashMap_0 i64 -> i64
fn InputAutomationNewBundleRunnable__m_getAllJarSymbolicNameHashMap_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (InputAutomationNewBundleRunnable__uget_logUtil this) (jgetf_START (InputAutomationNewBundleRunnable__uget_commonStrings this)) this (jr_str "getAllJarSymbolicNameHashMap"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_jarFileBasicArrayList : i64 = (jm_getJarModuleFileBasicArrayList_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (InputAutomationNewBundleRunnable__uget_logUtil this) (jr_concat (jr_str "Jar Module Files: ") (jr_strOf (deref l_jarFileBasicArrayList))) this (jr_str "getAllJarSymbolicNameHashMap"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_jarFileBasicArrayList))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_file : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N74175 : bool = true
    loop ()
        if (not (deref jfirst_N74175))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N74175 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_file = (jm_get_1__hI (deref l_jarFileBasicArrayList) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_isDirectory_0 (deref l_file))))
            local l_fileInputStream : i64 = (FileInputStream__new_1 (deref l_file))
            if ((deref jexc) != 0:i64)
                break;
            local l_jarInputStream : i64 = (JarInputStream__new_1 (deref l_fileInputStream))
            if ((deref jexc) != 0:i64)
                break;
            local l_manifest : i64 = (jm_getManifest_0 (deref l_jarInputStream))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_manifest) == 0:i64)))
                _;
            else
                local l_symbolicName : i64 = (jm_getValue_1__hS (jm_getMainAttributes_0 (deref l_manifest)) (Constants__sget_BUNDLE_SYMBOLICNAME))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((deref l_symbolicName) != 0:i64)))
                    (jm_put_2__hSO__xString_URL (deref l_hashMap) (deref l_symbolicName) (URL__new_1 (jr_concat (InputAutomationNewBundleRunnable__sget_FILE) (jm_getAbsolutePath_0 (deref l_file)))))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)
# jsig InputAutomationNewBundleRunnable__m_getJarModuleFileBasicArrayList_0 i64 -> i64
fn InputAutomationNewBundleRunnable__m_getJarModuleFileBasicArrayList_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (InputAutomationNewBundleRunnable__uget_logUtil this) (jgetf_START (InputAutomationNewBundleRunnable__uget_commonStrings this)) this (jr_str "getJarModuleFileBasicArrayList"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_baseJarPath : i64 = (System__s_getProperty_1__hS (InputAutomationNewBundleRunnable__uget_JAR_DIR_PROP this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_startsWith_1__hS (deref l_baseJarPath) (InputAutomationNewBundleRunnable__sget_FILE)))
        l_baseJarPath = (jm_substring_1__hI (deref l_baseJarPath) (jm_length_0 (InputAutomationNewBundleRunnable__sget_FILE)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_jarFileFilter : i64 = (BasicFileFilterUtil__s_getInstance_1__hS (jr_str ".jar"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_path : i64 = (jr_concat (deref l_baseJarPath) (InputAutomationNewBundleRunnable__sget_INPUT_AUTMATION_MODULE_BUNDLE_JAR_PATH))
    (jm_putF_3__hSOS (InputAutomationNewBundleRunnable__uget_logUtil this) (jr_concat (jr_str "Path: ") (deref l_path)) this (jr_str "getJarModuleFileBasicArrayList"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_file : i64 = (File__new_1 (deref l_path))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (InputAutomationNewBundleRunnable__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_str "File: ") (jm_getAbsolutePath_0 (deref l_file))) (jr_str " isDirectory: ")) (jr_strOfBool (jm_isDirectory_0 (deref l_file)))) this (jr_str "getJarModuleFileBasicArrayList"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_search_2__hOU (SubDirectory__s_getInstance_0) (deref l_jarFileFilter) (FileWrapperUtil__s_wrapFile_1__hO__xFile (deref l_file)))
# jsig InputAutomationNewBundleRunnable__m_getInstalledJarSymbolicNameBasicArrayList_0 i64 -> i64
fn InputAutomationNewBundleRunnable__m_getInstalledJarSymbolicNameBasicArrayList_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (InputAutomationNewBundleRunnable__uget_logUtil this) (jgetf_START (InputAutomationNewBundleRunnable__uget_commonStrings this)) this (jr_str "getInstalledJarSymbolicNameBasicArrayList"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_vector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_bundleContext : i64 = (InputAutomationBundleActivator__s_getBundleContext_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_bundleArray : i64 = (jm_getBundles_0 (deref l_bundleContext))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_bundleArray) != 0:i64)))
        (jm_putF_3__hSOS (InputAutomationNewBundleRunnable__uget_logUtil this) (jr_concat (jr_str "bundleArray: ") (jr_strOfLong (jr_alen (deref l_bundleArray)))) this (jr_str "getInputAutomationModuleServices"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N75623 : bool = true
        loop ()
            if (not (deref jfirst_N75623))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N75623 = false
            if (not (jt (jb ((deref l_index) < (jr_alen (deref l_bundleArray))))))
                break;
            local l_bundle : i64 = (jr_aget (deref l_bundleArray) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            (jm_add_1__hS (deref l_vector) (jm_getSymbolicName_0 (deref l_bundle)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (deref l_vector)
# jsig InputAutomationNewBundleRunnable__m_isInstalled_1__pS i64 i64 -> i64
fn InputAutomationNewBundleRunnable__m_isInstalled_1__pS (this p_symbolicName)
    returning i64
    let this = (jI this)
    let p_symbolicName = (jI p_symbolicName)
    local l_symbolicName : i64 = p_symbolicName
    (jm_putF_3__hSOS (InputAutomationNewBundleRunnable__uget_logUtil this) (jr_concat (jgetf_START (CommonLabels__s_getInstance_0)) (deref l_symbolicName)) this (jr_str "isInstalled"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_list : i64 = (jm_getInstalledJarSymbolicNameBasicArrayList_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_list))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_nextSymbolicName : i64 = 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N76035 : bool = true
    loop ()
        if (not (deref jfirst_N76035))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N76035 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_nextSymbolicName = (jm_get_1__hI (deref l_list) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_compareTo_1__hS (deref l_nextSymbolicName) (deref l_symbolicName)) == 0:i64)))
            return 1:i64
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig InputAutomationNewBundleRunnable__m_findNewModules_0 i64 -> i64
fn InputAutomationNewBundleRunnable__m_findNewModules_0 (this)
    returning i64
    let this = (jI this)
    (jm_putF_3__hSOS (InputAutomationNewBundleRunnable__uget_logUtil this) (jgetf_START (InputAutomationNewBundleRunnable__uget_commonStrings this)) this (jr_str "findNewModules"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_vector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashMap : i64 = (jm_getAllJarSymbolicNameHashMap_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_putF_3__hSOS (InputAutomationNewBundleRunnable__uget_logUtil this) (jr_concat (jr_str "All: ") (jr_strOf (deref l_hashMap))) this (jr_str "findNewModules"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_set : i64 = (jm_keySet_0 (deref l_hashMap))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_symbolicNameArray : i64 = (jm_toArray_0 (deref l_set))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_symbolicNameArray))
    local l_index : i64 = 0:i64
    local jfirst_N76608 : bool = true
    loop ()
        if (not (deref jfirst_N76608))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N76608 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_symbolicName : i64 = (jr_aget (deref l_symbolicNameArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_isInstalled_1__hS this (deref l_symbolicName))))
            (jm_add_1__hU (deref l_vector) (jm_get_1__hS (deref l_hashMap) (deref l_symbolicName)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_vector)
# jsig InputAutomationNewBundleRunnable__m_install_1__pO__xURL i64 i64 -> i64
fn InputAutomationNewBundleRunnable__m_install_1__pO__xURL (this p_url)
    returning i64
    let this = (jI this)
    let p_url = (jI p_url)
    local l_url : i64 = p_url
    (jm_putF_3__hSOS (InputAutomationNewBundleRunnable__uget_logUtil this) (jr_concat (jgetf_START (CommonLabels__s_getInstance_0)) (jr_strOf (deref l_url))) this (jr_str "install"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_bundleContext : i64 = (InputAutomationBundleActivator__s_getBundleContext_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_installBundle_1__hS (deref l_bundleContext) (jm_toString_0 (deref l_url)))
# jsig InputAutomationNewBundleRunnable__m_run_0 i64 -> i64
fn InputAutomationNewBundleRunnable__m_run_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        (jm_putF_3__hSOS (InputAutomationNewBundleRunnable__uget_logUtil this) (jgetf_START (InputAutomationNewBundleRunnable__uget_commonStrings this)) this (jgetf_RUN (InputAutomationNewBundleRunnable__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setRunning_1__hZ this 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_timeHelper : i64 = (TimeDelayHelper__new_1 1000:i64)
        if ((deref jexc) != 0:i64)
            break;
        loop ()
            if (jt (jm_isRunning_0 this))
                (jm_setStartTimeTNT_0 (deref l_timeHelper))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_putF_3__hSOS (InputAutomationNewBundleRunnable__uget_logUtil this) (jr_concat (jgetf_ELAPSED (CommonLabels__s_getInstance_0)) (jr_strOfLong (jm_getElapsedTNT_0 (deref l_timeHelper)))) this (jgetf_RUN (InputAutomationNewBundleRunnable__uget_commonStrings this)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_updateModules_0 this)
                if ((deref jexc) != 0:i64)
                    break;
                break;
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (InputAutomationNewBundleRunnable__uget_logUtil this) (jgetf_END (InputAutomationNewBundleRunnable__uget_commonStrings this)) this (jgetf_RUN (InputAutomationNewBundleRunnable__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (InputAutomationNewBundleRunnable__uget_logUtil this) (jgetf_EXCEPTION (InputAutomationNewBundleRunnable__uget_commonStrings this)) this (jgetf_RUN (InputAutomationNewBundleRunnable__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

