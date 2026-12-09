// this file is @generated
use super::data_note_code::DataNoteCode;

/// One consequence of a pin for the environment's data or runtime. A Spec note
/// names an entity (and a field or state); `app_missing` and `will_reset` name
/// `app` or `runtime`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DataNote {
    pub code: DataNoteCode,

    pub entity: String,

    pub field: Option<String>,

    pub state: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DataNote {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(code: impl Into<DataNoteCode>, entity: impl Into<String>) -> Self {
        Self {
            code: code.into(),
            entity: entity.into(),
            field: None,
            state: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DataNote {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("code")?;
        let field_1 = fields.required("entity")?;
        let field_2 = fields.optional("field")?;
        let field_3 = fields.optional("state")?;
        let rest = fields.rest()?;
        Ok(Self {
            code: field_0,
            entity: field_1,
            field: field_2,
            state: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DataNote {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("code", &self.code)?;
        out.put("entity", &self.entity)?;
        crate::models::codec::put_some(out, "field", &self.field)?;
        crate::models::codec::put_some(out, "state", &self.state)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DataNote {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DataNote {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
