// this file is @generated
use super::{
    call_outcome::CallOutcome, peer_call_direction::PeerCallDirection,
    peer_call_usage::PeerCallUsage,
};

/// What the gateway reports about one call with a peer.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PeerCallReport {
    pub data_tags: Option<Vec<String>>,

    pub direction: PeerCallDirection,

    pub duration_ms: Option<i64>,

    /// Id of the signed assertion, the same on both sides.
    pub jti: Option<String>,

    /// The model as the assertion names it. Absent on the refusal of one we do
    /// not lend.
    pub model: Option<String>,

    /// The organization of *this* installation the call belongs to: the one
    /// that sent it, or the one that receives the calls of the peer.
    pub organization: Option<String>,

    pub outcome: Option<CallOutcome>,

    /// Federation id of the peer. Absent on a call whose signature was not
    /// verified: nothing vouches for what it claims.
    pub peer: Option<String>,

    /// A code of ours when the call did not succeed. Never text of the peer.
    pub reason: Option<String>,

    /// Bytes of the signed body.
    pub request_bytes: Option<i64>,

    /// Our own request id. Outbound only: the peer never sends its own.
    pub request_id: Option<String>,

    pub required_certifications: Option<Vec<String>>,

    /// Bytes of the answer that were relayed.
    pub response_bytes: Option<i64>,

    /// Our own record of the peer (`InferenceSite`).
    pub site: Option<String>,

    /// Pseudonym of the tenant the peer calls for. Inbound only.
    pub subject: Option<String>,

    pub usage: Option<PeerCallUsage>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PeerCallReport {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(direction: impl Into<PeerCallDirection>) -> Self {
        Self {
            data_tags: None,
            direction: direction.into(),
            duration_ms: None,
            jti: None,
            model: None,
            organization: None,
            outcome: None,
            peer: None,
            reason: None,
            request_bytes: None,
            request_id: None,
            required_certifications: None,
            response_bytes: None,
            site: None,
            subject: None,
            usage: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PeerCallReport {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("data_tags")?;
        let field_1 = fields.required("direction")?;
        let field_2 = fields.optional("duration_ms")?;
        let field_3 = fields.optional("jti")?;
        let field_4 = fields.optional("model")?;
        let field_5 = fields.optional("organization")?;
        let field_6 = fields.optional("outcome")?;
        let field_7 = fields.optional("peer")?;
        let field_8 = fields.optional("reason")?;
        let field_9 = fields.optional("request_bytes")?;
        let field_10 = fields.optional("request_id")?;
        let field_11 = fields.optional("required_certifications")?;
        let field_12 = fields.optional("response_bytes")?;
        let field_13 = fields.optional("site")?;
        let field_14 = fields.optional("subject")?;
        let field_15 = fields.optional("usage")?;
        let rest = fields.rest()?;
        Ok(Self {
            data_tags: field_0,
            direction: field_1,
            duration_ms: field_2,
            jti: field_3,
            model: field_4,
            organization: field_5,
            outcome: field_6,
            peer: field_7,
            reason: field_8,
            request_bytes: field_9,
            request_id: field_10,
            required_certifications: field_11,
            response_bytes: field_12,
            site: field_13,
            subject: field_14,
            usage: field_15,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PeerCallReport {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "data_tags", &self.data_tags)?;
        out.put("direction", &self.direction)?;
        crate::models::codec::put_some(out, "duration_ms", &self.duration_ms)?;
        crate::models::codec::put_some(out, "jti", &self.jti)?;
        crate::models::codec::put_some(out, "model", &self.model)?;
        crate::models::codec::put_some(out, "organization", &self.organization)?;
        crate::models::codec::put_some(out, "outcome", &self.outcome)?;
        crate::models::codec::put_some(out, "peer", &self.peer)?;
        crate::models::codec::put_some(out, "reason", &self.reason)?;
        crate::models::codec::put_some(out, "request_bytes", &self.request_bytes)?;
        crate::models::codec::put_some(out, "request_id", &self.request_id)?;
        crate::models::codec::put_some(
            out,
            "required_certifications",
            &self.required_certifications,
        )?;
        crate::models::codec::put_some(out, "response_bytes", &self.response_bytes)?;
        crate::models::codec::put_some(out, "site", &self.site)?;
        crate::models::codec::put_some(out, "subject", &self.subject)?;
        crate::models::codec::put_some(out, "usage", &self.usage)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PeerCallReport {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PeerCallReport {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
