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
# jpackage org.allbinary.animation
# jclass SVGAsJSONSimpleLoader extends Object
# jfield SVGAsJSONSimpleLoader graphicsStrings shapeTypeFactory KEY_SVG KEY_X1 KEY_Y1 KEY_X2 KEY_Y2 KEY_CX KEY_CY KEY_R KEY_X KEY_Y ERROR_PARSE_SVG_JSON ERROR_MISSING_KEY_PREFIX ERROR_INVALID_NUMBER_PREFIX ERROR_EXPECTED_OBJECT_PREFIX EMPTY_POINTS SHAPE_SEPARATOR CIRCLE_SEGMENTS
global SVGAsJSONSimpleLoader__sinit = 0:i64
global SVGAsJSONSimpleLoader__sv_instance = 0:i64
# jsig SVGAsJSONSimpleLoader__sget_instance -> i64
fn SVGAsJSONSimpleLoader__sget_instance ()
    returning i64
    (SVGAsJSONSimpleLoader__clinit)
    return (deref SVGAsJSONSimpleLoader__sv_instance)
# jsig SVGAsJSONSimpleLoader__sset_instance i64 -> i64
fn SVGAsJSONSimpleLoader__sset_instance (v)
    returning i64
    let v = (jI v)
    (SVGAsJSONSimpleLoader__clinit)
    SVGAsJSONSimpleLoader__sv_instance = v
    return v
# jsig SVGAsJSONSimpleLoader__clinit -> i64
fn SVGAsJSONSimpleLoader__clinit ()
    returning i64
    if ((deref SVGAsJSONSimpleLoader__sinit) != 0:i64)
        return 0:i64
    SVGAsJSONSimpleLoader__sinit = 1:i64
    (Object__clinit)
    SVGAsJSONSimpleLoader__sv_instance = (SVGAsJSONSimpleLoader__new_0)
    return 0:i64
# jsig SVGAsJSONSimpleLoader__initFields i64 -> i64
fn SVGAsJSONSimpleLoader__initFields (this)
    returning i64
    let this = (jI this)
    (SVGAsJSONSimpleLoader__uset_graphicsStrings this (GraphicsStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SVGAsJSONSimpleLoader__uset_shapeTypeFactory this (ShapeTypeFactory__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SVGAsJSONSimpleLoader__uset_KEY_SVG this (jr_str "svg"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SVGAsJSONSimpleLoader__uset_KEY_X1 this (jr_str "x1"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SVGAsJSONSimpleLoader__uset_KEY_Y1 this (jr_str "y1"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SVGAsJSONSimpleLoader__uset_KEY_X2 this (jr_str "x2"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SVGAsJSONSimpleLoader__uset_KEY_Y2 this (jr_str "y2"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SVGAsJSONSimpleLoader__uset_KEY_CX this (jr_str "cx"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SVGAsJSONSimpleLoader__uset_KEY_CY this (jr_str "cy"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SVGAsJSONSimpleLoader__uset_KEY_R this (jr_str "r"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SVGAsJSONSimpleLoader__uset_KEY_X this (jgetf_X (PositionStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SVGAsJSONSimpleLoader__uset_KEY_Y this (jgetf_Y (PositionStrings__s_getInstance_0)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SVGAsJSONSimpleLoader__uset_ERROR_PARSE_SVG_JSON this (jr_str "Unable to parse SVG JSON"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SVGAsJSONSimpleLoader__uset_ERROR_MISSING_KEY_PREFIX this (jr_str "Missing key: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SVGAsJSONSimpleLoader__uset_ERROR_INVALID_NUMBER_PREFIX this (jr_str "Invalid number for key: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SVGAsJSONSimpleLoader__uset_ERROR_EXPECTED_OBJECT_PREFIX this (jr_str "Expected object for: "))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SVGAsJSONSimpleLoader__uset_EMPTY_POINTS this (PrimitiveIntUtil__s_getTwoDimensionalArrayInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SVGAsJSONSimpleLoader__uset_SHAPE_SEPARATOR this (do (let ja1 = (jr_newArray 2:i64)) (jr_aput ja1 0:i64 1000:i64) (jr_aput ja1 1:i64 1000:i64) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SVGAsJSONSimpleLoader__uset_CIRCLE_SEGMENTS this 16:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SVGAsJSONSimpleLoader__init_0 i64 -> i64
fn SVGAsJSONSimpleLoader__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (SVGAsJSONSimpleLoader__initFields this)
# jsig SVGAsJSONSimpleLoader__new_0 -> i64
fn SVGAsJSONSimpleLoader__new_0 ()
    returning i64
    (SVGAsJSONSimpleLoader__clinit)
    local this : i64 = (jnew (deref jcid_SVGAsJSONSimpleLoader) (deref jsize_SVGAsJSONSimpleLoader))
    (SVGAsJSONSimpleLoader__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SVGAsJSONSimpleLoader__s_getInstance_0 -> i64
fn SVGAsJSONSimpleLoader__s_getInstance_0 ()
    returning i64
    (SVGAsJSONSimpleLoader__clinit)
    return (SVGAsJSONSimpleLoader__sget_instance)
# jsig SVGAsJSONSimpleLoader__m_load_1__pS i64 i64 -> i64
fn SVGAsJSONSimpleLoader__m_load_1__pS (this p_svgAsJson)
    returning i64
    let this = (jI this)
    let p_svgAsJson = (jI p_svgAsJson)
    local l_svgAsJson : i64 = p_svgAsJson
    if (jt (jb ((deref l_svgAsJson) == 0:i64)))
        return (SVGAsJSONSimpleLoader__uget_EMPTY_POINTS this)
    loop ()
        local l_root : i64 = (JSONObject__new_1 (deref l_svgAsJson))
        if ((deref jexc) != 0:i64)
            break;
        local l_svgValue : i64 = (jm_opt_1__hS (deref l_root) (SVGAsJSONSimpleLoader__uget_KEY_SVG this))
        if ((deref jexc) != 0:i64)
            break;
        local l_svg : i64 = (do (if (jt (jb ((deref l_svgValue) == 0:i64))) (deref l_root)) (else (jm_asObject_2__hOS__xAny_String this (deref l_svgValue) (SVGAsJSONSimpleLoader__uget_KEY_SVG this))))
        if ((deref jexc) != 0:i64)
            break;
        local l_pointVector : i64 = (BasicArrayListD__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_objectArray : i64 = (jm_keysAsArray_0 (deref l_svg))
        if ((deref jexc) != 0:i64)
            break;
        local l_size : i64 = (jr_alen (deref l_objectArray))
        local l_index : i64 = 0:i64
        local jfirst_N71140 : bool = true
        loop ()
            if (not (deref jfirst_N71140))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N71140 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            local l_key : i64 = (jr_aget (deref l_objectArray) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            local l_value : i64 = (jm_opt_1__hS (deref l_svg) (deref l_key))
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jm_equals_1__hS (jgetf_KEY_LINE (SVGAsJSONSimpleLoader__uget_shapeTypeFactory this)) (deref l_key)))
                (jm_addShapes_3__hOOU this (deref l_pointVector) (deref l_value) (jgetf_LINE (SVGAsJSONSimpleLoader__uget_shapeTypeFactory this)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                if (jt (jm_equals_1__hS (SVGAsJSONSimpleLoader__uget_shapeTypeFactory this) (deref l_key)))
                    (jm_addShapes_3__hOOU this (deref l_pointVector) (deref l_value) (jgetf_CIRCLE (SVGAsJSONSimpleLoader__uget_shapeTypeFactory this)))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    if (jt (jb ((jt (jm_equals_1__hS (jgetf_KEY_RECT (SVGAsJSONSimpleLoader__uget_shapeTypeFactory this)) (deref l_key))) or (jt (jm_equals_1__hS (jgetf_KEY_RECTANGLE (SVGAsJSONSimpleLoader__uget_shapeTypeFactory this)) (deref l_key))))))
                        (jm_addShapes_3__hOOU this (deref l_pointVector) (deref l_value) (jgetf_RECTANGLE (SVGAsJSONSimpleLoader__uget_shapeTypeFactory this)))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    _;
                _;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        return (jm_toPoints_1__hO__xBasicArrayList this (deref l_pointVector))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_JSONException)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jthrow (IllegalArgumentException__new_2 (SVGAsJSONSimpleLoader__uget_ERROR_PARSE_SVG_JSON this) (deref l_e)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SVGAsJSONSimpleLoader__m_addShapes_3__pOOO__xBasicArrayList_Any_ShapeType i64 i64 i64 i64 -> i64
fn SVGAsJSONSimpleLoader__m_addShapes_3__pOOO__xBasicArrayList_Any_ShapeType (this p_pointVector p_value p_shapeType)
    returning i64
    let this = (jI this)
    let p_pointVector = (jI p_pointVector)
    let p_value = (jI p_value)
    let p_shapeType = (jI p_shapeType)
    local l_pointVector : i64 = p_pointVector
    local l_value : i64 = p_value
    local l_shapeType : i64 = p_shapeType
    if (jt (jb (jisa (jclass (deref l_value)) (deref jcid_JSONArray))))
        local l_array : i64 = (deref l_value)
        local l_size : i64 = (jm_length_0 (deref l_array))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_index : i64 = 0:i64
        local jfirst_N72035 : bool = true
        loop ()
            if (not (deref jfirst_N72035))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N72035 = false
            if (not (jt (jb ((deref l_index) < (deref l_size)))))
                break;
            (jm_addShape_3__hOUO this (deref l_pointVector) (jm_opt_1__hI (deref l_array) (deref l_index)) (deref l_shapeType))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        (jm_addShape_3__hOOO__xBasicArrayList_Any_ShapeType this (deref l_pointVector) (deref l_value) (deref l_shapeType))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig SVGAsJSONSimpleLoader__m_addShape_3__pOOO__xBasicArrayList_Any_ShapeType i64 i64 i64 i64 -> i64
fn SVGAsJSONSimpleLoader__m_addShape_3__pOOO__xBasicArrayList_Any_ShapeType (this p_pointVector p_value p_shapeType)
    returning i64
    let this = (jI this)
    let p_pointVector = (jI p_pointVector)
    let p_value = (jI p_value)
    let p_shapeType = (jI p_shapeType)
    local l_pointVector : i64 = p_pointVector
    local l_value : i64 = p_value
    local l_shapeType : i64 = p_shapeType
    local l_shape : i64 = (jm_asObject_2__hOS__xAny_String this (deref l_value) (jm_getName_0 (deref l_shapeType)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_shapeType) == (jgetf_LINE (SVGAsJSONSimpleLoader__uget_shapeTypeFactory this)))))
        (jm_addLine_2__hOO__xBasicArrayList_JSONObject this (deref l_pointVector) (deref l_shape))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    else
        if (jt (jb ((deref l_shapeType) == (jgetf_CIRCLE (SVGAsJSONSimpleLoader__uget_shapeTypeFactory this)))))
            (jm_addCircle_2__hOO__xBasicArrayList_JSONObject this (deref l_pointVector) (deref l_shape))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        else
            (jm_addRectangle_2__hOO__xBasicArrayList_JSONObject this (deref l_pointVector) (deref l_shape))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        _;
    return 0:i64
# jsig SVGAsJSONSimpleLoader__m_addLine_2__pOO__xBasicArrayList_JSONObject i64 i64 i64 -> i64
fn SVGAsJSONSimpleLoader__m_addLine_2__pOO__xBasicArrayList_JSONObject (this p_pointVector p_line)
    returning i64
    let this = (jI this)
    let p_pointVector = (jI p_pointVector)
    let p_line = (jI p_line)
    local l_pointVector : i64 = p_pointVector
    local l_line : i64 = p_line
    (jm_addPoint_3__hOII__xBasicArrayList_int_int this (deref l_pointVector) (jm_readInt_2__hOS__xJSONObject_String this (deref l_line) (SVGAsJSONSimpleLoader__uget_KEY_X1 this)) (jm_readInt_2__hOS__xJSONObject_String this (deref l_line) (SVGAsJSONSimpleLoader__uget_KEY_Y1 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addPoint_3__hOII__xBasicArrayList_int_int this (deref l_pointVector) (jm_readInt_2__hOS__xJSONObject_String this (deref l_line) (SVGAsJSONSimpleLoader__uget_KEY_X2 this)) (jm_readInt_2__hOS__xJSONObject_String this (deref l_line) (SVGAsJSONSimpleLoader__uget_KEY_Y2 this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addSeparator_1__hO__xBasicArrayList this (deref l_pointVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SVGAsJSONSimpleLoader__m_addCircle_2__pOO__xBasicArrayList_JSONObject i64 i64 i64 -> i64
fn SVGAsJSONSimpleLoader__m_addCircle_2__pOO__xBasicArrayList_JSONObject (this p_pointVector p_circle)
    returning i64
    let this = (jI this)
    let p_pointVector = (jI p_pointVector)
    let p_circle = (jI p_circle)
    local l_pointVector : i64 = p_pointVector
    local l_circle : i64 = p_circle
    local l_cx : i64 = (jm_readInt_2__hOS__xJSONObject_String this (deref l_circle) (SVGAsJSONSimpleLoader__uget_KEY_CX this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_cy : i64 = (jm_readInt_2__hOS__xJSONObject_String this (deref l_circle) (SVGAsJSONSimpleLoader__uget_KEY_CY this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_radius : i64 = (jm_readInt_2__hOS__xJSONObject_String this (deref l_circle) (SVGAsJSONSimpleLoader__uget_KEY_R this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N73127 : bool = true
    loop ()
        if (not (deref jfirst_N73127))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N73127 = false
        if (not (jt (jb ((deref l_index) <= (SVGAsJSONSimpleLoader__uget_CIRCLE_SEGMENTS this)))))
            break;
        local l_angle : i64 = (jd ((jf (jd ((jf (jd ((jf (Math__sget_PI)) * (jf (jd 2.0:f64))))) * (jf (jl2d (deref l_index)))))) / (jf (jl2d (SVGAsJSONSimpleLoader__uget_CIRCLE_SEGMENTS this)))))
        local l_x : i64 = (ji (Math__s_round_1 (jd ((jf (jl2d (deref l_cx))) + (jf (jd ((jf (Math__s_cos_1 (deref l_angle))) * (jf (jl2d (deref l_radius))))))))))
        if ((deref jexc) != 0:i64)
            break;
        local l_y : i64 = (ji (Math__s_round_1 (jd ((jf (jl2d (deref l_cy))) + (jf (jd ((jf (Math__s_sin_1 (deref l_angle))) * (jf (jl2d (deref l_radius))))))))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_addPoint_3__hOII__xBasicArrayList_int_int this (deref l_pointVector) (deref l_x) (deref l_y))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addSeparator_1__hO__xBasicArrayList this (deref l_pointVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SVGAsJSONSimpleLoader__m_addRectangle_2__pOO__xBasicArrayList_JSONObject i64 i64 i64 -> i64
fn SVGAsJSONSimpleLoader__m_addRectangle_2__pOO__xBasicArrayList_JSONObject (this p_pointVector p_rectangle)
    returning i64
    let this = (jI this)
    let p_pointVector = (jI p_pointVector)
    let p_rectangle = (jI p_rectangle)
    local l_pointVector : i64 = p_pointVector
    local l_rectangle : i64 = p_rectangle
    local l_x : i64 = (jm_readInt_3__hOSI__xJSONObject_String_int this (deref l_rectangle) (SVGAsJSONSimpleLoader__uget_KEY_X this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_y : i64 = (jm_readInt_3__hOSI__xJSONObject_String_int this (deref l_rectangle) (SVGAsJSONSimpleLoader__uget_KEY_Y this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_width : i64 = (jm_readInt_2__hOS__xJSONObject_String this (deref l_rectangle) (jgetf_WIDTH (SVGAsJSONSimpleLoader__uget_graphicsStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_height : i64 = (jm_readInt_2__hOS__xJSONObject_String this (deref l_rectangle) (jgetf_HEIGHT (SVGAsJSONSimpleLoader__uget_graphicsStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addPoint_3__hOII__xBasicArrayList_int_int this (deref l_pointVector) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addPoint_3__hOII__xBasicArrayList_int_int this (deref l_pointVector) (ji ((deref l_x) + (deref l_width))) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addPoint_3__hOII__xBasicArrayList_int_int this (deref l_pointVector) (ji ((deref l_x) + (deref l_width))) (ji ((deref l_y) + (deref l_height))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addPoint_3__hOII__xBasicArrayList_int_int this (deref l_pointVector) (deref l_x) (ji ((deref l_y) + (deref l_height))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addPoint_3__hOII__xBasicArrayList_int_int this (deref l_pointVector) (deref l_x) (deref l_y))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addSeparator_1__hO__xBasicArrayList this (deref l_pointVector))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SVGAsJSONSimpleLoader__m_addPoint_3__pOII__xBasicArrayList_int_int i64 i64 i64 i64 -> i64
fn SVGAsJSONSimpleLoader__m_addPoint_3__pOII__xBasicArrayList_int_int (this p_pointVector p_x p_y)
    returning i64
    let this = (jI this)
    let p_pointVector = (jI p_pointVector)
    let p_x = (jI p_x)
    let p_y = (jI p_y)
    local l_pointVector : i64 = p_pointVector
    local l_x : i64 = p_x
    local l_y : i64 = p_y
    (jm_add_1__hA__xintA (deref l_pointVector) (do (let ja1 = (jr_newArray 2:i64)) (jr_aput ja1 0:i64 (deref l_x)) (jr_aput ja1 1:i64 (deref l_y)) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SVGAsJSONSimpleLoader__m_addSeparator_1__pO__xBasicArrayList i64 i64 -> i64
fn SVGAsJSONSimpleLoader__m_addSeparator_1__pO__xBasicArrayList (this p_pointVector)
    returning i64
    let this = (jI this)
    let p_pointVector = (jI p_pointVector)
    local l_pointVector : i64 = p_pointVector
    (jm_add_1__hA__xintA (deref l_pointVector) (do (let ja1 = (jr_newArray 2:i64)) (jr_aput ja1 0:i64 (jr_aget (SVGAsJSONSimpleLoader__uget_SHAPE_SEPARATOR this) 0:i64)) (jr_aput ja1 1:i64 (jr_aget (SVGAsJSONSimpleLoader__uget_SHAPE_SEPARATOR this) 1:i64)) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SVGAsJSONSimpleLoader__m_readInt_2__pOS__xJSONObject_String i64 i64 i64 -> i64
fn SVGAsJSONSimpleLoader__m_readInt_2__pOS__xJSONObject_String (this p_anyType p_key)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    let p_key = (jI p_key)
    local l_anyType : i64 = p_anyType
    local l_key : i64 = p_key
    local l_value : i64 = (jm_get_1__hS (deref l_anyType) (deref l_key))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_value) == 0:i64)))
        (jthrow (IllegalArgumentException__new_1 (jr_concat (SVGAsJSONSimpleLoader__uget_ERROR_MISSING_KEY_PREFIX this) (deref l_key))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return (jm_toInt_2__hOS__xAny_String this (deref l_value) (deref l_key))
# jsig SVGAsJSONSimpleLoader__m_readInt_3__pOSI__xJSONObject_String_int i64 i64 i64 i64 -> i64
fn SVGAsJSONSimpleLoader__m_readInt_3__pOSI__xJSONObject_String_int (this p_anyType p_key p_defaultValue)
    returning i64
    let this = (jI this)
    let p_anyType = (jI p_anyType)
    let p_key = (jI p_key)
    let p_defaultValue = (jI p_defaultValue)
    local l_anyType : i64 = p_anyType
    local l_key : i64 = p_key
    local l_defaultValue : i64 = p_defaultValue
    loop ()
        if (jt (jm_has_1__hS (deref l_anyType) (deref l_key)))
            local l_value : i64 = (jm_get_1__hS (deref l_anyType) (deref l_key))
            if ((deref jexc) != 0:i64)
                break;
            return (jm_toInt_2__hOS__xAny_String this (deref l_value) (deref l_key))
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_printStackTrace_0 (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_defaultValue)
# jsig SVGAsJSONSimpleLoader__m_toInt_2__pOS__xAny_String i64 i64 i64 -> i64
fn SVGAsJSONSimpleLoader__m_toInt_2__pOS__xAny_String (this p_value p_key)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    let p_key = (jI p_key)
    local l_value : i64 = p_value
    local l_key : i64 = p_key
    if (jt (jb (jisa (jclass (deref l_value)) (deref jcid_Number))))
        return (ji (Math__s_round_1 (jm_doubleValue_0 (deref l_value))))
    if (jt (jb (jisa (jclass (deref l_value)) (deref jcid_String))))
        return (ji (Math__s_round_1 (Double__s_parseDouble_1__hO__xString (deref l_value))))
    (jthrow (IllegalArgumentException__new_1 (jr_concat (SVGAsJSONSimpleLoader__uget_ERROR_INVALID_NUMBER_PREFIX this) (deref l_key))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SVGAsJSONSimpleLoader__m_asObject_2__pOS__xAny_String i64 i64 i64 -> i64
fn SVGAsJSONSimpleLoader__m_asObject_2__pOS__xAny_String (this p_value p_name)
    returning i64
    let this = (jI this)
    let p_value = (jI p_value)
    let p_name = (jI p_name)
    local l_value : i64 = p_value
    local l_name : i64 = p_name
    if (jt (jb (jisa (jclass (deref l_value)) (deref jcid_JSONObject))))
        return (deref l_value)
    (jthrow (IllegalArgumentException__new_1 (jr_concat (SVGAsJSONSimpleLoader__uget_ERROR_EXPECTED_OBJECT_PREFIX this) (deref l_name))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SVGAsJSONSimpleLoader__m_toPoints_1__pO__xBasicArrayList i64 i64 -> i64
fn SVGAsJSONSimpleLoader__m_toPoints_1__pO__xBasicArrayList (this p_pointVector)
    returning i64
    let this = (jI this)
    let p_pointVector = (jI p_pointVector)
    local l_pointVector : i64 = p_pointVector
    if (jt (jb ((jm_size_0 (deref l_pointVector)) == 0:i64)))
        return (SVGAsJSONSimpleLoader__uget_EMPTY_POINTS this)
    local l_points : i64 = (jr_newArray2 (jm_size_0 (deref l_pointVector)) 2:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N75757 : bool = true
    loop ()
        if (not (deref jfirst_N75757))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N75757 = false
        if (not (jt (jb ((deref l_index) < (jm_size_0 (deref l_pointVector))))))
            break;
        local l_point : i64 = (jm_get_1__hI (deref l_pointVector) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jr_aset (deref l_points) (deref l_index) (deref l_point))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_points)
# jsig SVGAsJSONSimpleLoader__s_main_1__pA i64 -> i64
fn SVGAsJSONSimpleLoader__s_main_1__pA (p_args)
    returning i64
    let p_args = (jI p_args)
    (SVGAsJSONSimpleLoader__clinit)
    local l_args : i64 = p_args
    local l_svgAsJson : i64 = (jr_concat (jr_concat (jr_concat (jr_concat (jr_concat (jr_concat (jr_concat (jr_concat (jr_concat (jr_str "{\"svg\": {\x0A") (jr_str "    \"rect\": {\x0A")) (jr_str "        \"width\": 20,\x0A")) (jr_str "        \"fill\": \"#008c00\",\x0A")) (jr_str "        \"height\": 20\x0A")) (jr_str "    },\x0A")) (jr_str "    \"xmlns\": \"http://www.w3.org/2000/svg\",\x0A")) (jr_str "    \"width\": 20,\x0A")) (jr_str "    \"height\": 20\x0A")) (jr_str "}}\x0A"))
    local l_points : i64 = (jm_load_1__hS (SVGAsJSONSimpleLoader__s_getInstance_0) (deref l_svgAsJson))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_stringBuilder : i64 = (StringMaker__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jr_alen (deref l_points))
    local l_index : i64 = 0:i64
    local jfirst_N76316 : bool = true
    loop ()
        if (not (deref jfirst_N76316))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N76316 = false
        if (not (jt (jb ((deref l_index) < (deref l_size)))))
            break;
        local l_size2 : i64 = (jr_alen (jr_aget (deref l_points) (deref l_index)))
        if ((deref jexc) != 0:i64)
            break;
        local l_index2 : i64 = 0:i64
        local jfirst_N76382 : bool = true
        loop ()
            if (not (deref jfirst_N76382))
                l_index2 = (ji ((deref l_index2) + 1:i64))
                _;
            jfirst_N76382 = false
            if (not (jt (jb ((deref l_index2) < (deref l_size2)))))
                break;
            (jm_appendint_1__hU (deref l_stringBuilder) (ji (jr_aget (jr_aget (deref l_points) (deref l_index)) (deref l_index2))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_append_1__hS (deref l_stringBuilder) (jgetf_COMMA (CommonSeps__s_getInstance_0)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jr_println (jm_toString_0 (deref l_stringBuilder)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

