// this file is @generated
use super::scan_summary::ScanSummary;

/// One manifest a proxy cached, with where it came from.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RegistryProxyImageResponse {
    pub digest: String,

    pub first_synced_at: chrono::DateTime<chrono::Utc>,

    pub last_synced_at: chrono::DateTime<chrono::Utc>,

    /// The reference that pulls it through the platform registry.
    pub pull_reference: String,

    /// Repository path on the upstream (`library/nginx`).
    pub repository: String,

    pub scan: Option<ScanSummary>,

    /// `pull` (a client pulled it) or `mirror` (the warm-up fetched it).
    pub source: String,

    /// Last tag it was reached by; absent when only ever pulled by digest.
    pub tag: Option<String>,

    /// Where it comes from: `docker.io/library/nginx:1.27`.
    pub upstream_reference: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RegistryProxyImageResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        digest: impl Into<String>,
        first_synced_at: chrono::DateTime<chrono::Utc>,
        last_synced_at: chrono::DateTime<chrono::Utc>,
        pull_reference: impl Into<String>,
        repository: impl Into<String>,
        source: impl Into<String>,
        upstream_reference: impl Into<String>,
    ) -> Self {
        Self {
            digest: digest.into(),
            first_synced_at,
            last_synced_at,
            pull_reference: pull_reference.into(),
            repository: repository.into(),
            scan: None,
            source: source.into(),
            tag: None,
            upstream_reference: upstream_reference.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RegistryProxyImageResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("digest")?;
        let field_1 = fields.required("first_synced_at")?;
        let field_2 = fields.required("last_synced_at")?;
        let field_3 = fields.required("pull_reference")?;
        let field_4 = fields.required("repository")?;
        let field_5 = fields.optional("scan")?;
        let field_6 = fields.required("source")?;
        let field_7 = fields.optional("tag")?;
        let field_8 = fields.required("upstream_reference")?;
        let rest = fields.rest()?;
        Ok(Self {
            digest: field_0,
            first_synced_at: field_1,
            last_synced_at: field_2,
            pull_reference: field_3,
            repository: field_4,
            scan: field_5,
            source: field_6,
            tag: field_7,
            upstream_reference: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RegistryProxyImageResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("digest", &self.digest)?;
        out.put("first_synced_at", &self.first_synced_at)?;
        out.put("last_synced_at", &self.last_synced_at)?;
        out.put("pull_reference", &self.pull_reference)?;
        out.put("repository", &self.repository)?;
        crate::models::codec::put_some(out, "scan", &self.scan)?;
        out.put("source", &self.source)?;
        crate::models::codec::put_some(out, "tag", &self.tag)?;
        out.put("upstream_reference", &self.upstream_reference)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RegistryProxyImageResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RegistryProxyImageResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
