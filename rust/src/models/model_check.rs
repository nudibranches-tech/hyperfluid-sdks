// this file is @generated
use super::model_check_status::ModelCheckStatus;

/// A check of a model and when it was made.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ModelCheck {
    pub checked_at: chrono::DateTime<chrono::Utc>,

    pub status: ModelCheckStatus,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ModelCheck {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        checked_at: chrono::DateTime<chrono::Utc>,
        status: impl Into<ModelCheckStatus>,
    ) -> Self {
        Self {
            checked_at,
            status: status.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ModelCheck {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("checked_at")?;
        let field_1 = fields.required("status")?;
        let rest = fields.rest()?;
        Ok(Self {
            checked_at: field_0,
            status: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ModelCheck {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("checked_at", &self.checked_at)?;
        out.put("status", &self.status)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ModelCheck {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ModelCheck {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
