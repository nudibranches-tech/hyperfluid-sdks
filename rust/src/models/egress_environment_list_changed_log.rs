// this file is @generated

/// An environment's egress list changed: it follows its organization, or keeps
/// its own list of `entries` entries.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct EgressEnvironmentListChangedLog {
    pub entries: i32,

    pub follows_organization: bool,

    pub harbor_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EgressEnvironmentListChangedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(entries: i32, follows_organization: bool, harbor_id: uuid::Uuid) -> Self {
        Self {
            entries,
            follows_organization,
            harbor_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EgressEnvironmentListChangedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("entries")?;
        let field_1 = fields.required("follows_organization")?;
        let field_2 = fields.required("harbor_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            entries: field_0,
            follows_organization: field_1,
            harbor_id: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EgressEnvironmentListChangedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("entries", &self.entries)?;
        out.put("follows_organization", &self.follows_organization)?;
        out.put("harbor_id", &self.harbor_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EgressEnvironmentListChangedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EgressEnvironmentListChangedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
