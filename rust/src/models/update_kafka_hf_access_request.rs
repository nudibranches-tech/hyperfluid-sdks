// this file is @generated
use super::kafka_grant_dto::KafkaGrantDto;

/// A field absent keeps its value.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct UpdateKafkaHfAccessRequest {
    pub full_access: Option<Option<bool>>,

    pub grants: Option<Option<Vec<KafkaGrantDto>>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateKafkaHfAccessRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            full_access: None,
            grants: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `full_access`.
    #[must_use]
    pub fn full_access(mut self, full_access: impl Into<bool>) -> Self {
        self.full_access = Some(Some(full_access.into()));
        self
    }

    /// Sends `full_access` as `null`, clearing it.
    #[must_use]
    pub fn clear_full_access(mut self) -> Self {
        self.full_access = Some(None);
        self
    }

    /// Sets `grants`.
    #[must_use]
    pub fn grants(mut self, grants: impl Into<Vec<KafkaGrantDto>>) -> Self {
        self.grants = Some(Some(grants.into()));
        self
    }

    /// Sends `grants` as `null`, clearing it.
    #[must_use]
    pub fn clear_grants(mut self) -> Self {
        self.grants = Some(None);
        self
    }
}

impl crate::models::codec::Decode for UpdateKafkaHfAccessRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("full_access")?;
        let field_1 = fields.nullable("grants")?;
        let rest = fields.rest()?;
        Ok(Self {
            full_access: field_0,
            grants: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateKafkaHfAccessRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "full_access", &self.full_access)?;
        crate::models::codec::put_some(out, "grants", &self.grants)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateKafkaHfAccessRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateKafkaHfAccessRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
