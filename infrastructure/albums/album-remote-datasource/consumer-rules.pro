# Keep Ktor / kotlinx.serialization generated serializers for remote DTOs
-keepattributes *Annotation*, InnerClasses
-keepclassmembers class fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.remote.model.** {
    *** Companion;
}
-keepclasseswithmembers class fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.remote.model.** {
    kotlinx.serialization.KSerializer serializer(...);
}
