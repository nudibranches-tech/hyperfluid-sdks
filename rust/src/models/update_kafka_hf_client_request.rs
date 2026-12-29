// this file is @generated
use super::{
    kafka_client_quotas_dto::KafkaClientQuotasDto,
    kafka_registry_access_dto::KafkaRegistryAccessDto,
};

/// A field absent keeps its value; `null` clears it.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct UpdateKafkaHfClientRequest {
    pub description: Option<Option<String>>,

    pub quotas: Option<Option<KafkaClientQuotasDto>>,

    pub registry_access: Option<Option<KafkaRegistryAccessDto>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateKafkaHfClientRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            description: None,
            quotas: None,
            registry_access: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `description`.
    #[must_use]
    pub fn description(mut self, description: impl Into<String>) -> Self {
        self.description = Some(Some(description.into()));
        self
    }

    /// Sends `description` as `null`, clearing it.
    #[must_use]
    pub fn clear_description(mut self) -> Self {
        self.description = Some(None);
        self
    }

    /// Sets `quotas`.
    #[must_use]
    pub fn quotas(mut self, quotas: impl Into<KafkaClientQuotasDto>) -> Self {
        self.quotas = Some(Some(quotas.into()));
        self
    }

    /// Sends `quotas` as `null`, clearing it.
    #[must_use]
    pub fn clear_quotas(mut self) -> Self {
        self.quotas = Some(None);
        self
    }

    /// Sets `registry_access`.
    #[must_use]
    pub fn registry_access(mut self, registry_access: impl Into<KafkaRegistryAccessDto>) -> Self {
        self.registry_access = Some(Some(registry_access.into()));
        self
    }

    /// Sends `registry_access` as `null`, clearing it.
    #[must_use]
    pub fn clear_registry_access(mut self) -> Self {
        self.registry_access = Some(None);
        self
    }
}

impl crate::models::codec::Decode for UpdateKafkaHfClientRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("description")?;
        let field_1 = fields.nullable("quotas")?;
        let field_2 = fields.nullable("registry_access")?;
        let rest = fields.rest()?;
        Ok(Self {
            description: field_0,
            quotas: field_1,
            registry_access: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateKafkaHfClientRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "quotas", &self.quotas)?;
        crate::models::codec::put_some(out, "registry_access", &self.registry_access)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateKafkaHfClientRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateKafkaHfClientRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
