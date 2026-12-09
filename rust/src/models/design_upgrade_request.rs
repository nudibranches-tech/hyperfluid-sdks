// this file is @generated
use super::upgrade_target::UpgradeTarget;

#[derive(Clone, Debug, PartialEq)]
pub struct DesignUpgradeRequest {
    pub target: UpgradeTarget,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DesignUpgradeRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(target: impl Into<UpgradeTarget>) -> Self {
        Self {
            target: target.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DesignUpgradeRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("target")?;
        let rest = fields.rest()?;
        Ok(Self {
            target: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DesignUpgradeRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("target", &self.target)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DesignUpgradeRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DesignUpgradeRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
