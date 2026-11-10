// this file is @generated

/// One point of the consumption-over-time series, for a single principal.
///
/// Bucket geometry matches [`ModelUsageTimePoint`]. The principal fields carry
/// the same identity and name-resolution semantics as [`PrincipalUsage`]:
/// `name` is `None` for the unknown sentinel or a since-deleted principal, and
/// `key_prefix` is populated for API keys only.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PrincipalUsageTimePoint {
    pub input_tokens: i64,

    pub key_prefix: Option<String>,

    pub name: Option<String>,

    pub output_tokens: i64,

    pub principal_id: String,

    pub principal_type: String,

    pub ts: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PrincipalUsageTimePoint {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        input_tokens: i64,
        output_tokens: i64,
        principal_id: impl Into<String>,
        principal_type: impl Into<String>,
        ts: i64,
    ) -> Self {
        Self {
            input_tokens,
            key_prefix: None,
            name: None,
            output_tokens,
            principal_id: principal_id.into(),
            principal_type: principal_type.into(),
            ts,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PrincipalUsageTimePoint {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("input_tokens")?;
        let field_1 = fields.optional("key_prefix")?;
        let field_2 = fields.optional("name")?;
        let field_3 = fields.required("output_tokens")?;
        let field_4 = fields.required("principal_id")?;
        let field_5 = fields.required("principal_type")?;
        let field_6 = fields.required("ts")?;
        let rest = fields.rest()?;
        Ok(Self {
            input_tokens: field_0,
            key_prefix: field_1,
            name: field_2,
            output_tokens: field_3,
            principal_id: field_4,
            principal_type: field_5,
            ts: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PrincipalUsageTimePoint {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("input_tokens", &self.input_tokens)?;
        crate::models::codec::put_some(out, "key_prefix", &self.key_prefix)?;
        crate::models::codec::put_some(out, "name", &self.name)?;
        out.put("output_tokens", &self.output_tokens)?;
        out.put("principal_id", &self.principal_id)?;
        out.put("principal_type", &self.principal_type)?;
        out.put("ts", &self.ts)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PrincipalUsageTimePoint {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PrincipalUsageTimePoint {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
