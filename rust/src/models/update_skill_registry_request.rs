// this file is @generated

/// Patch a harbor registry. Absent fields are untouched; an empty string clears
/// a nullable one. `name` is absent by design — it is immutable.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct UpdateSkillRegistryRequest {
    pub auto_attach: Option<Option<bool>>,

    /// Empty string clears it.
    pub description: Option<Option<String>>,

    /// Empty string clears it.
    pub display_name: Option<Option<String>>,

    /// Empty string clears it.
    pub root_doc: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateSkillRegistryRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            auto_attach: None,
            description: None,
            display_name: None,
            root_doc: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `auto_attach`.
    #[must_use]
    pub fn auto_attach(mut self, auto_attach: impl Into<bool>) -> Self {
        self.auto_attach = Some(Some(auto_attach.into()));
        self
    }

    /// Sends `auto_attach` as `null`, clearing it.
    #[must_use]
    pub fn clear_auto_attach(mut self) -> Self {
        self.auto_attach = Some(None);
        self
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(Some(description.into()));
        self
    }

    /// Sends `description` as `null`, clearing it.
    #[must_use]
    pub fn clear_description(mut self) -> Self {
        self.description = Some(None);
        self
    }

    /// Sets `display_name`.
    #[must_use]
    pub fn display_name(mut self, display_name: impl Into<String>) -> Self {
        self.display_name = Some(Some(display_name.into()));
        self
    }

    /// Sends `display_name` as `null`, clearing it.
    #[must_use]
    pub fn clear_display_name(mut self) -> Self {
        self.display_name = Some(None);
        self
    }

    /// Sets `root_doc`.
    #[must_use]
    pub fn root_doc(mut self, root_doc: impl Into<String>) -> Self {
        self.root_doc = Some(Some(root_doc.into()));
        self
    }

    /// Sends `root_doc` as `null`, clearing it.
    #[must_use]
    pub fn clear_root_doc(mut self) -> Self {
        self.root_doc = Some(None);
        self
    }
}

impl crate::models::codec::Decode for UpdateSkillRegistryRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("auto_attach")?;
        let field_1 = fields.nullable("description")?;
        let field_2 = fields.nullable("display_name")?;
        let field_3 = fields.nullable("root_doc")?;
        let rest = fields.rest()?;
        Ok(Self {
            auto_attach: field_0,
            description: field_1,
            display_name: field_2,
            root_doc: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateSkillRegistryRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "auto_attach", &self.auto_attach)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "display_name", &self.display_name)?;
        crate::models::codec::put_some(out, "root_doc", &self.root_doc)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateSkillRegistryRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateSkillRegistryRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
