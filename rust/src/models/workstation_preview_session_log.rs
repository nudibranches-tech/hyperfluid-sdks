// this file is @generated

/// Audit payload for a preview session opened while the organization is in
/// audit mode with `PreviewPosture::Record`.
///
/// The preview forwards arbitrary HTTP and WebSocket traffic to a port the
/// user chose, so its contents are outside every tap this feature installs.
/// What is recordable, and what a reviewer needs, is that the channel was
/// opened at all.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct WorkstationPreviewSessionLog {
    /// Port the preview was authorized for.
    pub port: i32,

    /// See [`WorkstationAgentRequestLog::resource_id`].
    pub resource_id: String,

    /// Lifetime of the capability minted, in seconds. The preview cookie is
    /// the capability and the proxy re-runs no live check, so this is how long
    /// the unrecorded channel stayed open at most.
    pub ttl_seconds: i64,

    pub workstation_id: uuid::Uuid,

    pub workstation_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WorkstationPreviewSessionLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        port: i32,
        resource_id: impl Into<String>,
        ttl_seconds: i64,
        workstation_id: uuid::Uuid,
        workstation_name: impl Into<String>,
    ) -> Self {
        Self {
            port,
            resource_id: resource_id.into(),
            ttl_seconds,
            workstation_id,
            workstation_name: workstation_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for WorkstationPreviewSessionLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("port")?;
        let field_1 = fields.required("resource_id")?;
        let field_2 = fields.required("ttl_seconds")?;
        let field_3 = fields.required("workstation_id")?;
        let field_4 = fields.required("workstation_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            port: field_0,
            resource_id: field_1,
            ttl_seconds: field_2,
            workstation_id: field_3,
            workstation_name: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for WorkstationPreviewSessionLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("port", &self.port)?;
        out.put("resource_id", &self.resource_id)?;
        out.put("ttl_seconds", &self.ttl_seconds)?;
        out.put("workstation_id", &self.workstation_id)?;
        out.put("workstation_name", &self.workstation_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for WorkstationPreviewSessionLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for WorkstationPreviewSessionLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
