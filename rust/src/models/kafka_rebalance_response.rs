// this file is @generated
use super::kafka_rebalance_proposal_response::KafkaRebalanceProposalResponse;

/// The rebalance of a cluster.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct KafkaRebalanceResponse {
    /// `full`, `add-brokers` or `remove-brokers`; absent until the platform picked the request up.
    pub mode: Option<String>,

    pub proposal: Option<KafkaRebalanceProposalResponse>,

    /// The request in flight; absent once the rebalance ended, or when it was started by a
    /// change of the broker count.
    pub request_id: Option<String>,

    /// `Requested` (the platform has not picked the request up), `PendingProposal`,
    /// `ProposalReady` (waits for the approval), `Rebalancing`, `Ready`, `NotReady`, `Stopped`,
    /// or absent when the cluster was never rebalanced.
    pub state: String,

    /// RFC 3339 time of the last state change.
    pub updated_at: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaRebalanceResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(state: impl Into<String>) -> Self {
        Self {
            mode: None,
            proposal: None,
            request_id: None,
            state: state.into(),
            updated_at: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KafkaRebalanceResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("mode")?;
        let field_1 = fields.optional("proposal")?;
        let field_2 = fields.optional("request_id")?;
        let field_3 = fields.required("state")?;
        let field_4 = fields.optional("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            mode: field_0,
            proposal: field_1,
            request_id: field_2,
            state: field_3,
            updated_at: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaRebalanceResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "mode", &self.mode)?;
        crate::models::codec::put_some(out, "proposal", &self.proposal)?;
        crate::models::codec::put_some(out, "request_id", &self.request_id)?;
        out.put("state", &self.state)?;
        crate::models::codec::put_some(out, "updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaRebalanceResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaRebalanceResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
