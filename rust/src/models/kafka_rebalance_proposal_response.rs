// this file is @generated

/// What the proposal of a rebalance would move.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct KafkaRebalanceProposalResponse {
    pub data_to_move_mb: i64,

    pub leader_movements: i64,

    pub replica_movements: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaRebalanceProposalResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data_to_move_mb: i64, leader_movements: i64, replica_movements: i64) -> Self {
        Self {
            data_to_move_mb,
            leader_movements,
            replica_movements,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KafkaRebalanceProposalResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("data_to_move_mb")?;
        let field_1 = fields.required("leader_movements")?;
        let field_2 = fields.required("replica_movements")?;
        let rest = fields.rest()?;
        Ok(Self {
            data_to_move_mb: field_0,
            leader_movements: field_1,
            replica_movements: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaRebalanceProposalResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data_to_move_mb", &self.data_to_move_mb)?;
        out.put("leader_movements", &self.leader_movements)?;
        out.put("replica_movements", &self.replica_movements)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaRebalanceProposalResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaRebalanceProposalResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
