// this file is @generated

/// A Change: the Spec its branch proposes (or that it merged), against Production's.
#[derive(Clone, Debug, PartialEq)]
pub struct EvaluateRulesRequestChangeVariant {
    pub change_id: uuid::Uuid,

    pub from: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EvaluateRulesRequestChangeVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(change_id: uuid::Uuid) -> Self {
        Self {
            change_id,
            from: "change".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EvaluateRulesRequestChangeVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("change_id")?;
        let field_1 = fields.required("from")?;
        let rest = fields.rest()?;
        Ok(Self {
            change_id: field_0,
            from: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EvaluateRulesRequestChangeVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("change_id", &self.change_id)?;
        out.put("from", &self.from)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EvaluateRulesRequestChangeVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EvaluateRulesRequestChangeVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
