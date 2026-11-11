// this file is @generated
use super::{declared_extension::DeclaredExtension, extension_status::ExtensionStatus};

/// One catalog extension, as it applies to this instance.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ExtensionCatalogItem {
    /// Whether this instance's engine offers it. `false` explains itself
    /// through `requires_engine`.
    pub available: bool,

    /// `geospatial`, `federation`, `ai`, `search`, `indexing`, `types`,
    /// `utilities`, `observability` or `security`.
    pub category: String,

    pub declared: Option<DeclaredExtension>,

    pub depends_on: Vec<String>,

    pub description: String,

    pub name: String,

    /// The extension opens outbound connections to hosts the tenant picks.
    pub network_egress: bool,

    /// Engine (image flavour) the extension ships in, when it is not the
    /// default one.
    pub requires_engine: Option<String>,

    /// Enabling it restarts the instances.
    pub requires_restart: bool,

    pub status: Option<ExtensionStatus>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ExtensionCatalogItem {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        available: bool,
        category: impl Into<String>,
        depends_on: Vec<String>,
        description: impl Into<String>,
        name: impl Into<String>,
        network_egress: bool,
        requires_restart: bool,
    ) -> Self {
        Self {
            available,
            category: category.into(),
            declared: None,
            depends_on,
            description: description.into(),
            name: name.into(),
            network_egress,
            requires_engine: None,
            requires_restart,
            status: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ExtensionCatalogItem {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("available")?;
        let field_1 = fields.required("category")?;
        let field_2 = fields.optional("declared")?;
        let field_3 = fields.required("depends_on")?;
        let field_4 = fields.required("description")?;
        let field_5 = fields.required("name")?;
        let field_6 = fields.required("network_egress")?;
        let field_7 = fields.optional("requires_engine")?;
        let field_8 = fields.required("requires_restart")?;
        let field_9 = fields.optional("status")?;
        let rest = fields.rest()?;
        Ok(Self {
            available: field_0,
            category: field_1,
            declared: field_2,
            depends_on: field_3,
            description: field_4,
            name: field_5,
            network_egress: field_6,
            requires_engine: field_7,
            requires_restart: field_8,
            status: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ExtensionCatalogItem {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("available", &self.available)?;
        out.put("category", &self.category)?;
        crate::models::codec::put_some(out, "declared", &self.declared)?;
        out.put("depends_on", &self.depends_on)?;
        out.put("description", &self.description)?;
        out.put("name", &self.name)?;
        out.put("network_egress", &self.network_egress)?;
        crate::models::codec::put_some(out, "requires_engine", &self.requires_engine)?;
        out.put("requires_restart", &self.requires_restart)?;
        crate::models::codec::put_some(out, "status", &self.status)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ExtensionCatalogItem {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ExtensionCatalogItem {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
