// this file is @generated

/// Counted and consumed tokens of one scope target in one 2h slot.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SlotUsage {
    pub consumed_tokens: i64,

    pub counted_tokens: i64,

    pub scope: String,

    /// `''` for the organization, the environment's id or `unassigned`, the
    /// model, `<environment id or unassigned>/<model>`, the key's id, or the
    /// principal's id.
    pub scope_key: String,

    pub slot_start: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SlotUsage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        consumed_tokens: i64,
        counted_tokens: i64,
        scope: impl Into<String>,
        scope_key: impl Into<String>,
        slot_start: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            consumed_tokens,
            counted_tokens,
            scope: scope.into(),
            scope_key: scope_key.into(),
            slot_start,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SlotUsage {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("consumed_tokens")?;
        let field_1 = fields.required("counted_tokens")?;
        let field_2 = fields.required("scope")?;
        let field_3 = fields.required("scope_key")?;
        let field_4 = fields.required("slot_start")?;
        let rest = fields.rest()?;
        Ok(Self {
            consumed_tokens: field_0,
            counted_tokens: field_1,
            scope: field_2,
            scope_key: field_3,
            slot_start: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SlotUsage {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("consumed_tokens", &self.consumed_tokens)?;
        out.put("counted_tokens", &self.counted_tokens)?;
        out.put("scope", &self.scope)?;
        out.put("scope_key", &self.scope_key)?;
        out.put("slot_start", &self.slot_start)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SlotUsage {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SlotUsage {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
