// this file is @generated
use super::decision_status::DecisionStatus;

/// An architecture decision with its reasons, in prose.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct Decision {
    pub id: String,

    pub status: DecisionStatus,

    pub text: String,

    pub title: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Decision {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        id: impl Into<String>,
        status: impl Into<DecisionStatus>,
        text: impl Into<String>,
        title: impl Into<String>,
    ) -> Self {
        Self {
            id: id.into(),
            status: status.into(),
            text: text.into(),
            title: title.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Decision {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("id")?;
        let field_1 = fields.required("status")?;
        let field_2 = fields.required("text")?;
        let field_3 = fields.required("title")?;
        let rest = fields.rest()?;
        Ok(Self {
            id: field_0,
            status: field_1,
            text: field_2,
            title: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Decision {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("id", &self.id)?;
        out.put("status", &self.status)?;
        out.put("text", &self.text)?;
        out.put("title", &self.title)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Decision {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Decision {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
