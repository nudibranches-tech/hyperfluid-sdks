// this file is @generated

/// Result of executing an [`ActionType`] — the DML ran (and was audited via
/// query history); this reports the outcome, not the affected rows.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ActionResult {
    pub action_type_id: uuid::Uuid,

    pub executed: bool,

    pub message: String,

    pub operation: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ActionResult {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        action_type_id: uuid::Uuid,
        executed: bool,
        message: impl Into<String>,
        operation: impl Into<String>,
    ) -> Self {
        Self {
            action_type_id,
            executed,
            message: message.into(),
            operation: operation.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ActionResult {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("action_type_id")?;
        let field_1 = fields.required("executed")?;
        let field_2 = fields.required("message")?;
        let field_3 = fields.required("operation")?;
        let rest = fields.rest()?;
        Ok(Self {
            action_type_id: field_0,
            executed: field_1,
            message: field_2,
            operation: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ActionResult {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("action_type_id", &self.action_type_id)?;
        out.put("executed", &self.executed)?;
        out.put("message", &self.message)?;
        out.put("operation", &self.operation)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ActionResult {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ActionResult {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
