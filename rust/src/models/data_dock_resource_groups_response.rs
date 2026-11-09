// this file is @generated
use super::trino_resource_groups::TrinoResourceGroups;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DataDockResourceGroupsResponse {
    /// Name of the platform-owned group that catches every query no user
    /// selector matched.
    ///
    /// Surfaced so the console can render it as a fixed, non-removable last
    /// row. A query matching no selector is REFUSED by Trino, not left
    /// ungrouped, so a UI that hides this is a UI in which a user can build a
    /// configuration that rejects traffic without ever seeing why.
    pub catch_all_group: String,

    pub resource_groups: Option<TrinoResourceGroups>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DataDockResourceGroupsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(catch_all_group: impl Into<String>) -> Self {
        Self {
            catch_all_group: catch_all_group.into(),
            resource_groups: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DataDockResourceGroupsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("catch_all_group")?;
        let field_1 = fields.optional("resource_groups")?;
        let rest = fields.rest()?;
        Ok(Self {
            catch_all_group: field_0,
            resource_groups: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DataDockResourceGroupsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("catch_all_group", &self.catch_all_group)?;
        crate::models::codec::put_some(out, "resource_groups", &self.resource_groups)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DataDockResourceGroupsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DataDockResourceGroupsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
