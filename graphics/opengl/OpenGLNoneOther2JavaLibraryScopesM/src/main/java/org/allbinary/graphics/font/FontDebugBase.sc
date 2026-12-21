# Generated Code Do Not Modify
# jpackage org.allbinary.graphics.font
# jclass FontDebugBase extends Object
# jfield FontDebugBase SET_FONT
global FontDebugBase__sinit = 0:i64
global FontDebugBase__sv_instanceBase = 0:i64
# jsig FontDebugBase__sget_instanceBase -> i64
fn FontDebugBase__sget_instanceBase ()
    returning i64
    (FontDebugBase__clinit)
    return (deref FontDebugBase__sv_instanceBase)
# jsig FontDebugBase__sset_instanceBase i64 -> i64
fn FontDebugBase__sset_instanceBase (v)
    returning i64
    let v = (jI v)
    (FontDebugBase__clinit)
    FontDebugBase__sv_instanceBase = v
    return v
# jsig FontDebugBase__clinit -> i64
fn FontDebugBase__clinit ()
    returning i64
    if ((deref FontDebugBase__sinit) != 0:i64)
        return 0:i64
    FontDebugBase__sinit = 1:i64
    (Object__clinit)
    FontDebugBase__sv_instanceBase = (FontDebugBase__new_0)
    return 0:i64
# jsig FontDebugBase__initFields i64 -> i64
fn FontDebugBase__initFields (this)
    returning i64
    let this = (jI this)
    (FontDebugBase__uset_SET_FONT this (jr_str "setFont"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig FontDebugBase__init_0 i64 -> i64
fn FontDebugBase__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (FontDebugBase__initFields this)
# jsig FontDebugBase__new_0 -> i64
fn FontDebugBase__new_0 ()
    returning i64
    (FontDebugBase__clinit)
    local this : i64 = (jnew (deref jcid_FontDebugBase) (deref jsize_FontDebugBase))
    (FontDebugBase__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig FontDebugBase__s_getInstance_0 -> i64
fn FontDebugBase__s_getInstance_0 ()
    returning i64
    (FontDebugBase__clinit)
    return (FontDebugBase__sget_instanceBase)
# jsig FontDebugBase__m_debugMetrics_4__pODOO__xFont_float_Any_StringMaker i64 i64 i64 i64 i64 -> i64
fn FontDebugBase__m_debugMetrics_4__pODOO__xFont_float_Any_StringMaker (this p_currentFont p_convertedTextSize p_displayMetrics p_stringBuffer)
    returning i64
    let this = (jI this)
    let p_currentFont = (jI p_currentFont)
    let p_convertedTextSize = (jI p_convertedTextSize)
    let p_displayMetrics = (jI p_displayMetrics)
    let p_stringBuffer = (jI p_stringBuffer)
    local l_currentFont : i64 = p_currentFont
    local l_convertedTextSize : i64 = p_convertedTextSize
    local l_displayMetrics : i64 = p_displayMetrics
    local l_stringBuffer : i64 = p_stringBuffer
    return 0:i64
# jsig FontDebugBase__m_debugDpi_2__pIO__xint_StringMaker i64 i64 i64 -> i64
fn FontDebugBase__m_debugDpi_2__pIO__xint_StringMaker (this p_densityDpi p_stringBuffer)
    returning i64
    let this = (jI this)
    let p_densityDpi = (jI p_densityDpi)
    let p_stringBuffer = (jI p_stringBuffer)
    local l_densityDpi : i64 = p_densityDpi
    local l_stringBuffer : i64 = p_stringBuffer
    return 0:i64
# jsig FontDebugBase__m_debugDimension_4__pODIO__xFont_float_int_StringMaker i64 i64 i64 i64 i64 -> i64
fn FontDebugBase__m_debugDimension_4__pODIO__xFont_float_int_StringMaker (this p_currentFont p_convertedTextSize p_longestDimensionTotalPixels p_stringBuffer)
    returning i64
    let this = (jI this)
    let p_currentFont = (jI p_currentFont)
    let p_convertedTextSize = (jI p_convertedTextSize)
    let p_longestDimensionTotalPixels = (jI p_longestDimensionTotalPixels)
    let p_stringBuffer = (jI p_stringBuffer)
    local l_currentFont : i64 = p_currentFont
    local l_convertedTextSize : i64 = p_convertedTextSize
    local l_longestDimensionTotalPixels : i64 = p_longestDimensionTotalPixels
    local l_stringBuffer : i64 = p_stringBuffer
    return 0:i64

