// this file is @generated

/// What was masked before the text left the platform, per secret kind
/// (`SecretKind::as_str`).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct MaskedCount {
    pub by_kind: std::collections::HashMap<String, i32>,

    pub total: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MaskedCount {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(by_kind: std::collections::HashMap<String, i32>, total: i32) -> Self {
        Self {
            by_kind,
            total,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for MaskedCount {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("by_kind")?;
        let field_1 = fields.required("total")?;
        let rest = fields.rest()?;
        Ok(Self {
            by_kind: field_0,
            total: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for MaskedCount {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("by_kind", &self.by_kind)?;
        out.put("total", &self.total)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for MaskedCount {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for MaskedCount {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
