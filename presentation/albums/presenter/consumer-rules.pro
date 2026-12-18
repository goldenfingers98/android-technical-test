# Keep @Serializable Navigation 3 NavKey destinations
-keepattributes *Annotation*, InnerClasses
-keepclassmembers class fr.leboncoin.androidrecruitmenttestapp.presenter.albums.** {
    *** Companion;
}
-keepclasseswithmembers class fr.leboncoin.androidrecruitmenttestapp.presenter.albums.** {
    kotlinx.serialization.KSerializer serializer(...);
}
