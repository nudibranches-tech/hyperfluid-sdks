// this file is @generated
use super::{edit_op::EditOp, journey::Journey};

/// The ordered steps a Role takes. `journey` is absent for a remove.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DraftEventJourneyVariant {
    pub id: String,

    pub journey: Option<Journey>,

    pub op: EditOp,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DraftEventJourneyVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(id: impl Into<String>, op: impl Into<EditOp>) -> Self {
        Self {
            id: id.into(),
            journey: None,
            op: op.into(),
            r#type: "journey".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DraftEventJourneyVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("id")?;
        let field_1 = fields.optional("journey")?;
        let field_2 = fields.required("op")?;
        let field_3 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            id: field_0,
            journey: field_1,
            op: field_2,
            r#type: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DraftEventJourneyVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "journey", &self.journey)?;
        out.put("op", &self.op)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DraftEventJourneyVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DraftEventJourneyVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
