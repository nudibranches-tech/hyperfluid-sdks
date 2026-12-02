// this file is @generated
use super::org_feature::OrgFeature;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct OrgFeatureState {
    /// Whether this deployment ships the product at all: its own Helm switch
    /// and every switch of what it requires, transitively, are on. A product
    /// that is not `available` cannot be requested (`FEATURE_UNAVAILABLE`);
    /// one that is `available` but not `enabled` can (ADR-0077).
    pub available: bool,

    pub enabled: bool,

    pub feature: OrgFeature,

    /// Whether the organization may ask for the product through an access
    /// request (ADR-0077): false for a product only a platform admin turns on
    /// from the cockpit, or one that needs such a product the org lacks. The
    /// console shows no request form and no locked entry for it.
    pub requestable: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrgFeatureState {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        available: bool,
        enabled: bool,
        feature: impl Into<OrgFeature>,
        requestable: bool,
    ) -> Self {
        Self {
            available,
            enabled,
            feature: feature.into(),
            requestable,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OrgFeatureState {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("available")?;
        let field_1 = fields.required("enabled")?;
        let field_2 = fields.required("feature")?;
        let field_3 = fields.required("requestable")?;
        let rest = fields.rest()?;
        Ok(Self {
            available: field_0,
            enabled: field_1,
            feature: field_2,
            requestable: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OrgFeatureState {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("available", &self.available)?;
        out.put("enabled", &self.enabled)?;
        out.put("feature", &self.feature)?;
        out.put("requestable", &self.requestable)?;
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
