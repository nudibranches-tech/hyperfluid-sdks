// this file is @generated
use super::security_decision_log_response::SecurityDecisionLogResponse;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ListSecurityDecisionsResponse {
    pub logs: Vec<SecurityDecisionLogResponse>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ListSecurityDecisionsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(logs: Vec<SecurityDecisionLogResponse>) -> Self {
        Self {
            logs,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ListSecurityDecisionsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("logs")?;
        let rest = fields.rest()?;
        Ok(Self {
            logs: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ListSecurityDecisionsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("logs", &self.logs)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ListSecurityDecisionsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ListSecurityDecisionsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
