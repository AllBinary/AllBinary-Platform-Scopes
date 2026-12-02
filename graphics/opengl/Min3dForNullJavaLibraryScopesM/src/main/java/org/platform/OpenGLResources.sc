# Generated Code Do Not Modify
# jpackage org.platform
# jclass OpenGLResources extends Object
global OpenGLResources__sinit = 0:i64
global OpenGLResources__sv_instance = 0:i64
# jsig OpenGLResources__sget_instance -> i64
fn OpenGLResources__sget_instance ()
    returning i64
    (OpenGLResources__clinit)
    return (deref OpenGLResources__sv_instance)
# jsig OpenGLResources__sset_instance i64 -> i64
fn OpenGLResources__sset_instance (v)
    returning i64
    let v = (jI v)
    (OpenGLResources__clinit)
    OpenGLResources__sv_instance = v
    return v
# jsig OpenGLResources__clinit -> i64
fn OpenGLResources__clinit ()
    returning i64
    if ((deref OpenGLResources__sinit) != 0:i64)
        return 0:i64
    OpenGLResources__sinit = 1:i64
    (Object__clinit)
    OpenGLResources__sv_instance = (OpenGLResources__new_0)
    return 0:i64
# jsig OpenGLResources__initFields i64 -> i64
fn OpenGLResources__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OpenGLResources__init_0 i64 -> i64
fn OpenGLResources__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (OpenGLResources__initFields this)
# jsig OpenGLResources__new_0 -> i64
fn OpenGLResources__new_0 ()
    returning i64
    (OpenGLResources__clinit)
    local this : i64 = (jnew (deref jcid_OpenGLResources) (deref jsize_OpenGLResources))
    (OpenGLResources__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig OpenGLResources__s_getInstance_0 -> i64
fn OpenGLResources__s_getInstance_0 ()
    returning i64
    (OpenGLResources__clinit)
    return (OpenGLResources__sget_instance)
# jsig OpenGLResources__m_init_0 i64 -> i64
fn OpenGLResources__m_init_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig OpenGLResources__m_isExcluded_1__pS i64 i64 -> i64
fn OpenGLResources__m_isExcluded_1__pS (this p_name)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    local l_name : i64 = p_name
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLResources__m_getIdentifier_3__pSSS i64 i64 i64 i64 -> i64
fn OpenGLResources__m_getIdentifier_3__pSSS (this p_name p_defType p_defPackage)
    returning i64
    let this = (jI this)
    let p_name = (jI p_name)
    let p_defType = (jI p_defType)
    let p_defPackage = (jI p_defPackage)
    local l_name : i64 = p_name
    local l_defType : i64 = p_defType
    local l_defPackage : i64 = p_defPackage
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLResources__m_openRawResource_1__pI i64 i64 -> i64
fn OpenGLResources__m_openRawResource_1__pI (this p_id)
    returning i64
    let this = (jI this)
    let p_id = (jI p_id)
    local l_id : i64 = p_id
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLResources__m_openRawResourceFromName_1__pS i64 i64 -> i64
fn OpenGLResources__m_openRawResourceFromName_1__pS (this p_resourceName)
    returning i64
    let this = (jI this)
    let p_resourceName = (jI p_resourceName)
    local l_resourceName : i64 = p_resourceName
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLResources__m_getResourceAsStream_1__pS i64 i64 -> i64
fn OpenGLResources__m_getResourceAsStream_1__pS (this p_resourceName)
    returning i64
    let this = (jI this)
    let p_resourceName = (jI p_resourceName)
    local l_resourceName : i64 = p_resourceName
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig OpenGLResources__m_getPackageName_0 i64 -> i64
fn OpenGLResources__m_getPackageName_0 (this)
    returning i64
    let this = (jI this)
    (jthrow (RuntimeException__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

