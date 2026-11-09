// this file is @generated

/// A pre-baked agent the user can pick from the dropdown. The catalog is the
/// built-in defaults below MERGED with any `Agent` custom resources an org has
/// applied; the frontend renders one option per entry and keys the workspace
/// layout off `layout`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CatalogItem {
    pub default_system_prompt: String,

    pub description: String,

    pub id: String,

    /// Workspace layout the console renders for this agent's sessions:
    /// `code` | `cve` | `redteam` | `review` | `test`. Unknown values fall
    /// back to the conversational `code` layout on the frontend.
    pub layout: String,

    pub name: String,

    /// Optional one-click scan prompt the dashboard layouts send. `None` for
    /// the built-ins (they use their own baked-in prompt).
    pub scan_prompt: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CatalogItem {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        default_system_prompt: impl Into<String>,
        description: impl Into<String>,
        id: impl Into<String>,
        layout: impl Into<String>,
        name: impl Into<String>,
    ) -> Self {
        Self {
            default_system_prompt: default_system_prompt.into(),
            description: description.into(),
            id: id.into(),
            layout: layout.into(),
            name: name.into(),
            scan_prompt: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CatalogItem {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("default_system_prompt")?;
        let field_1 = fields.required("description")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.required("layout")?;
        let field_4 = fields.required("name")?;
        let field_5 = fields.optional("scan_prompt")?;
        let rest = fields.rest()?;
        Ok(Self {
            default_system_prompt: field_0,
            description: field_1,
            id: field_2,
            layout: field_3,
            name: field_4,
            scan_prompt: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CatalogItem {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("default_system_prompt", &self.default_system_prompt)?;
        out.put("description", &self.description)?;
        out.put("id", &self.id)?;
        out.put("layout", &self.layout)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "scan_prompt", &self.scan_prompt)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CatalogItem {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CatalogItem {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
