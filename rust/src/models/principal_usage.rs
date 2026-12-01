// this file is @generated

/// Token totals grouped by principal. `principal_type` is `"api_key"` |
/// `"service_account"` | `"user"` | `"unknown"`; `principal_id` is the
/// principal's console DB row id (or `"unknown"`). `name` is `None` for the
/// unknown sentinel or a principal that has since been deleted; `key_prefix` is
/// populated for API-key principals only.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PrincipalUsage {
    /// Seconds of audio this principal sent in the window.
    pub audio_seconds: i64,

    /// Decisions this principal asked in the window.
    pub decisions: i64,

    pub input_tokens: i64,

    pub key_prefix: Option<String>,

    pub name: Option<String>,

    pub output_tokens: i64,

    pub principal_id: String,

    pub principal_type: String,

    pub request_count: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PrincipalUsage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        audio_seconds: i64,
        decisions: i64,
        input_tokens: i64,
        output_tokens: i64,
        principal_id: impl Into<String>,
        principal_type: impl Into<String>,
        request_count: i64,
    ) -> Self {
        Self {
            audio_seconds,
            decisions,
            input_tokens,
            key_prefix: None,
            name: None,
            output_tokens,
            principal_id: principal_id.into(),
            principal_type: principal_type.into(),
            request_count,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PrincipalUsage {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("audio_seconds")?;
        let field_1 = fields.required("decisions")?;
        let field_2 = fields.required("input_tokens")?;
        let field_3 = fields.optional("key_prefix")?;
        let field_4 = fields.optional("name")?;
        let field_5 = fields.required("output_tokens")?;
        let field_6 = fields.required("principal_id")?;
        let field_7 = fields.required("principal_type")?;
        let field_8 = fields.required("request_count")?;
        let rest = fields.rest()?;
        Ok(Self {
            audio_seconds: field_0,
            decisions: field_1,
            input_tokens: field_2,
            key_prefix: field_3,
            name: field_4,
            output_tokens: field_5,
            principal_id: field_6,
            principal_type: field_7,
            request_count: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PrincipalUsage {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("audio_seconds", &self.audio_seconds)?;
        out.put("decisions", &self.decisions)?;
        out.put("input_tokens", &self.input_tokens)?;
        crate::models::codec::put_some(out, "key_prefix", &self.key_prefix)?;
        crate::models::codec::put_some(out, "name", &self.name)?;
        out.put("output_tokens", &self.output_tokens)?;
        out.put("principal_id", &self.principal_id)?;
        out.put("principal_type", &self.principal_type)?;
        out.put("request_count", &self.request_count)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PrincipalUsage {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PrincipalUsage {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
