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
# jpackage org.allbinary.graphics.opengles
# jclass OpenGLCapabilities extends Object
# jfield OpenGLCapabilities logUtil CUSTOM_GL_SURFACE_VIEW stringUtil initialized glVersionString glShaderVersionString shaderVersion glRenderer glVendor glExtensions possiblyAccelerated acceleratedString maxTextureSize VERSION_1_0 VERSION_1_1 VERSION_2_0 VERSION_3_0 VERSION_3_1 VERSION_3_2 VERSION_HIGHER_THAN_EXISTS VERSION_UNK GL_EXT_GPU_SHADER_100 GL_EXT_GPU_SHADER4 glVersion glInstanceVersion glExtensionDrawTexture glThreedDrawTexture glExtensionGPUShader4 glExtensionGPUShader100 vertexBufferObjectSupport
global OpenGLCapabilities__sinit = 0:i64
global OpenGLCapabilities__sv_instance = 0:i64
# jsig OpenGLCapabilities__sget_instance -> i64
fn OpenGLCapabilities__sget_instance ()
    returning i64
    (OpenGLCapabilities__clinit)
    return (deref OpenGLCapabilities__sv_instance)
# jsig OpenGLCapabilities__sset_instance i64 -> i64
fn OpenGLCapabilities__sset_instance (v)
    returning i64
    let v = (jI v)
    (OpenGLCapabilities__clinit)
    OpenGLCapabilities__sv_instance = v
    return v
# jsig OpenGLCapabilities__clinit -> i64
fn OpenGLCapabilities__clinit ()
    returning i64
    if ((deref OpenGLCapabilities__sinit) != 0:i64)
        return 0:i64
    OpenGLCapabilities__sinit = 1:i64
    (Object__clinit)
    OpenGLCapabilities__sv_instance = (OpenGLCapabilities__new_0)
    return 0:i64
# jsig OpenGLCapabilities__initFields i64 -> i64
fn OpenGLCapabilities__initFields (this)
    returning i64
    let this = (jI this)
    (OpenGLCapabilities__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLCapabilities__uset_CUSTOM_GL_SURFACE_VIEW this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLCapabilities__uset_stringUtil this (StringUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLCapabilities__uset_initialized this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLCapabilities__uset_glVersionString this (jgetf_EMPTY_STRING (OpenGLCapabilities__uget_stringUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLCapabilities__uset_glShaderVersionString this (jgetf_EMPTY_STRING (OpenGLCapabilities__uget_stringUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLCapabilities__uset_shaderVersion this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLCapabilities__uset_glRenderer this (jgetf_EMPTY_STRING (OpenGLCapabilities__uget_stringUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLCapabilities__uset_glVendor this (jgetf_EMPTY_STRING (OpenGLCapabilities__uget_stringUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLCapabilities__uset_glExtensions this (jgetf_EMPTY_STRING (OpenGLCapabilities__uget_stringUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLCapabilities__uset_acceleratedString this (jgetf_EMPTY_STRING (OpenGLCapabilities__uget_stringUtil this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLCapabilities__uset_maxTextureSize this 64:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLCapabilities__uset_VERSION_1_0 this (jr_str "1.0"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLCapabilities__uset_VERSION_1_1 this (jr_str "1.1"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLCapabilities__uset_VERSION_2_0 this (jr_str "2.0"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLCapabilities__uset_VERSION_3_0 this (jr_str "3.0"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLCapabilities__uset_VERSION_3_1 this (jr_str "3.1"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLCapabilities__uset_VERSION_3_2 this (jr_str "3.2"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLCapabilities__uset_VERSION_HIGHER_THAN_EXISTS this (jr_str "999.999"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLCapabilities__uset_VERSION_UNK this (jr_str "Unk"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLCapabilities__uset_GL_EXT_GPU_SHADER_100 this (jr_str "GL_ARB_shading_language_100"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLCapabilities__uset_GL_EXT_GPU_SHADER4 this (jr_str "GL_EXT_gpu_shader4"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLCapabilities__uset_glVersion this (OpenGLCapabilities__uget_glVersionString this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLCapabilities__uset_glInstanceVersion this (OpenGLCapabilities__uget_VERSION_UNK this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLCapabilities__s_getInstance_0 -> i64
fn OpenGLCapabilities__s_getInstance_0 ()
    returning i64
    (OpenGLCapabilities__clinit)
    return (OpenGLCapabilities__sget_instance)
# jsig OpenGLCapabilities__init_0 i64 -> i64
fn OpenGLCapabilities__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLCapabilities__initFields this)
    return 0:i64
# jsig OpenGLCapabilities__new_0 -> i64
fn OpenGLCapabilities__new_0 ()
    returning i64
    (OpenGLCapabilities__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLCapabilities) (deref jsize_OpenGLCapabilities))
    (OpenGLCapabilities__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLCapabilities__m_isInitialized_0 i64 -> i64
fn OpenGLCapabilities__m_isInitialized_0 (this)
    returning i64
    let this = (jI this)
    return (OpenGLCapabilities__uget_initialized this)
# jsig OpenGLCapabilities__m_requireInitialization_0 i64 -> i64
fn OpenGLCapabilities__m_requireInitialization_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OpenGLCapabilities__m_initCapabilities_1__pO__xGL10 i64 i64 -> i64
fn OpenGLCapabilities__m_initCapabilities_1__pO__xGL10 (this p_gl)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    local l_gl : i64 = p_gl
    local l_METHOD_NAME : i64 = (jr_str "initGLCapabilities")
    loop ()
        local l_features : i64 = (Features__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_openGLFeatureFactory : i64 = (OpenGLFeatureFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_openGLImageSpecificFactory : i64 = (OpenGLImageSpecificFactory__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        (OpenGLCapabilities__uset_glVersionString this (jm_glGetString_1__hI (deref l_gl) (GL10__sget_GL_VERSION)))
        if ((deref jexc) != 0:i64)
            break;
        local l_GL_SHADING_LANGUAGE_VERSION : i64 = 35724:i64
        (OpenGLCapabilities__uset_glShaderVersionString this (jm_glGetString_1__hI (deref l_gl) (deref l_GL_SHADING_LANGUAGE_VERSION)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((OpenGLCapabilities__uget_glShaderVersionString this) == 0:i64)))
            (OpenGLCapabilities__uset_glShaderVersionString this (jgetf_EMPTY_STRING (OpenGLCapabilities__uget_stringUtil this)))
            _;
        loop ()
            if (jt (jb ((jt (jb ((OpenGLCapabilities__uget_glShaderVersionString this) != 0:i64))) and (jt (jb ((String__m_indexOfChar_1 (OpenGLCapabilities__uget_glShaderVersionString this) 46:i64) >= 0:i64))))))
                local l_startIndex : i64 = (String__m_lastIndexOfChar_1 (OpenGLCapabilities__uget_glShaderVersionString this) 32:i64)
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((deref l_startIndex) >= 0:i64)))
                    (OpenGLCapabilities__uset_glShaderVersionString this (jm_substring_1__hI (OpenGLCapabilities__uget_glShaderVersionString this) (ji ((deref l_startIndex) + 1:i64))))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                (OpenGLCapabilities__uset_shaderVersion this (Integer__s_parseInt_1__hS (jm_replace_2__hSS (OpenGLCapabilities__uget_glShaderVersionString this) (jgetf_PERIOD (CommonSeps__s_getInstance_0)) (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            break;
        if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
            local l_e : i64 = (deref jexc)
            jexc = 0:i64
            local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                break;
            (jm_put_4__hSOSU (OpenGLCapabilities__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (deref l_METHOD_NAME) (deref l_e))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if ((deref jexc) != 0:i64)
            break;
        (OpenGLCapabilities__uset_glRenderer this (jm_glGetString_1__hI (deref l_gl) (GL10__sget_GL_RENDERER)))
        if ((deref jexc) != 0:i64)
            break;
        (OpenGLCapabilities__uset_glVendor this (jm_glGetString_1__hI (deref l_gl) (GL10__sget_GL_VENDOR)))
        if ((deref jexc) != 0:i64)
            break;
        (OpenGLCapabilities__uset_glExtensions this (jm_glGetString_1__hI (deref l_gl) (GL10__sget_GL_EXTENSIONS)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_indexOf_1__hS (OpenGLCapabilities__uget_glExtensions this) (OpenGLCapabilities__uget_GL_EXT_GPU_SHADER_100 this)) >= 0:i64)))
            (OpenGLCapabilities__uset_glExtensionGPUShader100 this 1:i64)
            _;
        else
            (OpenGLCapabilities__uset_glExtensionGPUShader100 this 0:i64)
            _;
        if (jt (jb ((jm_indexOf_1__hS (OpenGLCapabilities__uget_glExtensions this) (OpenGLCapabilities__uget_GL_EXT_GPU_SHADER4 this)) >= 0:i64)))
            (OpenGLCapabilities__uset_glExtensionGPUShader4 this 1:i64)
            _;
        else
            (OpenGLCapabilities__uset_glExtensionGPUShader4 this 0:i64)
            _;
        if (jt (jb ((OpenGLCapabilities__uget_glRenderer this) == 0:i64)))
            (OpenGLCapabilities__uset_glRenderer this (jgetf_EMPTY_STRING (OpenGLCapabilities__uget_stringUtil this)))
            _;
        if (jt (jb ((jm_indexOf_1__hS (jm_toLowerCase_0 (OpenGLCapabilities__uget_glRenderer this)) (jr_str "pixelflinger")) >= 0:i64)))
            (OpenGLCapabilities__uset_acceleratedString this (jr_concat (jr_str "Probably Not for ") (OpenGLCapabilities__uget_glRenderer this)))
            (OpenGLCapabilities__uset_possiblyAccelerated this 0:i64)
            _;
        else
            (OpenGLCapabilities__uset_acceleratedString this (jr_concat (jr_str "Probably for ") (OpenGLCapabilities__uget_glRenderer this)))
            (OpenGLCapabilities__uset_possiblyAccelerated this 1:i64)
            _;
        (OpenGLCapabilities__uset_glExtensionDrawTexture this 0:i64)
        if (jt (jb ((OpenGLCapabilities__uget_glVersionString this) == 0:i64)))
            (OpenGLCapabilities__uset_glVersionString this (jgetf_EMPTY_STRING (OpenGLCapabilities__uget_stringUtil this)))
            (OpenGLCapabilities__uset_glVersion this (OpenGLCapabilities__uget_VERSION_UNK this))
            _;
        else
            if (jt (jb ((jm_indexOf_1__hS (OpenGLCapabilities__uget_glVersionString this) (jr_str " 1.0")) >= 0:i64)))
                (OpenGLCapabilities__uset_glVersion this (OpenGLCapabilities__uget_VERSION_1_0 this))
                _;
            else
                if (jt (jb ((jm_indexOf_1__hS (OpenGLCapabilities__uget_glVersionString this) (jr_str " 1.1")) >= 0:i64)))
                    (OpenGLCapabilities__uset_glVersion this (OpenGLCapabilities__uget_VERSION_1_1 this))
                    _;
                else
                    (OpenGLCapabilities__uset_glVersion this (OpenGLCapabilities__uget_VERSION_UNK this))
                    _;
                _;
            _;
        if (jt (jb (jisa (jclass (deref l_gl)) (deref jcid_GL11))))
            (OpenGLCapabilities__uset_glInstanceVersion this (OpenGLCapabilities__uget_VERSION_1_1 this))
            _;
        else
            if (jt (jb (jisa (jclass (deref l_gl)) (deref jcid_GL10))))
                (OpenGLCapabilities__uset_glInstanceVersion this (OpenGLCapabilities__uget_VERSION_1_0 this))
                _;
            _;
        if (jt (jb ((OpenGLCapabilities__uget_glVendor this) == 0:i64)))
            (OpenGLCapabilities__uset_glVendor this (jgetf_EMPTY_STRING (OpenGLCapabilities__uget_stringUtil this)))
            _;
        if (jt (jb ((OpenGLCapabilities__uget_glExtensions this) == 0:i64)))
            (OpenGLCapabilities__uset_glExtensions this (jgetf_EMPTY_STRING (OpenGLCapabilities__uget_stringUtil this)))
            _;
        if (jt (OpenGLCapabilities__uget_possiblyAccelerated this))
            (PreLogUtil__s_put_3__hSOS (jm_toString_0 (jm_appendboolean_1__hZ (jm_append_1__hS (jm_appendboolean_1__hZ (jm_append_1__hS (StringMaker__new_0) (jr_str "VBO:?")) (jb ((OpenGLCapabilities__uget_glInstanceVersion this) == (OpenGLCapabilities__uget_VERSION_1_1 this)))) (jr_str "||")) (jm_isExtension_1__hU this (jgetf_OPENGL_VERTEX_BUFFER_OBJECT (deref l_openGLFeatureFactory))))) this (deref l_METHOD_NAME))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jt (jb ((OpenGLCapabilities__uget_glInstanceVersion this) == (OpenGLCapabilities__uget_VERSION_1_1 this)))) or (jt (jm_isExtension_1__hU this (jgetf_OPENGL_VERTEX_BUFFER_OBJECT (deref l_openGLFeatureFactory)))))))
                if (jt (AndroidUtil__s_isAndroid_0))
                    (PreLogUtil__s_put_3__hSOS (jr_str "VBO implementation was detected, but disabled by default for Android") this (deref l_METHOD_NAME))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    (PreLogUtil__s_put_3__hSOS (jr_str "VBO implementation was detected, but disabled for now") this (deref l_METHOD_NAME))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            _;
        local l_stringUtil : i64 = (StringUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jm_isDefault_1__hU (deref l_features) (jgetf_OPENGL_AUTO_SELECT (deref l_openGLFeatureFactory))))
            if (jt (OpenGLCapabilities__uget_vertexBufferObjectSupport this))
                (jm_setImageFactory_1__hO__xOpenGLESGL11VBOImageFactory (deref l_openGLImageSpecificFactory) (OpenGLESGL11VBOImageFactory__new_0))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                (jm_append_1__hS (deref l_stringBuffer) (jr_str "OpenGL is on but "))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hU (deref l_stringUtil) (jgetf_OPENGL_DRAW_TEXTURE (deref l_openGLFeatureFactory))))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_append_1__hS (deref l_stringBuffer) (jr_str " was not available"))
                if ((deref jexc) != 0:i64)
                    break;
                (PreLogUtil__s_put_3__hSOS (jm_toString_0 (deref l_stringBuffer)) this (deref l_METHOD_NAME))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_setImageFactory_1__hO__xOpenGLESGL10ImageFactory (deref l_openGLImageSpecificFactory) (OpenGLESGL10ImageFactory__new_0))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        else
            (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hU (deref l_stringUtil) (jgetf_OPENGL_AUTO_SELECT (deref l_openGLFeatureFactory))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jr_str " is not on"))
            if ((deref jexc) != 0:i64)
                break;
            (PreLogUtil__s_put_3__hSOS (jm_toString_0 (deref l_stringBuffer)) this (deref l_METHOD_NAME))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setImageFactory_1__hO__xOpenGLESGL10ImageFactory (deref l_openGLImageSpecificFactory) (OpenGLESGL10ImageFactory__new_0))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_maxTextureSizeArray : i64 = (jr_newArray 1:i64)
        if ((deref jexc) != 0:i64)
            break;
        (jm_glGetIntegerv_3__hIAI__xint_intA_int (deref l_gl) (GL10__sget_GL_MAX_TEXTURE_SIZE) (deref l_maxTextureSizeArray) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        (OpenGLCapabilities__uset_maxTextureSize this (jr_aget (deref l_maxTextureSizeArray) 0:i64))
        if ((deref jexc) != 0:i64)
            break;
        (OpenGLCapabilities__uset_initialized this 1:i64)
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_put_4__hSOSU (OpenGLCapabilities__uget_logUtil this) (jgetf_EXCEPTION (deref l_commonStrings)) this (deref l_METHOD_NAME) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLCapabilities__m_isExtension_1__pO__xOpenGLFeature i64 i64 -> i64
fn OpenGLCapabilities__m_isExtension_1__pO__xOpenGLFeature (this p_gameFeature)
    returning i64
    let this = (jI this)
    let p_gameFeature = (jI p_gameFeature)
    local l_gameFeature : i64 = p_gameFeature
    local l_index : i64 = (jm_indexOf_1__hS (OpenGLCapabilities__uget_glExtensions this) (jm_getName_0 (deref l_gameFeature)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_index) >= 0:i64)))
        return 1:i64
    else
        return 0:i64
# jsig OpenGLCapabilities__m_isGlExtensionDrawTexture_0 i64 -> i64
fn OpenGLCapabilities__m_isGlExtensionDrawTexture_0 (this)
    returning i64
    let this = (jI this)
    (jm_requireInitialization_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OpenGLCapabilities__uget_glExtensionDrawTexture this)
# jsig OpenGLCapabilities__m_isGlExtensionGPUShader100_0 i64 -> i64
fn OpenGLCapabilities__m_isGlExtensionGPUShader100_0 (this)
    returning i64
    let this = (jI this)
    return (OpenGLCapabilities__uget_glExtensionGPUShader100 this)
# jsig OpenGLCapabilities__m_isGlExtensionGPUShader4_0 i64 -> i64
fn OpenGLCapabilities__m_isGlExtensionGPUShader4_0 (this)
    returning i64
    let this = (jI this)
    (jm_requireInitialization_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OpenGLCapabilities__uget_glExtensionGPUShader4 this)
# jsig OpenGLCapabilities__m_getGlVersion_0 i64 -> i64
fn OpenGLCapabilities__m_getGlVersion_0 (this)
    returning i64
    let this = (jI this)
    (jm_requireInitialization_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OpenGLCapabilities__uget_glVersion this)
# jsig OpenGLCapabilities__m_getGlVersionString_0 i64 -> i64
fn OpenGLCapabilities__m_getGlVersionString_0 (this)
    returning i64
    let this = (jI this)
    (jm_requireInitialization_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OpenGLCapabilities__uget_glVersionString this)
# jsig OpenGLCapabilities__m_getGlShaderVersion_0 i64 -> i64
fn OpenGLCapabilities__m_getGlShaderVersion_0 (this)
    returning i64
    let this = (jI this)
    (jm_requireInitialization_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OpenGLCapabilities__uget_glShaderVersionString this)
# jsig OpenGLCapabilities__m_isGlThreedDrawTexture_0 i64 -> i64
fn OpenGLCapabilities__m_isGlThreedDrawTexture_0 (this)
    returning i64
    let this = (jI this)
    (jm_requireInitialization_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OpenGLCapabilities__uget_glThreedDrawTexture this)
# jsig OpenGLCapabilities__m_getGlRenderer_0 i64 -> i64
fn OpenGLCapabilities__m_getGlRenderer_0 (this)
    returning i64
    let this = (jI this)
    (jm_requireInitialization_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OpenGLCapabilities__uget_glRenderer this)
# jsig OpenGLCapabilities__m_isVertexBufferObjectSupport_0 i64 -> i64
fn OpenGLCapabilities__m_isVertexBufferObjectSupport_0 (this)
    returning i64
    let this = (jI this)
    (jm_requireInitialization_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OpenGLCapabilities__uget_vertexBufferObjectSupport this)
# jsig OpenGLCapabilities__m_isTextureSizeValid_1__pI i64 i64 -> i64
fn OpenGLCapabilities__m_isTextureSizeValid_1__pI (this p_widthAndHeight)
    returning i64
    let this = (jI this)
    let p_widthAndHeight = (jI p_widthAndHeight)
    local l_widthAndHeight : i64 = p_widthAndHeight
    (jm_requireInitialization_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((OpenGLCapabilities__uget_maxTextureSize this) >= (deref l_widthAndHeight))))
        return 1:i64
    return 0:i64
# jsig OpenGLCapabilities__m_toString_0 i64 -> i64
fn OpenGLCapabilities__m_toString_0 (this)
    returning i64
    let this = (jI this)
    local l_commonSeps : i64 = (CommonSeps__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuffer : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str "GL_VERSION: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (OpenGLCapabilities__uget_glVersionString this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " GL_SHADING_LANGUAGE_VERSION: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (OpenGLCapabilities__uget_glShaderVersionString this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " GL_RENDERER: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (OpenGLCapabilities__uget_glRenderer this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " GL_VENDOR: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (OpenGLCapabilities__uget_glVendor this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Is Accelerated: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (OpenGLCapabilities__uget_acceleratedString this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " VBO Support: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendboolean_1__hZ (deref l_stringBuffer) (jm_isVertexBufferObjectSupport_0 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " Max Texture Size: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_appendint_1__hI (deref l_stringBuffer) (OpenGLCapabilities__uget_maxTextureSize this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (deref l_commonSeps)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_append_1__hS (deref l_stringBuffer) (jr_str " GL_EXTENSIONS: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    loop ()
        local l_tokenizer : i64 = (Tokenizer__new_1 (jgetf_SPACE (deref l_commonSeps)))
        if ((deref jexc) != 0:i64)
            break;
        local l_list : i64 = (jm_getTokensFromString_2__hSO__xString_BasicArrayListD (deref l_tokenizer) (OpenGLCapabilities__uget_glExtensions this) (BasicArrayListD__new_0))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jm_size_0 (deref l_list))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N80327 : bool = true
        loop ()
            if (not (deref jfirst_N80327))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N80327 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jgetf_NEW_LINE (deref l_commonSeps)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuffer) (jm_toString_1__hU (OpenGLCapabilities__uget_stringUtil this) (jr_aget (jgetf_objectArray (deref l_list)) (deref l_index))))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        local l_commonStrings : i64 = (CommonStrings__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (PreLogUtil__s_putOE_4__hSOSU (jgetf_EXCEPTION (deref l_commonStrings)) this (jgetf_TOSTRING (deref l_commonStrings)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jm_toString_0 (deref l_stringBuffer))

