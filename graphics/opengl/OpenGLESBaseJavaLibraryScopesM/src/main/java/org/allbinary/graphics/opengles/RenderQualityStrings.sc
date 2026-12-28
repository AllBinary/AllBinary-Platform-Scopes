# Generated Code Do Not Modify
# jpackage org.allbinary.graphics.opengles
# jclass RenderQualityStrings extends Object
# jfield RenderQualityStrings JOGL DETAIL CAMERA_BACK CAR_GLOW SAMPLER LIGHT_POSITION LIGHT_COLOR CAMERA_POSITION DIMENSION_SEPARATOR BEGIN_METHOD LINKED_PROGRAM SHADER_LABEL CREATE_METHOD LINK_FAILURE ES3_REQUIRED LEGACY_CACHED AUTOMATIC_METHOD
global RenderQualityStrings__sinit = 0:i64
global RenderQualityStrings__sv_INSTANCE = 0:i64
# jsig RenderQualityStrings__sget_INSTANCE -> i64
fn RenderQualityStrings__sget_INSTANCE ()
    returning i64
    (RenderQualityStrings__clinit)
    return (deref RenderQualityStrings__sv_INSTANCE)
# jsig RenderQualityStrings__sset_INSTANCE i64 -> i64
fn RenderQualityStrings__sset_INSTANCE (v)
    returning i64
    let v = (jI v)
    (RenderQualityStrings__clinit)
    RenderQualityStrings__sv_INSTANCE = v
    return v
# jsig RenderQualityStrings__clinit -> i64
fn RenderQualityStrings__clinit ()
    returning i64
    if ((deref RenderQualityStrings__sinit) != 0:i64)
        return 0:i64
    RenderQualityStrings__sinit = 1:i64
    (Object__clinit)
    RenderQualityStrings__sv_INSTANCE = (RenderQualityStrings__new_0)
    return 0:i64
# jsig RenderQualityStrings__initFields i64 -> i64
fn RenderQualityStrings__initFields (this)
    returning i64
    let this = (jI this)
    (RenderQualityStrings__uset_JOGL this (jr_str "JOGL"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RenderQualityStrings__uset_DETAIL this (jr_str "detail"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RenderQualityStrings__uset_CAMERA_BACK this (jr_str "cameraBack"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RenderQualityStrings__uset_CAR_GLOW this (jr_str "carGlow"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RenderQualityStrings__uset_SAMPLER this (jr_str "myTexture"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RenderQualityStrings__uset_LIGHT_POSITION this (jr_str "lightPos"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RenderQualityStrings__uset_LIGHT_COLOR this (jr_str "lightColor"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RenderQualityStrings__uset_CAMERA_POSITION this (jr_str "cameraPos"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RenderQualityStrings__uset_DIMENSION_SEPARATOR this (jr_str "x"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RenderQualityStrings__uset_BEGIN_METHOD this (jr_str "begin"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RenderQualityStrings__uset_LINKED_PROGRAM this (jr_str " linked=true program="))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RenderQualityStrings__uset_SHADER_LABEL this (jr_str " shader="))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RenderQualityStrings__uset_CREATE_METHOD this (jr_str "create"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RenderQualityStrings__uset_LINK_FAILURE this (jr_str "Failed to link "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RenderQualityStrings__uset_ES3_REQUIRED this (jr_str "Expected an ES 3 context, got major version "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RenderQualityStrings__uset_LEGACY_CACHED this (jr_str " quality=Legacy cached=true"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RenderQualityStrings__uset_AUTOMATIC_METHOD this (jr_str "automatic"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig RenderQualityStrings__init_0 i64 -> i64
fn RenderQualityStrings__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (RenderQualityStrings__initFields this)
    return 0:i64
# jsig RenderQualityStrings__new_0 -> i64
fn RenderQualityStrings__new_0 ()
    returning i64
    (RenderQualityStrings__clinit)
    local this : i64 = (jnew (deref jcid_RenderQualityStrings) (deref jsize_RenderQualityStrings))
    (RenderQualityStrings__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig RenderQualityStrings__s_getInstance_0 -> i64
fn RenderQualityStrings__s_getInstance_0 ()
    returning i64
    (RenderQualityStrings__clinit)
    return (RenderQualityStrings__sget_INSTANCE)

