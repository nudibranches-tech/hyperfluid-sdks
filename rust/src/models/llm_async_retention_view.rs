// this file is @generated
use super::llm_async_retention_source::LlmAsyncRetentionSource;

/// The retention of deferred content for one organization: what applies, where it comes from,
/// and the bounds a new value must stay within.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct LlmAsyncRetentionView {
    /// Whether the plane runs on this platform: off, the rule cannot be set.
    pub available: bool,

    /// What applies without the organization's value: the platform default, else the built-in
    /// value.
    pub default_hours: i32,

    /// Hours the content of a batch or an async request is kept after it ends, for jobs that end
    /// from now on.
    pub hours: i32,

    pub max_hours: i32,

    pub min_hours: i32,

    /// The organization's own value, when it set one.
    pub organization_hours: Option<i32>,

    pub source: LlmAsyncRetentionSource,

    /// When the organization's value was last set.
    pub updated_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Who set the organization's value (an email, or a service account's client id).
    pub updated_by: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LlmAsyncRetentionView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        available: bool,
        default_hours: i32,
        hours: i32,
        max_hours: i32,
        min_hours: i32,
        source: impl Into<LlmAsyncRetentionSource>,
    ) -> Self {
        Self {
            available,
            default_hours,
            hours,
            max_hours,
            min_hours,
            organization_hours: None,
            source: source.into(),
            updated_at: None,
            updated_by: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for LlmAsyncRetentionView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("available")?;
        let field_1 = fields.required("default_hours")?;
        let field_2 = fields.required("hours")?;
        let field_3 = fields.required("max_hours")?;
        let field_4 = fields.required("min_hours")?;
        let field_5 = fields.optional("organization_hours")?;
        let field_6 = fields.required("source")?;
        let field_7 = fields.optional("updated_at")?;
        let field_8 = fields.optional("updated_by")?;
        let rest = fields.rest()?;
        Ok(Self {
            available: field_0,
            default_hours: field_1,
            hours: field_2,
            max_hours: field_3,
            min_hours: field_4,
            organization_hours: field_5,
            source: field_6,
            updated_at: field_7,
            updated_by: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LlmAsyncRetentionView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("available", &self.available)?;
        out.put("default_hours", &self.default_hours)?;
        out.put("hours", &self.hours)?;
        out.put("max_hours", &self.max_hours)?;
        out.put("min_hours", &self.min_hours)?;
        crate::models::codec::put_some(out, "organization_hours", &self.organization_hours)?;
        out.put("source", &self.source)?;
        crate::models::codec::put_some(out, "updated_at", &self.updated_at)?;
        crate::models::codec::put_some(out, "updated_by", &self.updated_by)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LlmAsyncRetentionView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LlmAsyncRetentionView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
