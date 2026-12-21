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
# jpackage org.allbinary.image.gui
# jclass ImageUnifierJPanel extends JPanel implements ImageProcessorInputCompositeInterface
# jfield ImageUnifierJPanel logUtil commonStrings imageStrings imagesRatioUtil imageProcessorInput icon imageUnifierProperties result isImageFillIn avgRatioJTextField cellHeightJTextField cellRatioJTextField cellWidthJTextField columnsJTextField downJButton fudgeItJButton imageJList jButton1 jButton2 jButtonOrder jLabel1 jLabel2 jLabel3 jLabel4 jLabel5 jLabel6 jPanel1 jScrollPane1 jScrollPane2 rowsJTextField upJButton
global ImageUnifierJPanel__sinit = 0:i64
# jsig ImageUnifierJPanel__clinit -> i64
fn ImageUnifierJPanel__clinit ()
    returning i64
    if ((deref ImageUnifierJPanel__sinit) != 0:i64)
        return 0:i64
    ImageUnifierJPanel__sinit = 1:i64
    (JPanel__clinit)
    return 0:i64
# jsig ImageUnifierJPanel__initFields i64 -> i64
fn ImageUnifierJPanel__initFields (this)
    returning i64
    let this = (jI this)
    (ImageUnifierJPanel__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel__uset_commonStrings this (CommonStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel__uset_imageStrings this (ImageStrings__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel__uset_imagesRatioUtil this (ImagesRatioUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel__uset_isImageFillIn this 1:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageUnifierJPanel__init_1 i64 i64 -> i64
fn ImageUnifierJPanel__init_1 (this p_imageProcessorInput)
    returning i64
    let this = (jI this)
    let p_imageProcessorInput = (jI p_imageProcessorInput)
    local l_imageProcessorInput : i64 = p_imageProcessorInput
    (JPanel__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel__initFields this)
    (jm_initComponents_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setImageProcessorInput_1__hO__xImageProcessorInput this (deref l_imageProcessorInput))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageUnifierJPanel__new_1 i64 -> i64
fn ImageUnifierJPanel__new_1 (p_imageProcessorInput)
    returning i64
    let p_imageProcessorInput = (jI p_imageProcessorInput)
    (ImageUnifierJPanel__clinit)
    local this : i64 = (jnew (deref jcid_ImageUnifierJPanel) (deref jsize_ImageUnifierJPanel))
    (ImageUnifierJPanel__init_1 (deref this) p_imageProcessorInput)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageUnifierJPanel__m_init_0 i64 -> i64
fn ImageUnifierJPanel__m_init_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_imageProcessorInput : i64 = (jm_getImageProcessorInput_0 this)
        if ((deref jexc) != 0:i64)
            break;
        local l_bufferedImageArray : i64 = (jm_getBufferedImageArray_0 (deref l_imageProcessorInput))
        if ((deref jexc) != 0:i64)
            break;
        (ImageUnifierJPanel__uset_icon this (jr_newArray (jr_alen (deref l_bufferedImageArray))))
        if ((deref jexc) != 0:i64)
            break;
        local l_defaultListModel : i64 = (DefaultListModel__new_0)
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N72706 : bool = true
        loop ()
            if (not (deref jfirst_N72706))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N72706 = false
            if (not (jt (jb ((deref l_index) < (jr_alen (deref l_bufferedImageArray))))))
                break;
            local l_width : i64 = (jm_getWidth_0 (jr_aget (deref l_bufferedImageArray) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            local l_height : i64 = (jm_getHeight_0 (jr_aget (deref l_bufferedImageArray) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            local l_newWidth : i64 = 52:i64
            local l_oldRatio : i64 = (jd ((jf (deref l_width)) / (jf (deref l_height))))
            local l_newHeight : i64 = (jr_d2i (jd ((jf (jl2d (deref l_newWidth))) / (jf (deref l_oldRatio)))))
            local l_iconBufferedImage : i64 = (jm_createBufferedImage_4__hOIIZ (ImageUtil__s_getInstance_0) (jr_aget (deref l_bufferedImageArray) (deref l_index)) (deref l_newWidth) (deref l_newHeight) 1:i64)
            if ((deref jexc) != 0:i64)
                break;
            (jr_aset (ImageUnifierJPanel__uget_icon this) (deref l_index) (ImageIconUnique__new_2 (deref l_iconBufferedImage) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            (jm_addElement_1__hO (deref l_defaultListModel) (jr_aget (ImageUnifierJPanel__uget_icon this) (deref l_index)))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        (jm_setModel_1__hO__xDefaultListModel (ImageUnifierJPanel__uget_imageJList this) (deref l_defaultListModel))
        if ((deref jexc) != 0:i64)
            break;
        (jm_updateOnPropertiesChange_0 this)
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (ImageUnifierJPanel__uget_logUtil this) (jgetf_EXCEPTION (ImageUnifierJPanel__uget_commonStrings this)) this (jgetf_INIT (ImageUnifierJPanel__uget_commonStrings this)) (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageUnifierJPanel__m_updateImage_0 i64 -> i64
fn ImageUnifierJPanel__m_updateImage_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_bufferedImageArray : i64 = (jm_getBufferedImageArray_0 (jm_getImageProcessorInput_0 this))
        if ((deref jexc) != 0:i64)
            break;
        local l_tempBufferedImageArray : i64 = (jr_newArray (jr_alen (deref l_bufferedImageArray)))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N73585 : bool = true
        loop ()
            if (not (deref jfirst_N73585))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N73585 = false
            if (not (jt (jb ((deref l_index) < (jr_alen (deref l_bufferedImageArray))))))
                break;
            local l_indexedImageIcon : i64 = (jm_getElementAt_1__hI (jm_getModel_0 (ImageUnifierJPanel__uget_imageJList this)) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            local l_bufferedImage : i64 = (jm_createBufferedImage_4__hOUUZ (ImageUtil__s_getInstance_0) (jr_aget (deref l_bufferedImageArray) (jm_getId_0 (deref l_indexedImageIcon))) (jm_getWidth_0 (jm_getImageUnifierCell_0 (ImageUnifierJPanel__uget_imageUnifierProperties this))) (jm_getHeight_0 (jm_getImageUnifierCell_0 (ImageUnifierJPanel__uget_imageUnifierProperties this))) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            (jr_aset (deref l_tempBufferedImageArray) (deref l_index) (deref l_bufferedImage))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        local l_totalImages : i64 = (jlmul (jm_getRows_0 (ImageUnifierJPanel__uget_imageUnifierProperties this)) (jm_getColumns_0 (ImageUnifierJPanel__uget_imageUnifierProperties this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_averageRatio : i64 = (jm_getAverage_2__hAI__xBufferedImageA_int (ImageUnifierJPanel__uget_imagesRatioUtil this) (deref l_tempBufferedImageArray) (deref l_totalImages))
        if ((deref jexc) != 0:i64)
            break;
        local l_averageRatioString : i64 = (jm_toString_0 (Double__new_1 (deref l_averageRatio)))
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jm_length_0 (deref l_averageRatioString)) > 4:i64)))
            l_averageRatioString = (jm_substring_2__hII (deref l_averageRatioString) 0:i64 4:i64)
            if ((deref jexc) != 0:i64)
                break;
            _;
        (jm_setText_1__hS (ImageUnifierJPanel__uget_avgRatioJTextField this) (deref l_averageRatioString))
        if ((deref jexc) != 0:i64)
            break;
        (jm_setEnabled_1__hZ (ImageUnifierJPanel__uget_fudgeItJButton this) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jnot (jm_isEqual_2__hAI__xBufferedImageA_int (ImageUnifierJPanel__uget_imagesRatioUtil this) (deref l_tempBufferedImageArray) (deref l_totalImages))))
            if (jt (ImageUnifierJPanel__uget_isImageFillIn this))
                (jm_setEnabled_1__hZ (ImageUnifierJPanel__uget_fudgeItJButton this) 1:i64)
                if ((deref jexc) != 0:i64)
                    break;
                _;
            _;
        (jm_updateImage_1__hA__xBufferedImageA this (deref l_tempBufferedImageArray))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (ImageUnifierJPanel__uget_logUtil this) (jgetf_EXCEPTION (ImageUnifierJPanel__uget_commonStrings this)) this (jr_str "updateImage") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageUnifierJPanel__m_updateImageWithFudgedImages_0 i64 -> i64
fn ImageUnifierJPanel__m_updateImageWithFudgedImages_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_bufferedImageArray : i64 = (jm_getBufferedImageArray_0 (jm_getImageProcessorInput_0 this))
        if ((deref jexc) != 0:i64)
            break;
        local l_tempBufferedImageArray : i64 = (jr_newArray (jr_alen (deref l_bufferedImageArray)))
        if ((deref jexc) != 0:i64)
            break;
        local l_index : i64 = 0:i64
        local jfirst_N74663 : bool = true
        loop ()
            if (not (deref jfirst_N74663))
                l_index = (ji ((deref l_index) + 1:i64))
                _;
            jfirst_N74663 = false
            if (not (jt (jb ((deref l_index) < (jr_alen (deref l_bufferedImageArray))))))
                break;
            local l_indexedImageIcon : i64 = (jm_getElementAt_1__hI (jm_getModel_0 (ImageUnifierJPanel__uget_imageJList this)) (deref l_index))
            if ((deref jexc) != 0:i64)
                break;
            local l_bufferedImage : i64 = (jm_createBufferedImage_4__hOUUZ (ImageUtil__s_getInstance_0) (jr_aget (deref l_bufferedImageArray) (jm_getId_0 (deref l_indexedImageIcon))) (jm_getWidth_0 (jm_getImageUnifierCell_0 (ImageUnifierJPanel__uget_imageUnifierProperties this))) (jm_getHeight_0 (jm_getImageUnifierCell_0 (ImageUnifierJPanel__uget_imageUnifierProperties this))) 0:i64)
            if ((deref jexc) != 0:i64)
                break;
            (jr_aset (deref l_tempBufferedImageArray) (deref l_index) (deref l_bufferedImage))
            if ((deref jexc) != 0:i64)
                break;
            repeat;
        if ((deref jexc) != 0:i64)
            break;
        local l_totalImages : i64 = (jlmul (jm_getRows_0 (ImageUnifierJPanel__uget_imageUnifierProperties this)) (jm_getColumns_0 (ImageUnifierJPanel__uget_imageUnifierProperties this)))
        if ((deref jexc) != 0:i64)
            break;
        local l_averageRatio : i64 = (jm_getAverage_2__hAI__xBufferedImageA_int (ImageUnifierJPanel__uget_imagesRatioUtil this) (deref l_tempBufferedImageArray) (deref l_totalImages))
        if ((deref jexc) != 0:i64)
            break;
        local l_fudgedBufferedImageArray : i64 = (jm_fudge_3__hAID__xBufferedImageA_int_double (ImageUnifierJPanel__uget_imagesRatioUtil this) (deref l_tempBufferedImageArray) (deref l_totalImages) (deref l_averageRatio))
        if ((deref jexc) != 0:i64)
            break;
        (jm_updateImage_1__hA__xBufferedImageA this (deref l_fudgedBufferedImageArray))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (ImageUnifierJPanel__uget_logUtil this) (jgetf_EXCEPTION (ImageUnifierJPanel__uget_commonStrings this)) this (jr_str "updateImageWithFudgedImages") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageUnifierJPanel__m_updateImage_1__pA__xBufferedImageA i64 i64 -> i64
fn ImageUnifierJPanel__m_updateImage_1__pA__xBufferedImageA (this p_tempBufferedImageArray)
    returning i64
    let this = (jI this)
    let p_tempBufferedImageArray = (jI p_tempBufferedImageArray)
    local l_tempBufferedImageArray : i64 = p_tempBufferedImageArray
    (ImageUnifierJPanel__uset_result this (jm_getImage_2__hAO (ImageUnifierUtil__s_getInstance_0) (deref l_tempBufferedImageArray) (ImageUnifierJPanel__uget_imageUnifierProperties this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_image : i64 = (ImageIcon__new_1 (ImageUnifierJPanel__uget_result this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_label : i64 = (JLabel__new_1 (deref l_image))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_add_1__hO__xJLabel (jm_getViewport_0 (ImageUnifierJPanel__uget_jScrollPane2 this)) (deref l_label))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_updateUI_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageUnifierJPanel__m_updateOnPropertiesChange_0 i64 -> i64
fn ImageUnifierJPanel__m_updateOnPropertiesChange_0 (this)
    returning i64
    let this = (jI this)
    if (jt (jb ((jt (jb ((jt (jb ((jt (jb ((jm_length_0 (jm_getText_0 (ImageUnifierJPanel__uget_rowsJTextField this))) > 0:i64))) and (jt (jb ((jm_length_0 (jm_getText_0 (ImageUnifierJPanel__uget_columnsJTextField this))) > 0:i64)))))) and (jt (jb ((jm_length_0 (jm_getText_0 (ImageUnifierJPanel__uget_cellWidthJTextField this))) > 0:i64)))))) and (jt (jb ((jm_length_0 (jm_getText_0 (ImageUnifierJPanel__uget_cellHeightJTextField this))) > 0:i64))))))
        (ImageUnifierJPanel__uset_imageUnifierProperties this (ImageUnifierProperties__new_0))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setRows_1__hO__xInteger (ImageUnifierJPanel__uget_imageUnifierProperties this) (Integer__new_1 (jm_getText_0 (ImageUnifierJPanel__uget_rowsJTextField this))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setColumns_1__hO__xInteger (ImageUnifierJPanel__uget_imageUnifierProperties this) (Integer__new_1 (jm_getText_0 (ImageUnifierJPanel__uget_columnsJTextField this))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_imageUnifierCell : i64 = (ImageUnifierCell__new_2 (Integer__new_1 (jm_getText_0 (ImageUnifierJPanel__uget_cellWidthJTextField this))) (Integer__new_1 (jm_getText_0 (ImageUnifierJPanel__uget_cellHeightJTextField this))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setImageUnifierCell_1__hO__xImageUnifierCell (ImageUnifierJPanel__uget_imageUnifierProperties this) (deref l_imageUnifierCell))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_cellRatio : i64 = (jd ((jf (jl2d (jm_getWidth_0 (deref l_imageUnifierCell)))) / (jf (jm_getHeight_0 (deref l_imageUnifierCell)))))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_cellRatioString : i64 = (jm_toString_0 (Double__new_1 (deref l_cellRatio)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        if (jt (jb ((jm_length_0 (deref l_cellRatioString)) > 4:i64)))
            l_cellRatioString = (jm_substring_2__hII (deref l_cellRatioString) 0:i64 4:i64)
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        (jm_setText_1__hS (ImageUnifierJPanel__uget_cellRatioJTextField this) (deref l_cellRatioString))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_updateImage_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ImageUnifierJPanel__m_initComponents_0 i64 -> i64
fn ImageUnifierJPanel__m_initComponents_0 (this)
    returning i64
    let this = (jI this)
    local l_commonPhoneStrings : i64 = (CommonPhoneStrings__s_getInstance_0)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel__uset_jScrollPane1 this (JScrollPane__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel__uset_imageJList this (JList__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel__uset_jScrollPane2 this (JScrollPane__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel__uset_jPanel1 this (JPanel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel__uset_jButton1 this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel__uset_upJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel__uset_downJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel__uset_fudgeItJButton this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel__uset_jLabel2 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel__uset_columnsJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel__uset_jLabel1 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel__uset_rowsJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel__uset_jLabel3 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel__uset_cellWidthJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel__uset_jLabel4 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel__uset_cellHeightJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel__uset_jLabel5 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel__uset_cellRatioJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel__uset_jLabel6 this (JLabel__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel__uset_avgRatioJTextField this (JTextField__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel__uset_jButton2 this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel__uset_jButtonOrder this (JButton__new_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel__u_setMinimumSize_1__hO__xDimension this (Dimension__new_2 500:i64 375:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel__u_setPreferredSize_1__hO__xDimension this (Dimension__new_2 0:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setMinimumSize_1__hO__xDimension (ImageUnifierJPanel__uget_imageJList this) (Dimension__new_2 50:i64 0:i64))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setViewportView_1__hO (ImageUnifierJPanel__uget_jScrollPane1 this) (ImageUnifierJPanel__uget_imageJList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageUnifierJPanel__uget_jButton1 this) (jr_str "Save"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (ImageUnifierJPanel__uget_jButton1 this) (ImageUnifierJPanel_1__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageUnifierJPanel__uget_upJButton this) (jr_str "Up"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (ImageUnifierJPanel__uget_upJButton this) (ImageUnifierJPanel_2__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageUnifierJPanel__uget_downJButton this) (jr_str "Down"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (ImageUnifierJPanel__uget_downJButton this) (ImageUnifierJPanel_3__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageUnifierJPanel__uget_fudgeItJButton this) (jr_str "Fudge It!"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (ImageUnifierJPanel__uget_fudgeItJButton this) (ImageUnifierJPanel_4__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageUnifierJPanel__uget_jLabel2 this) (jr_str "Columns:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageUnifierJPanel__uget_columnsJTextField this) (jgetf_TWO (deref l_commonPhoneStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (ImageUnifierJPanel__uget_columnsJTextField this) (ImageUnifierJPanel_5__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addPropertyChangeListener_1__hO__xPropertyChangeListener (ImageUnifierJPanel__uget_columnsJTextField this) (ImageUnifierJPanel_6__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addKeyListener_1__hO__xKeyAdapter (ImageUnifierJPanel__uget_columnsJTextField this) (ImageUnifierJPanel_7__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageUnifierJPanel__uget_jLabel1 this) (jr_str "Rows:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageUnifierJPanel__uget_rowsJTextField this) (jgetf_TWO (deref l_commonPhoneStrings)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (ImageUnifierJPanel__uget_rowsJTextField this) (ImageUnifierJPanel_8__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageUnifierJPanel__uget_jLabel3 this) (jr_str "Cell Width:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageUnifierJPanel__uget_cellWidthJTextField this) (jr_str "200"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (ImageUnifierJPanel__uget_cellWidthJTextField this) (ImageUnifierJPanel_9__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageUnifierJPanel__uget_jLabel4 this) (jr_str "Cell Height:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageUnifierJPanel__uget_cellHeightJTextField this) (jr_str "150"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (ImageUnifierJPanel__uget_cellHeightJTextField this) (ImageUnifierJPanel_10__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageUnifierJPanel__uget_jLabel5 this) (jr_str "Cell Ratio:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setEditable_1__hZ (ImageUnifierJPanel__uget_cellRatioJTextField this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageUnifierJPanel__uget_jLabel6 this) (jr_str "Avg Image Ratio:"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setEditable_1__hZ (ImageUnifierJPanel__uget_avgRatioJTextField this) 0:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageUnifierJPanel__uget_jButton2 this) (jgetf_UPDATE (ImageUnifierJPanel__uget_commonStrings this)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (ImageUnifierJPanel__uget_jButton2 this) (ImageUnifierJPanel_11__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setText_1__hS (ImageUnifierJPanel__uget_jButtonOrder this) (jr_str "Order"))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_addActionListener_1__hO__xActionListener (ImageUnifierJPanel__uget_jButtonOrder this) (ImageUnifierJPanel_12__new_1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_jPanel1Layout : i64 = (GroupLayout__new_1 (ImageUnifierJPanel__uget_jPanel1 this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout (ImageUnifierJPanel__uget_jPanel1 this) (deref l_jPanel1Layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_jPanel1Layout) (jm_addGroup_2__hUU (jm_createParallelGroup_1__hU (deref l_jPanel1Layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jgetf_TRAILING (GroupLayout__sget_Alignment)) (jm_addContainerGap_0 (jm_addGroup_1__hU (jm_addContainerGap_0 (jm_createSequentialGroup_0 (deref l_jPanel1Layout))) (jm_addComponent_4__hOUII (jm_addGroup_2__hUU (jm_addComponent_5__hOUUII (jm_addComponent_5__hOUUII (jm_addComponent_5__hOUUII (jm_addComponent_5__hOUUII (jm_addComponent_5__hOUUII (jm_addComponent_5__hOUUII (jm_addComponent_5__hOUUII (jm_addGroup_2__hUU (jm_addGroup_2__hUU (jm_addComponent_5__hOUUII (jm_addGroup_1__hU (jm_addComponent_4__hOUII (jm_createParallelGroup_1__hU (deref l_jPanel1Layout) (jgetf_TRAILING (GroupLayout__sget_Alignment))) (ImageUnifierJPanel__uget_jButton1 this) (GroupLayout__sget_DEFAULT_SIZE) 151:i64 (Short__sget_MAX_VALUE)) (jm_addComponent_4__hOUIU (jm_addPreferredGap_3__hUII (jm_addComponent_4__hOUIU (jm_createSequentialGroup_0 (deref l_jPanel1Layout)) (ImageUnifierJPanel__uget_upJButton this) (GroupLayout__sget_PREFERRED_SIZE) 71:i64 (GroupLayout__sget_PREFERRED_SIZE)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement)) 10:i64 (Short__sget_MAX_VALUE)) (ImageUnifierJPanel__uget_downJButton this) (GroupLayout__sget_PREFERRED_SIZE) 70:i64 (GroupLayout__sget_PREFERRED_SIZE))) (ImageUnifierJPanel__uget_fudgeItJButton this) (jgetf_LEADING (GroupLayout__sget_Alignment)) (GroupLayout__sget_DEFAULT_SIZE) 151:i64 (Short__sget_MAX_VALUE)) (jgetf_LEADING (GroupLayout__sget_Alignment)) (jm_addPreferredGap_3__hUIU (jm_addComponent_1__hO__xJLabel (jm_createSequentialGroup_0 (deref l_jPanel1Layout)) (ImageUnifierJPanel__uget_jLabel3 this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement)) 99:i64 (GroupLayout__sget_PREFERRED_SIZE))) (jgetf_LEADING (GroupLayout__sget_Alignment)) (jm_addPreferredGap_3__hUIU (jm_addComponent_1__hO__xJLabel (jm_createSequentialGroup_0 (deref l_jPanel1Layout)) (ImageUnifierJPanel__uget_jLabel4 this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement)) 96:i64 (GroupLayout__sget_PREFERRED_SIZE))) (ImageUnifierJPanel__uget_avgRatioJTextField this) (jgetf_LEADING (GroupLayout__sget_Alignment)) (GroupLayout__sget_DEFAULT_SIZE) 151:i64 (Short__sget_MAX_VALUE)) (ImageUnifierJPanel__uget_jLabel6 this) (jgetf_LEADING (GroupLayout__sget_Alignment)) (GroupLayout__sget_DEFAULT_SIZE) 151:i64 (Short__sget_MAX_VALUE)) (ImageUnifierJPanel__uget_cellRatioJTextField this) (jgetf_LEADING (GroupLayout__sget_Alignment)) (GroupLayout__sget_DEFAULT_SIZE) 151:i64 (Short__sget_MAX_VALUE)) (ImageUnifierJPanel__uget_jLabel5 this) (jgetf_LEADING (GroupLayout__sget_Alignment)) (GroupLayout__sget_DEFAULT_SIZE) 151:i64 (Short__sget_MAX_VALUE)) (ImageUnifierJPanel__uget_cellHeightJTextField this) (jgetf_LEADING (GroupLayout__sget_Alignment)) (GroupLayout__sget_DEFAULT_SIZE) 151:i64 (Short__sget_MAX_VALUE)) (ImageUnifierJPanel__uget_cellWidthJTextField this) (jgetf_LEADING (GroupLayout__sget_Alignment)) (GroupLayout__sget_DEFAULT_SIZE) 151:i64 (Short__sget_MAX_VALUE)) (ImageUnifierJPanel__uget_jButton2 this) (jgetf_LEADING (GroupLayout__sget_Alignment)) (GroupLayout__sget_DEFAULT_SIZE) 151:i64 (Short__sget_MAX_VALUE)) (jgetf_LEADING (GroupLayout__sget_Alignment)) (jm_addGroup_1__hU (jm_addPreferredGap_1__hU (jm_addGroup_1__hU (jm_createSequentialGroup_0 (deref l_jPanel1Layout)) (jm_addComponent_1__hO__xJLabel (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_jPanel1Layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (ImageUnifierJPanel__uget_jLabel2 this)) (ImageUnifierJPanel__uget_jLabel1 this))) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (jm_addGroup_1__hU (jm_addComponent_4__hOUII (jm_createParallelGroup_1__hU (deref l_jPanel1Layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (ImageUnifierJPanel__uget_rowsJTextField this) (GroupLayout__sget_DEFAULT_SIZE) 103:i64 (Short__sget_MAX_VALUE)) (jm_addGap_3__hIII (jm_addComponent_4__hOUII (jm_createSequentialGroup_0 (deref l_jPanel1Layout)) (ImageUnifierJPanel__uget_columnsJTextField this) (GroupLayout__sget_DEFAULT_SIZE) 102:i64 (Short__sget_MAX_VALUE)) 1:i64 1:i64 1:i64)))) (ImageUnifierJPanel__uget_jButtonOrder this) (GroupLayout__sget_DEFAULT_SIZE) 151:i64 (Short__sget_MAX_VALUE))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_jPanel1Layout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_jPanel1Layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addGap_3__hIII (jm_addComponent_4__hOUUU (jm_addPreferredGap_1__hU (jm_addComponent_1__hO__xJLabel (jm_addGap_3__hIII (jm_addComponent_4__hOUUU (jm_addPreferredGap_3__hUUI (jm_addComponent_1__hO__xJLabel (jm_addPreferredGap_1__hU (jm_addComponent_1__hO__xJButton (jm_addPreferredGap_1__hU (jm_addComponent_4__hOUUU (jm_addPreferredGap_1__hU (jm_addComponent_1__hO__xJLabel (jm_addPreferredGap_1__hU (jm_addComponent_4__hOUUU (jm_addPreferredGap_1__hU (jm_addComponent_1__hO__xJLabel (jm_addPreferredGap_1__hU (jm_addGroup_1__hU (jm_addPreferredGap_1__hU (jm_addGroup_1__hU (jm_addPreferredGap_1__hU (jm_addComponent_1__hO__xJButton (jm_addPreferredGap_1__hU (jm_addComponent_1__hO__xJButton (jm_addPreferredGap_1__hU (jm_addGroup_1__hU (jm_addPreferredGap_1__hU (jm_addComponent_1__hO__xJButton (jm_addContainerGap_0 (jm_createSequentialGroup_0 (deref l_jPanel1Layout))) (ImageUnifierJPanel__uget_jButton1 this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (jm_addComponent_1__hO__xJButton (jm_addComponent_1__hO__xJButton (jm_createParallelGroup_1__hU (deref l_jPanel1Layout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (ImageUnifierJPanel__uget_upJButton this)) (ImageUnifierJPanel__uget_downJButton this))) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (ImageUnifierJPanel__uget_jButtonOrder this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (ImageUnifierJPanel__uget_fudgeItJButton this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (jm_addComponent_4__hOUUU (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_jPanel1Layout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (ImageUnifierJPanel__uget_jLabel2 this)) (ImageUnifierJPanel__uget_columnsJTextField this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE))) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (jm_addComponent_4__hOUUU (jm_addComponent_1__hO__xJLabel (jm_createParallelGroup_1__hU (deref l_jPanel1Layout) (jgetf_BASELINE (GroupLayout__sget_Alignment))) (ImageUnifierJPanel__uget_jLabel1 this)) (ImageUnifierJPanel__uget_rowsJTextField this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE))) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (ImageUnifierJPanel__uget_jLabel3 this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (ImageUnifierJPanel__uget_cellWidthJTextField this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (ImageUnifierJPanel__uget_jLabel4 this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (ImageUnifierJPanel__uget_cellHeightJTextField this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (ImageUnifierJPanel__uget_jButton2 this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (ImageUnifierJPanel__uget_jLabel5 this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement)) (GroupLayout__sget_DEFAULT_SIZE) (Short__sget_MAX_VALUE)) (ImageUnifierJPanel__uget_cellRatioJTextField this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)) 7:i64 7:i64 7:i64) (ImageUnifierJPanel__uget_jLabel6 this)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (ImageUnifierJPanel__uget_avgRatioJTextField this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)) 66:i64 66:i64 66:i64)))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_layout : i64 = (GroupLayout__new_1 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setLayout_1__hO__xGroupLayout this (deref l_layout))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setHorizontalGroup_1__hU (deref l_layout) (jm_addGroup_1__hU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jm_addComponent_4__hOUII (jm_addPreferredGap_1__hU (jm_addComponent_4__hOUUU (jm_addPreferredGap_1__hU (jm_addComponent_4__hOUIU (jm_createSequentialGroup_0 (deref l_layout)) (ImageUnifierJPanel__uget_jScrollPane1 this) (GroupLayout__sget_PREFERRED_SIZE) 84:i64 (GroupLayout__sget_PREFERRED_SIZE)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (ImageUnifierJPanel__uget_jPanel1 this) (GroupLayout__sget_PREFERRED_SIZE) (GroupLayout__sget_DEFAULT_SIZE) (GroupLayout__sget_PREFERRED_SIZE)) (jgetf_RELATED (LayoutStyle__sget_ComponentPlacement))) (ImageUnifierJPanel__uget_jScrollPane2 this) (GroupLayout__sget_DEFAULT_SIZE) 527:i64 (Short__sget_MAX_VALUE))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (jm_setVerticalGroup_1__hU (deref l_layout) (jm_addGroup_2__hUU (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_LEADING (GroupLayout__sget_Alignment))) (jgetf_TRAILING (GroupLayout__sget_Alignment)) (jm_addContainerGap_0 (jm_addGroup_1__hU (jm_createSequentialGroup_0 (deref l_layout)) (jm_addComponent_5__hOUUII (jm_addComponent_5__hOUUII (jm_addComponent_5__hOUIII (jm_createParallelGroup_1__hU (deref l_layout) (jgetf_TRAILING (GroupLayout__sget_Alignment))) (ImageUnifierJPanel__uget_jPanel1 this) (jgetf_LEADING (GroupLayout__sget_Alignment)) 0:i64 445:i64 (Short__sget_MAX_VALUE)) (ImageUnifierJPanel__uget_jScrollPane2 this) (jgetf_LEADING (GroupLayout__sget_Alignment)) (GroupLayout__sget_DEFAULT_SIZE) 445:i64 (Short__sget_MAX_VALUE)) (ImageUnifierJPanel__uget_jScrollPane1 this) (jgetf_LEADING (GroupLayout__sget_Alignment)) (GroupLayout__sget_DEFAULT_SIZE) 445:i64 (Short__sget_MAX_VALUE))))))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageUnifierJPanel__m_jButton2ActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageUnifierJPanel__m_jButton2ActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_updateOnPropertiesChange_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageUnifierJPanel__m_columnsJTextFieldKeyPressed_1__pO__xAwtKeyEvent i64 i64 -> i64
fn ImageUnifierJPanel__m_columnsJTextFieldKeyPressed_1__pO__xAwtKeyEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    return 0:i64
# jsig ImageUnifierJPanel__m_columnsJTextFieldKeyTyped_1__pO__xAwtKeyEvent i64 i64 -> i64
fn ImageUnifierJPanel__m_columnsJTextFieldKeyTyped_1__pO__xAwtKeyEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    return 0:i64
# jsig ImageUnifierJPanel__m_columnsJTextFieldPropertyChange_1__pO__xPropertyChangeEvent i64 i64 -> i64
fn ImageUnifierJPanel__m_columnsJTextFieldPropertyChange_1__pO__xPropertyChangeEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    return 0:i64
# jsig ImageUnifierJPanel__m_fudgeItJButtonActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageUnifierJPanel__m_fudgeItJButtonActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_updateImageWithFudgedImages_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageUnifierJPanel__m_cellHeightJTextFieldActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageUnifierJPanel__m_cellHeightJTextFieldActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_updateOnPropertiesChange_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageUnifierJPanel__m_cellWidthJTextFieldActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageUnifierJPanel__m_cellWidthJTextFieldActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_updateOnPropertiesChange_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageUnifierJPanel__m_columnsJTextFieldActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageUnifierJPanel__m_columnsJTextFieldActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_updateOnPropertiesChange_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageUnifierJPanel__m_rowsJTextFieldActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageUnifierJPanel__m_rowsJTextFieldActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (jm_updateOnPropertiesChange_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageUnifierJPanel__m_jButton1ActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageUnifierJPanel__m_jButton1ActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    loop ()
        local l_fileArray : i64 = (jm_getFiles_0 (ImageUnifierJPanel__uget_imageProcessorInput this))
        if ((deref jexc) != 0:i64)
            break;
        local l_file : i64 = (jr_aget (deref l_fileArray) 0:i64)
        if ((deref jexc) != 0:i64)
            break;
        local l_filePath : i64 = (jm_getAbsolutePath_0 (deref l_file))
        if ((deref jexc) != 0:i64)
            break;
        local l_extensionIndex : i64 = (jm_indexOf_1__hS (deref l_filePath) (jgetf_PNG_EXTENSION (ImageUnifierJPanel__uget_imageStrings this)))
        if ((deref jexc) != 0:i64)
            break;
        l_filePath = (jm_toString_0 (jm_append_1__hS (jm_append_1__hS (jm_appendint_1__hU (jm_append_1__hS (jm_appendint_1__hU (jm_append_1__hS (jm_append_1__hS (StringMaker__new_0) (jm_substring_2__hII (deref l_filePath) 0:i64 (deref l_extensionIndex))) (jgetf_UNDERSCORE (CommonSeps__s_getInstance_0))) (ji (jm_getColumns_0 (ImageUnifierJPanel__uget_imageUnifierProperties this)))) (jr_str "_By_")) (ji (jm_getRows_0 (ImageUnifierJPanel__uget_imageUnifierProperties this)))) (jr_str "_Unified")) (jgetf_PNG_EXTENSION (ImageUnifierJPanel__uget_imageStrings this))))
        if ((deref jexc) != 0:i64)
            break;
        (jm_putF_3__hSOS (ImageUnifierJPanel__uget_logUtil this) (jr_concat (jr_str "New File Path: ") (deref l_filePath)) this (jgetf_EMPTY_STRING (StringUtil__s_getInstance_0)))
        if ((deref jexc) != 0:i64)
            break;
        local l_outputFile : i64 = (File__new_1 (deref l_filePath))
        if ((deref jexc) != 0:i64)
            break;
        (jm_saveWithBatik_2__hUO (ImagePersistanceUtil__s_getInstance_0) (FileWrapperUtil__s_wrapFile_1__hO__xFile (deref l_outputFile)) (ImageUnifierJPanel__uget_result this))
        if ((deref jexc) != 0:i64)
            break;
        break;
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        (jm_put_4__hSOSU (ImageUnifierJPanel__uget_logUtil this) (jgetf_EXCEPTION (ImageUnifierJPanel__uget_commonStrings this)) this (jr_str "jButton1ActionPerformed") (deref l_e))
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageUnifierJPanel__m_downJButtonActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageUnifierJPanel__m_downJButtonActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    local l_index : i64 = (jm_getSelectedIndex_0 (ImageUnifierJPanel__uget_imageJList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_defaultListModel : i64 = (jm_getModel_0 (ImageUnifierJPanel__uget_imageJList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((jt (jb ((deref l_index) >= 0:i64))) and (jt (jb ((ji ((deref l_index) + 1:i64)) < (jm_size_0 (deref l_defaultListModel))))))))
        local l_indexedImageIcon : i64 = (jm_removeAt_1 (deref l_defaultListModel) (deref l_index))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_insertElementAt_2__hOI__xImageIconUnique_int (deref l_defaultListModel) (deref l_indexedImageIcon) (ji ((deref l_index) + 1:i64)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setSelectedIndex_1__hI (ImageUnifierJPanel__uget_imageJList this) (ji ((deref l_index) + 1:i64)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_updateImage_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ImageUnifierJPanel__m_upJButtonActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageUnifierJPanel__m_upJButtonActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    local l_index : i64 = (jm_getSelectedIndex_0 (ImageUnifierJPanel__uget_imageJList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_index) > 0:i64)))
        local l_defaultListModel : i64 = (jm_getModel_0 (ImageUnifierJPanel__uget_imageJList this))
        if ((deref jexc) != 0:i64)
            return 0:i64
        local l_indexedImageIcon : i64 = (jm_removeAt_1 (deref l_defaultListModel) (deref l_index))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_insertElementAt_2__hOI__xImageIconUnique_int (deref l_defaultListModel) (deref l_indexedImageIcon) (ji ((deref l_index) - 1:i64)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_setSelectedIndex_1__hI (ImageUnifierJPanel__uget_imageJList this) (ji ((deref l_index) - 1:i64)))
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_updateImage_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ImageUnifierJPanel__m_jButtonOrderActionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageUnifierJPanel__m_jButtonOrderActionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    local l_defaultListModel : i64 = (jm_getModel_0 (ImageUnifierJPanel__uget_imageJList this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_size : i64 = (jm_size_0 (deref l_defaultListModel))
    if ((deref jexc) != 0:i64)
        return 0:i64
    local l_last : i64 = (ji ((deref l_size) - 1:i64))
    local l_index : i64 = (deref l_last)
    local jfirst_N85838 : bool = true
    loop ()
        if (not (deref jfirst_N85838))
            l_index = (ji ((deref l_index) - 1:i64))
            _;
        jfirst_N85838 = false
        if (not (jt (jb ((deref l_index) >= 0:i64))))
            break;
        local l_indexedImageIcon : i64 = (jm_removeAt_1 (deref l_defaultListModel) (deref l_last))
        if ((deref jexc) != 0:i64)
            break;
        (jm_insertElementAt_2__hOI__xImageIconUnique_int (deref l_defaultListModel) (deref l_indexedImageIcon) (ji ((deref l_last) - (deref l_index))))
        if ((deref jexc) != 0:i64)
            break;
        repeat;
    if ((deref jexc) != 0:i64)
        return 0:i64
    if (jt (jb ((deref l_size) > 0:i64)))
        (jm_setSelectedIndex_1__hI (ImageUnifierJPanel__uget_imageJList this) 0:i64)
        if ((deref jexc) != 0:i64)
            return 0:i64
        (jm_updateImage_0 this)
        if ((deref jexc) != 0:i64)
            return 0:i64
        _;
    return 0:i64
# jsig ImageUnifierJPanel__m_getImageProcessorInput_0 i64 -> i64
fn ImageUnifierJPanel__m_getImageProcessorInput_0 (this)
    returning i64
    let this = (jI this)
    return (ImageUnifierJPanel__uget_imageProcessorInput this)
# jsig ImageUnifierJPanel__m_setImageProcessorInput_1__pO__xImageProcessorInput i64 i64 -> i64
fn ImageUnifierJPanel__m_setImageProcessorInput_1__pO__xImageProcessorInput (this p_imageProcessorInput)
    returning i64
    let this = (jI this)
    let p_imageProcessorInput = (jI p_imageProcessorInput)
    local l_imageProcessorInput : i64 = p_imageProcessorInput
    (ImageUnifierJPanel__uset_imageProcessorInput this (deref l_imageProcessorInput))
    (jm_init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ImageUnifierJPanel_1 extends ActionListener
# jfield ImageUnifierJPanel_1 jouter
# jouter ImageUnifierJPanel_1 ImageUnifierJPanel
# jsig ImageUnifierJPanel_1__clinit -> i64
fn ImageUnifierJPanel_1__clinit ()
    returning i64
    return 0:i64
# jsig ImageUnifierJPanel_1__initFields i64 -> i64
fn ImageUnifierJPanel_1__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageUnifierJPanel_1__new_1 i64 -> i64
fn ImageUnifierJPanel_1__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ImageUnifierJPanel_1) (deref jsize_ImageUnifierJPanel_1))
    (ImageUnifierJPanel_1__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel_1__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageUnifierJPanel_1__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageUnifierJPanel_1__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ImageUnifierJPanel_1__u_jButton1ActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ImageUnifierJPanel_2 extends ActionListener
# jfield ImageUnifierJPanel_2 jouter
# jouter ImageUnifierJPanel_2 ImageUnifierJPanel
# jsig ImageUnifierJPanel_2__clinit -> i64
fn ImageUnifierJPanel_2__clinit ()
    returning i64
    return 0:i64
# jsig ImageUnifierJPanel_2__initFields i64 -> i64
fn ImageUnifierJPanel_2__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageUnifierJPanel_2__new_1 i64 -> i64
fn ImageUnifierJPanel_2__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ImageUnifierJPanel_2) (deref jsize_ImageUnifierJPanel_2))
    (ImageUnifierJPanel_2__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel_2__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageUnifierJPanel_2__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageUnifierJPanel_2__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ImageUnifierJPanel_2__u_upJButtonActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ImageUnifierJPanel_3 extends ActionListener
# jfield ImageUnifierJPanel_3 jouter
# jouter ImageUnifierJPanel_3 ImageUnifierJPanel
# jsig ImageUnifierJPanel_3__clinit -> i64
fn ImageUnifierJPanel_3__clinit ()
    returning i64
    return 0:i64
# jsig ImageUnifierJPanel_3__initFields i64 -> i64
fn ImageUnifierJPanel_3__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageUnifierJPanel_3__new_1 i64 -> i64
fn ImageUnifierJPanel_3__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ImageUnifierJPanel_3) (deref jsize_ImageUnifierJPanel_3))
    (ImageUnifierJPanel_3__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel_3__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageUnifierJPanel_3__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageUnifierJPanel_3__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ImageUnifierJPanel_3__u_downJButtonActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ImageUnifierJPanel_4 extends ActionListener
# jfield ImageUnifierJPanel_4 jouter
# jouter ImageUnifierJPanel_4 ImageUnifierJPanel
# jsig ImageUnifierJPanel_4__clinit -> i64
fn ImageUnifierJPanel_4__clinit ()
    returning i64
    return 0:i64
# jsig ImageUnifierJPanel_4__initFields i64 -> i64
fn ImageUnifierJPanel_4__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageUnifierJPanel_4__new_1 i64 -> i64
fn ImageUnifierJPanel_4__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ImageUnifierJPanel_4) (deref jsize_ImageUnifierJPanel_4))
    (ImageUnifierJPanel_4__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel_4__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageUnifierJPanel_4__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageUnifierJPanel_4__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ImageUnifierJPanel_4__u_fudgeItJButtonActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ImageUnifierJPanel_5 extends ActionListener
# jfield ImageUnifierJPanel_5 jouter
# jouter ImageUnifierJPanel_5 ImageUnifierJPanel
# jsig ImageUnifierJPanel_5__clinit -> i64
fn ImageUnifierJPanel_5__clinit ()
    returning i64
    return 0:i64
# jsig ImageUnifierJPanel_5__initFields i64 -> i64
fn ImageUnifierJPanel_5__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageUnifierJPanel_5__new_1 i64 -> i64
fn ImageUnifierJPanel_5__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ImageUnifierJPanel_5) (deref jsize_ImageUnifierJPanel_5))
    (ImageUnifierJPanel_5__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel_5__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageUnifierJPanel_5__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageUnifierJPanel_5__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ImageUnifierJPanel_5__u_columnsJTextFieldActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ImageUnifierJPanel_6 extends PropertyChangeListener
# jfield ImageUnifierJPanel_6 jouter
# jouter ImageUnifierJPanel_6 ImageUnifierJPanel
# jsig ImageUnifierJPanel_6__clinit -> i64
fn ImageUnifierJPanel_6__clinit ()
    returning i64
    return 0:i64
# jsig ImageUnifierJPanel_6__initFields i64 -> i64
fn ImageUnifierJPanel_6__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageUnifierJPanel_6__new_1 i64 -> i64
fn ImageUnifierJPanel_6__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ImageUnifierJPanel_6) (deref jsize_ImageUnifierJPanel_6))
    (ImageUnifierJPanel_6__uset_jouter (deref this) p_jouter)
    (PropertyChangeListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel_6__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageUnifierJPanel_6__m_propertyChange_1__pO__xPropertyChangeEvent i64 i64 -> i64
fn ImageUnifierJPanel_6__m_propertyChange_1__pO__xPropertyChangeEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ImageUnifierJPanel_6__u_columnsJTextFieldPropertyChange_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ImageUnifierJPanel_7 extends KeyAdapter
# jfield ImageUnifierJPanel_7 jouter
# jouter ImageUnifierJPanel_7 ImageUnifierJPanel
# jsig ImageUnifierJPanel_7__clinit -> i64
fn ImageUnifierJPanel_7__clinit ()
    returning i64
    return 0:i64
# jsig ImageUnifierJPanel_7__initFields i64 -> i64
fn ImageUnifierJPanel_7__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageUnifierJPanel_7__new_1 i64 -> i64
fn ImageUnifierJPanel_7__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ImageUnifierJPanel_7) (deref jsize_ImageUnifierJPanel_7))
    (ImageUnifierJPanel_7__uset_jouter (deref this) p_jouter)
    (KeyAdapter__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel_7__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageUnifierJPanel_7__m_keyPressed_1__pO__xAwtKeyEvent i64 i64 -> i64
fn ImageUnifierJPanel_7__m_keyPressed_1__pO__xAwtKeyEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ImageUnifierJPanel_7__u_columnsJTextFieldKeyPressed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig ImageUnifierJPanel_7__m_keyTyped_1__pO__xAwtKeyEvent i64 i64 -> i64
fn ImageUnifierJPanel_7__m_keyTyped_1__pO__xAwtKeyEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ImageUnifierJPanel_7__u_columnsJTextFieldKeyTyped_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ImageUnifierJPanel_8 extends ActionListener
# jfield ImageUnifierJPanel_8 jouter
# jouter ImageUnifierJPanel_8 ImageUnifierJPanel
# jsig ImageUnifierJPanel_8__clinit -> i64
fn ImageUnifierJPanel_8__clinit ()
    returning i64
    return 0:i64
# jsig ImageUnifierJPanel_8__initFields i64 -> i64
fn ImageUnifierJPanel_8__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageUnifierJPanel_8__new_1 i64 -> i64
fn ImageUnifierJPanel_8__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ImageUnifierJPanel_8) (deref jsize_ImageUnifierJPanel_8))
    (ImageUnifierJPanel_8__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel_8__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageUnifierJPanel_8__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageUnifierJPanel_8__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ImageUnifierJPanel_8__u_rowsJTextFieldActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ImageUnifierJPanel_9 extends ActionListener
# jfield ImageUnifierJPanel_9 jouter
# jouter ImageUnifierJPanel_9 ImageUnifierJPanel
# jsig ImageUnifierJPanel_9__clinit -> i64
fn ImageUnifierJPanel_9__clinit ()
    returning i64
    return 0:i64
# jsig ImageUnifierJPanel_9__initFields i64 -> i64
fn ImageUnifierJPanel_9__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageUnifierJPanel_9__new_1 i64 -> i64
fn ImageUnifierJPanel_9__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ImageUnifierJPanel_9) (deref jsize_ImageUnifierJPanel_9))
    (ImageUnifierJPanel_9__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel_9__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageUnifierJPanel_9__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageUnifierJPanel_9__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ImageUnifierJPanel_9__u_cellWidthJTextFieldActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ImageUnifierJPanel_10 extends ActionListener
# jfield ImageUnifierJPanel_10 jouter
# jouter ImageUnifierJPanel_10 ImageUnifierJPanel
# jsig ImageUnifierJPanel_10__clinit -> i64
fn ImageUnifierJPanel_10__clinit ()
    returning i64
    return 0:i64
# jsig ImageUnifierJPanel_10__initFields i64 -> i64
fn ImageUnifierJPanel_10__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageUnifierJPanel_10__new_1 i64 -> i64
fn ImageUnifierJPanel_10__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ImageUnifierJPanel_10) (deref jsize_ImageUnifierJPanel_10))
    (ImageUnifierJPanel_10__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel_10__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageUnifierJPanel_10__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageUnifierJPanel_10__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ImageUnifierJPanel_10__u_cellHeightJTextFieldActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ImageUnifierJPanel_11 extends ActionListener
# jfield ImageUnifierJPanel_11 jouter
# jouter ImageUnifierJPanel_11 ImageUnifierJPanel
# jsig ImageUnifierJPanel_11__clinit -> i64
fn ImageUnifierJPanel_11__clinit ()
    returning i64
    return 0:i64
# jsig ImageUnifierJPanel_11__initFields i64 -> i64
fn ImageUnifierJPanel_11__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageUnifierJPanel_11__new_1 i64 -> i64
fn ImageUnifierJPanel_11__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ImageUnifierJPanel_11) (deref jsize_ImageUnifierJPanel_11))
    (ImageUnifierJPanel_11__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel_11__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageUnifierJPanel_11__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageUnifierJPanel_11__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ImageUnifierJPanel_11__u_jButton2ActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jclass ImageUnifierJPanel_12 extends ActionListener
# jfield ImageUnifierJPanel_12 jouter
# jouter ImageUnifierJPanel_12 ImageUnifierJPanel
# jsig ImageUnifierJPanel_12__clinit -> i64
fn ImageUnifierJPanel_12__clinit ()
    returning i64
    return 0:i64
# jsig ImageUnifierJPanel_12__initFields i64 -> i64
fn ImageUnifierJPanel_12__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig ImageUnifierJPanel_12__new_1 i64 -> i64
fn ImageUnifierJPanel_12__new_1 (p_jouter)
    returning i64
    let p_jouter = (jI p_jouter)
    local this : i64 = (jnew (deref jcid_ImageUnifierJPanel_12) (deref jsize_ImageUnifierJPanel_12))
    (ImageUnifierJPanel_12__uset_jouter (deref this) p_jouter)
    (ActionListener__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (ImageUnifierJPanel_12__initFields (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig ImageUnifierJPanel_12__m_actionPerformed_1__pO__xActionEvent i64 i64 -> i64
fn ImageUnifierJPanel_12__m_actionPerformed_1__pO__xActionEvent (this p_evt)
    returning i64
    let this = (jI this)
    let p_evt = (jI p_evt)
    local l_evt : i64 = p_evt
    (ImageUnifierJPanel_12__u_jButtonOrderActionPerformed_1__hU__xActionEvent this (deref l_evt))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64

