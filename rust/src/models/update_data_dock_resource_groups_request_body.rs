// this file is @generated
use super::trino_resource_groups::TrinoResourceGroups;

#[derive(Clone, Debug, Default, PartialEq)]
pub struct UpdateDataDockResourceGroupsRequestBody {
    pub resource_groups: Option<Option<TrinoResourceGroups>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateDataDockResourceGroupsRequestBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            resource_groups: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `resource_groups`.
    #[must_use]
    pub fn resource_groups(mut self, resource_groups: impl Into<TrinoResourceGroups>) -> Self {
        self.resource_groups = Some(Some(resource_groups.into()));
        self
    }

    /// Sends `resource_groups` as `null`, clearing it.
    #[must_use]
    pub fn clear_resource_groups(mut self) -> Self {
        self.resource_groups = Some(None);
        self
    }
}

impl crate::models::codec::Decode for UpdateDataDockResourceGroupsRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("resource_groups")?;
        let rest = fields.rest()?;
        Ok(Self {
            resource_groups: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateDataDockResourceGroupsRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "resource_groups", &self.resource_groups)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateDataDockResourceGroupsRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateDataDockResourceGroupsRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
