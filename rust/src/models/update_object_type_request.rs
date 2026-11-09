// this file is @generated

/// `api_name` is deliberately absent — see [`ObjectType::api_name`].
///
/// PATCH semantics are COALESCE-based: a field that is absent (or `null`) in
/// the request body is left unchanged, and a nullable column can therefore
/// NOT be cleared back to `NULL` via PATCH — grounding
/// (`data_dock_id`/`backing_*`/`primary_key_column`) is effectively one-way
/// for now (ungrounding would be delete+recreate).
#[derive(Clone, Debug, Default, PartialEq)]
pub struct UpdateObjectTypeRequest {
    pub backing_catalog: Option<Option<String>>,

    pub backing_schema: Option<Option<String>>,

    pub backing_table: Option<Option<String>>,

    pub color: Option<Option<String>>,

    pub data_dock_id: Option<Option<uuid::Uuid>>,

    pub description: Option<Option<String>>,

    pub display_name: Option<Option<String>>,

    pub icon: Option<Option<String>>,

    pub plural_display_name: Option<Option<String>>,

    pub primary_key_column: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateObjectTypeRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            backing_catalog: None,
            backing_schema: None,
            backing_table: None,
            color: None,
            data_dock_id: None,
            description: None,
            display_name: None,
            icon: None,
            plural_display_name: None,
            primary_key_column: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `backing_catalog`.
    #[must_use]
    pub fn backing_catalog(mut self, backing_catalog: impl Into<String>) -> Self {
        self.backing_catalog = Some(Some(backing_catalog.into()));
        self
    }

    /// Sends `backing_catalog` as `null`, clearing it.
    #[must_use]
    pub fn clear_backing_catalog(mut self) -> Self {
        self.backing_catalog = Some(None);
        self
    }

    /// Sets `backing_schema`.
    #[must_use]
    pub fn backing_schema(mut self, backing_schema: impl Into<String>) -> Self {
        self.backing_schema = Some(Some(backing_schema.into()));
        self
    }

    /// Sends `backing_schema` as `null`, clearing it.
    #[must_use]
    pub fn clear_backing_schema(mut self) -> Self {
        self.backing_schema = Some(None);
        self
    }

    /// Sets `backing_table`.
    #[must_use]
    pub fn backing_table(mut self, backing_table: impl Into<String>) -> Self {
        self.backing_table = Some(Some(backing_table.into()));
        self
    }

    /// Sends `backing_table` as `null`, clearing it.
    #[must_use]
    pub fn clear_backing_table(mut self) -> Self {
        self.backing_table = Some(None);
        self
    }

    /// Sets `color`.
    #[must_use]
    pub fn color(mut self, color: impl Into<String>) -> Self {
        self.color = Some(Some(color.into()));
        self
    }

    /// Sends `color` as `null`, clearing it.
    #[must_use]
    pub fn clear_color(mut self) -> Self {
        self.color = Some(None);
        self
    }

    /// Sets `data_dock_id`.
    #[must_use]
    pub fn data_dock_id(mut self, data_dock_id: impl Into<uuid::Uuid>) -> Self {
        self.data_dock_id = Some(Some(data_dock_id.into()));
        self
    }

    /// Sends `data_dock_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_data_dock_id(mut self) -> Self {
        self.data_dock_id = Some(None);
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

    /// Sets `icon`.
    #[must_use]
    pub fn icon(mut self, icon: impl Into<String>) -> Self {
        self.icon = Some(Some(icon.into()));
        self
    }

    /// Sends `icon` as `null`, clearing it.
    #[must_use]
    pub fn clear_icon(mut self) -> Self {
        self.icon = Some(None);
        self
    }

    /// Sets `plural_display_name`.
    #[must_use]
    pub fn plural_display_name(mut self, plural_display_name: impl Into<String>) -> Self {
        self.plural_display_name = Some(Some(plural_display_name.into()));
        self
    }

    /// Sends `plural_display_name` as `null`, clearing it.
    #[must_use]
    pub fn clear_plural_display_name(mut self) -> Self {
        self.plural_display_name = Some(None);
        self
    }

    /// Sets `primary_key_column`.
    #[must_use]
    pub fn primary_key_column(mut self, primary_key_column: impl Into<String>) -> Self {
        self.primary_key_column = Some(Some(primary_key_column.into()));
        self
    }

    /// Sends `primary_key_column` as `null`, clearing it.
    #[must_use]
    pub fn clear_primary_key_column(mut self) -> Self {
        self.primary_key_column = Some(None);
        self
    }
}

impl crate::models::codec::Decode for UpdateObjectTypeRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("backing_catalog")?;
        let field_1 = fields.nullable("backing_schema")?;
        let field_2 = fields.nullable("backing_table")?;
        let field_3 = fields.nullable("color")?;
        let field_4 = fields.nullable("data_dock_id")?;
        let field_5 = fields.nullable("description")?;
        let field_6 = fields.nullable("display_name")?;
        let field_7 = fields.nullable("icon")?;
        let field_8 = fields.nullable("plural_display_name")?;
        let field_9 = fields.nullable("primary_key_column")?;
        let rest = fields.rest()?;
        Ok(Self {
            backing_catalog: field_0,
            backing_schema: field_1,
            backing_table: field_2,
            color: field_3,
            data_dock_id: field_4,
            description: field_5,
            display_name: field_6,
            icon: field_7,
            plural_display_name: field_8,
            primary_key_column: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateObjectTypeRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "backing_catalog", &self.backing_catalog)?;
        crate::models::codec::put_some(out, "backing_schema", &self.backing_schema)?;
        crate::models::codec::put_some(out, "backing_table", &self.backing_table)?;
        crate::models::codec::put_some(out, "color", &self.color)?;
        crate::models::codec::put_some(out, "data_dock_id", &self.data_dock_id)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "display_name", &self.display_name)?;
        crate::models::codec::put_some(out, "icon", &self.icon)?;
        crate::models::codec::put_some(out, "plural_display_name", &self.plural_display_name)?;
        crate::models::codec::put_some(out, "primary_key_column", &self.primary_key_column)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateObjectTypeRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateObjectTypeRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
