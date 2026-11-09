// this file is @generated

/// Request for AI classification.
#[derive(Clone, Debug, PartialEq)]
pub struct AiClassifyRequestBody {
    pub data_dock_id: uuid::Uuid,

    /// Optional model name (defaults to org's configured model)
    pub model_name: Option<Option<String>>,

    /// List of fully qualified table names to classify
    pub table_fqdns: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiClassifyRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data_dock_id: uuid::Uuid, table_fqdns: Vec<String>) -> Self {
        Self {
            data_dock_id,
            model_name: None,
            table_fqdns,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `model_name`.
    #[must_use]
    pub fn model_name(mut self, model_name: impl Into<String>) -> Self {
        self.model_name = Some(Some(model_name.into()));
        self
    }

    /// Sends `model_name` as `null`, clearing it.
    #[must_use]
    pub fn clear_model_name(mut self) -> Self {
        self.model_name = Some(None);
        self
    }
}

impl crate::models::codec::Decode for AiClassifyRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("data_dock_id")?;
        let field_1 = fields.nullable("model_name")?;
        let field_2 = fields.required("table_fqdns")?;
        let rest = fields.rest()?;
        Ok(Self {
            data_dock_id: field_0,
            model_name: field_1,
            table_fqdns: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiClassifyRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data_dock_id", &self.data_dock_id)?;
        crate::models::codec::put_some(out, "model_name", &self.model_name)?;
        out.put("table_fqdns", &self.table_fqdns)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiClassifyRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiClassifyRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
