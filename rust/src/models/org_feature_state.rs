// this file is @generated
use super::org_feature::OrgFeature;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct OrgFeatureState {
    pub enabled: bool,

    pub feature: OrgFeature,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrgFeatureState {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(enabled: bool, feature: impl Into<OrgFeature>) -> Self {
        Self {
            enabled,
            feature: feature.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OrgFeatureState {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("enabled")?;
        let field_1 = fields.required("feature")?;
        let rest = fields.rest()?;
        Ok(Self {
            enabled: field_0,
            feature: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OrgFeatureState {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("enabled", &self.enabled)?;
        out.put("feature", &self.feature)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OrgFeatureState {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OrgFeatureState {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
