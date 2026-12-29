// this file is @generated
use super::egress_review_decision::EgressReviewDecision;

/// A reviewer of the organization accepted, refused or escalated an item, or
/// the cockpit accepted or refused an escalated one.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct EgressItemReviewedLog {
    pub comment: Option<String>,

    pub decision: EgressReviewDecision,

    /// Display form of the item (`example.com:443/TCP`).
    pub destination: String,

    pub harbor_id: uuid::Uuid,

    pub item_key: String,

    pub list: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EgressItemReviewedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        decision: impl Into<EgressReviewDecision>,
        destination: impl Into<String>,
        harbor_id: uuid::Uuid,
        item_key: impl Into<String>,
        list: impl Into<String>,
    ) -> Self {
        Self {
            comment: None,
            decision: decision.into(),
            destination: destination.into(),
            harbor_id,
            item_key: item_key.into(),
            list: list.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EgressItemReviewedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("comment")?;
        let field_1 = fields.required("decision")?;
        let field_2 = fields.required("destination")?;
        let field_3 = fields.required("harbor_id")?;
        let field_4 = fields.required("item_key")?;
        let field_5 = fields.required("list")?;
        let rest = fields.rest()?;
        Ok(Self {
            comment: field_0,
            decision: field_1,
            destination: field_2,
            harbor_id: field_3,
            item_key: field_4,
            list: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EgressItemReviewedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "comment", &self.comment)?;
        out.put("decision", &self.decision)?;
        out.put("destination", &self.destination)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("item_key", &self.item_key)?;
        out.put("list", &self.list)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EgressItemReviewedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EgressItemReviewedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
