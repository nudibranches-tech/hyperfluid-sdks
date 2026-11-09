// this file is @generated
use super::action_parameter::ActionParameter;

#[derive(Clone, Debug, PartialEq)]
pub struct CreateActionTypeRequest {
    pub api_name: String,

    pub description: Option<Option<String>>,

    pub display_name: String,

    pub object_type_id: uuid::Uuid,

    /// One of [`ACTION_OPERATIONS`] (validated by the service).
    pub operation: String,

    pub parameters: Option<Vec<ActionParameter>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateActionTypeRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        api_name: impl Into<String>,
        display_name: impl Into<String>,
        object_type_id: uuid::Uuid,
        operation: impl Into<String>,
    ) -> Self {
        Self {
            api_name: api_name.into(),
            description: None,
            display_name: display_name.into(),
            object_type_id,
            operation: operation.into(),
            parameters: None,
            extra: serde_json::Map::new(),
        }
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

    /// Sets `parameters`.
    #[must_use]
    pub fn parameters(mut self, parameters: impl Into<Vec<ActionParameter>>) -> Self {
        self.parameters = Some(parameters.into());
        self
    }
}

impl crate::models::codec::Decode for CreateActionTypeRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("api_name")?;
        let field_1 = fields.nullable("description")?;
        let field_2 = fields.required("display_name")?;
        let field_3 = fields.required("object_type_id")?;
        let field_4 = fields.required("operation")?;
        let field_5 = fields.optional("parameters")?;
        let rest = fields.rest()?;
        Ok(Self {
            api_name: field_0,
            description: field_1,
            display_name: field_2,
            object_type_id: field_3,
            operation: field_4,
            parameters: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateActionTypeRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("api_name", &self.api_name)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("display_name", &self.display_name)?;
        out.put("object_type_id", &self.object_type_id)?;
        out.put("operation", &self.operation)?;
        crate::models::codec::put_some(out, "parameters", &self.parameters)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateActionTypeRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateActionTypeRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
