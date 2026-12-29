// this file is @generated
use super::kafka_external_access_mode_dto::KafkaExternalAccessModeDto;

#[derive(Clone, Debug, PartialEq)]
pub struct KafkaExternalAccessDto {
    pub mode: KafkaExternalAccessModeDto,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaExternalAccessDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(mode: impl Into<KafkaExternalAccessModeDto>) -> Self {
        Self {
            mode: mode.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KafkaExternalAccessDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("mode")?;
        let rest = fields.rest()?;
        Ok(Self {
            mode: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaExternalAccessDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("mode", &self.mode)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaExternalAccessDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaExternalAccessDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
