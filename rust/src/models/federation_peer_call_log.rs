// this file is @generated
use super::{audit_phase::AuditPhase, peer_call_report::PeerCallReport};

/// One record of a call with a federation peer.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct FederationPeerCallLog {
    pub call: PeerCallReport,

    pub call_id: uuid::Uuid,

    pub phase: AuditPhase,

    /// Derived from the call and the phase: writing the same moment of the same
    /// call twice leaves one record.
    pub record_id: uuid::Uuid,

    /// How many refusals the record stands for; 1 otherwise.
    pub repeated: i32,

    /// The peer's federation id, `unknown` when no signature vouched for it.
    pub resource_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FederationPeerCallLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        call: PeerCallReport,
        call_id: uuid::Uuid,
        phase: impl Into<AuditPhase>,
        record_id: uuid::Uuid,
        repeated: i32,
        resource_id: impl Into<String>,
    ) -> Self {
        Self {
            call,
            call_id,
            phase: phase.into(),
            record_id,
            repeated,
            resource_id: resource_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FederationPeerCallLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("call")?;
        let field_1 = fields.required("call_id")?;
        let field_2 = fields.required("phase")?;
        let field_3 = fields.required("record_id")?;
        let field_4 = fields.required("repeated")?;
        let field_5 = fields.required("resource_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            call: field_0,
            call_id: field_1,
            phase: field_2,
            record_id: field_3,
            repeated: field_4,
            resource_id: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FederationPeerCallLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("call", &self.call)?;
        out.put("call_id", &self.call_id)?;
        out.put("phase", &self.phase)?;
        out.put("record_id", &self.record_id)?;
        out.put("repeated", &self.repeated)?;
        out.put("resource_id", &self.resource_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FederationPeerCallLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FederationPeerCallLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
