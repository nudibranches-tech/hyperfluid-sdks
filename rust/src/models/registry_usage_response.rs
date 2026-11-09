// this file is @generated
use super::registry_project_usage_response::RegistryProjectUsageResponse;

/// The per-harbor registry usage / quota read model (ADR-0014 #2303).
///
/// Returns the **exact per-harbor quota limit** (from the Registry CR
/// `spec.storage_quota_gb`; `null` ⇒ inherits the org `OrgStorage` quota), plus
/// repository / tag **counts** and a **best-effort** size sum derived from the
/// manifests the caller can pull. **Byte-level per-project usage accounting is
/// DEFERRED to #2300** (push-time blob accounting in the broker); until then
/// `byte_usage_pending = true` flags every size field as approximate and not
/// authoritative — the UI (#2307) must label it as such.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RegistryUsageResponse {
    /// Best-effort total size in bytes (`Σ config + layers` over visible tags).
    /// **Approximate** — see `byte_usage_pending`.
    pub approximate_size_bytes: i64,

    /// `true` in v1: byte-level usage is best-effort (summed from manifests the
    /// caller can see, blobs double-counted across projects à la Harbor) and
    /// **authoritative per-project byte accounting is pending #2300**. The UI
    /// must surface size as approximate while this is `true`.
    pub byte_usage_pending: bool,

    /// Per-project rollup.
    pub projects: Vec<RegistryProjectUsageResponse>,

    /// Per-org storage quota in GB (exact, via the Ceph tenant `max_size`).
    /// `null` means the registry inherits the org's `OrgStorage` quota (the
    /// effective limit is resolved by the operator and not on the CR spec).
    pub quota_limit_gb: Option<i32>,

    /// Total repositories the caller can see (all projects, gated by org role).
    pub repository_count: i64,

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
            projects,
            quota_limit_gb: None,
            repository_count,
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
        let field_2 = fields.required("projects")?;
        let field_3 = fields.optional("quota_limit_gb")?;
        let field_4 = fields.required("repository_count")?;
        let field_5 = fields.required("tag_count")?;
        let rest = fields.rest()?;
        Ok(Self {
            approximate_size_bytes: field_0,
            byte_usage_pending: field_1,
            projects: field_2,
            quota_limit_gb: field_3,
            repository_count: field_4,
            tag_count: field_5,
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
        out.put("projects", &self.projects)?;
        crate::models::codec::put_some(out, "quota_limit_gb", &self.quota_limit_gb)?;
        out.put("repository_count", &self.repository_count)?;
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
