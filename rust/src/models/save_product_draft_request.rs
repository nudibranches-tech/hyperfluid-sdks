// this file is @generated

/// What the workshop saves: the name it is listed by and its whole state.
#[derive(Clone, Debug, PartialEq)]
pub struct SaveProductDraftRequest {
    /// The workshop's state, as the console writes it: a JSON object, at most 256 KiB.
    pub form: std::collections::HashMap<String, serde_json::Value>,

    /// What the draft is listed by: the app's name once the Builder found one, else the need as
    /// the person wrote it. Empty while there is none.
    pub name: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SaveProductDraftRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(form: std::collections::HashMap<String, serde_json::Value>) -> Self {
        Self {
            form,
            name: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `name`.
    #[must_use]
    pub fn name(mut self, name: impl Into<String>) -> Self {
        self.name = Some(name.into());
        self
    }
}

impl crate::models::codec::Decode for SaveProductDraftRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("form")?;
        let field_1 = fields.optional("name")?;
        let rest = fields.rest()?;
        Ok(Self {
            form: field_0,
            name: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SaveProductDraftRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("form", &self.form)?;
        crate::models::codec::put_some(out, "name", &self.name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SaveProductDraftRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SaveProductDraftRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
