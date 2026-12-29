// this file is @generated
use super::registry_project_usage_response::RegistryProjectUsageResponse;

/// The per-harbor registry usage / quota read model.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RegistryUsageResponse {
    /// Best-effort total size in bytes (`Σ config + layers` over visible tags).
    /// **Approximate** — see `byte_usage_pending`.
    pub approximate_size_bytes: i64,

    /// `true` while byte-level usage is approximate: it is summed from the manifests the caller can
    /// see, and a layer shared by two projects counts twice. Show the size as approximate while
    /// this is `true`.
    pub byte_usage_pending: bool,

    /// The quota enforced on the registry's storage, in bytes, whether set on
    /// the registry or inherited. `null` when none is enforced, or when it
    /// could not be read.
    pub effective_quota_bytes: Option<i64>,

    /// Per-project rollup.
    pub projects: Vec<RegistryProjectUsageResponse>,

    /// The quota set on this registry, in GB. `null` means it inherits one:
    /// `effective_quota_bytes` says which quota applies either way.
    pub quota_limit_gb: Option<i32>,

    /// The quota is reached: pushes are refused until storage is freed or the
    /// quota is raised.
    pub quota_reached: Option<bool>,

    /// Total repositories the caller can see (all projects of the environment).
    pub repository_count: i64,

    /// What the registry's storage holds, in bytes, everything included (images
    /// deleted but not yet garbage-collected too). This is what the quota is
    /// checked against, measured every 15 minutes. `null` when there is no
    /// recent measure.
    pub storage_used_bytes: Option<i64>,

    /// Total tags across those repositories.
    pub tag_count: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RegistryUsageResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        approximate_size_bytes: i64,
        byte_usage_pending: bool,
        projects: Vec<RegistryProjectUsageResponse>,
        repository_count: i64,
        tag_count: i64,
    ) -> Self {
        Self {
            approximate_size_bytes,
            byte_usage_pending,
            effective_quota_bytes: None,
            projects,
            quota_limit_gb: None,
            quota_reached: None,
            repository_count,
            storage_used_bytes: None,
            tag_count,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RegistryUsageResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("approximate_size_bytes")?;
        let field_1 = fields.required("byte_usage_pending")?;
        let field_2 = fields.optional("effective_quota_bytes")?;
        let field_3 = fields.required("projects")?;
        let field_4 = fields.optional("quota_limit_gb")?;
        let field_5 = fields.optional("quota_reached")?;
        let field_6 = fields.required("repository_count")?;
        let field_7 = fields.optional("storage_used_bytes")?;
        let field_8 = fields.required("tag_count")?;
        let rest = fields.rest()?;
        Ok(Self {
            approximate_size_bytes: field_0,
            byte_usage_pending: field_1,
            effective_quota_bytes: field_2,
            projects: field_3,
            quota_limit_gb: field_4,
            quota_reached: field_5,
            repository_count: field_6,
            storage_used_bytes: field_7,
            tag_count: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RegistryUsageResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("approximate_size_bytes", &self.approximate_size_bytes)?;
        out.put("byte_usage_pending", &self.byte_usage_pending)?;
        crate::models::codec::put_some(out, "effective_quota_bytes", &self.effective_quota_bytes)?;
        out.put("projects", &self.projects)?;
        crate::models::codec::put_some(out, "quota_limit_gb", &self.quota_limit_gb)?;
        crate::models::codec::put_some(out, "quota_reached", &self.quota_reached)?;
        out.put("repository_count", &self.repository_count)?;
        crate::models::codec::put_some(out, "storage_used_bytes", &self.storage_used_bytes)?;
        out.put("tag_count", &self.tag_count)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RegistryUsageResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RegistryUsageResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
