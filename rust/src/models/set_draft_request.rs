// this file is @generated

/// Makes the caller's draft another Change of theirs.
#[derive(Clone, Debug, PartialEq)]
pub struct SetDraftRequest {
    pub change_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SetDraftRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(change_id: uuid::Uuid) -> Self {
        Self {
            change_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SetDraftRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("change_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            change_id: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SetDraftRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("change_id", &self.change_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SetDraftRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SetDraftRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
