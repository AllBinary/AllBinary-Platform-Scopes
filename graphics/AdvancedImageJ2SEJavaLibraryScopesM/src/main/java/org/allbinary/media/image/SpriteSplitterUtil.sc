#
# * 
# * AllBinary Open License Version 1 
# * Copyright (c) 2022 AllBinary 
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
# jpackage org.allbinary.media.image
# jclass SpriteSplitterUtil extends Object
# jfield SpriteSplitterUtil logUtil commonSeps commonStrings ANIMATIONS_LABELS DIRECTIONAL_ANIMATIONS HORIZONTAL_ANIMATIONS HORIZONTAL_SPRITE ROW_NAME _ROW
global SpriteSplitterUtil__sinit = 0:i64
global SpriteSplitterUtil__sv_instance = 0:i64
# jsig SpriteSplitterUtil__sget_instance -> i64
fn SpriteSplitterUtil__sget_instance ()
    returning i64
    (SpriteSplitterUtil__clinit)
    return (deref SpriteSplitterUtil__sv_instance)
# jsig SpriteSplitterUtil__sset_instance i64 -> i64
fn SpriteSplitterUtil__sset_instance (v)
    returning i64
    let v = (jI v)
    (SpriteSplitterUtil__clinit)
    SpriteSplitterUtil__sv_instance = v
    return v
# jsig SpriteSplitterUtil__clinit -> i64
fn SpriteSplitterUtil__clinit ()
    returning i64
    if ((deref SpriteSplitterUtil__sinit) != 0:i64)
        return 0:i64
    SpriteSplitterUtil__sinit = 1:i64
    (Object__clinit)
    SpriteSplitterUtil__sv_instance = (SpriteSplitterUtil__new_0)
    return 0:i64
# jsig SpriteSplitterUtil__initFields i64 -> i64
fn SpriteSplitterUtil__initFields (this)
    returning i64
    let this = (jI this)
    (SpriteSplitterUtil__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterUtil__uset_commonSeps this (CommonSeps__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterUtil__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterUtil__uset_ANIMATIONS_LABELS this (do (let ja1 = (jr_newArray 6:i64)) (jr_aput ja1 0:i64 (jr_str "Row Total:")) (jr_aput ja1 1:i64 (jr_str "Column Total:")) (jr_aput ja1 2:i64 (jr_str "Column Total:")) (jr_aput ja1 3:i64 (jr_str "Row Total:")) (jr_aput ja1 4:i64 (jr_str "Column Total:")) (jr_aput ja1 5:i64 (jr_str "Row Total:")) ja1))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterUtil__uset_DIRECTIONAL_ANIMATIONS this (jr_str "Directional DLRU"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterUtil__uset_HORIZONTAL_ANIMATIONS this (jr_str "Horizontal Animations"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterUtil__uset_HORIZONTAL_SPRITE this (jr_str "Horizontal A=R=Y F=C=X"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterUtil__uset_ROW_NAME this (do (let ja2 = (jr_newArray 4:i64)) (jr_aput ja2 0:i64 (jr_str "idle")) (jr_aput ja2 1:i64 (jr_str "walk")) (jr_aput ja2 2:i64 (jr_str "attack")) (jr_aput ja2 3:i64 (jr_str "defeat")) ja2))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (SpriteSplitterUtil__uset__ROW this (jr_str "_row"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig SpriteSplitterUtil__init_0 i64 -> i64
fn SpriteSplitterUtil__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (SpriteSplitterUtil__initFields this)
# jsig SpriteSplitterUtil__new_0 -> i64
fn SpriteSplitterUtil__new_0 ()
    returning i64
    (SpriteSplitterUtil__clinit)
    local this : i64 = (jnew (deref jcid_SpriteSplitterUtil) (deref jsize_SpriteSplitterUtil))
    (SpriteSplitterUtil__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig SpriteSplitterUtil__s_getInstance_0 -> i64
fn SpriteSplitterUtil__s_getInstance_0 ()
    returning i64
    (SpriteSplitterUtil__clinit)
    return (SpriteSplitterUtil__sget_instance)
# jsig SpriteSplitterUtil__m_process_9__pOIIIIIISO__xImageProcessorInput_int_int_int_int_int_int_String_ImageProcessedVisitor i64 i64 i64 i64 i64 i64 i64 i64 i64 i64 -> i64
fn SpriteSplitterUtil__m_process_9__pOIIIIIISO__xImageProcessorInput_int_int_int_int_int_int_String_ImageProcessedVisitor (this p_imageProcessorInput p_totalFrames p_totalAnimations p_widthReduction p_heightReduction p_increaseWidth p_increaseHeight p_spriteType p_visitor)
    returning i64
    let this = (jI this)
    let p_imageProcessorInput = (jI p_imageProcessorInput)
    let p_totalFrames = (jI p_totalFrames)
    let p_totalAnimations = (jI p_totalAnimations)
    let p_widthReduction = (jI p_widthReduction)
    let p_heightReduction = (jI p_heightReduction)
    let p_increaseWidth = (jI p_increaseWidth)
    let p_increaseHeight = (jI p_increaseHeight)
    let p_spriteType = (jI p_spriteType)
    let p_visitor = (jI p_visitor)
    local l_imageProcessorInput : i64 = p_imageProcessorInput
    local l_totalFrames : i64 = p_totalFrames
    local l_totalAnimations : i64 = p_totalAnimations
    local l_widthReduction : i64 = p_widthReduction
    local l_heightReduction : i64 = p_heightReduction
    local l_increaseWidth : i64 = p_increaseWidth
    local l_increaseHeight : i64 = p_increaseHeight
    local l_spriteType : i64 = p_spriteType
    local l_visitor : i64 = p_visitor
    local l_bufferedImage : i64 = 0:i64
    local l_generatedBufferedImageArray : i64 = 0:i64
    local l_bufferedImageArray : i64 = (jm_getBufferedImageArray_0 (deref l_imageProcessorInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_index : i64 = 0:i64
    local jfirst_N70170 : bool = true
    loop ()
        if (not (deref jfirst_N70170))
            l_index = (ji ((deref l_index) + 1:i64))
            _;
        jfirst_N70170 = false
        if (not (jt (jb ((deref l_index) < (jr_alen (deref l_bufferedImageArray))))))
            break;
        l_bufferedImage = (jr_aget (deref l_bufferedImageArray) (deref l_index))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (SpriteSplitterUtil__uget_logUtil this) (deref l_spriteType) this (jgetf_RUN (SpriteSplitterUtil__uget_commonStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((deref l_spriteType) == (SpriteSplitterUtil__uget_HORIZONTAL_SPRITE this))))
            local l_cellHeight : i64 = (jidiv (jm_getHeight_0 (deref l_bufferedImage)) (deref l_totalAnimations))
            if ((deref jexc) != 0:i64)
                break;
            local l_cellWidth : i64 = (jidiv (jm_getWidth_0 (deref l_bufferedImage)) (deref l_totalFrames))
            if ((deref jexc) != 0:i64)
                break;
            local l_columns : i64 = (deref l_totalFrames)
            local l_rows : i64 = (deref l_totalAnimations)
            l_generatedBufferedImageArray = (jr_newArray2 (deref l_rows) (deref l_columns))
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (SpriteSplitterUtil__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_str "Processing Individual Cells columns: ") (jr_strOfLong (deref l_columns))) (jr_str " rows: ")) (jr_strOfLong (deref l_rows))) this (jgetf_RUN (SpriteSplitterUtil__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (SpriteSplitterUtil__uget_logUtil this) (jr_concat (jr_concat (jr_concat (jr_str "Processing Individual Cells cellHeight: ") (jr_strOfLong (deref l_cellHeight))) (jr_str " cellWidth: ")) (jr_strOfLong (deref l_cellWidth))) this (jgetf_RUN (SpriteSplitterUtil__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            local l_imageUtil : i64 = (ImageUtil__s_getInstance_0)
            if ((deref jexc) != 0:i64)
                break;
            local l_nameEnding : i64 = 0:i64
            local l_x : i64 = 0:i64
            local l_y : i64 = 0:i64
            local l_index2 : i64 = 0:i64
            local jfirst_N73134 : bool = true
            loop ()
                if (not (deref jfirst_N73134))
                    l_index2 = (ji ((deref l_index2) + 1:i64))
                    _;
                jfirst_N73134 = false
                if (not (jt (jb ((deref l_index2) < (deref l_rows)))))
                    break;
                l_y = (ji ((deref l_cellHeight) * (deref l_index2)))
                local l_index3 : i64 = 0:i64
                local jfirst_N73180 : bool = true
                loop ()
                    if (not (deref jfirst_N73180))
                        l_index3 = (ji ((deref l_index3) + 1:i64))
                        _;
                    jfirst_N73180 = false
                    if (not (jt (jb ((deref l_index3) < (deref l_columns)))))
                        break;
                    l_x = (ji ((deref l_cellWidth) * (deref l_index3)))
                    (jr_aset (jr_aget (deref l_generatedBufferedImageArray) (deref l_index2)) (deref l_index3) (jm_getSubimage_4__hIIII (deref l_bufferedImage) (ji ((deref l_x) + (deref l_widthReduction))) (ji ((deref l_y) + (deref l_heightReduction))) (ji ((deref l_cellWidth) - (ji ((deref l_widthReduction) * 2:i64)))) (ji ((deref l_cellHeight) - (ji ((deref l_heightReduction) * 2:i64))))))
                    if ((deref jexc) != 0:i64)
                        break;
                    if (jt (jb ((jt (jb ((deref l_increaseWidth) != 0:i64))) or (jt (jb ((deref l_increaseHeight) != 0:i64))))))
                        (jr_aset (jr_aget (deref l_generatedBufferedImageArray) (deref l_index2)) (deref l_index3) (jm_createBufferedImageAllowTranslate_5__hUIIZZ (deref l_imageUtil) (jr_aget (jr_aget (deref l_generatedBufferedImageArray) (deref l_index2)) (deref l_index3)) (ji ((deref l_cellWidth) + (deref l_increaseWidth))) (ji ((deref l_cellHeight) + (deref l_increaseHeight))) 0:i64 1:i64))
                        if ((deref jexc) != 0:i64)
                            break;
                        _;
                    l_nameEnding = (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (StringMaker__new_0) (deref l_index2)) (jgetf_UNDERSCORE (SpriteSplitterUtil__uget_commonSeps this))) (deref l_index3)))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_visit_3__hUSI (deref l_visitor) (jr_aget (jr_aget (deref l_generatedBufferedImageArray) (deref l_index2)) (deref l_index3)) (deref l_nameEnding) (deref l_index))
                    if ((deref jexc) != 0:i64)
                        break;
                    repeat;
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            (jm_putF_3__hSOS (SpriteSplitterUtil__uget_logUtil this) (jr_str "Processing Rows from Cells") this (jgetf_RUN (SpriteSplitterUtil__uget_commonStrings this)))
            if ((deref jexc) != 0:i64)
                break;
            local l_imageUnifierProperties : i64 = (ImageUnifierProperties__new_0)
            if ((deref jexc) != 0:i64)
                break;
            (jm_setRows_1__hU (deref l_imageUnifierProperties) (Integer__s_valueOf_1__hI 1:i64))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setColumns_1__hU (deref l_imageUnifierProperties) (Integer__s_valueOf_1__hI (deref l_columns)))
            if ((deref jexc) != 0:i64)
                break;
            local l_imageUnifierCell : i64 = (ImageUnifierCell__new_2 (Integer__s_valueOf_1__hI (ji ((deref l_cellWidth) - (ji (2:i64 * (deref l_widthReduction)))))) (Integer__s_valueOf_1__hI (ji ((deref l_cellHeight) - (ji (2:i64 * (deref l_heightReduction)))))))
            if ((deref jexc) != 0:i64)
                break;
            (jm_setImageUnifierCell_1__hO__xImageUnifierCell (deref l_imageUnifierProperties) (deref l_imageUnifierCell))
            if ((deref jexc) != 0:i64)
                break;
            local l_index2 : i64 = 0:i64
            local jfirst_N74276 : bool = true
            loop ()
                if (not (deref jfirst_N74276))
                    l_index2 = (ji ((deref l_index2) + 1:i64))
                    _;
                jfirst_N74276 = false
                if (not (jt (jb ((deref l_index2) < (deref l_rows)))))
                    break;
                l_y = (ji ((deref l_cellHeight) * (deref l_index2)))
                local l_tempBufferedImageArray : i64 = (jr_newArray (deref l_columns))
                if ((deref jexc) != 0:i64)
                    break;
                local l_index3 : i64 = 0:i64
                local jfirst_N74388 : bool = true
                loop ()
                    if (not (deref jfirst_N74388))
                        l_index3 = (ji ((deref l_index3) + 1:i64))
                        _;
                    jfirst_N74388 = false
                    if (not (jt (jb ((deref l_index3) < (deref l_columns)))))
                        break;
                    (jr_aset (deref l_tempBufferedImageArray) (deref l_index3) (jr_aget (jr_aget (deref l_generatedBufferedImageArray) (deref l_index2)) (deref l_index3)))
                    if ((deref jexc) != 0:i64)
                        break;
                    l_nameEnding = (jm_toString_0 (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_appendint_1__hI (StringMaker__new_0) (deref l_index2)) (jgetf_UNDERSCORE (SpriteSplitterUtil__uget_commonSeps this))) 1:i64) (SpriteSplitterUtil__uget__ROW this)))
                    if ((deref jexc) != 0:i64)
                        break;
                    repeat;
                if ((deref jexc) != 0:i64)
                    break;
                local l_generatedBufferedImage : i64 = (jm_getImage_2__hAO__xBufferedImageA_ImageUnifierProperties (ImageUnifierUtil__s_getInstance_0) (deref l_tempBufferedImageArray) (deref l_imageUnifierProperties))
                if ((deref jexc) != 0:i64)
                    break;
                (jm_visit_3__hOSI__xBufferedImage_String_int (deref l_visitor) (deref l_generatedBufferedImage) (deref l_nameEnding) (deref l_index))
                if ((deref jexc) != 0:i64)
                    break;
                repeat;
            if ((deref jexc) != 0:i64)
                break;
            _;
        else
            if (jt (jb ((deref l_spriteType) == (SpriteSplitterUtil__uget_HORIZONTAL_ANIMATIONS this))))
                _;
            else
                if (jt (jb ((deref l_spriteType) == (SpriteSplitterUtil__uget_DIRECTIONAL_ANIMATIONS this))))
                    local l_totalFrames2 : i64 = 4:i64
                    local l_cellHeight : i64 = (jidiv (jm_getHeight_0 (deref l_bufferedImage)) (deref l_totalFrames2))
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_cellWidth : i64 = (jidiv (jm_getWidth_0 (deref l_bufferedImage)) (deref l_totalAnimations))
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_columns : i64 = (deref l_totalAnimations)
                    local l_rows : i64 = (deref l_totalFrames2)
                    l_generatedBufferedImageArray = (jr_newArray2 (deref l_rows) (deref l_columns))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_putF_3__hSOS (SpriteSplitterUtil__uget_logUtil this) (jr_str "Processing Individual Cells for each Direction") this (jgetf_RUN (SpriteSplitterUtil__uget_commonStrings this)))
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_nameEnding : i64 = 0:i64
                    local l_x : i64 = 0:i64
                    local l_y : i64 = 0:i64
                    local l_index2 : i64 = 0:i64
                    local jfirst_N70774 : bool = true
                    loop ()
                        if (not (deref jfirst_N70774))
                            l_index2 = (ji ((deref l_index2) + 1:i64))
                            _;
                        jfirst_N70774 = false
                        if (not (jt (jb ((deref l_index2) < (deref l_rows)))))
                            break;
                        l_y = (ji ((deref l_cellHeight) * (deref l_index2)))
                        local l_index3 : i64 = 0:i64
                        local jfirst_N70820 : bool = true
                        loop ()
                            if (not (deref jfirst_N70820))
                                l_index3 = (ji ((deref l_index3) + 1:i64))
                                _;
                            jfirst_N70820 = false
                            if (not (jt (jb ((deref l_index3) < (deref l_columns)))))
                                break;
                            l_x = (ji ((deref l_cellWidth) * (deref l_index3)))
                            (jr_aset (jr_aget (deref l_generatedBufferedImageArray) (deref l_index2)) (deref l_index3) (jm_getSubimage_4__hIIII (deref l_bufferedImage) (ji ((deref l_x) + (deref l_widthReduction))) (ji ((deref l_y) + (deref l_heightReduction))) (ji ((deref l_cellWidth) - (ji ((deref l_widthReduction) * 2:i64)))) (ji ((deref l_cellHeight) - (ji ((deref l_heightReduction) * 2:i64))))))
                            if ((deref jexc) != 0:i64)
                                break;
                            if (jt (jb ((jt (jb ((deref l_increaseWidth) != 0:i64))) or (jt (jb ((deref l_increaseHeight) != 0:i64))))))
                                (jr_aset (jr_aget (deref l_generatedBufferedImageArray) (deref l_index2)) (deref l_index3) (jm_createBufferedImageAllowTranslate_5__hUIIZZ (ImageUtil__s_getInstance_0) (jr_aget (jr_aget (deref l_generatedBufferedImageArray) (deref l_index2)) (deref l_index3)) (ji ((deref l_cellWidth) + (deref l_increaseWidth))) (ji ((deref l_cellHeight) + (deref l_increaseHeight))) 0:i64 1:i64))
                                if ((deref jexc) != 0:i64)
                                    break;
                                _;
                            l_nameEnding = (jm_toString_0 (jm_appendint_1__hI (jm_append_1__hS (jm_append_1__hU (StringMaker__new_0) (jr_aget (jgetf_DIRECTION_NAME (SpriteSplitterUtil__uget_commonStrings this)) (deref l_index2))) (jgetf_UNDERSCORE (SpriteSplitterUtil__uget_commonSeps this))) (deref l_index3)))
                            if ((deref jexc) != 0:i64)
                                break;
                            (jm_visit_3__hUSI (deref l_visitor) (jr_aget (jr_aget (deref l_generatedBufferedImageArray) (deref l_index2)) (deref l_index3)) (deref l_nameEnding) (deref l_index))
                            if ((deref jexc) != 0:i64)
                                break;
                            repeat;
                        if ((deref jexc) != 0:i64)
                            break;
                        repeat;
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_imageUnifierProperties : i64 = (ImageUnifierProperties__new_0)
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_setRows_1__hU (deref l_imageUnifierProperties) (Integer__s_valueOf_1__hI 1:i64))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_setColumns_1__hU (deref l_imageUnifierProperties) (Integer__s_valueOf_1__hI (deref l_columns)))
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_imageUnifierCell : i64 = (ImageUnifierCell__new_2 (ji ((Integer__s_valueOf_1__hI (ji ((deref l_cellWidth) - (ji (2:i64 * (deref l_widthReduction)))))) + (deref l_increaseWidth))) (Integer__s_valueOf_1__hI (ji ((ji ((deref l_cellHeight) - (ji (2:i64 * (deref l_heightReduction))))) + (deref l_increaseHeight)))))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_setImageUnifierCell_1__hO__xImageUnifierCell (deref l_imageUnifierProperties) (deref l_imageUnifierCell))
                    if ((deref jexc) != 0:i64)
                        break;
                    (jm_putF_3__hSOS (SpriteSplitterUtil__uget_logUtil this) (jr_str "Processing Rows from Cells for each Direction") this (jgetf_RUN (SpriteSplitterUtil__uget_commonStrings this)))
                    if ((deref jexc) != 0:i64)
                        break;
                    local l_index2 : i64 = 0:i64
                    local jfirst_N71973 : bool = true
                    loop ()
                        if (not (deref jfirst_N71973))
                            l_index2 = (ji ((deref l_index2) + 1:i64))
                            _;
                        jfirst_N71973 = false
                        if (not (jt (jb ((deref l_index2) < (deref l_rows)))))
                            break;
                        l_y = (ji ((deref l_cellHeight) * (deref l_index2)))
                        local l_tempBufferedImageArray : i64 = (jr_newArray (deref l_columns))
                        if ((deref jexc) != 0:i64)
                            break;
                        local l_index3 : i64 = 0:i64
                        local jfirst_N72085 : bool = true
                        loop ()
                            if (not (deref jfirst_N72085))
                                l_index3 = (ji ((deref l_index3) + 1:i64))
                                _;
                            jfirst_N72085 = false
                            if (not (jt (jb ((deref l_index3) < (deref l_columns)))))
                                break;
                            (jr_aset (deref l_tempBufferedImageArray) (deref l_index3) (jr_aget (jr_aget (deref l_generatedBufferedImageArray) (deref l_index2)) (deref l_index3)))
                            if ((deref jexc) != 0:i64)
                                break;
                            l_nameEnding = (jm_toString_0 (jm_append_1__hS (jm_appendint_1__hI (jm_append_1__hS (jm_append_1__hU (StringMaker__new_0) (jr_aget (jgetf_DIRECTION_NAME (SpriteSplitterUtil__uget_commonStrings this)) (deref l_index2))) (jgetf_UNDERSCORE (SpriteSplitterUtil__uget_commonSeps this))) 1:i64) (SpriteSplitterUtil__uget__ROW this)))
                            if ((deref jexc) != 0:i64)
                                break;
                            repeat;
                        if ((deref jexc) != 0:i64)
                            break;
                        local l_generatedBufferedImage : i64 = (jm_getImage_2__hAO__xBufferedImageA_ImageUnifierProperties (ImageUnifierUtil__s_getInstance_0) (deref l_tempBufferedImageArray) (deref l_imageUnifierProperties))
                        if ((deref jexc) != 0:i64)
                            break;
                        (jm_visit_3__hOSI__xBufferedImage_String_int (deref l_visitor) (deref l_generatedBufferedImage) (deref l_nameEnding) (deref l_index))
                        if ((deref jexc) != 0:i64)
                            break;
                        repeat;
                    if ((deref jexc) != 0:i64)
                        break;
                    _;
                _;
            _;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

