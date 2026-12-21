# Generated Code Do Not Modify
# jpackage org.allbinary.graphics.opengles
# jclass OpenGLLogUtil extends Object
# jfield OpenGLLogUtil MAX_TEXTURE LOG_ERROR IMAGE
global OpenGLLogUtil__sinit = 0:i64
global OpenGLLogUtil__sv_instance = 0:i64
# jsig OpenGLLogUtil__sget_instance -> i64
fn OpenGLLogUtil__sget_instance ()
    returning i64
    (OpenGLLogUtil__clinit)
    return (deref OpenGLLogUtil__sv_instance)
# jsig OpenGLLogUtil__sset_instance i64 -> i64
fn OpenGLLogUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (OpenGLLogUtil__clinit)
    OpenGLLogUtil__sv_instance = v
    return v
# jsig OpenGLLogUtil__clinit -> i64
fn OpenGLLogUtil__clinit ()
    returning i64
    if ((deref OpenGLLogUtil__sinit) != 0:i64)
        return 0:i64
    OpenGLLogUtil__sinit = 1:i64
    (Object__clinit)
    OpenGLLogUtil__sv_instance = (OpenGLLogUtil__new_0)
    return 0:i64
# jsig OpenGLLogUtil__initFields i64 -> i64
fn OpenGLLogUtil__initFields (this)
    returning i64
    let this = (jI this)
    (OpenGLLogUtil__uset_MAX_TEXTURE this (jr_str " Max Texture Size: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLLogUtil__uset_LOG_ERROR this (jr_str "logError"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLLogUtil__uset_IMAGE this (jr_str " Image: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLLogUtil__init_0 i64 -> i64
fn OpenGLLogUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OpenGLLogUtil__initFields this)
# jsig OpenGLLogUtil__new_0 -> i64
fn OpenGLLogUtil__new_0 ()
    returning i64
    (OpenGLLogUtil__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLLogUtil) (deref jsize_OpenGLLogUtil))
    (OpenGLLogUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLLogUtil__s_getInstance_0 -> i64
fn OpenGLLogUtil__s_getInstance_0 ()
    returning i64
    (OpenGLLogUtil__clinit)
    return (OpenGLLogUtil__sget_instance)
# jsig OpenGLLogUtil__m_logError_1__pO__xGL10 i64 i64 -> i64
fn OpenGLLogUtil__m_logError_1__pO__xGL10 (this p_gl)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    local l_gl : i64 = p_gl
    local l_error : i64 = (jm_glGetError_0 (deref l_gl))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_error) != (GL10__sget_GL_NO_ERROR))))
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_GL_ERROR_LABEL (OpenGLStrings__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendint_1__hI (deref l_stringBuffer) (deref l_error))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_error) == 1281:i64)))
            (jm_append_1__hS (deref l_stringBuffer) (OpenGLLogUtil__uget_MAX_TEXTURE this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_maxTextureSize : i64 = (jr_newArray 1:i64)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_glGetIntegerv_3__hIAI__xint_intA_int (deref l_gl) (GL10__sget_GL_MAX_TEXTURE_SIZE) (deref l_maxTextureSize) 0:i64)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_appendint_1__hI (deref l_stringBuffer) (jr_aget (deref l_maxTextureSize) 0:i64))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        if (jt (jb ((deref l_error) == 1280:i64)))
            (PreLogUtil__s_put_3__hSOS (jm_toString_0 (deref l_stringBuffer)) this (jgetf_SET (OpenGLStrings__s_getInstance_0)))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (ForcedLogUtil__s_log_2__hSO (jm_toString_0 (deref l_stringBuffer)) this)
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig OpenGLLogUtil__m_logError_2__pOO__xGL10_Image i64 i64 i64 -> i64
fn OpenGLLogUtil__m_logError_2__pOO__xGL10_Image (this p_gl p_image)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_image = (jI p_image)
    local l_gl : i64 = p_gl
    local l_image : i64 = p_image
    local l_error : i64 = (jm_glGetError_0 (deref l_gl))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_error) != (GL10__sget_GL_NO_ERROR))))
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jgetf_GL_ERROR_LABEL (OpenGLStrings__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_appendint_1__hI (deref l_stringBuffer) (deref l_error))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((deref l_error) == 1281:i64)))
            (jm_append_1__hS (deref l_stringBuffer) (OpenGLLogUtil__uget_MAX_TEXTURE this))
            if ((deref jexc) != 0:i64)
                return 0:i64
            local l_maxTextureSize : i64 = (jr_newArray 1:i64)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_glGetIntegerv_3__hIAI__xint_intA_int (deref l_gl) (GL10__sget_GL_MAX_TEXTURE_SIZE) (deref l_maxTextureSize) 0:i64)
            if ((deref jexc) != 0:i64)
                return 0:i64
            (jm_appendint_1__hI (deref l_stringBuffer) (jr_aget (deref l_maxTextureSize) 0:i64))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jm_append_1__hS (deref l_stringBuffer) (OpenGLLogUtil__uget_IMAGE this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_append_1__hS (deref l_stringBuffer) (jm_toString_0 (deref l_image)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (PreLogUtil__s_put_3__hSOS (jm_toString_0 (deref l_stringBuffer)) this (OpenGLLogUtil__uget_LOG_ERROR this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64

