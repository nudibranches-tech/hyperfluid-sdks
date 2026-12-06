// this file is @generated

/// The sandbox's live usage against the limits of its size. A field is
/// `null` when it could not be measured (no metrics-server, a failed exec, no
/// limit set); a CPU of 0 is an idle sandbox.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CodeSessionResources {
    pub cpu_limit_millicores: Option<i64>,

    /// CPU used, summed over the pod's containers.
    pub cpu_millicores: Option<i64>,

    pub disk_total_bytes: Option<i64>,

    /// Used and total size of the workspace volume.
    pub disk_used_bytes: Option<i64>,

    /// When the sandbox was measured; readings are shared for a few seconds.
    pub measured_at: chrono::DateTime<chrono::Utc>,

    /// Memory used, summed over the pod's containers.
    pub memory_bytes: Option<i64>,

    pub memory_limit_bytes: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeSessionResources {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(measured_at: chrono::DateTime<chrono::Utc>) -> Self {
        Self {
            cpu_limit_millicores: None,
            cpu_millicores: None,
            disk_total_bytes: None,
            disk_used_bytes: None,
            measured_at,
            memory_bytes: None,
            memory_limit_bytes: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CodeSessionResources {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("cpu_limit_millicores")?;
        let field_1 = fields.optional("cpu_millicores")?;
        let field_2 = fields.optional("disk_total_bytes")?;
        let field_3 = fields.optional("disk_used_bytes")?;
        let field_4 = fields.required("measured_at")?;
        let field_5 = fields.optional("memory_bytes")?;
        let field_6 = fields.optional("memory_limit_bytes")?;
        let rest = fields.rest()?;
        Ok(Self {
            cpu_limit_millicores: field_0,
            cpu_millicores: field_1,
            disk_total_bytes: field_2,
            disk_used_bytes: field_3,
            measured_at: field_4,
            memory_bytes: field_5,
            memory_limit_bytes: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeSessionResources {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "cpu_limit_millicores", &self.cpu_limit_millicores)?;
        crate::models::codec::put_some(out, "cpu_millicores", &self.cpu_millicores)?;
        crate::models::codec::put_some(out, "disk_total_bytes", &self.disk_total_bytes)?;
        crate::models::codec::put_some(out, "disk_used_bytes", &self.disk_used_bytes)?;
        out.put("measured_at", &self.measured_at)?;
        crate::models::codec::put_some(out, "memory_bytes", &self.memory_bytes)?;
        crate::models::codec::put_some(out, "memory_limit_bytes", &self.memory_limit_bytes)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeSessionResources {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeSessionResources {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
