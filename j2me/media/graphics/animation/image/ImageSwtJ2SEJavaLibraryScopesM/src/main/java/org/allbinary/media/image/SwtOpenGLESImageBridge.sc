# Generated Code Do Not Modify
# jpackage org.allbinary.media.image
# jclass SwtOpenGLESImageBridge extends Object
global SwtOpenGLESImageBridge__sinit = 0:i64
# jsig SwtOpenGLESImageBridge__clinit -> i64
fn SwtOpenGLESImageBridge__clinit ()
    returning i64
    if ((deref SwtOpenGLESImageBridge__sinit) != 0:i64)
        return 0:i64
    SwtOpenGLESImageBridge__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig SwtOpenGLESImageBridge__initFields i64 -> i64
fn SwtOpenGLESImageBridge__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig SwtOpenGLESImageBridge__init_0 i64 -> i64
fn SwtOpenGLESImageBridge__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SwtOpenGLESImageBridge__initFields this)
    return 0:i64
# jsig SwtOpenGLESImageBridge__new_0 -> i64
fn SwtOpenGLESImageBridge__new_0 ()
    returning i64
    (SwtOpenGLESImageBridge__clinit)
    local this : i64 = (jnew (deref jcid_SwtOpenGLESImageBridge) (deref jsize_SwtOpenGLESImageBridge))
    (SwtOpenGLESImageBridge__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SwtOpenGLESImageBridge__s_addImage_2__pOO i64 i64 -> i64
fn SwtOpenGLESImageBridge__s_addImage_2__pOO (p_util p_image)
    returning i64
    let p_util = (jI p_util)
    let p_image = (jI p_image)
    (SwtOpenGLESImageBridge__clinit)
    local l_util : i64 = p_util
    local l_image : i64 = p_image
    return (jm_addImage_1__hO__xImage (deref l_util) (deref l_image))
# jsig SwtOpenGLESImageBridge__s_isCustomScaling_2__pOO i64 i64 -> i64
fn SwtOpenGLESImageBridge__s_isCustomScaling_2__pOO (p_util p_image)
    returning i64
    let p_util = (jI p_util)
    let p_image = (jI p_image)
    (SwtOpenGLESImageBridge__clinit)
    local l_util : i64 = p_util
    local l_image : i64 = p_image
    return (jm_isCustomScaling_1__hO__xImage (deref l_util) (deref l_image))
# jsig SwtOpenGLESImageBridge__s_getOpenGLESImage_1__pO i64 -> i64
fn SwtOpenGLESImageBridge__s_getOpenGLESImage_1__pO (p_image)
    returning i64
    let p_image = (jI p_image)
    (SwtOpenGLESImageBridge__clinit)
    local l_image : i64 = p_image
    return (deref l_image)
# jsig SwtOpenGLESImageBridge__s_getBitmapImage_1__pO i64 -> i64
fn SwtOpenGLESImageBridge__s_getBitmapImage_1__pO (p_image)
    returning i64
    let p_image = (jI p_image)
    (SwtOpenGLESImageBridge__clinit)
    local l_image : i64 = p_image
    return (jm_getImage_0 (jgetf_openGLBitmap (deref l_image)))
# jsig SwtOpenGLESImageBridge__s_asImage_1__pO i64 -> i64
fn SwtOpenGLESImageBridge__s_asImage_1__pO (p_image)
    returning i64
    let p_image = (jI p_image)
    (SwtOpenGLESImageBridge__clinit)
    local l_image : i64 = p_image
    return (deref l_image)

