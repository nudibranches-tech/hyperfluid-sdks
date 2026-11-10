// this file is @generated

/// Per-project usage rollup within the registry (counts + best-effort size).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RegistryProjectUsageResponse {
    /// Best-effort sum of manifest sizes (`config + layers`) across this
    /// project's tags, in bytes. **Approximate** — see
    /// [`byte_usage_pending`](RegistryUsageResponse::byte_usage_pending).
    pub approximate_size_bytes: i64,

    /// The `<project-name>` segment.
    pub project: String,

    /// Number of repositories under this project (the caller can pull from).
    pub repository_count: i64,

    /// Total number of tags across this project's repositories.
    pub tag_count: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RegistryProjectUsageResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        approximate_size_bytes: i64,
        project: impl Into<String>,
        repository_count: i64,
        tag_count: i64,
    ) -> Self {
        Self {
            approximate_size_bytes,
            project: project.into(),
            repository_count,
            tag_count,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RegistryProjectUsageResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("approximate_size_bytes")?;
        let field_1 = fields.required("project")?;
        let field_2 = fields.required("repository_count")?;
        let field_3 = fields.required("tag_count")?;
        let rest = fields.rest()?;
        Ok(Self {
            approximate_size_bytes: field_0,
            project: field_1,
            repository_count: field_2,
            tag_count: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RegistryProjectUsageResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("approximate_size_bytes", &self.approximate_size_bytes)?;
        out.put("project", &self.project)?;
        out.put("repository_count", &self.repository_count)?;
        out.put("tag_count", &self.tag_count)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RegistryProjectUsageResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RegistryProjectUsageResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
