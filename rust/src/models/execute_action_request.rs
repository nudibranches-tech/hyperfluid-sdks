// this file is @generated

/// Body for `POST /ontology/action-types/{id}/execute` — the caller-supplied
/// values, keyed by parameter `api_name`. `primary_key` identifies the target
/// row and is required for `modify`/`delete` (ignored for `create`).
#[derive(Clone, Debug, Default, PartialEq)]
pub struct ExecuteActionRequest {
    /// `parameter api_name -> value`. Each key must name a declared parameter.
    pub parameters: Option<std::collections::HashMap<String, serde_json::Value>>,

    /// Primary-key value of the row to modify/delete (rendered via the PK
    /// property's typed literal). Required for `modify`/`delete`.
    pub primary_key: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ExecuteActionRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            parameters: None,
            primary_key: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `parameters`.
    #[must_use]
    pub fn parameters(
        mut self,
        parameters: impl Into<std::collections::HashMap<String, serde_json::Value>>,
    ) -> Self {
        self.parameters = Some(parameters.into());
        self
    }

    /// Sets `primary_key`.
    #[must_use]
    pub fn primary_key(mut self, primary_key: impl Into<String>) -> Self {
        self.primary_key = Some(Some(primary_key.into()));
        self
    }

    /// Sends `primary_key` as `null`, clearing it.
    #[must_use]
    pub fn clear_primary_key(mut self) -> Self {
        self.primary_key = Some(None);
        self
    }
}

impl crate::models::codec::Decode for ExecuteActionRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("parameters")?;
        let field_1 = fields.nullable("primary_key")?;
        let rest = fields.rest()?;
        Ok(Self {
            parameters: field_0,
            primary_key: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ExecuteActionRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "parameters", &self.parameters)?;
        crate::models::codec::put_some(out, "primary_key", &self.primary_key)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ExecuteActionRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ExecuteActionRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
