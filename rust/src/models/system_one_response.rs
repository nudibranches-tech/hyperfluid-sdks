// this file is @generated
use super::{system_one_answer::SystemOneAnswer, system_one_usage::SystemOneUsage};

/// TypeSafe's `SystemOneResponse`, plus Hyperfluid's `id`, `object` and
/// `usage.decisions`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SystemOneResponse {
    /// Keyed by question name, in request order.
    pub answers: std::collections::HashMap<String, SystemOneAnswer>,

    /// Hyperfluid: `dec-<uuid v4>`, the gateway request id.
    pub id: Option<String>,

    pub model: String,

    /// Hyperfluid: always `decision`.
    pub object: Option<String>,

    pub usage: SystemOneUsage,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SystemOneResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        answers: std::collections::HashMap<String, SystemOneAnswer>,
        model: impl Into<String>,
        usage: SystemOneUsage,
    ) -> Self {
        Self {
            answers,
            id: None,
            model: model.into(),
            object: None,
            usage,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SystemOneResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("answers")?;
        let field_1 = fields.optional("id")?;
        let field_2 = fields.required("model")?;
        let field_3 = fields.optional("object")?;
        let field_4 = fields.required("usage")?;
        let rest = fields.rest()?;
        Ok(Self {
            answers: field_0,
            id: field_1,
            model: field_2,
            object: field_3,
            usage: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SystemOneResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("answers", &self.answers)?;
        crate::models::codec::put_some(out, "id", &self.id)?;
        out.put("model", &self.model)?;
        crate::models::codec::put_some(out, "object", &self.object)?;
        out.put("usage", &self.usage)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SystemOneResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SystemOneResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
