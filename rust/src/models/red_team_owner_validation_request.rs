// this file is @generated

/// `PUT /findings/{identity_id}/owner-validation`: a member followed a
/// `needs_validation` lead's validation plan (`true`), or withdraws that
/// (`false`). The verdict and the triage state do not move.
#[derive(Clone, Debug, PartialEq)]
pub struct RedTeamOwnerValidationRequest {
    pub reason: Option<Option<String>>,

    pub validated: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamOwnerValidationRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(validated: bool) -> Self {
        Self {
            reason: None,
            validated,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `reason`.
    #[must_use]
    pub fn reason(mut self, reason: impl Into<String>) -> Self {
        self.reason = Some(Some(reason.into()));
        self
    }

    /// Sends `reason` as `null`, clearing it.
    #[must_use]
    pub fn clear_reason(mut self) -> Self {
        self.reason = Some(None);
        self
    }
}

impl crate::models::codec::Decode for RedTeamOwnerValidationRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("reason")?;
        let field_1 = fields.required("validated")?;
        let rest = fields.rest()?;
        Ok(Self {
            reason: field_0,
            validated: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamOwnerValidationRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "reason", &self.reason)?;
        out.put("validated", &self.validated)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamOwnerValidationRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamOwnerValidationRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
