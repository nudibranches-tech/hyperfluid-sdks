// this file is @generated
use super::field_kind::FieldKind;

#[derive(Clone, Debug, PartialEq)]
pub struct Field {
    pub id: String,

    pub kind: FieldKind,

    pub label: String,

    /// The entity a `ref` points to.
    pub refers_to: Option<String>,

    pub required: bool,

    /// The allowed values of an `enum`; empty for every other kind.
    pub values: Option<Vec<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Field {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        id: impl Into<String>,
        kind: impl Into<FieldKind>,
        label: impl Into<String>,
        required: bool,
    ) -> Self {
        Self {
            id: id.into(),
            kind: kind.into(),
            label: label.into(),
            refers_to: None,
            required,
            values: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `refers_to`.
    #[must_use]
    pub fn refers_to(mut self, refers_to: impl Into<String>) -> Self {
        self.refers_to = Some(refers_to.into());
        self
    }

    /// Sets `values`.
    #[must_use]
    pub fn values(mut self, values: impl Into<Vec<String>>) -> Self {
        self.values = Some(values.into());
        self
    }
}

impl crate::models::codec::Decode for Field {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("id")?;
        let field_1 = fields.required("kind")?;
        let field_2 = fields.required("label")?;
        let field_3 = fields.optional("refers_to")?;
        let field_4 = fields.required("required")?;
        let field_5 = fields.optional("values")?;
        let rest = fields.rest()?;
        Ok(Self {
            id: field_0,
            kind: field_1,
            label: field_2,
            refers_to: field_3,
            required: field_4,
            values: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Field {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("id", &self.id)?;
        out.put("kind", &self.kind)?;
        out.put("label", &self.label)?;
        crate::models::codec::put_some(out, "refers_to", &self.refers_to)?;
        out.put("required", &self.required)?;
        crate::models::codec::put_some(out, "values", &self.values)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Field {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Field {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
