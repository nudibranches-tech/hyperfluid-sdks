// this file is @generated
use super::{config_key_view::ConfigKeyView, removal::Removal, ygg_resource_kind::YggResourceKind};

/// One kind of the registry, as a person adding a resource reads it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ResourceKindView {
    /// An existing organization resource may be attached instead of having one made.
    pub attachable: bool,

    pub config: Vec<ConfigKeyView>,

    /// The organization feature it needs, by its name, when one does.
    pub feature: Option<String>,

    pub kind: YggResourceKind,

    /// The organization has what the kind needs: a resource of it may be added.
    pub offered: bool,

    pub removal: Removal,

    pub summary: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ResourceKindView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        attachable: bool,
        config: Vec<ConfigKeyView>,
        kind: impl Into<YggResourceKind>,
        offered: bool,
        removal: impl Into<Removal>,
        summary: impl Into<String>,
    ) -> Self {
        Self {
            attachable,
            config,
            feature: None,
            kind: kind.into(),
            offered,
            removal: removal.into(),
            summary: summary.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ResourceKindView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("attachable")?;
        let field_1 = fields.required("config")?;
        let field_2 = fields.optional("feature")?;
        let field_3 = fields.required("kind")?;
        let field_4 = fields.required("offered")?;
        let field_5 = fields.required("removal")?;
        let field_6 = fields.required("summary")?;
        let rest = fields.rest()?;
        Ok(Self {
            attachable: field_0,
            config: field_1,
            feature: field_2,
            kind: field_3,
            offered: field_4,
            removal: field_5,
            summary: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ResourceKindView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("attachable", &self.attachable)?;
        out.put("config", &self.config)?;
        crate::models::codec::put_some(out, "feature", &self.feature)?;
        out.put("kind", &self.kind)?;
        out.put("offered", &self.offered)?;
        out.put("removal", &self.removal)?;
        out.put("summary", &self.summary)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ResourceKindView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ResourceKindView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
