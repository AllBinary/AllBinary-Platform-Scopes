# Generated Code Do Not Modify
# jpackage org.allbinary.graphics.form.item
# jclass ABStringComponent extends Object
global ABStringComponent__sinit = 0:i64
global ABStringComponent__sv_NULL_STRING_COMPONENT = 0:i64
# jsig ABStringComponent__sget_NULL_STRING_COMPONENT -> i64
fn ABStringComponent__sget_NULL_STRING_COMPONENT ()
    returning i64
    (ABStringComponent__clinit)
    return (deref ABStringComponent__sv_NULL_STRING_COMPONENT)
# jsig ABStringComponent__sset_NULL_STRING_COMPONENT i64 -> i64
fn ABStringComponent__sset_NULL_STRING_COMPONENT (v)
    returning i64
    let v = (jI v)
    (ABStringComponent__clinit)
    ABStringComponent__sv_NULL_STRING_COMPONENT = v
    return v
# jsig ABStringComponent__clinit -> i64
fn ABStringComponent__clinit ()
    returning i64
    if ((deref ABStringComponent__sinit) != 0:i64)
        return 0:i64
    ABStringComponent__sinit = 1:i64
    (Object__clinit)
    ABStringComponent__sv_NULL_STRING_COMPONENT = (ABStringComponent__new_2 (jgetf_BLACK (BasicColorFactory__s_getInstance_0)) (jgetf_WHITE (BasicColorFactory__s_getInstance_0)))
    return 0:i64
# jsig ABStringComponent__initFields i64 -> i64
fn ABStringComponent__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ABStringComponent__m_getBackgroundBasicColor_0 i64 -> i64
fn ABStringComponent__m_getBackgroundBasicColor_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_WHITE (BasicColorFactory__s_getInstance_0))
# jsig ABStringComponent__init_2 i64 i64 i64 -> i64
fn ABStringComponent__init_2 (this p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let this = (jI this)
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    local l_backgroundBasicColor : i64 = p_backgroundBasicColor
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ABStringComponent__initFields this)
    return 0:i64
# jsig ABStringComponent__new_2 i64 i64 -> i64
fn ABStringComponent__new_2 (p_backgroundBasicColor p_foregroundBasicColor)
    returning i64
    let p_backgroundBasicColor = (jI p_backgroundBasicColor)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    (ABStringComponent__clinit)
    local this : i64 = (jnew (deref jcid_ABStringComponent) (deref jsize_ABStringComponent))
    (ABStringComponent__init_2 (deref this) p_backgroundBasicColor p_foregroundBasicColor)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ABStringComponent__m_getForegroundBasicColor_0 i64 -> i64
fn ABStringComponent__m_getForegroundBasicColor_0 (this)
    returning i64
    let this = (jI this)
    return (jgetf_WHITE (BasicColorFactory__s_getInstance_0))
# jsig ABStringComponent__m_setForegroundBasicColor_1__pO__xBasicColor i64 i64 -> i64
fn ABStringComponent__m_setForegroundBasicColor_1__pO__xBasicColor (this p_foregroundBasicColor)
    returning i64
    let this = (jI this)
    let p_foregroundBasicColor = (jI p_foregroundBasicColor)
    local l_foregroundBasicColor : i64 = p_foregroundBasicColor
    return 0:i64

