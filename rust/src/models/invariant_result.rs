// this file is @generated
use super::{
    invariant_finding::InvariantFinding, invariant_id::InvariantId,
    invariant_status::InvariantStatus, skip_reason::SkipReason,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct InvariantResult {
    pub findings: Vec<InvariantFinding>,

    pub id: InvariantId,

    pub reason: Option<SkipReason>,

    pub status: InvariantStatus,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InvariantResult {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        findings: Vec<InvariantFinding>,
        id: impl Into<InvariantId>,
        status: impl Into<InvariantStatus>,
    ) -> Self {
        Self {
            findings,
            id: id.into(),
            reason: None,
            status: status.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for InvariantResult {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("findings")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.optional("reason")?;
        let field_3 = fields.required("status")?;
        let rest = fields.rest()?;
        Ok(Self {
            findings: field_0,
            id: field_1,
            reason: field_2,
            status: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for InvariantResult {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("findings", &self.findings)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "reason", &self.reason)?;
        out.put("status", &self.status)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InvariantResult {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InvariantResult {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
