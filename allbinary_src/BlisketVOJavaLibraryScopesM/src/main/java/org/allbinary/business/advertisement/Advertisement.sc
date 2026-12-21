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
# jpackage org.allbinary.business.advertisement
# jclass Advertisement extends Object implements AdvertisementInterface
# jfield Advertisement artist artistLink title dateAdded directory framedLink rank listPrice ourPrice image product thumbnail displayInBrowserContraintsInterface
global Advertisement__sinit = 0:i64
# jsig Advertisement__clinit -> i64
fn Advertisement__clinit ()
    returning i64
    if ((deref Advertisement__sinit) != 0:i64)
        return 0:i64
    Advertisement__sinit = 1:i64
    (Object__clinit)
    return 0:i64
# jsig Advertisement__initFields i64 -> i64
fn Advertisement__initFields (this)
    returning i64
    let this = (jI this)
    return 0:i64
# jsig Advertisement__init_0 i64 -> i64
fn Advertisement__init_0 (this)
    returning i64
    let this = (jI this)
    (Object__init_0 this)
    if ((deref jexc) != 0:i64)
        return 0:i64
    (Advertisement__initFields this)
    (Advertisement__uset_displayInBrowserContraintsInterface this 0:i64)
    return 0:i64
# jsig Advertisement__new_0 -> i64
fn Advertisement__new_0 ()
    returning i64
    (Advertisement__clinit)
    local this : i64 = (jnew (deref jcid_Advertisement) (deref jsize_Advertisement))
    (Advertisement__init_0 (deref this))
    if ((deref jexc) != 0:i64)
        return 0:i64
    return (deref this)
# jsig Advertisement__m_getArtist_0 i64 -> i64
fn Advertisement__m_getArtist_0 (this)
    returning i64
    let this = (jI this)
    return (Advertisement__uget_artist this)
# jsig Advertisement__m_setArtist_1__pS i64 i64 -> i64
fn Advertisement__m_setArtist_1__pS (this p_artist)
    returning i64
    let this = (jI this)
    let p_artist = (jI p_artist)
    local l_artist : i64 = p_artist
    (Advertisement__uset_artist this (deref l_artist))
    return 0:i64
# jsig Advertisement__m_getArtistLink_0 i64 -> i64
fn Advertisement__m_getArtistLink_0 (this)
    returning i64
    let this = (jI this)
    return (Advertisement__uget_artistLink this)
# jsig Advertisement__m_setArtistLink_1__pS i64 i64 -> i64
fn Advertisement__m_setArtistLink_1__pS (this p_artistLink)
    returning i64
    let this = (jI this)
    let p_artistLink = (jI p_artistLink)
    local l_artistLink : i64 = p_artistLink
    (Advertisement__uset_artistLink this (deref l_artistLink))
    return 0:i64
# jsig Advertisement__m_getTitle_0 i64 -> i64
fn Advertisement__m_getTitle_0 (this)
    returning i64
    let this = (jI this)
    return (Advertisement__uget_title this)
# jsig Advertisement__m_setTitle_1__pS i64 i64 -> i64
fn Advertisement__m_setTitle_1__pS (this p_title)
    returning i64
    let this = (jI this)
    let p_title = (jI p_title)
    local l_title : i64 = p_title
    (Advertisement__uset_title this (deref l_title))
    return 0:i64
# jsig Advertisement__m_getDateAdded_0 i64 -> i64
fn Advertisement__m_getDateAdded_0 (this)
    returning i64
    let this = (jI this)
    return (Advertisement__uget_dateAdded this)
# jsig Advertisement__m_setDateAdded_1__pS i64 i64 -> i64
fn Advertisement__m_setDateAdded_1__pS (this p_dateAdded)
    returning i64
    let this = (jI this)
    let p_dateAdded = (jI p_dateAdded)
    local l_dateAdded : i64 = p_dateAdded
    (Advertisement__uset_dateAdded this (deref l_dateAdded))
    return 0:i64
# jsig Advertisement__m_getDirectory_0 i64 -> i64
fn Advertisement__m_getDirectory_0 (this)
    returning i64
    let this = (jI this)
    return (Advertisement__uget_directory this)
# jsig Advertisement__m_setDirectory_1__pS i64 i64 -> i64
fn Advertisement__m_setDirectory_1__pS (this p_directory)
    returning i64
    let this = (jI this)
    let p_directory = (jI p_directory)
    local l_directory : i64 = p_directory
    (Advertisement__uset_directory this (deref l_directory))
    return 0:i64
# jsig Advertisement__m_getFramedLink_0 i64 -> i64
fn Advertisement__m_getFramedLink_0 (this)
    returning i64
    let this = (jI this)
    return (Advertisement__uget_framedLink this)
# jsig Advertisement__m_setFramedLink_1__pS i64 i64 -> i64
fn Advertisement__m_setFramedLink_1__pS (this p_framedLink)
    returning i64
    let this = (jI this)
    let p_framedLink = (jI p_framedLink)
    local l_framedLink : i64 = p_framedLink
    (Advertisement__uset_framedLink this (deref l_framedLink))
    return 0:i64
# jsig Advertisement__m_getListPrice_0 i64 -> i64
fn Advertisement__m_getListPrice_0 (this)
    returning i64
    let this = (jI this)
    return (Advertisement__uget_listPrice this)
# jsig Advertisement__m_setListPrice_1__pO__xMoney i64 i64 -> i64
fn Advertisement__m_setListPrice_1__pO__xMoney (this p_listPrice)
    returning i64
    let this = (jI this)
    let p_listPrice = (jI p_listPrice)
    local l_listPrice : i64 = p_listPrice
    (Advertisement__uset_listPrice this (deref l_listPrice))
    return 0:i64
# jsig Advertisement__m_getOurPrice_0 i64 -> i64
fn Advertisement__m_getOurPrice_0 (this)
    returning i64
    let this = (jI this)
    return (Advertisement__uget_ourPrice this)
# jsig Advertisement__m_setOurPrice_1__pO__xMoney i64 i64 -> i64
fn Advertisement__m_setOurPrice_1__pO__xMoney (this p_ourPrice)
    returning i64
    let this = (jI this)
    let p_ourPrice = (jI p_ourPrice)
    local l_ourPrice : i64 = p_ourPrice
    (Advertisement__uset_ourPrice this (deref l_ourPrice))
    return 0:i64
# jsig Advertisement__m_getRank_0 i64 -> i64
fn Advertisement__m_getRank_0 (this)
    returning i64
    let this = (jI this)
    return (Advertisement__uget_rank this)
# jsig Advertisement__m_setRank_1__pI i64 i64 -> i64
fn Advertisement__m_setRank_1__pI (this p_rank)
    returning i64
    let this = (jI this)
    let p_rank = (jI p_rank)
    local l_rank : i64 = p_rank
    (Advertisement__uset_rank this (deref l_rank))
    return 0:i64
# jsig Advertisement__m_getImage_0 i64 -> i64
fn Advertisement__m_getImage_0 (this)
    returning i64
    let this = (jI this)
    return (Advertisement__uget_image this)
# jsig Advertisement__m_setImage_1__pO__xAdvertisementImageInterface i64 i64 -> i64
fn Advertisement__m_setImage_1__pO__xAdvertisementImageInterface (this p_image)
    returning i64
    let this = (jI this)
    let p_image = (jI p_image)
    local l_image : i64 = p_image
    (Advertisement__uset_image this (deref l_image))
    return 0:i64
# jsig Advertisement__m_getProduct_0 i64 -> i64
fn Advertisement__m_getProduct_0 (this)
    returning i64
    let this = (jI this)
    return (Advertisement__uget_product this)
# jsig Advertisement__m_setProduct_1__pO__xAdvertisementProductInterface i64 i64 -> i64
fn Advertisement__m_setProduct_1__pO__xAdvertisementProductInterface (this p_product)
    returning i64
    let this = (jI this)
    let p_product = (jI p_product)
    local l_product : i64 = p_product
    (Advertisement__uset_product this (deref l_product))
    return 0:i64
# jsig Advertisement__m_getThumbnail_0 i64 -> i64
fn Advertisement__m_getThumbnail_0 (this)
    returning i64
    let this = (jI this)
    return (Advertisement__uget_thumbnail this)
# jsig Advertisement__m_setThumbnail_1__pO__xAdvertisementThumbnailInterface i64 i64 -> i64
fn Advertisement__m_setThumbnail_1__pO__xAdvertisementThumbnailInterface (this p_thumbnail)
    returning i64
    let this = (jI this)
    let p_thumbnail = (jI p_thumbnail)
    local l_thumbnail : i64 = p_thumbnail
    (Advertisement__uset_thumbnail this (deref l_thumbnail))
    return 0:i64
# jsig Advertisement__m_getDisplayInBrowserContraintsInterface_0 i64 -> i64
fn Advertisement__m_getDisplayInBrowserContraintsInterface_0 (this)
    returning i64
    let this = (jI this)
    return (Advertisement__uget_displayInBrowserContraintsInterface this)

