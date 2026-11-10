// this file is @generated

/// Horizontal autoscaling of a ContainerApp, reconciled into a KEDA
/// `ScaledObject`.
///
/// Every target is optional and resolved by the operator, never written here:
/// an app that names no metric scales on CPU at
/// `DEFAULT_TARGET_CPU_UTILIZATION`, and `minReplicas: 0` without an HTTP
/// target scales on `DEFAULT_TARGET_HTTP_CONCURRENCY`.
#[derive(Clone, Debug, PartialEq)]
pub struct AutoscalingSpec {
    /// Most replicas the autoscaler may run. The quota reserves this many.
    pub max_replicas: i32,

    /// Fewest replicas kept running. Absent means 1. `0` lets the app scale to
    /// zero when it receives no HTTP traffic: its routes then go through the
    /// KEDA HTTP interceptor, which holds the first request while a replica
    /// starts.
    pub min_replicas: Option<i32>,

    /// Seconds without traffic before an app with `minReplicas: 0` is scaled to
    /// zero. Absent means KEDA's default, 300.
    pub scale_to_zero_after_seconds: Option<i32>,

    /// Target average CPU use per replica, in percent of the vCPU sold to the
    /// app (`resources.entitlement.cpu`).
    pub target_cpu_utilization: Option<i32>,

    /// Target concurrent HTTP requests per replica. Setting it routes the
    /// app's traffic through the KEDA HTTP interceptor, which counts them.
    pub target_http_concurrency: Option<i32>,

    /// Target average memory use per replica, in percent of the memory sold to
    /// the app (`resources.requests.memory`).
    pub target_memory_utilization: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AutoscalingSpec {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(max_replicas: i32) -> Self {
        Self {
            max_replicas,
            min_replicas: None,
            scale_to_zero_after_seconds: None,
            target_cpu_utilization: None,
            target_http_concurrency: None,
            target_memory_utilization: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `min_replicas`.
    #[must_use]
    pub fn min_replicas(mut self, min_replicas: impl Into<i32>) -> Self {
        self.min_replicas = Some(min_replicas.into());
        self
    }

    /// Sets `scale_to_zero_after_seconds`.
    #[must_use]
    pub fn scale_to_zero_after_seconds(
        mut self,
        scale_to_zero_after_seconds: impl Into<i32>,
    ) -> Self {
        self.scale_to_zero_after_seconds = Some(scale_to_zero_after_seconds.into());
        self
    }

    /// Sets `target_cpu_utilization`.
    #[must_use]
    pub fn target_cpu_utilization(mut self, target_cpu_utilization: impl Into<i32>) -> Self {
        self.target_cpu_utilization = Some(target_cpu_utilization.into());
        self
    }

    /// Sets `target_http_concurrency`.
    #[must_use]
    pub fn target_http_concurrency(mut self, target_http_concurrency: impl Into<i32>) -> Self {
        self.target_http_concurrency = Some(target_http_concurrency.into());
        self
    }

    /// Sets `target_memory_utilization`.
    #[must_use]
    pub fn target_memory_utilization(mut self, target_memory_utilization: impl Into<i32>) -> Self {
        self.target_memory_utilization = Some(target_memory_utilization.into());
        self
    }
}

impl crate::models::codec::Decode for AutoscalingSpec {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("maxReplicas")?;
        let field_1 = fields.optional("minReplicas")?;
        let field_2 = fields.optional("scaleToZeroAfterSeconds")?;
        let field_3 = fields.optional("targetCpuUtilization")?;
        let field_4 = fields.optional("targetHttpConcurrency")?;
        let field_5 = fields.optional("targetMemoryUtilization")?;
        let rest = fields.rest()?;
        Ok(Self {
            max_replicas: field_0,
            min_replicas: field_1,
            scale_to_zero_after_seconds: field_2,
            target_cpu_utilization: field_3,
            target_http_concurrency: field_4,
            target_memory_utilization: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AutoscalingSpec {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("maxReplicas", &self.max_replicas)?;
        crate::models::codec::put_some(out, "minReplicas", &self.min_replicas)?;
        crate::models::codec::put_some(
            out,
            "scaleToZeroAfterSeconds",
            &self.scale_to_zero_after_seconds,
        )?;
        crate::models::codec::put_some(out, "targetCpuUtilization", &self.target_cpu_utilization)?;
        crate::models::codec::put_some(
            out,
            "targetHttpConcurrency",
            &self.target_http_concurrency,
        )?;
        crate::models::codec::put_some(
            out,
            "targetMemoryUtilization",
            &self.target_memory_utilization,
        )?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AutoscalingSpec {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AutoscalingSpec {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
