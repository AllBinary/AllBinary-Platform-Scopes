# Generated Code Do Not Modify
# jpackage org.allbinary.graphics.opengles
# jclass BaseRenderQualitySource extends Object implements RenderQualitySource
global BaseRenderQualitySource__sinit = 0:i64
# jsig BaseRenderQualitySource__clinit -> i64
fn BaseRenderQualitySource__clinit ()
    returning i64
    if ((deref BaseRenderQualitySource__sinit) != 0:i64)
        return 0:i64
    BaseRenderQualitySource__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig BaseRenderQualitySource__initFields i64 -> i64
fn BaseRenderQualitySource__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BaseRenderQualitySource__init_0 i64 -> i64
fn BaseRenderQualitySource__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (BaseRenderQualitySource__initFields this)
# jsig BaseRenderQualitySource__new_0 -> i64
fn BaseRenderQualitySource__new_0 ()
    returning i64
    (BaseRenderQualitySource__clinit)
    local this : i64 = (jnew (deref jcid_BaseRenderQualitySource) (deref jsize_BaseRenderQualitySource))
    (BaseRenderQualitySource__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BaseRenderQualitySource__m_scene_0 i64 -> i64
fn BaseRenderQualitySource__m_scene_0 (this)
    returning i64
    let this = (jI this)
    return (FrameQuality__sget_NONE)
# jsig BaseRenderQualitySource__m_targetMs_0 i64 -> i64
fn BaseRenderQualitySource__m_targetMs_0 (this)
    returning i64
    let this = (jI this)
    return 33:i64

