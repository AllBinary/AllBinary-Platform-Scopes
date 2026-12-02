# Generated Code Do Not Modify
# jpackage org.allbinary.logic.system.os.env
# jclass RuntimeEnvironmentVariables extends Object
# jfield RuntimeEnvironmentVariables logUtil commonStrings
global RuntimeEnvironmentVariables__sinit = 0:i64
# jsig RuntimeEnvironmentVariables__clinit -> i64
fn RuntimeEnvironmentVariables__clinit ()
    returning i64
    if ((deref RuntimeEnvironmentVariables__sinit) != 0:i64)
        return 0:i64
    RuntimeEnvironmentVariables__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig RuntimeEnvironmentVariables__initFields i64 -> i64
fn RuntimeEnvironmentVariables__initFields (this)
    returning i64
    let this = (jI this)
    (RuntimeEnvironmentVariables__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RuntimeEnvironmentVariables__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RuntimeEnvironmentVariables__init_0 i64 -> i64
fn RuntimeEnvironmentVariables__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RuntimeEnvironmentVariables__initFields this)
    return 0:i64
# jsig RuntimeEnvironmentVariables__new_0 -> i64
fn RuntimeEnvironmentVariables__new_0 ()
    returning i64
    (RuntimeEnvironmentVariables__clinit)
    local this : i64 = (jnew (deref jcid_RuntimeEnvironmentVariables) (deref jsize_RuntimeEnvironmentVariables))
    (RuntimeEnvironmentVariables__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RuntimeEnvironmentVariables__m_getTest1_0 i64 -> i64
fn RuntimeEnvironmentVariables__m_getTest1_0 (this)
    returning i64
    let this = (jI this)
    return (System__s_getProperty_1__hS (jr_str "java.java.home"))
# jsig RuntimeEnvironmentVariables__m_getVariable_1__pS i64 i64 -> i64
fn RuntimeEnvironmentVariables__m_getVariable_1__pS (this p_var)
    returning i64
    let this = (jI this)
    let p_var = (jI p_var)
    local l_var : i64 = p_var
    local l_environmentVariables : i64 = (jm_get_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_getProperty_1__hS (deref l_environmentVariables) (deref l_var))
# jsig RuntimeEnvironmentVariables__m_get_0 i64 -> i64
fn RuntimeEnvironmentVariables__m_get_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_process : i64 = 0:i64
        local l_environmentVariables : i64 = (Properties__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_operatingSystemInterface : i64 = (jm_getOperatingSystemInstance_0 (OperatingSystemFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_osName : i64 = (jm_getName_0 (deref l_operatingSystemInterface))
        if ((deref jexc) != 0:i64)
            break;
        local l_linuxCommand : i64 = (jr_str "env")
        local l_windowsCommand : i64 = (jr_str "cmd.exe /c set")
        local l_solarisCommand : i64 = (deref l_linuxCommand)
        local l_operatingSystems : i64 = (OperatingSystems__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_compareTo_1__hS (deref l_osName) (jgetf_LINUX (deref l_operatingSystems))) == 0:i64)))
            l_process = (jm_exec_1__hS (Runtime__s_getRuntime_0) (deref l_linuxCommand))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            if (jt (jb ((jm_indexOf_1__hS (deref l_osName) (jgetf_WINDOWS (deref l_operatingSystems))) >= 0:i64)))
                l_process = (jm_exec_1__hS (Runtime__s_getRuntime_0) (deref l_windowsCommand))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                if (jt (jb ((jm_compareTo_1__hS (deref l_osName) (jgetf_SOLARIS (deref l_operatingSystems))) == 0:i64)))
                    l_process = (jm_exec_1__hS (Runtime__s_getRuntime_0) (deref l_solarisCommand))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    (jthrow (Exception__new_0))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            _;
        local l_processInputStreamReader : i64 = (InputStreamReader__new_1 (jm_getInputStream_0 (deref l_process)))
        if ((deref jexc) != 0:i64)
            break;
        local l_bufferedReader : i64 = (BufferedReader__new_1 (deref l_processInputStreamReader))
        if ((deref jexc) != 0:i64)
            break;
        local l_keyValuePair : i64 = 0:i64
        loop ()
            if (jt (jb ((do (l_keyValuePair = (jm_readLine_0 (deref l_bufferedReader))) (deref l_keyValuePair)) != 0:i64)))
                local l_index : i64 = (String__m_indexOfChar_1 (deref l_keyValuePair) 61:i64)
                if ((deref jexc) != 0:i64)
                    break;
                local l_key : i64 = (jm_substring_2__hII (deref l_keyValuePair) 0:i64 (deref l_index))
                if ((deref jexc) != 0:i64)
                    break;
                local l_value : i64 = (jm_substring_1__hI (deref l_keyValuePair) (ji ((deref l_index) + 1:i64)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_put_2__hSS (deref l_environmentVariables) (deref l_key) (deref l_value))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            else
                break;
        if ((deref jexc) != 0:i64)
            break;
        return (deref l_environmentVariables)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_OSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (RuntimeEnvironmentVariables__uget_logUtil this) (jgetf_EXCEPTION (RuntimeEnvironmentVariables__uget_commonStrings this)) this (jr_str "get()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RuntimeEnvironmentVariables__m_getTempDir_0 i64 -> i64
fn RuntimeEnvironmentVariables__m_getTempDir_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (System__s_getProperty_1__hS (jr_str "java.io.tmpdir"))
# jsig RuntimeEnvironmentVariables__m_getLibraryPath_0 i64 -> i64
fn RuntimeEnvironmentVariables__m_getLibraryPath_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (System__s_getProperty_1__hS (jr_str "java.library.path"))
# jsig RuntimeEnvironmentVariables__m_getClassPath_0 i64 -> i64
fn RuntimeEnvironmentVariables__m_getClassPath_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (System__s_getProperty_1__hS (jr_str "java.class.path"))
# jsig RuntimeEnvironmentVariables__m_updateLibraryPath_1__pS i64 i64 -> i64
fn RuntimeEnvironmentVariables__m_updateLibraryPath_1__pS (this p_libPath)
    returning i64
    let this = (jI this)
    let p_libPath = (jI p_libPath)
    local l_libPath : i64 = p_libPath
    loop ()
        local l_existingPath : i64 = (jm_getLibraryPath_0 this)
        if ((deref jexc) != 0:i64)
            break;
        (System__s_setProperty_2__hSS (jr_str "java.library.path") (jr_concat (jr_concat (deref l_libPath) (jr_str ":")) (deref l_existingPath)))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_OSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (RuntimeEnvironmentVariables__uget_logUtil this) (jgetf_EXCEPTION (RuntimeEnvironmentVariables__uget_commonStrings this)) this (jr_str "updateLibraryPath()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RuntimeEnvironmentVariables__m_getUserHome_0 i64 -> i64
fn RuntimeEnvironmentVariables__m_getUserHome_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (System__s_getProperty_1__hS (jr_str "user.home"))
# jsig RuntimeEnvironmentVariables__m_getUserDir_0 i64 -> i64
fn RuntimeEnvironmentVariables__m_getUserDir_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        return (System__s_getProperty_1__hS (jr_str "user.dir"))
# jsig RuntimeEnvironmentVariables__m_set_0 i64 -> i64
fn RuntimeEnvironmentVariables__m_set_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_OSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (RuntimeEnvironmentVariables__uget_logUtil this) (jgetf_EXCEPTION (RuntimeEnvironmentVariables__uget_commonStrings this)) this (jr_str "get()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RuntimeEnvironmentVariables__m_setVariable_2__pSS i64 i64 i64 -> i64
fn RuntimeEnvironmentVariables__m_setVariable_2__pSS (this p_var p_val)
    returning i64
    let this = (jI this)
    let p_var = (jI p_var)
    let p_val = (jI p_val)
    local l_var : i64 = p_var
    local l_val : i64 = p_val
    loop ()
        local l_process : i64 = 0:i64
        local l_operatingSystemInterface : i64 = (jm_getOperatingSystemInstance_0 (OperatingSystemFactory__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_operatingSystems : i64 = (OperatingSystems__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_osName : i64 = (jm_getName_0 (deref l_operatingSystemInterface))
        if ((deref jexc) != 0:i64)
            break;
        local l_windowsCommand : i64 = (jr_concat (jr_concat (jr_concat (jr_str "cmd.exe /c set") (deref l_var)) (jr_str "=")) (deref l_val))
        if (jt (jb ((jm_compareTo_1__hS (deref l_osName) (jgetf_LINUX (deref l_operatingSystems))) == 0:i64)))
            (jthrow (Exception__new_0))
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            if (jt (jb ((jm_indexOf_1__hS (deref l_osName) (jgetf_WINDOWS (deref l_operatingSystems))) >= 0:i64)))
                l_process = (jm_exec_1__hS (Runtime__s_getRuntime_0) (deref l_windowsCommand))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                if (jt (jb ((jm_compareTo_1__hS (deref l_osName) (jgetf_SOLARIS (deref l_operatingSystems))) == 0:i64)))
                    (jthrow (Exception__new_0))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    (jthrow (Exception__new_0))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_OSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (RuntimeEnvironmentVariables__uget_logUtil this) (jgetf_EXCEPTION (RuntimeEnvironmentVariables__uget_commonStrings this)) this (jr_str "setVariable()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

