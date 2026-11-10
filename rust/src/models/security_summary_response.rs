// this file is @generated
use super::{resource_denial_count::ResourceDenialCount, user_denial_count::UserDenialCount};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SecuritySummaryResponse {
    pub allowed: i64,

    pub denied: i64,

    pub top_denied_resources: Vec<ResourceDenialCount>,

    pub top_denied_users: Vec<UserDenialCount>,

    pub total_attempts: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SecuritySummaryResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        allowed: i64,
        denied: i64,
        top_denied_resources: Vec<ResourceDenialCount>,
        top_denied_users: Vec<UserDenialCount>,
        total_attempts: i64,
    ) -> Self {
        Self {
            allowed,
            denied,
            top_denied_resources,
            top_denied_users,
            total_attempts,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SecuritySummaryResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("allowed")?;
        let field_1 = fields.required("denied")?;
        let field_2 = fields.required("top_denied_resources")?;
        let field_3 = fields.required("top_denied_users")?;
        let field_4 = fields.required("total_attempts")?;
        let rest = fields.rest()?;
        Ok(Self {
            allowed: field_0,
            denied: field_1,
            top_denied_resources: field_2,
            top_denied_users: field_3,
            total_attempts: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SecuritySummaryResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("allowed", &self.allowed)?;
        out.put("denied", &self.denied)?;
        out.put("top_denied_resources", &self.top_denied_resources)?;
        out.put("top_denied_users", &self.top_denied_users)?;
        out.put("total_attempts", &self.total_attempts)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SecuritySummaryResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SecuritySummaryResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
