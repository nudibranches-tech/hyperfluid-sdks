// this file is @generated
use super::{data_note::DataNote, release_summary::ReleaseSummary};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PinPlan {
    pub from: Option<ReleaseSummary>,

    pub notes: Vec<DataNote>,

    pub to: ReleaseSummary,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PinPlan {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(notes: Vec<DataNote>, to: ReleaseSummary) -> Self {
        Self {
            from: None,
            notes,
            to,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PinPlan {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("from")?;
        let field_1 = fields.required("notes")?;
        let field_2 = fields.required("to")?;
        let rest = fields.rest()?;
        Ok(Self {
            from: field_0,
            notes: field_1,
            to: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PinPlan {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "from", &self.from)?;
        out.put("notes", &self.notes)?;
        out.put("to", &self.to)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PinPlan {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PinPlan {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
