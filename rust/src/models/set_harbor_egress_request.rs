// this file is @generated
use super::harbor_egress_entry_dto::HarborEgressEntryDto;

#[derive(Clone, Debug, PartialEq)]
pub struct SetHarborEgressRequest {
    pub entries: Option<Option<Vec<HarborEgressEntryDto>>>,

    pub follows_organization: bool,

    /// The version the environment's list was read at. When given and the
    /// list changed since, nothing is written: 409 `concurrent_write`.
    pub resource_version: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SetHarborEgressRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(follows_organization: bool) -> Self {
        Self {
            entries: None,
            follows_organization,
            resource_version: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `entries`.
    #[must_use]
    pub fn entries(mut self, entries: impl Into<Vec<HarborEgressEntryDto>>) -> Self {
        self.entries = Some(Some(entries.into()));
        self
    }

    /// Sends `entries` as `null`, clearing it.
    #[must_use]
    pub fn clear_entries(mut self) -> Self {
        self.entries = Some(None);
        self
    }

    /// Sets `resource_version`.
    #[must_use]
    pub fn resource_version(mut self, resource_version: impl Into<String>) -> Self {
        self.resource_version = Some(Some(resource_version.into()));
        self
    }

    /// Sends `resource_version` as `null`, clearing it.
    #[must_use]
    pub fn clear_resource_version(mut self) -> Self {
        self.resource_version = Some(None);
        self
    }
}

impl crate::models::codec::Decode for SetHarborEgressRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("entries")?;
        let field_1 = fields.required("follows_organization")?;
        let field_2 = fields.nullable("resource_version")?;
        let rest = fields.rest()?;
        Ok(Self {
            entries: field_0,
            follows_organization: field_1,
            resource_version: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SetHarborEgressRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "entries", &self.entries)?;
        out.put("follows_organization", &self.follows_organization)?;
        crate::models::codec::put_some(out, "resource_version", &self.resource_version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SetHarborEgressRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SetHarborEgressRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
