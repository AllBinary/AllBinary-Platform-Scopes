# Generated Code Do Not Modify
# jpackage org.allbinary.animation
# jclass PolygonRasterizer extends Object
global PolygonRasterizer__sinit = 0:i64
global PolygonRasterizer__sv_instance = 0:i64
# jsig PolygonRasterizer__sget_instance -> i64
fn PolygonRasterizer__sget_instance ()
    returning i64
    (PolygonRasterizer__clinit)
    return (deref PolygonRasterizer__sv_instance)
# jsig PolygonRasterizer__sset_instance i64 -> i64
fn PolygonRasterizer__sset_instance (v)
    returning i64
    let v = (jI v)
    (PolygonRasterizer__clinit)
    PolygonRasterizer__sv_instance = v
    return v
# jsig PolygonRasterizer__clinit -> i64
fn PolygonRasterizer__clinit ()
    returning i64
    if ((deref PolygonRasterizer__sinit) != 0:i64)
        return 0:i64
    PolygonRasterizer__sinit = 1:i64
    (Object__clinit)
    PolygonRasterizer__sv_instance = (PolygonRasterizer__new_0)
    return 0:i64
# jsig PolygonRasterizer__initFields i64 -> i64
fn PolygonRasterizer__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PolygonRasterizer__init_0 i64 -> i64
fn PolygonRasterizer__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PolygonRasterizer__initFields this)
# jsig PolygonRasterizer__new_0 -> i64
fn PolygonRasterizer__new_0 ()
    returning i64
    (PolygonRasterizer__clinit)
    local this : i64 = (jnew (deref jcid_PolygonRasterizer) (deref jsize_PolygonRasterizer))
    (PolygonRasterizer__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PolygonRasterizer__s_getInstance_0 -> i64
fn PolygonRasterizer__s_getInstance_0 ()
    returning i64
    (PolygonRasterizer__clinit)
    return (PolygonRasterizer__sget_instance)
# jsig PolygonRasterizer__m_getPixelBuffer_6__pSAAAII__xString_intA_intA_intA_int_int i64 i64 i64 i64 i64 i64 i64 -> i64
fn PolygonRasterizer__m_getPixelBuffer_6__pSAAAII__xString_intA_intA_intA_int_int (this p_svgPath p_pathX p_pathY p_pixelBuffer p_width p_height)
    returning i64
    let this = (jI this)
    let p_svgPath = (jI p_svgPath)
    let p_pathX = (jI p_pathX)
    let p_pathY = (jI p_pathY)
    let p_pixelBuffer = (jI p_pixelBuffer)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    local l_svgPath : i64 = p_svgPath
    local l_pathX : i64 = p_pathX
    local l_pathY : i64 = p_pathY
    local l_pixelBuffer : i64 = p_pixelBuffer
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_pointCount : i64 = (PathParser__s_parsePath_4__hSAAI__xString_intA_intA_int (deref l_svgPath) (deref l_pathX) (deref l_pathY) (jr_alen (deref l_pathX)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i : i64 = 0:i64
    local jfirst_N66157 : bool = true
    loop ()
        if (not (deref jfirst_N66157))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N66157 = false
        if (not (jt (jb ((deref l_i) < (jr_alen (deref l_pixelBuffer))))))
            break;
        (jr_aset (deref l_pixelBuffer) (deref l_i) (ji 4294967295:i64))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_fillPolygon_7__hAAIAIII__xintA_intA_int_intA_int_int_int (PolygonRasterizer__s_getInstance_0) (deref l_pathX) (deref l_pathY) (deref l_pointCount) (deref l_pixelBuffer) (deref l_width) (deref l_height) (ji 4294902015:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_pixelBuffer)
# jsig PolygonRasterizer__m_fillPolygon_7__pAAIAIII__xintA_intA_int_intA_int_int_int i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn PolygonRasterizer__m_fillPolygon_7__pAAIAIII__xintA_intA_int_intA_int_int_int (this p_polyX p_polyY p_numPoints p_buffer p_width p_height p_colorRGB)
    returning i64
    let this = (jI this)
    let p_polyX = (jI p_polyX)
    let p_polyY = (jI p_polyY)
    let p_numPoints = (jI p_numPoints)
    let p_buffer = (jI p_buffer)
    let p_width = (jI p_width)
    let p_height = (jI p_height)
    let p_colorRGB = (jI p_colorRGB)
    local l_polyX : i64 = p_polyX
    local l_polyY : i64 = p_polyY
    local l_numPoints : i64 = p_numPoints
    local l_buffer : i64 = p_buffer
    local l_width : i64 = p_width
    local l_height : i64 = p_height
    local l_colorRGB : i64 = p_colorRGB
    if (jt (jb ((deref l_numPoints) < 3:i64)))
        return 0:i64
    local l_fixedPoint : i64 = (FixedPoint__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_x : i64 = (jr_newArray (deref l_numPoints))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_y : i64 = (jr_newArray (deref l_numPoints))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_minY : i64 = (deref l_height)
    local l_maxY : i64 = 0:i64
    local l_i : i64 = 0:i64
    local jfirst_N66767 : bool = true
    loop ()
        if (not (deref jfirst_N66767))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N66767 = false
        if (not (jt (jb ((deref l_i) < (deref l_numPoints)))))
            break;
        (jr_aset (deref l_x) (deref l_i) (jm_toInt_1__hI (deref l_fixedPoint) (jr_aget (deref l_polyX) (deref l_i))))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_y) (deref l_i) (jm_toInt_1__hI (deref l_fixedPoint) (jr_aget (deref l_polyY) (deref l_i))))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jr_aget (deref l_y) (deref l_i)) < (deref l_minY))))
            l_minY = (jr_aget (deref l_y) (deref l_i))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jr_aget (deref l_y) (deref l_i)) > (deref l_maxY))))
            l_maxY = (jr_aget (deref l_y) (deref l_i))
            if ((deref jexc) != 0:i64)
                break;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_minY) < 0:i64)))
        l_minY = 0:i64
        _;
    if (jt (jb ((deref l_maxY) >= (deref l_height))))
        l_maxY = (ji ((deref l_height) - 1:i64))
        _;
    local l_scanlineX : i64 = (jr_newArray (deref l_numPoints))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_scanY : i64 = (deref l_minY)
    local jfirst_N67285 : bool = true
    loop ()
        if (not (deref jfirst_N67285))
            l_scanY = (ji ((deref l_scanY) + 1:i64))
            _;
        jfirst_N67285 = false
        if (not (jt (jb ((deref l_scanY) <= (deref l_maxY)))))
            break;
        local l_intersectCount : i64 = 0:i64
        local l_i : i64 = 0:i64
        local jfirst_N67320 : bool = true
        loop ()
            if (not (deref jfirst_N67320))
                l_i = (ji ((deref l_i) + 1:i64))
                _;
            jfirst_N67320 = false
            if (not (jt (jb ((deref l_i) < (deref l_numPoints)))))
                break;
            local l_next : i64 = (jirem (ji ((deref l_i) + 1:i64)) (deref l_numPoints))
            local l_x1 : i64 = (jr_aget (deref l_x) (deref l_i))
            local l_y1 : i64 = (jr_aget (deref l_y) (deref l_i))
            if ((deref jexc) != 0:i64)
                break;
            local l_x2 : i64 = (jr_aget (deref l_x) (deref l_next))
            local l_y2 : i64 = (jr_aget (deref l_y) (deref l_next))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jt (jb ((jt (jb ((deref l_y1) < (deref l_scanY)))) and (jt (jb ((deref l_y2) >= (deref l_scanY))))))) or (jt (jb ((jt (jb ((deref l_y2) < (deref l_scanY)))) and (jt (jb ((deref l_y1) >= (deref l_scanY))))))))))
                if (jt (jb ((deref l_y2) != (deref l_y1))))
                    local l_interX : i64 = (ji ((deref l_x1) + (jidiv (ji ((ji ((deref l_scanY) - (deref l_y1))) * (ji ((deref l_x2) - (deref l_x1))))) (ji ((deref l_y2) - (deref l_y1))))))
                    (jr_aset (deref l_scanlineX) (do (let jo1 = (deref l_intersectCount)) (l_intersectCount = (ji (jo1 + 1:i64))) jo1) (deref l_interX))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        local l_i : i64 = 0:i64
        local jfirst_N67922 : bool = true
        loop ()
            if (not (deref jfirst_N67922))
                l_i = (ji ((deref l_i) + 1:i64))
                _;
            jfirst_N67922 = false
            if (not (jt (jb ((deref l_i) < (ji ((deref l_intersectCount) - 1:i64))))))
                break;
            local l_j : i64 = (ji ((deref l_i) + 1:i64))
            local jfirst_N67930 : bool = true
            loop ()
                if (not (deref jfirst_N67930))
                    l_j = (ji ((deref l_j) + 1:i64))
                    _;
                jfirst_N67930 = false
                if (not (jt (jb ((deref l_j) < (deref l_intersectCount)))))
                    break;
                if (jt (jb ((jr_aget (deref l_scanlineX) (deref l_i)) > (jr_aget (deref l_scanlineX) (deref l_j)))))
                    local l_temp : i64 = (jr_aget (deref l_scanlineX) (deref l_i))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jr_aset (deref l_scanlineX) (deref l_i) (jr_aget (deref l_scanlineX) (deref l_j)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jr_aset (deref l_scanlineX) (deref l_j) (deref l_temp))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        local l_i : i64 = 0:i64
        local jfirst_N68281 : bool = true
        loop ()
            if (not (deref jfirst_N68281))
                l_i = (ji ((deref l_i) + 2:i64))
                _;
            jfirst_N68281 = false
            if (not (jt (jb ((deref l_i) < (deref l_intersectCount)))))
                break;
            if (jt (jb ((ji ((deref l_i) + 1:i64)) >= (deref l_intersectCount))))
                break;
            local l_startX : i64 = (jr_aget (deref l_scanlineX) (deref l_i))
            if ((deref jexc) != 0:i64)
                break;
            local l_endX : i64 = (jr_aget (deref l_scanlineX) (ji ((deref l_i) + 1:i64)))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((deref l_startX) < 0:i64)))
                l_startX = 0:i64
                _;
            if (jt (jb ((deref l_endX) >= (deref l_width))))
                l_endX = (ji ((deref l_width) - 1:i64))
                _;
            local l_rowOffset : i64 = (ji ((deref l_scanY) * (deref l_width)))
            local l_pixelX : i64 = (deref l_startX)
            local jfirst_N68566 : bool = true
            loop ()
                if (not (deref jfirst_N68566))
                    l_pixelX = (ji ((deref l_pixelX) + 1:i64))
                    _;
                jfirst_N68566 = false
                if (not (jt (jb ((deref l_pixelX) <= (deref l_endX)))))
                    break;
                (jr_aset (deref l_buffer) (ji ((deref l_rowOffset) + (deref l_pixelX))) (deref l_colorRGB))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig PolygonRasterizer__m_main_1__pA__xStringA i64 i64 -> i64
fn PolygonRasterizer__m_main_1__pA__xStringA (this p_args)
    returning i64
    let this = (jI this)
    let p_args = (jI p_args)
    local l_args : i64 = p_args
    local l_width : i64 = 100:i64
    local l_height : i64 = 100:i64
    local l_pathX : i64 = (jr_newArray 200:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_pathY : i64 = (jr_newArray 200:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_pixelBuffer : i64 = (jr_newArray (ji ((deref l_width) * (deref l_height))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_svgPath : i64 = (jr_str "M 32.139812,81.554575 14.450128,74.294372 V 50.000034 25.705697 l 17.73231,-7.268329 C 41.935209,14.439788 49.953112,11.168898 50,11.168723 c 0.04689,-1.74e-4 8.064791,3.270238 17.817562,7.267583 l 17.73231,7.267899 V 50 74.295795 l -17.73231,7.2679 c -9.752771,3.997344 -17.789855,7.264116 -17.860188,7.259492 -0.07033,-0.0046 -8.088235,-3.275499 -17.817562,-7.268612 z")
    (jm_getPixelBuffer_6__hSAAAII__xString_intA_intA_intA_int_int (PolygonRasterizer__s_getInstance_0) (deref l_svgPath) (deref l_pathX) (deref l_pathY) (deref l_pixelBuffer) (deref l_width) (deref l_height))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

