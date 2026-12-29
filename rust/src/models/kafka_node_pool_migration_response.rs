// this file is @generated

/// The migration of a cluster's brokers off the legacy `brokers` node pool.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct KafkaNodePoolMigrationResponse {
    /// The legacy pool the brokers leave.
    pub from_pool: Option<String>,

    /// Why the migration failed or was refused, or what the current step waits for.
    pub message: Option<String>,

    /// Step of the migration: `requested`, `pending` (the new pool is being created),
    /// `newPoolReady`, `rebalancing` (the partitions move), `demotingOldPool` (the legacy pool
    /// becomes a controller pool), `done`, or `failed` (see `message`).
    pub phase: String,

    /// The pool the brokers move to.
    pub to_pool: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaNodePoolMigrationResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(phase: impl Into<String>) -> Self {
        Self {
            from_pool: None,
            message: None,
            phase: phase.into(),
            to_pool: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KafkaNodePoolMigrationResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("from_pool")?;
        let field_1 = fields.optional("message")?;
        let field_2 = fields.required("phase")?;
        let field_3 = fields.optional("to_pool")?;
        let rest = fields.rest()?;
        Ok(Self {
            from_pool: field_0,
            message: field_1,
            phase: field_2,
            to_pool: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaNodePoolMigrationResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "from_pool", &self.from_pool)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        out.put("phase", &self.phase)?;
        crate::models::codec::put_some(out, "to_pool", &self.to_pool)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaNodePoolMigrationResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaNodePoolMigrationResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
