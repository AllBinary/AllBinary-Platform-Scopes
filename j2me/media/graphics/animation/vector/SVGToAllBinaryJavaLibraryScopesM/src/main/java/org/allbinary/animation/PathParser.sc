# Generated Code Do Not Modify
# jpackage org.allbinary.animation
# jclass PathParser extends Object
global PathParser__sinit = 0:i64
# jsig PathParser__clinit -> i64
fn PathParser__clinit ()
    returning i64
    if ((deref PathParser__sinit) != 0:i64)
        return 0:i64
    PathParser__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig PathParser__initFields i64 -> i64
fn PathParser__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig PathParser__init_0 i64 -> i64
fn PathParser__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (PathParser__initFields this)
# jsig PathParser__new_0 -> i64
fn PathParser__new_0 ()
    returning i64
    (PathParser__clinit)
    local this : i64 = (jnew (deref jcid_PathParser) (deref jsize_PathParser))
    (PathParser__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig PathParser__s_tokenize_1__pS i64 -> i64
fn PathParser__s_tokenize_1__pS (p_d)
    returning i64
    let p_d = (jI p_d)
    (PathParser__clinit)
    local l_d : i64 = p_d
    local l_tokens : i64 = (BasicArrayListD__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_sb : i64 = (StringBuffer__new_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_i : i64 = 0:i64
    local jfirst_N67749 : bool = true
    loop ()
        if (not (deref jfirst_N67749))
            l_i = (ji ((deref l_i) + 1:i64))
            _;
        jfirst_N67749 = false
        if (not (jt (jb ((deref l_i) < (jm_length_0 (deref l_d))))))
            break;
        local l_c : i64 = (jm_charAt_1__hI (deref l_d) (deref l_i))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((deref l_c) == 32:i64))) or (jt (jb ((deref l_c) == 44:i64)))))) or (jt (jb ((deref l_c) == 9:i64)))))) or (jt (jb ((deref l_c) == 10:i64)))))) or (jt (jb ((deref l_c) == 13:i64))))))
            if (jt (jb ((jm_length_0 (deref l_sb)) > 0:i64)))
                (jm_add_1__hS (deref l_tokens) (jm_toString_0 (deref l_sb)))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_setLength_1__hI (deref l_sb) 0:i64)
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        else
            if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((jt (jb ((deref l_c) == 77:i64))) or (jt (jb ((deref l_c) == 109:i64)))))) or (jt (jb ((deref l_c) == 76:i64)))))) or (jt (jb ((deref l_c) == 108:i64)))))) or (jt (jb ((deref l_c) == 86:i64)))))) or (jt (jb ((deref l_c) == 118:i64)))))) or (jt (jb ((deref l_c) == 67:i64)))))) or (jt (jb ((deref l_c) == 99:i64)))))) or (jt (jb ((deref l_c) == 90:i64)))))) or (jt (jb ((deref l_c) == 122:i64))))))
                if (jt (jb ((jm_length_0 (deref l_sb)) > 0:i64)))
                    (jm_add_1__hS (deref l_tokens) (jm_toString_0 (deref l_sb)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_setLength_1__hI (deref l_sb) 0:i64)
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                (jm_add_1__hS (deref l_tokens) (jr_strOfChar (deref l_c)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                (jm_append_1 (deref l_sb) (jr_strOfChar (deref l_c)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jm_length_0 (deref l_sb)) > 0:i64)))
        (jm_add_1__hS (deref l_tokens) (jm_toString_0 (deref l_sb)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    local l_res : i64 = (jr_newArray (jm_size_0 (deref l_tokens)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_toArrayType_1__hA__xStringA (deref l_tokens) (deref l_res))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref l_res)
# jsig PathParser__s_parsePath_4__pSAAI i64 i64 i64 i64 -> i64
fn PathParser__s_parsePath_4__pSAAI (p_d p_outX p_outY p_maxPoints)
    returning i64
    let p_d = (jI p_d)
    let p_outX = (jI p_outX)
    let p_outY = (jI p_outY)
    let p_maxPoints = (jI p_maxPoints)
    (PathParser__clinit)
    local l_d : i64 = p_d
    local l_outX : i64 = p_outX
    local l_outY : i64 = p_outY
    local l_maxPoints : i64 = p_maxPoints
    local l_tokens : i64 = (PathParser__s_tokenize_1__hS (deref l_d))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_count : i64 = (do (let ja1 = (jr_newArray 1:i64)) (jr_aput ja1 0:i64 0:i64) ja1)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_fixedPoint : i64 = (FixedPoint__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_curX : i64 = 0:i64
    local l_curY : i64 = 0:i64
    local l_startX : i64 = 0:i64
    local l_startY : i64 = 0:i64
    local l_idx : i64 = 0:i64
    loop ()
        if (jt (jb ((deref l_idx) < (jr_alen (deref l_tokens)))))
            local l_tok : i64 = (jr_aget (deref l_tokens) (do (let jo2 = (deref l_idx)) (l_idx = (ji (jo2 + 1:i64))) jo2))
            if ((deref jexc) != 0:i64)
                break;
            local l_cmd : i64 = (jm_charAt_1__hI (deref l_tok) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            if (jt (jb ((jt (jb ((deref l_cmd) == 77:i64))) or (jt (jb ((deref l_cmd) == 109:i64))))))
                local l_x : i64 = (jm_toFixed_1__hD (deref l_fixedPoint) (Double__s_parseDouble_1__hS (jr_aget (deref l_tokens) (do (let jo3 = (deref l_idx)) (l_idx = (ji (jo3 + 1:i64))) jo3))))
                if ((deref jexc) != 0:i64)
                    break;
                local l_y : i64 = (jm_toFixed_1__hD (deref l_fixedPoint) (Double__s_parseDouble_1__hS (jr_aget (deref l_tokens) (do (let jo4 = (deref l_idx)) (l_idx = (ji (jo4 + 1:i64))) jo4))))
                if ((deref jexc) != 0:i64)
                    break;
                if (jt (jb ((deref l_cmd) == 109:i64)))
                    l_x = (ji ((deref l_x) + (deref l_curX)))
                    l_y = (ji ((deref l_y) + (deref l_curY)))
                    _;
                l_curX = (deref l_x)
                l_curY = (deref l_y)
                l_startX = (deref l_x)
                l_startY = (deref l_y)
                (jr_aset (deref l_outX) (jr_aget (deref l_count) 0:i64) (deref l_curX))
                if ((deref jexc) != 0:i64)
                    break;
                (jr_aset (deref l_outY) (jr_aget (deref l_count) 0:i64) (deref l_curY))
                if ((deref jexc) != 0:i64)
                    break;
                (jr_aset (deref l_count) 0:i64 (ji ((jr_aget (deref l_count) 0:i64) + 1:i64)))
                if ((deref jexc) != 0:i64)
                    break;
                _;
            else
                if (jt (jb ((jt (jb ((deref l_cmd) == 76:i64))) or (jt (jb ((deref l_cmd) == 108:i64))))))
                    local l_x : i64 = (jm_toFixed_1__hD (deref l_fixedPoint) (Double__s_parseDouble_1__hS (jr_aget (deref l_tokens) (do (let jo5 = (deref l_idx)) (l_idx = (ji (jo5 + 1:i64))) jo5))))
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_y : i64 = (jm_toFixed_1__hD (deref l_fixedPoint) (Double__s_parseDouble_1__hS (jr_aget (deref l_tokens) (do (let jo6 = (deref l_idx)) (l_idx = (ji (jo6 + 1:i64))) jo6))))
                    if ((deref jexc) != 0:i64)
                        break;
                    if (jt (jb ((deref l_cmd) == 108:i64)))
                        l_x = (ji ((deref l_x) + (deref l_curX)))
                        l_y = (ji ((deref l_y) + (deref l_curY)))
                        _;
                    l_curX = (deref l_x)
                    l_curY = (deref l_y)
                    (jr_aset (deref l_outX) (jr_aget (deref l_count) 0:i64) (deref l_curX))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jr_aset (deref l_outY) (jr_aget (deref l_count) 0:i64) (deref l_curY))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jr_aset (deref l_count) 0:i64 (ji ((jr_aget (deref l_count) 0:i64) + 1:i64)))
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                else
                    if (jt (jb ((jt (jb ((deref l_cmd) == 86:i64))) or (jt (jb ((deref l_cmd) == 118:i64))))))
                        local l_y : i64 = (jm_toFixed_1__hD (deref l_fixedPoint) (Double__s_parseDouble_1__hS (jr_aget (deref l_tokens) (do (let jo7 = (deref l_idx)) (l_idx = (ji (jo7 + 1:i64))) jo7))))
                        if ((deref jexc) != 0:i64)
                            break;
                        if (jt (jb ((deref l_cmd) == 118:i64)))
                            l_y = (ji ((deref l_y) + (deref l_curY)))
                            _;
                        l_curY = (deref l_y)
                        (jr_aset (deref l_outX) (jr_aget (deref l_count) 0:i64) (deref l_curX))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jr_aset (deref l_outY) (jr_aget (deref l_count) 0:i64) (deref l_curY))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jr_aset (deref l_count) 0:i64 (ji ((jr_aget (deref l_count) 0:i64) + 1:i64)))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    else
                        if (jt (jb ((jt (jb ((deref l_cmd) == 67:i64))) or (jt (jb ((deref l_cmd) == 99:i64))))))
                            local l_x1 : i64 = (jm_toFixed_1__hD (deref l_fixedPoint) (Double__s_parseDouble_1__hS (jr_aget (deref l_tokens) (do (let jo8 = (deref l_idx)) (l_idx = (ji (jo8 + 1:i64))) jo8))))
                            if ((deref jexc) != 0:i64)
                                break;
                            local l_y1 : i64 = (jm_toFixed_1__hD (deref l_fixedPoint) (Double__s_parseDouble_1__hS (jr_aget (deref l_tokens) (do (let jo9 = (deref l_idx)) (l_idx = (ji (jo9 + 1:i64))) jo9))))
                            if ((deref jexc) != 0:i64)
                                break;
                            local l_x2 : i64 = (jm_toFixed_1__hD (deref l_fixedPoint) (Double__s_parseDouble_1__hS (jr_aget (deref l_tokens) (do (let jo10 = (deref l_idx)) (l_idx = (ji (jo10 + 1:i64))) jo10))))
                            if ((deref jexc) != 0:i64)
                                break;
                            local l_y2 : i64 = (jm_toFixed_1__hD (deref l_fixedPoint) (Double__s_parseDouble_1__hS (jr_aget (deref l_tokens) (do (let jo11 = (deref l_idx)) (l_idx = (ji (jo11 + 1:i64))) jo11))))
                            if ((deref jexc) != 0:i64)
                                break;
                            local l_x3 : i64 = (jm_toFixed_1__hD (deref l_fixedPoint) (Double__s_parseDouble_1__hS (jr_aget (deref l_tokens) (do (let jo12 = (deref l_idx)) (l_idx = (ji (jo12 + 1:i64))) jo12))))
                            if ((deref jexc) != 0:i64)
                                break;
                            local l_y3 : i64 = (jm_toFixed_1__hD (deref l_fixedPoint) (Double__s_parseDouble_1__hS (jr_aget (deref l_tokens) (do (let jo13 = (deref l_idx)) (l_idx = (ji (jo13 + 1:i64))) jo13))))
                            if ((deref jexc) != 0:i64)
                                break;
                            if (jt (jb ((deref l_cmd) == 99:i64)))
                                l_x1 = (ji ((deref l_x1) + (deref l_curX)))
                                l_y1 = (ji ((deref l_y1) + (deref l_curY)))
                                l_x2 = (ji ((deref l_x2) + (deref l_curX)))
                                l_y2 = (ji ((deref l_y2) + (deref l_curY)))
                                l_x3 = (ji ((deref l_x3) + (deref l_curX)))
                                l_y3 = (ji ((deref l_y3) + (deref l_curY)))
                                _;
                            (jm_flattenCubicBezier_12__hIIIIIIIIAAAI__xint_int_int_int_int_int_int_int_intA_intA_intA_int (PGUtil__s_getInstance_0) (deref l_curX) (deref l_curY) (deref l_x1) (deref l_y1) (deref l_x2) (deref l_y2) (deref l_x3) (deref l_y3) (deref l_outX) (deref l_outY) (deref l_count) (deref l_maxPoints))
                            if ((deref jexc) != 0:i64)
                                break;
                            l_curX = (deref l_x3)
                            l_curY = (deref l_y3)
                            _;
                        else
                            if (jt (jb ((jt (jb ((deref l_cmd) == 90:i64))) or (jt (jb ((deref l_cmd) == 122:i64))))))
                                l_curX = (deref l_startX)
                                l_curY = (deref l_startY)
                                (jr_aset (deref l_outX) (jr_aget (deref l_count) 0:i64) (deref l_curX))
                                if ((deref jexc) != 0:i64)
                                    break;
                                (jr_aset (deref l_outY) (jr_aget (deref l_count) 0:i64) (deref l_curY))
                                if ((deref jexc) != 0:i64)
                                    break;
                                (jr_aset (deref l_count) 0:i64 (ji ((jr_aget (deref l_count) 0:i64) + 1:i64)))
                                if ((deref jexc) != 0:i64)
                                    break;
                                _;
                            _;
                        _;
                    _;
                _;
            loop ()
                if (jt (jb ((jt (jb ((deref l_idx) < (jr_alen (deref l_tokens))))) and (jt (jnot (PathParser__s_isCommand_1__hS (jr_aget (deref l_tokens) (deref l_idx))))))))
                    if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((deref l_cmd) == 77:i64))) or (jt (jb ((deref l_cmd) == 109:i64)))))) or (jt (jb ((deref l_cmd) == 76:i64)))))) or (jt (jb ((deref l_cmd) == 108:i64))))))
                        local l_x : i64 = (jm_toFixed_1__hD (deref l_fixedPoint) (Double__s_parseDouble_1__hS (jr_aget (deref l_tokens) (do (let jo14 = (deref l_idx)) (l_idx = (ji (jo14 + 1:i64))) jo14))))
                        if ((deref jexc) != 0:i64)
                            break;
                        local l_y : i64 = (jm_toFixed_1__hD (deref l_fixedPoint) (Double__s_parseDouble_1__hS (jr_aget (deref l_tokens) (do (let jo15 = (deref l_idx)) (l_idx = (ji (jo15 + 1:i64))) jo15))))
                        if ((deref jexc) != 0:i64)
                            break;
                        if (jt (jb ((jt (jb ((deref l_cmd) == 109:i64))) or (jt (jb ((deref l_cmd) == 108:i64))))))
                            l_x = (ji ((deref l_x) + (deref l_curX)))
                            l_y = (ji ((deref l_y) + (deref l_curY)))
                            _;
                        l_curX = (deref l_x)
                        l_curY = (deref l_y)
                        (jr_aset (deref l_outX) (jr_aget (deref l_count) 0:i64) (deref l_curX))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jr_aset (deref l_outY) (jr_aget (deref l_count) 0:i64) (deref l_curY))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jr_aset (deref l_count) 0:i64 (ji ((jr_aget (deref l_count) 0:i64) + 1:i64)))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    else
                        if (jt (jb ((jt (jb ((deref l_cmd) == 86:i64))) or (jt (jb ((deref l_cmd) == 118:i64))))))
                            local l_y : i64 = (jm_toFixed_1__hD (deref l_fixedPoint) (Double__s_parseDouble_1__hS (jr_aget (deref l_tokens) (do (let jo16 = (deref l_idx)) (l_idx = (ji (jo16 + 1:i64))) jo16))))
                            if ((deref jexc) != 0:i64)
                                break;
                            if (jt (jb ((deref l_cmd) == 118:i64)))
                                l_y = (ji ((deref l_y) + (deref l_curY)))
                                _;
                            l_curY = (deref l_y)
                            (jr_aset (deref l_outX) (jr_aget (deref l_count) 0:i64) (deref l_curX))
                            if ((deref jexc) != 0:i64)
                                break;
                            (jr_aset (deref l_outY) (jr_aget (deref l_count) 0:i64) (deref l_curY))
                            if ((deref jexc) != 0:i64)
                                break;
                            (jr_aset (deref l_count) 0:i64 (ji ((jr_aget (deref l_count) 0:i64) + 1:i64)))
                            if ((deref jexc) != 0:i64)
                                break;
                            _;
                        _;
                    repeat;
                else
                    break;
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        else
            break;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jr_aget (deref l_count) 0:i64)
# jsig PathParser__s_isCommand_1__pS i64 -> i64
fn PathParser__s_isCommand_1__pS (p_tok)
    returning i64
    let p_tok = (jI p_tok)
    (PathParser__clinit)
    local l_tok : i64 = p_tok
    local l_c : i64 = (jm_charAt_1__hI (deref l_tok) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (jb ((String__m_indexOfChar_1 (jr_str "MmLlVvCcZz") (deref l_c)) >= 0:i64))

