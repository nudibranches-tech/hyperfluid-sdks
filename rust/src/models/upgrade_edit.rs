// this file is @generated
use super::upgrade_target::UpgradeTarget;

/// "Upgrade Yggdrasil UI 1.0 → 1.1": a version the platform offers over the one the product's
/// `yggdrasil.yaml` names, proposed with a product-wide look. It writes no Spec item: kept, it
/// becomes part of the Task the instruction builds.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct UpgradeEdit {
    /// The version the product names now.
    pub from: String,

    /// The name the platform gives it (`Yggdrasil UI`).
    pub name: String,

    pub target: UpgradeTarget,

    /// The version offered.
    pub to: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpgradeEdit {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        from: impl Into<String>,
        name: impl Into<String>,
        target: impl Into<UpgradeTarget>,
        to: impl Into<String>,
    ) -> Self {
        Self {
            from: from.into(),
            name: name.into(),
            target: target.into(),
            to: to.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for UpgradeEdit {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("from")?;
        let field_1 = fields.required("name")?;
        let field_2 = fields.required("target")?;
        let field_3 = fields.required("to")?;
        let rest = fields.rest()?;
        Ok(Self {
            from: field_0,
            name: field_1,
            target: field_2,
            to: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpgradeEdit {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("from", &self.from)?;
        out.put("name", &self.name)?;
        out.put("target", &self.target)?;
        out.put("to", &self.to)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpgradeEdit {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpgradeEdit {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
