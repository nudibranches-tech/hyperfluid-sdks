// this file is @generated

/// Live resource usage for a workstation pod. Every field is independently
/// nullable: a `null` means "couldn't be measured right now" (metrics-server
/// unavailable, exec failed, no limit set), not zero.
#[derive(Clone, Debug, Default, PartialEq)]
#[non_exhaustive]
pub struct DevWorkstationMetrics {
    /// Sum of container CPU limits, in millicores. `null` when no limit is set.
    pub cpu_limit_millicores: Option<i64>,

    /// CPU currently used, in millicores. From the metrics API when available,
    /// otherwise sampled from the container cgroup. `null` only when both fail.
    pub cpu_millicores: Option<i64>,

    /// Total bytes of the `/workspace` volume. `null` when the `df` exec failed.
    pub disk_total_bytes: Option<i64>,

    /// Bytes used on the `/workspace` volume. `null` when the `df` exec failed.
    pub disk_used_bytes: Option<i64>,

    /// Memory currently used, in bytes. From the metrics API when available,
    /// otherwise read from the container cgroup. `null` only when both fail.
    pub memory_bytes: Option<i64>,

    /// Sum of container memory limits, in bytes. `null` when no limit is set.
    pub memory_limit_bytes: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DevWorkstationMetrics {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            cpu_limit_millicores: None,
            cpu_millicores: None,
            disk_total_bytes: None,
            disk_used_bytes: None,
            memory_bytes: None,
            memory_limit_bytes: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DevWorkstationMetrics {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("cpu_limit_millicores")?;
        let field_1 = fields.optional("cpu_millicores")?;
        let field_2 = fields.optional("disk_total_bytes")?;
        let field_3 = fields.optional("disk_used_bytes")?;
        let field_4 = fields.optional("memory_bytes")?;
        let field_5 = fields.optional("memory_limit_bytes")?;
        let rest = fields.rest()?;
        Ok(Self {
            cpu_limit_millicores: field_0,
            cpu_millicores: field_1,
            disk_total_bytes: field_2,
            disk_used_bytes: field_3,
            memory_bytes: field_4,
            memory_limit_bytes: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DevWorkstationMetrics {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "cpu_limit_millicores", &self.cpu_limit_millicores)?;
        crate::models::codec::put_some(out, "cpu_millicores", &self.cpu_millicores)?;
        crate::models::codec::put_some(out, "disk_total_bytes", &self.disk_total_bytes)?;
        crate::models::codec::put_some(out, "disk_used_bytes", &self.disk_used_bytes)?;
        crate::models::codec::put_some(out, "memory_bytes", &self.memory_bytes)?;
        crate::models::codec::put_some(out, "memory_limit_bytes", &self.memory_limit_bytes)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DevWorkstationMetrics {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DevWorkstationMetrics {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
