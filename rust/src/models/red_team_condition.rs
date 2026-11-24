// this file is @generated
use super::condition_kind::ConditionKind;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamCondition {
    pub description: String,

    pub kind: ConditionKind,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamCondition {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(description: impl Into<String>, kind: impl Into<ConditionKind>) -> Self {
        Self {
            description: description.into(),
            kind: kind.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamCondition {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("description")?;
        let field_1 = fields.required("kind")?;
        let rest = fields.rest()?;
        Ok(Self {
            description: field_0,
            kind: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamCondition {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("description", &self.description)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamCondition {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamCondition {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
