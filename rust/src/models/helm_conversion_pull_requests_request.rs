// this file is @generated

/// `PUT /repositories/{repository_id}/pull-requests`.
#[derive(Clone, Debug, PartialEq)]
pub struct HelmConversionPullRequestsRequest {
    pub allow: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HelmConversionPullRequestsRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(allow: bool) -> Self {
        Self {
            allow,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for HelmConversionPullRequestsRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("allow")?;
        let rest = fields.rest()?;
        Ok(Self {
            allow: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HelmConversionPullRequestsRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("allow", &self.allow)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HelmConversionPullRequestsRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HelmConversionPullRequestsRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
