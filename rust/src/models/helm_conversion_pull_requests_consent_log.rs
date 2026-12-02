// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct HelmConversionPullRequestsConsentLog {
    pub allow: bool,

    pub harbor_id: uuid::Uuid,

    pub repository_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HelmConversionPullRequestsConsentLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(allow: bool, harbor_id: uuid::Uuid, repository_id: uuid::Uuid) -> Self {
        Self {
            allow,
            harbor_id,
            repository_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for HelmConversionPullRequestsConsentLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("allow")?;
        let field_1 = fields.required("harbor_id")?;
        let field_2 = fields.required("repository_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            allow: field_0,
            harbor_id: field_1,
            repository_id: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HelmConversionPullRequestsConsentLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("allow", &self.allow)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("repository_id", &self.repository_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HelmConversionPullRequestsConsentLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HelmConversionPullRequestsConsentLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
