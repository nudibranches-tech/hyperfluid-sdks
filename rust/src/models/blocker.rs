// this file is @generated
use super::assignee::Assignee;

/// What stops the next step before anyone presses it, with whom to ask.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct Blocker {
    pub ask: Option<Vec<Assignee>>,

    /// `feature_missing`, `workstation_permission_missing`, `runner_permission_missing`, `model_not_configured`,
    /// `branch_unprotected`, `item_conflict`…
    pub code: String,

    /// The plain sentence the Change shows.
    pub text: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Blocker {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(code: impl Into<String>, text: impl Into<String>) -> Self {
        Self {
            ask: None,
            code: code.into(),
            text: text.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Blocker {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("ask")?;
        let field_1 = fields.required("code")?;
        let field_2 = fields.required("text")?;
        let rest = fields.rest()?;
        Ok(Self {
            ask: field_0,
            code: field_1,
            text: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Blocker {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "ask", &self.ask)?;
        out.put("code", &self.code)?;
        out.put("text", &self.text)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Blocker {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Blocker {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
