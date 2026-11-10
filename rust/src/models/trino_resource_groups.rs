// this file is @generated
use super::{
    trino_resource_group::TrinoResourceGroup,
    trino_resource_group_selector::TrinoResourceGroupSelector,
};

/// Resource groups and the ordered selectors that assign queries to them.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct TrinoResourceGroups {
    /// Groups, addressed by dotted path. A group whose name contains a dot
    /// declares its parent: `global.batch` is a sub-group of `global`.
    pub groups: Option<Vec<TrinoResourceGroup>>,

    /// Selectors, in evaluation order. Trino takes the first that matches, so
    /// this order is the configuration and must be preserved verbatim.
    pub selectors: Option<Vec<TrinoResourceGroupSelector>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TrinoResourceGroups {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            groups: None,
            selectors: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `groups`.
    #[must_use]
    pub fn groups(mut self, groups: impl Into<Vec<TrinoResourceGroup>>) -> Self {
        self.groups = Some(groups.into());
        self
    }

    /// Sets `selectors`.
    #[must_use]
    pub fn selectors(mut self, selectors: impl Into<Vec<TrinoResourceGroupSelector>>) -> Self {
        self.selectors = Some(selectors.into());
        self
    }
}

impl crate::models::codec::Decode for TrinoResourceGroups {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("groups")?;
        let field_1 = fields.optional("selectors")?;
        let rest = fields.rest()?;
        Ok(Self {
            groups: field_0,
            selectors: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TrinoResourceGroups {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "groups", &self.groups)?;
        crate::models::codec::put_some(out, "selectors", &self.selectors)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TrinoResourceGroups {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TrinoResourceGroups {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
