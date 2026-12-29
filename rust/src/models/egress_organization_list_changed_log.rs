// this file is @generated

/// The organization's egress list changed: it follows the platform, or keeps
/// its own list of `entries` entries.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct EgressOrganizationListChangedLog {
    pub entries: i32,

    pub follows_platform: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EgressOrganizationListChangedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(entries: i32, follows_platform: bool) -> Self {
        Self {
            entries,
            follows_platform,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EgressOrganizationListChangedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("entries")?;
        let field_1 = fields.required("follows_platform")?;
        let rest = fields.rest()?;
        Ok(Self {
            entries: field_0,
            follows_platform: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EgressOrganizationListChangedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("entries", &self.entries)?;
        out.put("follows_platform", &self.follows_platform)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EgressOrganizationListChangedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EgressOrganizationListChangedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
