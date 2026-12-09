// this file is @generated
use super::gate_item::GateItem;

/// The gate of a version: each needed approval, met or not, on the subject they bind to.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RuleGate {
    pub items: Vec<GateItem>,

    /// What an approval binds to now: send it back with an approval.
    pub subject_hash: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RuleGate {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(items: Vec<GateItem>, subject_hash: impl Into<String>) -> Self {
        Self {
            items,
            subject_hash: subject_hash.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RuleGate {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("items")?;
        let field_1 = fields.required("subject_hash")?;
        let rest = fields.rest()?;
        Ok(Self {
            items: field_0,
            subject_hash: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RuleGate {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("items", &self.items)?;
        out.put("subject_hash", &self.subject_hash)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RuleGate {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RuleGate {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
