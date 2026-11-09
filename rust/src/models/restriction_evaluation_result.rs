// this file is @generated

/// Result of evaluating a single contextual restriction.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RestrictionEvaluationResult {
    /// Human-readable explanation.
    pub reason: Option<String>,

    pub restriction_id: uuid::Uuid,

    pub restriction_name: String,

    /// Whether the user satisfied the requirement.
    pub satisfied: bool,

    /// Whether the restriction was triggered (data matched selector).
    pub triggered: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RestrictionEvaluationResult {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        restriction_id: uuid::Uuid,
        restriction_name: impl Into<String>,
        satisfied: bool,
        triggered: bool,
    ) -> Self {
        Self {
            reason: None,
            restriction_id,
            restriction_name: restriction_name.into(),
            satisfied,
            triggered,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RestrictionEvaluationResult {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("reason")?;
        let field_1 = fields.required("restriction_id")?;
        let field_2 = fields.required("restriction_name")?;
        let field_3 = fields.required("satisfied")?;
        let field_4 = fields.required("triggered")?;
        let rest = fields.rest()?;
        Ok(Self {
            reason: field_0,
            restriction_id: field_1,
            restriction_name: field_2,
            satisfied: field_3,
            triggered: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RestrictionEvaluationResult {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "reason", &self.reason)?;
        out.put("restriction_id", &self.restriction_id)?;
        out.put("restriction_name", &self.restriction_name)?;
        out.put("satisfied", &self.satisfied)?;
        out.put("triggered", &self.triggered)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RestrictionEvaluationResult {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RestrictionEvaluationResult {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
