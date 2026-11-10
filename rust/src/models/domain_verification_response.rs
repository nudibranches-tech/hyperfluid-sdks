// this file is @generated
use super::{
    app_usage_ref::AppUsageRef, domain_verification_state_dto::DomainVerificationStateDto,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DomainVerificationResponse {
    /// Apex domain being verified, e.g. `acme.com`.
    pub apex: String,

    /// ContainerApps in the same org that have a `customDomain` falling under this apex.
    /// Always empty in list responses to avoid N+1 K8s calls — populated on detail only.
    pub apps_using: Option<Vec<AppUsageRef>>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    /// Pre-computed DNS record name where the user must place the TXT challenge,
    /// e.g. `_hyperfluid-challenge.acme.com`.
    pub expected_txt_record: String,

    /// Pre-computed TXT value the user must publish, e.g.
    /// `hyperfluid-domain-verification=ABCD1234...`.
    pub expected_txt_value: String,

    pub id: uuid::Uuid,

    /// Error from the most recent failed poll. Cleared on success.
    pub last_check_error: Option<String>,

    /// Timestamp of the most recent poll attempt (regardless of outcome).
    pub last_checked_at: Option<chrono::DateTime<chrono::Utc>>,

    pub organization_id: uuid::Uuid,

    pub state: DomainVerificationStateDto,

    /// Timestamp at which ownership was successfully verified.
    pub verified_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DomainVerificationResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        apex: impl Into<String>,
        created_at: chrono::DateTime<chrono::Utc>,
        expected_txt_record: impl Into<String>,
        expected_txt_value: impl Into<String>,
        id: uuid::Uuid,
        organization_id: uuid::Uuid,
        state: impl Into<DomainVerificationStateDto>,
    ) -> Self {
        Self {
            apex: apex.into(),
            apps_using: None,
            created_at,
            expected_txt_record: expected_txt_record.into(),
            expected_txt_value: expected_txt_value.into(),
            id,
            last_check_error: None,
            last_checked_at: None,
            organization_id,
            state: state.into(),
            verified_at: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DomainVerificationResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("apex")?;
        let field_1 = fields.optional("appsUsing")?;
        let field_2 = fields.required("createdAt")?;
        let field_3 = fields.required("expectedTxtRecord")?;
        let field_4 = fields.required("expectedTxtValue")?;
        let field_5 = fields.required("id")?;
        let field_6 = fields.optional("lastCheckError")?;
        let field_7 = fields.optional("lastCheckedAt")?;
        let field_8 = fields.required("organizationId")?;
        let field_9 = fields.required("state")?;
        let field_10 = fields.optional("verifiedAt")?;
        let rest = fields.rest()?;
        Ok(Self {
            apex: field_0,
            apps_using: field_1,
            created_at: field_2,
            expected_txt_record: field_3,
            expected_txt_value: field_4,
            id: field_5,
            last_check_error: field_6,
            last_checked_at: field_7,
            organization_id: field_8,
            state: field_9,
            verified_at: field_10,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DomainVerificationResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("apex", &self.apex)?;
        crate::models::codec::put_some(out, "appsUsing", &self.apps_using)?;
        out.put("createdAt", &self.created_at)?;
        out.put("expectedTxtRecord", &self.expected_txt_record)?;
        out.put("expectedTxtValue", &self.expected_txt_value)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "lastCheckError", &self.last_check_error)?;
        crate::models::codec::put_some(out, "lastCheckedAt", &self.last_checked_at)?;
        out.put("organizationId", &self.organization_id)?;
        out.put("state", &self.state)?;
        crate::models::codec::put_some(out, "verifiedAt", &self.verified_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DomainVerificationResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DomainVerificationResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
