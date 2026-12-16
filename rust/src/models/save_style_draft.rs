// this file is @generated
use super::style_values::StyleValues;

/// Replaces the draft's values, as the caller saw it at `revision` (0: no row yet).
#[derive(Clone, Debug, PartialEq)]
pub struct SaveStyleDraft {
    pub revision: i32,

    pub values: StyleValues,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SaveStyleDraft {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(revision: i32, values: StyleValues) -> Self {
        Self {
            revision,
            values,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SaveStyleDraft {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("revision")?;
        let field_1 = fields.required("values")?;
        let rest = fields.rest()?;
        Ok(Self {
            revision: field_0,
            values: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SaveStyleDraft {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("revision", &self.revision)?;
        out.put("values", &self.values)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SaveStyleDraft {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SaveStyleDraft {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
