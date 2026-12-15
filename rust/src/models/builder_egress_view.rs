// this file is @generated
use super::team::Team;

/// The product-allowed hosts and who may change them.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BuilderEgressView {
    /// The hosts the product's architect allowed for its Builder sessions, oldest first. The
    /// template's own hosts (`egress` in `yggdrasil.yaml`) come on top of them.
    pub allowed: Vec<String>,

    /// After a change: how many Builder profiles of the product took it at once (1, or 0 when the
    /// product has none yet: its next run writes it).
    pub applied: Option<i32>,

    pub decided_by: Option<Team>,

    /// The caller is in the team that decides: they may allow a host.
    pub may_allow: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BuilderEgressView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(allowed: Vec<String>, may_allow: bool) -> Self {
        Self {
            allowed,
            applied: None,
            decided_by: None,
            may_allow,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BuilderEgressView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("allowed")?;
        let field_1 = fields.optional("applied")?;
        let field_2 = fields.optional("decided_by")?;
        let field_3 = fields.required("may_allow")?;
        let rest = fields.rest()?;
        Ok(Self {
            allowed: field_0,
            applied: field_1,
            decided_by: field_2,
            may_allow: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BuilderEgressView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("allowed", &self.allowed)?;
        crate::models::codec::put_some(out, "applied", &self.applied)?;
        crate::models::codec::put_some(out, "decided_by", &self.decided_by)?;
        out.put("may_allow", &self.may_allow)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BuilderEgressView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BuilderEgressView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
