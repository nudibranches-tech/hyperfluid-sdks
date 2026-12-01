// this file is @generated
use super::{access_request_response::AccessRequestResponse, approval_rule_key::ApprovalRuleKey};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ApplyApprovalPresetResponse {
    /// One `approval_rule_change` request per rule whose count differs from the preset.
    pub requests: Vec<AccessRequestResponse>,

    /// The rules already at the preset's count.
    pub unchanged: Vec<ApprovalRuleKey>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ApplyApprovalPresetResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(requests: Vec<AccessRequestResponse>, unchanged: Vec<ApprovalRuleKey>) -> Self {
        Self {
            requests,
            unchanged,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ApplyApprovalPresetResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("requests")?;
        let field_1 = fields.required("unchanged")?;
        let rest = fields.rest()?;
        Ok(Self {
            requests: field_0,
            unchanged: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ApplyApprovalPresetResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("requests", &self.requests)?;
        out.put("unchanged", &self.unchanged)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ApplyApprovalPresetResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ApplyApprovalPresetResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
