// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct CreateRoleRequestBody {
    pub color: Option<Option<String>>,

    pub description: Option<Option<String>>,

    /// Role name, unique within the organization. System role names are reserved.
    pub name: String,

    pub organization_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateRoleRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, organization_id: uuid::Uuid) -> Self {
        Self {
            color: None,
            description: None,
            name: name.into(),
            organization_id,
            extra: serde_json::Map::new(),
        }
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
}

impl crate::models::codec::Decode for CreateRoleRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("color")?;
        let field_1 = fields.nullable("description")?;
        let field_2 = fields.required("name")?;
        let field_3 = fields.required("organization_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            color: field_0,
            description: field_1,
            name: field_2,
            organization_id: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateRoleRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "color", &self.color)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("name", &self.name)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateRoleRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateRoleRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
