// this file is @generated
use super::proposed_property::ProposedProperty;

/// One proposed [`ObjectType`], ungrounded (no `id`/`organization_id` — those
/// only exist once `apply_proposal` persists it).
#[derive(Clone, Debug, PartialEq)]
pub struct ProposedObjectType {
    pub api_name: String,

    pub backing_table: String,

    pub description: Option<String>,

    pub display_name: String,

    pub plural_display_name: Option<String>,

    pub primary_key_column: String,

    pub properties: Vec<ProposedProperty>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ProposedObjectType {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        api_name: impl Into<String>,
        backing_table: impl Into<String>,
        display_name: impl Into<String>,
        primary_key_column: impl Into<String>,
        properties: Vec<ProposedProperty>,
    ) -> Self {
        Self {
            api_name: api_name.into(),
            backing_table: backing_table.into(),
            description: None,
            display_name: display_name.into(),
            plural_display_name: None,
            primary_key_column: primary_key_column.into(),
            properties,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(description.into());
        self
    }

    /// Sets `plural_display_name`.
    #[must_use]
    pub fn plural_display_name(mut self, plural_display_name: impl Into<String>) -> Self {
        self.plural_display_name = Some(plural_display_name.into());
        self
    }
}

impl crate::models::codec::Decode for ProposedObjectType {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("api_name")?;
        let field_1 = fields.required("backing_table")?;
        let field_2 = fields.optional("description")?;
        let field_3 = fields.required("display_name")?;
        let field_4 = fields.optional("plural_display_name")?;
        let field_5 = fields.required("primary_key_column")?;
        let field_6 = fields.required("properties")?;
        let rest = fields.rest()?;
        Ok(Self {
            api_name: field_0,
            backing_table: field_1,
            description: field_2,
            display_name: field_3,
            plural_display_name: field_4,
            primary_key_column: field_5,
            properties: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ProposedObjectType {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("api_name", &self.api_name)?;
        out.put("backing_table", &self.backing_table)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("display_name", &self.display_name)?;
        crate::models::codec::put_some(out, "plural_display_name", &self.plural_display_name)?;
        out.put("primary_key_column", &self.primary_key_column)?;
        out.put("properties", &self.properties)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ProposedObjectType {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ProposedObjectType {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
