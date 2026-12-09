// this file is @generated

/// A model resource as a rule sees it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ModelFact {
    /// The model its config names; absent when it lets the platform pick one for its purpose.
    pub declared: Option<String>,

    /// Served by an outside provider, as the organization's catalog declares its models (served or
    /// not right now). A model the catalog does not declare, or a catalog that could not be read,
    /// counts as outside: the rule asks rather than guesses.
    pub external: bool,

    /// The model it resolves to with the organization's offer now, for display; absent when none
    /// fits. Never part of what an approval binds to: a model going down does not move it.
    pub model: Option<String>,

    /// What it is for (`chat`, `ocr`...); absent when its config does not read.
    pub purpose: Option<String>,

    /// The resource id.
    pub resource: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ModelFact {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(external: bool, resource: impl Into<String>) -> Self {
        Self {
            declared: None,
            external,
            model: None,
            purpose: None,
            resource: resource.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ModelFact {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("declared")?;
        let field_1 = fields.required("external")?;
        let field_2 = fields.optional("model")?;
        let field_3 = fields.optional("purpose")?;
        let field_4 = fields.required("resource")?;
        let rest = fields.rest()?;
        Ok(Self {
            declared: field_0,
            external: field_1,
            model: field_2,
            purpose: field_3,
            resource: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ModelFact {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "declared", &self.declared)?;
        out.put("external", &self.external)?;
        crate::models::codec::put_some(out, "model", &self.model)?;
        crate::models::codec::put_some(out, "purpose", &self.purpose)?;
        out.put("resource", &self.resource)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ModelFact {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ModelFact {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
