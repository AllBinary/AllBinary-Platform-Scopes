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
# jpackage org.allbinary.business.user.commerce.inventory.item
# jclass BasicItemValidation extends Validation
# jfield BasicItemValidation logUtil MAXWEIGHT MAXPRICE itemInterface
global BasicItemValidation__sinit = 0:i64
# jsig BasicItemValidation__clinit -> i64
fn BasicItemValidation__clinit ()
    returning i64
    if ((deref BasicItemValidation__sinit) != 0:i64)
        return 0:i64
    BasicItemValidation__sinit = 1:i64
    (Validation__clinit)
    return 0:i64
# jsig BasicItemValidation__initFields i64 -> i64
fn BasicItemValidation__initFields (this)
    returning i64
    let this = (jI this)
    (BasicItemValidation__uset_logUtil this (LogUtil__s_getInstance_0))
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItemValidation__uset_MAXWEIGHT this 14:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItemValidation__uset_MAXPRICE this 14:i64)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicItemValidation__init_1 i64 i64 -> i64
fn BasicItemValidation__init_1 (this p_itemInterface)
    returning i64
    let this = (jI this)
    let p_itemInterface = (jI p_itemInterface)
    local l_itemInterface : i64 = p_itemInterface
    (Validation__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (BasicItemValidation__initFields this)
    (BasicItemValidation__uset_itemInterface this (deref l_itemInterface))
    return 0:i64
# jsig BasicItemValidation__new_1 i64 -> i64
fn BasicItemValidation__new_1 (p_itemInterface)
    returning i64
    let p_itemInterface = (jI p_itemInterface)
    (BasicItemValidation__clinit)
    local this : i64 = (jnew (deref jcid_BasicItemValidation) (deref jsize_BasicItemValidation))
    (BasicItemValidation__init_1 (deref this) p_itemInterface)
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig BasicItemValidation__m_isValid_0 i64 -> i64
fn BasicItemValidation__m_isValid_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        if (jt (jb ((jt (jb ((jt (jb ((jm_getId_0 (BasicItemValidation__uget_itemInterface this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getId_0 (BasicItemValidation__uget_itemInterface this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getId_0 (BasicItemValidation__uget_itemInterface this))) > (AbSqlData__sget_MAXNUM)))))))
            return 0:i64
        local l_stringValidationUtil : i64 = (StringValidationUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((jm_getId_0 (BasicItemValidation__uget_itemInterface this)) != 0:i64))) and (jt (jnot (jm_isNumber_1__hS (deref l_stringValidationUtil) (jm_getId_0 (BasicItemValidation__uget_itemInterface this))))))))
            return 0:i64
        if (jt (jb ((jt (jb ((jt (jb ((jm_getNumber_0 (BasicItemValidation__uget_itemInterface this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getNumber_0 (BasicItemValidation__uget_itemInterface this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getNumber_0 (BasicItemValidation__uget_itemInterface this))) > (AbSqlData__sget_MAXNUM)))))))
            return 0:i64
        if (jt (jb ((jt (jb ((jm_getNumber_0 (BasicItemValidation__uget_itemInterface this)) != 0:i64))) and (jt (jnot (jm_isNumber_1__hS (deref l_stringValidationUtil) (jm_getNumber_0 (BasicItemValidation__uget_itemInterface this))))))))
            return 0:i64
        if (jt (jb ((jt (jb ((jt (jb ((jm_getInBaskets_0 (BasicItemValidation__uget_itemInterface this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getInBaskets_0 (BasicItemValidation__uget_itemInterface this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getInBaskets_0 (BasicItemValidation__uget_itemInterface this))) > (AbSqlData__sget_MAXNUM)))))))
            return 0:i64
        if (jt (jb ((jt (jb ((jm_getInBaskets_0 (BasicItemValidation__uget_itemInterface this)) != 0:i64))) and (jt (jnot (jm_isNumber_1__hS (deref l_stringValidationUtil) (jm_getInBaskets_0 (BasicItemValidation__uget_itemInterface this))))))))
            return 0:i64
        if (jt (jb ((jt (jb ((jt (jb ((jm_getWeight_0 (BasicItemValidation__uget_itemInterface this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getWeight_0 (BasicItemValidation__uget_itemInterface this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getWeight_0 (BasicItemValidation__uget_itemInterface this))) > (BasicItemValidation__uget_MAXWEIGHT this)))))))
            return 0:i64
        if (jt (jb ((jt (jb ((jm_getWeight_0 (BasicItemValidation__uget_itemInterface this)) != 0:i64))) and (jt (jnot (jm_isNumber_1__hS (deref l_stringValidationUtil) (jm_getWeight_0 (BasicItemValidation__uget_itemInterface this))))))))
            return 0:i64
        if (jt (jb ((jt (jb ((jt (jb ((jm_getEnabled_0 (BasicItemValidation__uget_itemInterface this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getEnabled_0 (BasicItemValidation__uget_itemInterface this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getEnabled_0 (BasicItemValidation__uget_itemInterface this))) > (AbSqlData__sget_MAXSTRING)))))))
            return 0:i64
        if (jt (jb ((jt (jb ((jt (jb ((jm_getNewOrUsed_0 (BasicItemValidation__uget_itemInterface this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getNewOrUsed_0 (BasicItemValidation__uget_itemInterface this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getNewOrUsed_0 (BasicItemValidation__uget_itemInterface this))) > (AbSqlData__sget_MAXSTRING)))))))
            return 0:i64
        if (jt (jb ((jt (jb ((jt (jb ((jm_getSummary_0 (BasicItemValidation__uget_itemInterface this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getSummary_0 (BasicItemValidation__uget_itemInterface this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getSummary_0 (BasicItemValidation__uget_itemInterface this))) > (AbSqlData__sget_MAXSTRING)))))))
            return 0:i64
        if (jt (jb ((jt (jb ((jt (jb ((jm_getDescription_0 (BasicItemValidation__uget_itemInterface this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getDescription_0 (BasicItemValidation__uget_itemInterface this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getDescription_0 (BasicItemValidation__uget_itemInterface this))) > (AbSqlData__sget_MAXBLOB)))))))
            return 0:i64
        if (jt (jb ((jt (jb ((jt (jb ((jm_getKeywords_0 (BasicItemValidation__uget_itemInterface this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getKeywords_0 (BasicItemValidation__uget_itemInterface this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getKeywords_0 (BasicItemValidation__uget_itemInterface this))) > (AbSqlData__sget_MAXSTRING)))))))
            return 0:i64
        if (jt (jb ((jt (jb ((jt (jb ((jm_getCategory_0 (BasicItemValidation__uget_itemInterface this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getCategory_0 (BasicItemValidation__uget_itemInterface this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getCategory_0 (BasicItemValidation__uget_itemInterface this))) > (AbSqlData__sget_MAXSTRING)))))))
            return 0:i64
        if (jt (jb ((jt (jb ((jt (jb ((jm_getType_0 (BasicItemValidation__uget_itemInterface this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getType_0 (BasicItemValidation__uget_itemInterface this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getType_0 (BasicItemValidation__uget_itemInterface this))) > (AbSqlData__sget_MAXSTRING)))))))
            return 0:i64
        if (jt (jb ((jt (jb ((jm_getPrice_0 (BasicItemValidation__uget_itemInterface this)) == 0:i64))) or (jt (jnot (jm_isValid_0 (jm_getPrice_0 (BasicItemValidation__uget_itemInterface this))))))))
            return 0:i64
        if (jt (jb ((jt (jb ((jt (jb ((jm_getCustoms_0 (BasicItemValidation__uget_itemInterface this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getCustoms_0 (BasicItemValidation__uget_itemInterface this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getCustoms_0 (BasicItemValidation__uget_itemInterface this))) > (AbSqlData__sget_MAXNUM)))))))
            return 0:i64
        if (jt (jb ((jt (jb ((jt (jb ((jm_getDownloads_0 (BasicItemValidation__uget_itemInterface this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getDownloads_0 (BasicItemValidation__uget_itemInterface this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getDownloads_0 (BasicItemValidation__uget_itemInterface this))) > (AbSqlData__sget_MAXNUM)))))))
            return 0:i64
        if (jt (jb ((jt (jb ((jt (jb ((jm_getGroups_0 (BasicItemValidation__uget_itemInterface this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getGroups_0 (BasicItemValidation__uget_itemInterface this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getGroups_0 (BasicItemValidation__uget_itemInterface this))) > (AbSqlData__sget_MAXNUM)))))))
            return 0:i64
        if (jt (jb ((jt (jb ((jt (jb ((jm_getOptions_0 (BasicItemValidation__uget_itemInterface this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getOptions_0 (BasicItemValidation__uget_itemInterface this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getOptions_0 (BasicItemValidation__uget_itemInterface this))) > (AbSqlData__sget_MAXNUM)))))))
            return 0:i64
        if (jt (jb ((jt (jb ((jt (jb ((jm_getPermissions_0 (BasicItemValidation__uget_itemInterface this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getPermissions_0 (BasicItemValidation__uget_itemInterface this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getPermissions_0 (BasicItemValidation__uget_itemInterface this))) > (AbSqlData__sget_MAXNUM)))))))
            return 0:i64
        if (jt (jb ((jt (jb ((jt (jb ((jm_getSpecials_0 (BasicItemValidation__uget_itemInterface this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getSpecials_0 (BasicItemValidation__uget_itemInterface this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getSpecials_0 (BasicItemValidation__uget_itemInterface this))) > (AbSqlData__sget_MAXNUM)))))))
            return 0:i64
        return 1:i64
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (BasicItemValidation__uget_logUtil this) (jr_str "Failed to validate form") this (jgetf_IS_VALID (BasicItemValidation__uget_commonStrings this)) (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return 0:i64
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicItemValidation__m_validationInfo_0 i64 -> i64
fn BasicItemValidation__m_validationInfo_0 (this)
    returning i64
    let this = (jI this)
    loop ()
        local l_stringBuffer : i64 = (StringMaker__new_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((jt (jb ((jm_getId_0 (BasicItemValidation__uget_itemInterface this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getId_0 (BasicItemValidation__uget_itemInterface this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getId_0 (BasicItemValidation__uget_itemInterface this))) > (AbSqlData__sget_MAXNUM)))))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Id is invalid. Must be number < ") (jr_strOfLong (AbSqlData__sget_MAXNUM))) (jr_str " and > 0 digits.<br />")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        local l_stringValidationUtil : i64 = (StringValidationUtil__s_getInstance_0)
        if ((deref jexc) != 0:i64)
            break;
        if (jt (jb ((jt (jb ((jm_getId_0 (BasicItemValidation__uget_itemInterface this)) != 0:i64))) and (jt (jnot (jm_isNumber_1__hS (deref l_stringValidationUtil) (jm_getId_0 (BasicItemValidation__uget_itemInterface this))))))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Id is invalid. Must be > 0.<br />"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jb ((jt (jb ((jm_getNumber_0 (BasicItemValidation__uget_itemInterface this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getNumber_0 (BasicItemValidation__uget_itemInterface this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getNumber_0 (BasicItemValidation__uget_itemInterface this))) > (AbSqlData__sget_MAXNUM)))))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Number of items is invalid. Must be number < ") (jr_strOfLong (AbSqlData__sget_MAXNUM))) (jr_str " and > 0 digits.<br />")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jb ((jm_getNumber_0 (BasicItemValidation__uget_itemInterface this)) != 0:i64))) and (jt (jnot (jm_isNumber_1__hS (deref l_stringValidationUtil) (jm_getNumber_0 (BasicItemValidation__uget_itemInterface this))))))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Number of items value is not a valid number.<br />"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jb ((jt (jb ((jm_getInBaskets_0 (BasicItemValidation__uget_itemInterface this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getInBaskets_0 (BasicItemValidation__uget_itemInterface this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getInBaskets_0 (BasicItemValidation__uget_itemInterface this))) > (AbSqlData__sget_MAXNUM)))))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Number in baskets is invalid. Must be < ") (jr_strOfLong (AbSqlData__sget_MAXNUM))) (jr_str " and > 0 digits.<br />")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jb ((jm_getInBaskets_0 (BasicItemValidation__uget_itemInterface this)) != 0:i64))) and (jt (jnot (jm_isNumber_1__hS (deref l_stringValidationUtil) (jm_getInBaskets_0 (BasicItemValidation__uget_itemInterface this))))))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "In Baskets value is not a valid number.<br />"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jb ((jt (jb ((jm_getWeight_0 (BasicItemValidation__uget_itemInterface this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getWeight_0 (BasicItemValidation__uget_itemInterface this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getWeight_0 (BasicItemValidation__uget_itemInterface this))) > (BasicItemValidation__uget_MAXWEIGHT this)))))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Weight value is invalid. Must be < ") (jr_strOfLong (BasicItemValidation__uget_MAXWEIGHT this))) (jr_str " and > 0 digits.<br />")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jb ((jm_getWeight_0 (BasicItemValidation__uget_itemInterface this)) != 0:i64))) and (jt (jnot (jm_isNumber_1__hS (deref l_stringValidationUtil) (jm_getWeight_0 (BasicItemValidation__uget_itemInterface this))))))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_str "Weight value is not a valid number.<br />"))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jb ((jt (jb ((jm_getEnabled_0 (BasicItemValidation__uget_itemInterface this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getEnabled_0 (BasicItemValidation__uget_itemInterface this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getEnabled_0 (BasicItemValidation__uget_itemInterface this))) > (AbSqlData__sget_MAXSTRING)))))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "For Sale value is invalid. Must be < ") (jr_strOfLong (AbSqlData__sget_MAXSTRING))) (jr_str " and > 0 characters long.<br />")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jb ((jt (jb ((jm_getNewOrUsed_0 (BasicItemValidation__uget_itemInterface this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getNewOrUsed_0 (BasicItemValidation__uget_itemInterface this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getNewOrUsed_0 (BasicItemValidation__uget_itemInterface this))) > (AbSqlData__sget_MAXSTRING)))))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "New Or Used value is invalid. Must be < ") (jr_strOfLong (AbSqlData__sget_MAXSTRING))) (jr_str " and > 0 characters long.<br />")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jb ((jt (jb ((jm_getSummary_0 (BasicItemValidation__uget_itemInterface this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getSummary_0 (BasicItemValidation__uget_itemInterface this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getSummary_0 (BasicItemValidation__uget_itemInterface this))) > (AbSqlData__sget_MAXSTRING)))))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Summary value is invalid. Must be < ") (jr_strOfLong (AbSqlData__sget_MAXSTRING))) (jr_str " and > 0 characters long.<br />")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jb ((jt (jb ((jm_getDescription_0 (BasicItemValidation__uget_itemInterface this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getDescription_0 (BasicItemValidation__uget_itemInterface this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getDescription_0 (BasicItemValidation__uget_itemInterface this))) > (AbSqlData__sget_MAXBLOB)))))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Description value is invalid. Must be < ") (jr_strOfLong (AbSqlData__sget_MAXBLOB))) (jr_str " and > 0 characters long.<br />")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jb ((jt (jb ((jm_getKeywords_0 (BasicItemValidation__uget_itemInterface this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getKeywords_0 (BasicItemValidation__uget_itemInterface this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getKeywords_0 (BasicItemValidation__uget_itemInterface this))) > (AbSqlData__sget_MAXSTRING)))))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Keywords value is invalid. Must be < ") (jr_strOfLong (AbSqlData__sget_MAXSTRING))) (jr_str " and > 0 characters long.<br />")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jb ((jt (jb ((jm_getCategory_0 (BasicItemValidation__uget_itemInterface this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getCategory_0 (BasicItemValidation__uget_itemInterface this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getCategory_0 (BasicItemValidation__uget_itemInterface this))) > (AbSqlData__sget_MAXSTRING)))))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Category value is invalid. Must be < ") (jr_strOfLong (AbSqlData__sget_MAXSTRING))) (jr_str " and > 0 characters long.<br />")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jb ((jt (jb ((jm_getType_0 (BasicItemValidation__uget_itemInterface this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getType_0 (BasicItemValidation__uget_itemInterface this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getType_0 (BasicItemValidation__uget_itemInterface this))) > (AbSqlData__sget_MAXSTRING)))))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Type value is invalid. Must be < ") (jr_strOfLong (AbSqlData__sget_MAXSTRING))) (jr_str " and > 0 characters long.<br />")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jb ((jm_getPrice_0 (BasicItemValidation__uget_itemInterface this)) == 0:i64))) or (jt (jnot (jm_isValid_0 (jm_getPrice_0 (BasicItemValidation__uget_itemInterface this))))))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Price value is invalid. Must be < ") (jr_strOfLong (BasicItemValidation__uget_MAXPRICE this))) (jr_str " and > 0 in length.<br />")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jb ((jt (jb ((jm_getCustoms_0 (BasicItemValidation__uget_itemInterface this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getCustoms_0 (BasicItemValidation__uget_itemInterface this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getCustoms_0 (BasicItemValidation__uget_itemInterface this))) > (AbSqlData__sget_MAXNUM)))))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Custom items value is invalid. Must be number < ") (jr_strOfLong (AbSqlData__sget_MAXNUM))) (jr_str " and > 0 digits.<br />")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jb ((jt (jb ((jm_getDownloads_0 (BasicItemValidation__uget_itemInterface this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getDownloads_0 (BasicItemValidation__uget_itemInterface this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getDownloads_0 (BasicItemValidation__uget_itemInterface this))) > (AbSqlData__sget_MAXNUM)))))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Downloadable item value is invalid. Must be number < ") (jr_strOfLong (AbSqlData__sget_MAXNUM))) (jr_str " and > 0 digits.<br />")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jb ((jt (jb ((jm_getGroups_0 (BasicItemValidation__uget_itemInterface this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getGroups_0 (BasicItemValidation__uget_itemInterface this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getGroups_0 (BasicItemValidation__uget_itemInterface this))) > (AbSqlData__sget_MAXNUM)))))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Group item value is invalid. Must be number < ") (jr_strOfLong (AbSqlData__sget_MAXNUM))) (jr_str " and > 0 digits.<br />")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jb ((jt (jb ((jm_getOptions_0 (BasicItemValidation__uget_itemInterface this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getOptions_0 (BasicItemValidation__uget_itemInterface this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getOptions_0 (BasicItemValidation__uget_itemInterface this))) > (AbSqlData__sget_MAXNUM)))))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Option item value is invalid. Must be number < ") (jr_strOfLong (AbSqlData__sget_MAXNUM))) (jr_str " and > 0 digits.<br />")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jb ((jt (jb ((jm_getPermissions_0 (BasicItemValidation__uget_itemInterface this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getPermissions_0 (BasicItemValidation__uget_itemInterface this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getPermissions_0 (BasicItemValidation__uget_itemInterface this))) > (AbSqlData__sget_MAXNUM)))))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Permission item value is invalid. Must be number < ") (jr_strOfLong (AbSqlData__sget_MAXNUM))) (jr_str " and > 0 digits.<br />")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        if (jt (jb ((jt (jb ((jt (jb ((jm_getSpecials_0 (BasicItemValidation__uget_itemInterface this)) == 0:i64))) or (jt (jb ((jm_length_0 (jm_getSpecials_0 (BasicItemValidation__uget_itemInterface this))) < 1:i64)))))) or (jt (jb ((jm_length_0 (jm_getSpecials_0 (BasicItemValidation__uget_itemInterface this))) > (AbSqlData__sget_MAXNUM)))))))
            (jm_append_1__hS (deref l_stringBuffer) (jr_concat (jr_concat (jr_str "Special item value is invalid. Must be number < ") (jr_strOfLong (AbSqlData__sget_MAXNUM))) (jr_str " and > 0 digits.<br />")))
            if ((deref jexc) != 0:i64)
                break;
            _;
        return (jm_toString_0 (deref l_stringBuffer))
    if (((deref jexc) != 0:i64) and (jr_catch (deref jcid_Exception)))
        local l_e : i64 = (deref jexc)
        jexc = 0:i64
        if (jt (jm_contains_1__hU (LogConfigTypes__sget_LOGGING) (jgetf_SQLTAGSERROR (LogConfigTypeFactory__s_getInstance_0))))
            (jm_put_4__hSOSU (BasicItemValidation__uget_logUtil this) (jr_str "Failed to generate validation error info") this (jr_str "validationInfo()") (deref l_e))
            if ((deref jexc) != 0:i64)
                return 0:i64
            _;
        return (jr_str "Error Validating Form")
    if ((deref jexc) != 0:i64)
        return 0:i64
    return 0:i64
# jsig BasicItemValidation__m_toValidationInfoDoc_0 i64 -> i64
fn BasicItemValidation__m_toValidationInfoDoc_0 (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig BasicItemValidation__m_toValidationInfoNode_1__pO__xDocument i64 i64 -> i64
fn BasicItemValidation__m_toValidationInfoNode_1__pO__xDocument (this p_document)
    returning i64
    let this = (jI this)
    let p_document = (jI p_document)
    local l_document : i64 = p_document
    return 0:i64

