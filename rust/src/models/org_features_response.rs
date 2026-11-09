// this file is @generated
use super::org_feature_state::OrgFeatureState;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct OrgFeaturesResponse {
    pub features: Vec<OrgFeatureState>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrgFeaturesResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(features: Vec<OrgFeatureState>) -> Self {
        Self {
            features,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OrgFeaturesResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("features")?;
        let rest = fields.rest()?;
        Ok(Self {
            features: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OrgFeaturesResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("features", &self.features)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OrgFeaturesResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OrgFeaturesResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
