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
# jpackage org.allbinary.logic.visual.transform.info.objectConfig.generator
# jclass StoreFileGenerator extends TransformInfoObjectConfigGenerator
# jfield StoreFileGenerator logUtil commonStrings output fileAbPath file
global StoreFileGenerator__sinit = 0:i64
# jsig StoreFileGenerator__clinit -> i64
fn StoreFileGenerator__clinit ()
    returning i64
    if ((deref StoreFileGenerator__sinit) != 0:i64)
        return 0:i64
    StoreFileGenerator__sinit = 1:i64
    (TransformInfoObjectConfigGenerator__clinit)
    return 0:i64
# jsig StoreFileGenerator__initFields i64 -> i64
fn StoreFileGenerator__initFields (this)
    returning i64
    let this = (jI this)
    (StoreFileGenerator__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFileGenerator__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig StoreFileGenerator__init_1 i64 i64 -> i64
fn StoreFileGenerator__init_1 (this p_transformInfoInterface)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    (TransformInfoObjectConfigGenerator__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFileGenerator__initFields this)
    local l_httpTransformInfoInterface : i64 = (deref l_transformInfoInterface)
    local l_weblisketSession : i64 = (WeblisketSession__new_2 (jm_getPropertiesHashMap_0 (deref l_httpTransformInfoInterface)) (jm_getPageContext_0 (deref l_httpTransformInfoInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (URLGLOBALS__s_getWebappPath_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jm_getStoreName_0 (deref l_weblisketSession)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_SEPARATOR (AbPathData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_abPath : i64 = (AbPath__new_2 (jm_toString_0 (deref l_stringBuffer)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_fileName : i64 = (jm_get_1__hU (jm_getPropertiesHashMap_0 (deref l_httpTransformInfoInterface)) (jgetf_FILE (InputOutputTypeData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringValidationUtil : i64 = (StringValidationUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isEmpty_1__hS (deref l_stringValidationUtil) (deref l_fileName)))
        local l_transformInfoHttpStoreInterface : i64 = (deref l_transformInfoInterface)
        l_fileName = (jm_substring_1__hI (jm_getName_0 (deref l_transformInfoInterface)) (ji ((jm_length_0 (jm_getStoreName_0 (deref l_transformInfoHttpStoreInterface))) + 1:i64)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_outputMappingHashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_2__hSS (deref l_outputMappingHashMap) (jgetf_PREVIEW (TransformInfosData__s_getInstance_0)) (jr_str "Preview"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_2__hSS (deref l_outputMappingHashMap) (jgetf_SMALL_PREVIEW (TransformInfosData__s_getInstance_0)) (jr_str "SmallPreview"))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_2__hSS (deref l_outputMappingHashMap) (jgetf_SPACE (CommonSeps__s_getInstance_0)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_replace : i64 = (Replace__new_1 (deref l_outputMappingHashMap))
        if ((deref jexc) != 0:i64)
            return 0:i64
        l_fileName = (jm_all_1__hS (deref l_replace) (deref l_fileName))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jm_isEmpty_1__hS (deref l_stringValidationUtil) (deref l_fileName)))
        (jthrow (Exception__new_1 (jr_str "TransformInfoObjectConfigGenerator FileName Not Specified")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_tempOutput : i64 = (jm_get_1__hS (jm_getPropertiesHashMap_0 (deref l_httpTransformInfoInterface)) (jgetf_NAME (InputOutputTypeData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_isEmpty_1__hS (deref l_stringValidationUtil) (deref l_tempOutput)))
        l_tempOutput = (jgetf_DEFAULT (InputOutputTypeData__s_getInstance_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (StoreFileGenerator__uset_output this (deref l_tempOutput))
    if (jt (jm_isEmpty_1__hS (deref l_stringValidationUtil) (StoreFileGenerator__uget_output this)))
        (jthrow (Exception__new_1 (jr_str "TransformInfoObjectConfigGenerator Output=extension Not Specified")))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    l_stringBuffer = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (deref l_fileName))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_EXTENSION_SEP (AbPathData__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (StoreFileGenerator__uget_output this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    l_abPath = (AbPath__new_2 (jm_toString_0 (deref l_abPath)) (jm_toString_0 (deref l_stringBuffer)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (StoreFileGenerator__uset_fileAbPath this (deref l_abPath))
    (StoreFileGenerator__uset_file this (AbFile__s_createAbFileFromAbPath_1__hO (StoreFileGenerator__uget_fileAbPath this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (StoreFileGenerator__uget_logUtil this) (jr_concat (jr_str "File: ") (jm_toString_0 (StoreFileGenerator__uget_fileAbPath this))) this (jgetf_CONSTRUCTOR (StoreFileGenerator__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig StoreFileGenerator__new_1 i64 -> i64
fn StoreFileGenerator__new_1 (p_transformInfoInterface)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    (StoreFileGenerator__clinit)
    local this : i64 = (jnew (deref jcid_StoreFileGenerator) (deref jsize_StoreFileGenerator))
    (StoreFileGenerator__init_1 (deref this) p_transformInfoInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig StoreFileGenerator__m_process_1__pS i64 i64 -> i64
fn StoreFileGenerator__m_process_1__pS (this p_input)
    returning i64
    let this = (jI this)
    let p_input = (jI p_input)
    local l_input : i64 = p_input
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (StoreFileGenerator__uget_logUtil this) (jr_str "Processing") this (jgetf_PROCESS (StoreFileGenerator__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jnot (jm_exists_0 (StoreFileGenerator__uget_file this))))
        (jm_createNewFile_0 (StoreFileGenerator__uget_file this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jm_exists_0 (StoreFileGenerator__uget_file this)))
        local l_inputStream : i64 = (ByteArrayInputStream__new_1 (jm_getBytes_0 (deref l_input)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_write_2__hOO (FileUtil__s_getInstance_0) (deref l_inputStream) (StoreFileGenerator__uget_file this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jthrow (Exception__new_1 (jr_concat (jr_str "Could Not Create: ") (jm_toString_0 (StoreFileGenerator__uget_fileAbPath this)))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        (jm_putF_3__hSOS (StoreFileGenerator__uget_logUtil this) (jr_str "Processed") this (jgetf_PROCESS (StoreFileGenerator__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))

