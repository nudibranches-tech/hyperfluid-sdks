// this file is @generated
use super::helm_conversion_delivery_outcome::HelmConversionDeliveryOutcome;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct HelmConversionDeliveryResponse {
    pub base_sha: Option<String>,

    pub branch: Option<String>,

    pub commit_sha: Option<String>,

    pub outcome: HelmConversionDeliveryOutcome,

    pub pull_request_url: Option<String>,

    /// The closed delivery error code, or the gate's reason for a skip.
    pub reason: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HelmConversionDeliveryResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(outcome: impl Into<HelmConversionDeliveryOutcome>) -> Self {
        Self {
            base_sha: None,
            branch: None,
            commit_sha: None,
            outcome: outcome.into(),
            pull_request_url: None,
            reason: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for HelmConversionDeliveryResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("base_sha")?;
        let field_1 = fields.optional("branch")?;
        let field_2 = fields.optional("commit_sha")?;
        let field_3 = fields.required("outcome")?;
        let field_4 = fields.optional("pull_request_url")?;
        let field_5 = fields.optional("reason")?;
        let rest = fields.rest()?;
        Ok(Self {
            base_sha: field_0,
            branch: field_1,
            commit_sha: field_2,
            outcome: field_3,
            pull_request_url: field_4,
            reason: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HelmConversionDeliveryResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "base_sha", &self.base_sha)?;
        crate::models::codec::put_some(out, "branch", &self.branch)?;
        crate::models::codec::put_some(out, "commit_sha", &self.commit_sha)?;
        out.put("outcome", &self.outcome)?;
        crate::models::codec::put_some(out, "pull_request_url", &self.pull_request_url)?;
        crate::models::codec::put_some(out, "reason", &self.reason)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HelmConversionDeliveryResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HelmConversionDeliveryResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
