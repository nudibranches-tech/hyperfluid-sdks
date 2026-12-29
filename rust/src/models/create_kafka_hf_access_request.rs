// this file is @generated
use super::kafka_grant_dto::KafkaGrantDto;

#[derive(Clone, Debug, PartialEq)]
pub struct CreateKafkaHfAccessRequest {
    /// An application client of this Kafka service.
    pub client_id: uuid::Uuid,

    /// Every operation on every non-reserved topic, group and transactional id.
    pub full_access: Option<Option<bool>>,

    /// Up to 100 grants. Platform-internal topics and groups are refused.
    pub grants: Option<Vec<KafkaGrantDto>>,

    /// A DNS label of at most 63 characters that does not start with `sys-`.
    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateKafkaHfAccessRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(client_id: uuid::Uuid, name: impl Into<String>) -> Self {
        Self {
            client_id,
            full_access: None,
            grants: None,
            name: name.into(),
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
        self.grants = Some(grants.into());
        self
    }
}

impl crate::models::codec::Decode for CreateKafkaHfAccessRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("client_id")?;
        let field_1 = fields.nullable("full_access")?;
        let field_2 = fields.optional("grants")?;
        let field_3 = fields.required("name")?;
        let rest = fields.rest()?;
        Ok(Self {
            client_id: field_0,
            full_access: field_1,
            grants: field_2,
            name: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateKafkaHfAccessRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("client_id", &self.client_id)?;
        crate::models::codec::put_some(out, "full_access", &self.full_access)?;
        crate::models::codec::put_some(out, "grants", &self.grants)?;
        out.put("name", &self.name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateKafkaHfAccessRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateKafkaHfAccessRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
