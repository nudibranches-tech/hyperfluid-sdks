// this file is @generated
use super::risk_tag::RiskTag;

/// One permission the request would confer.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ImpactKey {
    /// What the permission lets its holder do; empty for a key the catalog of
    /// this release does not know.
    pub description: String,

    /// The requester already holds the key on the scope for as long as asked.
    pub held_by_target: bool,

    pub key: String,

    /// The key mints a credential that keeps working after the access that
    /// created it ends (so an approver must hold it permanently).
    pub outlives_access: bool,

    /// Why the key is risky. No tag on a key the release does not know reads as
    /// "unknown impact" and counts as sensitive.
    pub risk_tags: Vec<RiskTag>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ImpactKey {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        description: impl Into<String>,
        held_by_target: bool,
        key: impl Into<String>,
        outlives_access: bool,
        risk_tags: Vec<RiskTag>,
    ) -> Self {
        Self {
            description: description.into(),
            held_by_target,
            key: key.into(),
            outlives_access,
            risk_tags,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ImpactKey {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("description")?;
        let field_1 = fields.required("held_by_target")?;
        let field_2 = fields.required("key")?;
        let field_3 = fields.required("outlives_access")?;
        let field_4 = fields.required("risk_tags")?;
        let rest = fields.rest()?;
        Ok(Self {
            description: field_0,
            held_by_target: field_1,
            key: field_2,
            outlives_access: field_3,
            risk_tags: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ImpactKey {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("description", &self.description)?;
        out.put("held_by_target", &self.held_by_target)?;
        out.put("key", &self.key)?;
        out.put("outlives_access", &self.outlives_access)?;
        out.put("risk_tags", &self.risk_tags)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ImpactKey {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ImpactKey {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
