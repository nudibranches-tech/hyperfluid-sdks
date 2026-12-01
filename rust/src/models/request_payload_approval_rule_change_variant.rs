// this file is @generated
use super::approval_rule_change_request::ApprovalRuleChangeRequest;

#[derive(Clone, Debug, PartialEq)]
pub struct RequestPayloadApprovalRuleChangeVariant {
    pub kind: String,

    pub payload: ApprovalRuleChangeRequest,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RequestPayloadApprovalRuleChangeVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(payload: ApprovalRuleChangeRequest) -> Self {
        Self {
            kind: "approval_rule_change".into(),
            payload,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RequestPayloadApprovalRuleChangeVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("kind")?;
        let field_1 = fields.required("payload")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            payload: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RequestPayloadApprovalRuleChangeVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kind", &self.kind)?;
        out.put("payload", &self.payload)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RequestPayloadApprovalRuleChangeVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RequestPayloadApprovalRuleChangeVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
