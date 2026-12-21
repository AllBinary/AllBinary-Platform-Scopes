# Generated Code Do Not Modify
# jpackage org.allbinary.graphics.opengles
# jclass OpenGLUtil extends Object
# jfield OpenGLUtil logUtil commonStrings renderStrings canvasStrings displayInfoSingleton preResourceImageUtil lockObject anyType list runnableList created surfaceCreatedAndInitialized
global OpenGLUtil__sinit = 0:i64
global OpenGLUtil__sv_instance = 0:i64
# jsig OpenGLUtil__sget_instance -> i64
fn OpenGLUtil__sget_instance ()
    returning i64
    (OpenGLUtil__clinit)
    return (deref OpenGLUtil__sv_instance)
# jsig OpenGLUtil__sset_instance i64 -> i64
fn OpenGLUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (OpenGLUtil__clinit)
    OpenGLUtil__sv_instance = v
    return v
# jsig OpenGLUtil__clinit -> i64
fn OpenGLUtil__clinit ()
    returning i64
    if ((deref OpenGLUtil__sinit) != 0:i64)
        return 0:i64
    OpenGLUtil__sinit = 1:i64
    (Object__clinit)
    OpenGLUtil__sv_instance = (OpenGLUtil__new_0)
    return 0:i64
# jsig OpenGLUtil__initFields i64 -> i64
fn OpenGLUtil__initFields (this)
    returning i64
    let this = (jI this)
    (OpenGLUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLUtil__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLUtil__uset_renderStrings this (RendererStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLUtil__uset_canvasStrings this (CanvasStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLUtil__uset_displayInfoSingleton this (DisplayInfoSingleton__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLUtil__uset_preResourceImageUtil this (PreResourceImageUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLUtil__uset_lockObject this (SynchObject__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLUtil__uset_anyType this (SynchObject__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLUtil__uset_list this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLUtil__uset_runnableList this (BasicArrayListD__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLUtil__uset_created this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (OpenGLUtil__uset_surfaceCreatedAndInitialized this 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLUtil__init_0 i64 -> i64
fn OpenGLUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OpenGLUtil__initFields this)
# jsig OpenGLUtil__new_0 -> i64
fn OpenGLUtil__new_0 ()
    returning i64
    (OpenGLUtil__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLUtil) (deref jsize_OpenGLUtil))
    (OpenGLUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLUtil__s_getInstance_0 -> i64
fn OpenGLUtil__s_getInstance_0 ()
    returning i64
    (OpenGLUtil__clinit)
    return (OpenGLUtil__sget_instance)
# jsig OpenGLUtil__m_onSurfaceCreated_1__pO__xGL10 i64 i64 -> i64
fn OpenGLUtil__m_onSurfaceCreated_1__pO__xGL10 (this p_gl)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    local l_gl : i64 = p_gl
    loop ()
        if (jt (jnot (OpenGLUtil__uget_created this)))
            (OpenGLUtil__uset_created this 1:i64)
            (PreLogUtil__s_put_3__hSOS (jr_concat (jgetf_START_LABEL (CommonLabels__s_getInstance_0)) (jm_toString_0 (OpenGLCapabilities__s_getInstance_0))) this (jgetf_ON_SURFACE_CREATED (OpenGLUtil__uget_renderStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            _;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (OpenGLUtil__uget_logUtil this) (jgetf_EXCEPTION (OpenGLUtil__uget_commonStrings this)) this (jgetf_ON_SURFACE_CREATED (OpenGLUtil__uget_renderStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLUtil__m_onSurfaceCreated_2__pOO__xGL10_LoadTextures i64 i64 i64 -> i64
fn OpenGLUtil__m_onSurfaceCreated_2__pOO__xGL10_LoadTextures (this p_gl p_loadTextures)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_loadTextures = (jI p_loadTextures)
    local l_gl : i64 = p_gl
    local l_loadTextures : i64 = p_loadTextures
    loop ()
        (jm_load_1__hO__xGL10 (deref l_loadTextures) (deref l_gl))
        if ((deref jexc) != 0:i64)
            break;
        (jm_logError_1__hO__xGL10 (OpenGLLogUtil__s_getInstance_0) (deref l_gl))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (OpenGLUtil__uget_logUtil this) (jgetf_EXCEPTION (OpenGLUtil__uget_commonStrings this)) this (jgetf_ON_SURFACE_CREATED (OpenGLUtil__uget_renderStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLUtil__m_onSurfaceChanged_2__pOO__xGL10_OpenGLESGraphics i64 i64 i64 -> i64
fn OpenGLUtil__m_onSurfaceChanged_2__pOO__xGL10_OpenGLESGraphics (this p_gl p_graphics)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    let p_graphics = (jI p_graphics)
    local l_gl : i64 = p_gl
    local l_graphics : i64 = p_graphics
    if (jt (jnot (OpenGLUtil__uget_surfaceCreatedAndInitialized this)))
        (jm_init_0 (deref l_graphics))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (OpenGLUtil__uset_surfaceCreatedAndInitialized this 1:i64)
        _;
    (jm_update_0 (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_progressCanvas : i64 = (ProgressCanvasFactory__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_update_1__hO__xOpenGLESGraphics (deref l_progressCanvas) (deref l_graphics))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_update_1__hO__xGL10 (OpenGLImageCacheFactory__s_getInstance_0) (deref l_gl))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_processRunnables_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_set_1__hO__xGL10 this (deref l_gl))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLUtil__m_addImage_1__pO__xImage i64 i64 -> i64
fn OpenGLUtil__m_addImage_1__pO__xImage (this p_image)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    local l_image : i64 = p_image
    local l_encapsulateImage : i64 = (jm_encapsulate_1__hO__xImage (OpenGLUtil__uget_preResourceImageUtil this) (deref l_image))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_encapsulateImage) != (deref l_image))))
        (jm_add_1__hO__xImage (OpenGLUtil__uget_list this) (deref l_encapsulateImage))
        if ((deref jexc) != 0:i64)
            return 0:i64
        return (deref l_encapsulateImage)
    return (deref l_image)
# jsig OpenGLUtil__m_clear_0 i64 -> i64
fn OpenGLUtil__m_clear_0 (this)
    returning i64
    let this = (jI this)
    (jm_clear_0 (OpenGLUtil__uget_list this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLUtil__m_addRunnable_1__pO__xRunnable i64 i64 -> i64
fn OpenGLUtil__m_addRunnable_1__pO__xRunnable (this p_runnable)
    returning i64
    let this = (jI this)
    let p_runnable = (jI p_runnable)
    local l_runnable : i64 = p_runnable
    if (jt (jnot (jm_contains_1__hO__xRunnable (OpenGLUtil__uget_runnableList this) (deref l_runnable))))
        (jm_add_1__hO__xRunnable (OpenGLUtil__uget_runnableList this) (deref l_runnable))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_add_1__hS (OpenGLUtil__uget_displayInfoSingleton this) (jgetf_SCALED_IMAGES (OpenGLUtil__uget_canvasStrings this)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig OpenGLUtil__m_processRunnables_0 i64 -> i64
fn OpenGLUtil__m_processRunnables_0 (this)
    returning i64
    let this = (jI this)
    local l_runnable : i64 = 0:i64
    local l_size : i64 = (jm_size_0 (OpenGLUtil__uget_runnableList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N88931 : bool = true
    loop ()
        if (not (deref jfirst_N88931))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N88931 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        l_runnable = (jm_get_1__hI (OpenGLUtil__uget_runnableList this) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_run_0 (deref l_runnable))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_clear_0 (OpenGLUtil__uget_runnableList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLUtil__m_set_1__pO__xGL10 i64 i64 -> i64
fn OpenGLUtil__m_set_1__pO__xGL10 (this p_gl)
    returning i64
    let this = (jI this)
    let p_gl = (jI p_gl)
    local l_gl : i64 = p_gl
    local l_size : i64 = (jm_size_0 (OpenGLUtil__uget_list this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_image : i64 = 0:i64
    local l_index2 : i64 = 0:i64
    local jfirst_N89230 : bool = true
    loop ()
        if (not (deref jfirst_N89230))
            l_index2 = (ji ((deref l_index2) + 1:i64))
            _;
        jfirst_N89230 = false
        if (not (jt (jb ((deref l_index2) < (deref l_size)))))
            break;
        l_image = (jm_get_1__hI (OpenGLUtil__uget_list this) (deref l_index2))
        if ((deref jexc) != 0:i64)
            break;
        (jm_set_1__hO__xGL10 (deref l_image) (deref l_gl))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

