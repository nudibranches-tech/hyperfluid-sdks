// this file is @generated

/// One declared parameter of an [`ActionType`] — a named input mapped to a
/// backing column *through* a property of the target object type
/// (`property_api_name`), never a raw column. At execution the property
/// resolves to its `source_column` + `data_type`, and the caller-supplied
/// value is rendered to a typed SQL literal — the only way a value enters DML.
#[derive(Clone, Debug, PartialEq)]
pub struct ActionParameter {
    /// Machine name the caller uses as the key in `ExecuteActionRequest.parameters`.
    pub api_name: String,

    /// Semantic type driving literal rendering (string/integer/double/...),
    /// re-derived from the resolved property at execution time; carried here so
    /// the definition is self-describing.
    pub data_type: String,

    pub display_name: String,

    /// The target object type's property this parameter writes — resolved to a
    /// physical `source_column` at execution time.
    pub property_api_name: String,

    pub required: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ActionParameter {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        api_name: impl Into<String>,
        data_type: impl Into<String>,
        display_name: impl Into<String>,
        property_api_name: impl Into<String>,
    ) -> Self {
        Self {
            api_name: api_name.into(),
            data_type: data_type.into(),
            display_name: display_name.into(),
            property_api_name: property_api_name.into(),
            required: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `required`.
    #[must_use]
    pub fn required(mut self, required: impl Into<bool>) -> Self {
        self.required = Some(required.into());
        self
    }
}

impl crate::models::codec::Decode for ActionParameter {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("api_name")?;
        let field_1 = fields.required("data_type")?;
        let field_2 = fields.required("display_name")?;
        let field_3 = fields.required("property_api_name")?;
        let field_4 = fields.optional("required")?;
        let rest = fields.rest()?;
        Ok(Self {
            api_name: field_0,
            data_type: field_1,
            display_name: field_2,
            property_api_name: field_3,
            required: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ActionParameter {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("api_name", &self.api_name)?;
        out.put("data_type", &self.data_type)?;
        out.put("display_name", &self.display_name)?;
        out.put("property_api_name", &self.property_api_name)?;
        crate::models::codec::put_some(out, "required", &self.required)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ActionParameter {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ActionParameter {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
