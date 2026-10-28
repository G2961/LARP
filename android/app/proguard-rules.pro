# Нет своего кода для обфускации — оставляем дефолт.
# GoBackendLifecycle observes the bundled AAR's service destruction barrier.
-keepclassmembers class org.amnezia.awg.backend.GoBackend { *** vpnService; }
-keepclassmembers class org.amnezia.awg.backend.GoBackend$GhettoCompletableFuture { boolean isDone(); }
