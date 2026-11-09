// this file is @generated
use super::cve_policy_preset::CvePolicyPreset;

/// Platform-wide switches (cockpit).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CvePlatformPolicy {
    /// Off: every rule acts at most as `warn` (global dry run).
    pub enforcement_enabled: bool,

    /// "No run without scan" for images of a Hyperfluid registry.
    pub internal_registry_requires_scan: bool,

    /// Circuit breaker: quarantines applied in the last hour beyond this are
    /// suppressed and the platform is alerted.
    pub max_enforcements_per_hour: i32,

    pub preset: CvePolicyPreset,

    pub updated_at: Option<chrono::DateTime<chrono::Utc>>,

    pub updated_by: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CvePlatformPolicy {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        enforcement_enabled: bool,
        internal_registry_requires_scan: bool,
        max_enforcements_per_hour: i32,
        preset: impl Into<CvePolicyPreset>,
    ) -> Self {
        Self {
            enforcement_enabled,
            internal_registry_requires_scan,
            max_enforcements_per_hour,
            preset: preset.into(),
            updated_at: None,
            updated_by: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CvePlatformPolicy {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("enforcement_enabled")?;
        let field_1 = fields.required("internal_registry_requires_scan")?;
        let field_2 = fields.required("max_enforcements_per_hour")?;
        let field_3 = fields.required("preset")?;
        let field_4 = fields.optional("updated_at")?;
        let field_5 = fields.optional("updated_by")?;
        let rest = fields.rest()?;
        Ok(Self {
            enforcement_enabled: field_0,
            internal_registry_requires_scan: field_1,
            max_enforcements_per_hour: field_2,
            preset: field_3,
            updated_at: field_4,
            updated_by: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CvePlatformPolicy {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("enforcement_enabled", &self.enforcement_enabled)?;
        out.put(
            "internal_registry_requires_scan",
            &self.internal_registry_requires_scan,
        )?;
        out.put("max_enforcements_per_hour", &self.max_enforcements_per_hour)?;
        out.put("preset", &self.preset)?;
        crate::models::codec::put_some(out, "updated_at", &self.updated_at)?;
        crate::models::codec::put_some(out, "updated_by", &self.updated_by)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CvePlatformPolicy {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CvePlatformPolicy {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
