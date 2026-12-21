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
# jpackage org.allbinary.logic.visual.theme
# jclass ThemeValidation extends Object implements ThemeInterface ValidationInterface DomNodeInterface CompositeTransformInfoInterface
# jfield ThemeValidation logUtil commonStrings transformInfoInterface styleValidationInterface themeName themePreviewImageName webAppAbPath categoryAbPath fileAbPath
global ThemeValidation__sinit = 0:i64
# jsig ThemeValidation__clinit -> i64
fn ThemeValidation__clinit ()
    returning i64
    if ((deref ThemeValidation__sinit) != 0:i64)
        return 0:i64
    ThemeValidation__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig ThemeValidation__initFields i64 -> i64
fn ThemeValidation__initFields (this)
    returning i64
    let this = (jI this)
    (ThemeValidation__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThemeValidation__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ThemeValidation__init_3 i64 i64 i64 i64 -> i64
fn ThemeValidation__init_3 (this p_transformInfoInterface p_cssStyleValidation p_categoryThemePath)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_cssStyleValidation = (jI p_cssStyleValidation)
    let p_categoryThemePath = (jI p_categoryThemePath)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_cssStyleValidation : i64 = p_cssStyleValidation
    local l_categoryThemePath : i64 = p_categoryThemePath
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThemeValidation__initFields this)
    (ThemeValidation__uset_transformInfoInterface this (deref l_transformInfoInterface))
    local l_pathData : i64 = (AbPathData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_pathUtil : i64 = (PathUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThemeValidation__uset_categoryAbPath this (jm_removeNameFromPath_1__hS (deref l_pathUtil) (deref l_categoryThemePath)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThemeValidation__uset_themeName this (jm_getNameFromPath_1__hS (deref l_pathData) (deref l_categoryThemePath)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThemeValidation__uset_styleValidationInterface this (deref l_cssStyleValidation))
    (jm_init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ThemeValidation__new_3 i64 i64 i64 -> i64
fn ThemeValidation__new_3 (p_transformInfoInterface p_cssStyleValidation p_categoryThemePath)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_cssStyleValidation = (jI p_cssStyleValidation)
    let p_categoryThemePath = (jI p_categoryThemePath)
    (ThemeValidation__clinit)
    local this : i64 = (jnew (deref jcid_ThemeValidation) (deref jsize_ThemeValidation))
    (ThemeValidation__init_3 (deref this) p_transformInfoInterface p_cssStyleValidation p_categoryThemePath)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ThemeValidation__init_2 i64 i64 i64 -> i64
fn ThemeValidation__init_2 (this p_transformInfoInterface p_hashMap)
    returning i64
    let this = (jI this)
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_hashMap = (jI p_hashMap)
    local l_transformInfoInterface : i64 = p_transformInfoInterface
    local l_hashMap : i64 = p_hashMap
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThemeValidation__initFields this)
    (ThemeValidation__uset_transformInfoInterface this (deref l_transformInfoInterface))
    local l_categoryThemeAbPath : i64 = (AbPath__new_2 (jm_get_1__hS (deref l_hashMap) (jgetf_PATH (ThemeData__s_getInstance_0))) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_pathData : i64 = (AbPathData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_pathUtil : i64 = (PathUtil__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThemeValidation__uset_categoryAbPath this (jm_removeNameFromPath_1__hS (deref l_pathUtil) (jm_toString_0 (deref l_categoryThemeAbPath))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThemeValidation__uset_themeName this (jm_getNameFromPath_1__hS (deref l_pathData) (jm_toString_0 (deref l_categoryThemeAbPath))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "CategoryThemePath: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (deref l_categoryThemeAbPath)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " & CategoryPath: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (ThemeValidation__uget_categoryAbPath this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jr_str " & ThemeName: "))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (ThemeValidation__uget_themeName this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_putF_3__hSOS (ThemeValidation__uget_logUtil this) (jr_str "Http Request Constructor") this (jm_toString_0 (deref l_stringBuffer)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    (jm_init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ThemeValidation__new_2 i64 i64 -> i64
fn ThemeValidation__new_2 (p_transformInfoInterface p_hashMap)
    returning i64
    let p_transformInfoInterface = (jI p_transformInfoInterface)
    let p_hashMap = (jI p_hashMap)
    (ThemeValidation__clinit)
    local this : i64 = (jnew (deref jcid_ThemeValidation) (deref jsize_ThemeValidation))
    (ThemeValidation__init_2 (deref this) p_transformInfoInterface p_hashMap)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ThemeValidation__init_b_2 i64 i64 i64 -> i64
fn ThemeValidation__init_b_2 (this p_storeThemeCategoryInterface p_node)
    returning i64
    let this = (jI this)
    let p_storeThemeCategoryInterface = (jI p_storeThemeCategoryInterface)
    let p_node = (jI p_node)
    local l_storeThemeCategoryInterface : i64 = p_storeThemeCategoryInterface
    local l_node : i64 = p_node
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThemeValidation__initFields this)
    (ThemeValidation__uset_transformInfoInterface this (jm_getTransformInfoInterface_0 (deref l_storeThemeCategoryInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThemeValidation__uset_categoryAbPath this (jm_getPath_0 (deref l_storeThemeCategoryInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_themeNameNode : i64 = (DomSearchHelper__s_getNode_2__hSU (jgetf_NAME (ThemeData__s_getInstance_0)) (jm_getChildNodes_0 (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_valueNode : i64 = (DomSearchHelper__s_getNode_2__hSU (DomData__sget_VALUE) (jm_getChildNodes_0 (deref l_themeNameNode)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThemeValidation__uset_themeName this (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_valueNode)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_previewImageNameNode : i64 = (DomSearchHelper__s_getNode_2__hSU (jgetf_PREVIEW_IMAGE_NAME (ThemeData__s_getInstance_0)) (jm_getChildNodes_0 (deref l_node)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_previewImageNameValueNode : i64 = (DomSearchHelper__s_getNode_2__hSU (DomData__sget_VALUE) (jm_getChildNodes_0 (deref l_previewImageNameNode)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThemeValidation__uset_themePreviewImageName this (DomNodeHelper__s_getTextNodeValue_1__hO__xNode (deref l_previewImageNameValueNode)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThemeValidation__uset_webAppAbPath this (jm_getWebAppPath_0 (deref l_storeThemeCategoryInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_1__hO__xStoreThemeCategoryInterface this (deref l_storeThemeCategoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ThemeValidation__new_b_2 i64 i64 -> i64
fn ThemeValidation__new_b_2 (p_storeThemeCategoryInterface p_node)
    returning i64
    let p_storeThemeCategoryInterface = (jI p_storeThemeCategoryInterface)
    let p_node = (jI p_node)
    (ThemeValidation__clinit)
    local this : i64 = (jnew (deref jcid_ThemeValidation) (deref jsize_ThemeValidation))
    (ThemeValidation__init_b_2 (deref this) p_storeThemeCategoryInterface p_node)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ThemeValidation__m_init_0 i64 -> i64
fn ThemeValidation__m_init_0 (this)
    returning i64
    let this = (jI this)
    local l_categoryFactoryInterface : i64 = (StoreThemeCategoryFactory__new_1 (jm_getTransformInfoInterface_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_categoryLoaderInterface : i64 = (CategoryLoaderFactory__s_getInstance_1__hO__xCategoryFactoryInterface (deref l_categoryFactoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_rootStoreThemeCategoryInterface : i64 = (jm_getRootInstance_0 (deref l_categoryFactoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_init_1__hO__xStoreThemeCategoryInterface this (deref l_rootStoreThemeCategoryInterface))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ThemeValidation__m_init_1__pO__xStoreThemeCategoryInterface i64 i64 -> i64
fn ThemeValidation__m_init_1__pO__xStoreThemeCategoryInterface (this p_storeThemeCategoryInterface)
    returning i64
    let this = (jI this)
    let p_storeThemeCategoryInterface = (jI p_storeThemeCategoryInterface)
    local l_storeThemeCategoryInterface : i64 = p_storeThemeCategoryInterface
    (ThemeValidation__uset_fileAbPath this (AbPath__new_2 (jr_concat (jm_toString_0 (jm_getRootFilePath_0 (deref l_storeThemeCategoryInterface))) (jm_toString_0 (ThemeValidation__uget_categoryAbPath this))) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ThemeValidation__uset_webAppAbPath this (jm_getWebAppPath_0 (deref l_storeThemeCategoryInterface)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ThemeValidation__m_getTransformInfoInterface_0 i64 -> i64
fn ThemeValidation__m_getTransformInfoInterface_0 (this)
    returning i64
    let this = (jI this)
    return (ThemeValidation__uget_transformInfoInterface this)
# jsig ThemeValidation__m_getName_0 i64 -> i64
fn ThemeValidation__m_getName_0 (this)
    returning i64
    let this = (jI this)
    return (ThemeValidation__uget_themeName this)
# jsig ThemeValidation__m_getPreviewImageName_0 i64 -> i64
fn ThemeValidation__m_getPreviewImageName_0 (this)
    returning i64
    let this = (jI this)
    return (ThemeValidation__uget_themePreviewImageName this)
# jsig ThemeValidation__m_getPreviewImagePath_0 i64 -> i64
fn ThemeValidation__m_getPreviewImagePath_0 (this)
    returning i64
    let this = (jI this)
    return (jr_concat (jm_toString_0 (ThemeValidation__uget_webAppAbPath this)) (jm_toString_0 (ThemeValidation__uget_categoryAbPath this)))
# jsig ThemeValidation__m_getPath_0 i64 -> i64
fn ThemeValidation__m_getPath_0 (this)
    returning i64
    let this = (jI this)
    return (jm_toString_0 (ThemeValidation__uget_categoryAbPath this))
# jsig ThemeValidation__m_getCssStyleValidation_0 i64 -> i64
fn ThemeValidation__m_getCssStyleValidation_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((ThemeValidation__uget_styleValidationInterface this) == 0:i64)))
        local l_cssStyleFileAbPath : i64 = (AbPath__new_2 (jm_toString_0 (ThemeValidation__uget_fileAbPath this)) (jr_concat (jr_concat (ThemeValidation__uget_themeName this) (jgetf_EXTENSION_SEP (AbPathData__s_getInstance_0))) (jgetf_UNCRYPTED_EXTENSION (CategoryData__s_getInstance_0))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_cryptFileReader : i64 = (CryptFileReader__new_2 (jgetf_UNCRYPTED_EXTENSION (CategoryData__s_getInstance_0)) (jgetf_ENCRYPTED_EXTENSION (CategoryData__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_document : i64 = (DomDocumentHelper__s_create_1__hU (jm_get_1__hO__xAbPath (deref l_cryptFileReader) (deref l_cssStyleFileAbPath)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (ThemeValidation__uset_styleValidationInterface this (CssStyleValidation__new_1 (deref l_document)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (ThemeValidation__uget_styleValidationInterface this)
# jsig ThemeValidation__m_isValid_0 i64 -> i64
fn ThemeValidation__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_isValid : i64 = 1:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (ThemeValidation__uget_logUtil this) (jgetf_START (ThemeValidation__uget_commonStrings this)) this (jgetf_IS_VALID (ThemeValidation__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jnot (jm_isValidRequired_3__hSII (StringValidationUtil__s_getInstance_0) (jm_toString_0 (ThemeValidation__uget_categoryAbPath this)) (AbSqlData__sget_MINSTRING) (AbSqlData__sget_MAXSTRING))))
            l_isValid = 0:i64
            _;
        if (jt (jnot (jm_isValidRequired_3__hSII (StringValidationUtil__s_getInstance_0) (ThemeValidation__uget_themeName this) (AbSqlData__sget_MINSTRING) (AbSqlData__sget_MAXSTRING))))
            l_isValid = 0:i64
            _;
        if (jt (jnot (jm_booleanValue_0 (jm_isValid_0 (jm_getCssStyleValidation_0 this)))))
            l_isValid = 0:i64
            _;
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEW (LogConfigTypeFactory__s_getInstance_0))))
            (jm_putF_3__hSOS (ThemeValidation__uget_logUtil this) (jr_concat (jr_str "End: ") (jr_strOf (deref l_isValid))) this (jgetf_IS_VALID (ThemeValidation__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (deref l_isValid)
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (ThemeValidation__uget_logUtil this) (jr_str "Failed to validate form") this (jgetf_IS_VALID (ThemeValidation__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ThemeValidation__m_validationInfo_0 i64 -> i64
fn ThemeValidation__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (jm_append_1__hS (deref l_stringBuffer) (jr_str "Theme Validation Error"))
        if ((deref jexc) != 0:i64)
            break;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_VIEWERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (ThemeValidation__uget_logUtil this) (jr_str "Failed to generate validation error info") this (jr_str "validationInfo()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Error Validating Form")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ThemeValidation__m_toValidationInfoDoc_0 i64 -> i64
fn ThemeValidation__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ThemeValidation__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn ThemeValidation__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64
# jsig ThemeValidation__m_getKey_0 i64 -> i64
fn ThemeValidation__m_getKey_0 (this)
    returning i64
    let this = (jI this)
    return (jm_getName_0 this)
# jsig ThemeValidation__m_toVector_0 i64 -> i64
fn ThemeValidation__m_toVector_0 (this)
    returning i64
    let this = (jI this)
    local l_vector : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hS (deref l_vector) (jm_getName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (deref l_vector) (jm_getPath_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (deref l_vector) (jm_getPreviewImageName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO (deref l_vector) (jm_getPreviewImagePath_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_vector)
# jsig ThemeValidation__m_toHashMap_0 i64 -> i64
fn ThemeValidation__m_toHashMap_0 (this)
    returning i64
    let this = (jI this)
    local l_themeData : i64 = (ThemeData__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_hashMap : i64 = (jm_createHashMap_0 (StdUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSS (deref l_hashMap) (jgetf_NAME (deref l_themeData)) (jm_getName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSO (deref l_hashMap) (jgetf_PATH (deref l_themeData)) (jm_getPath_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSO (deref l_hashMap) (jgetf_PREVIEW_IMAGE_NAME (deref l_themeData)) (jm_getPreviewImageName_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_put_2__hSO (deref l_hashMap) (jgetf_PREVIEW_IMAGE_PATH (deref l_themeData)) (jm_getPreviewImagePath_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_hashMap)
# jsig ThemeValidation__m_toXmlNode_1__pO__xDocument i64 i64 -> i64
fn ThemeValidation__m_toXmlNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    local l_node : i64 = (ModDomHelper__s_createNameValueNodes_3__hOSO (deref l_document) (jgetf_NAME (ThemeData__s_getInstance_0)) (jm_toHashMap_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_domNodeInterface : i64 = (jm_getCssStyleValidation_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendChild_1__hU (deref l_node) (jm_toXmlNode_1__hO__xDocument (deref l_domNodeInterface) (deref l_document)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_node)

