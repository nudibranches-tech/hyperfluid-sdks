// this file is @generated
use super::{
    kafka_operation_dto::KafkaOperationDto, kafka_pattern_type_dto::KafkaPatternTypeDto,
    kafka_resource_type_dto::KafkaResourceTypeDto,
};

#[derive(Clone, Debug, PartialEq)]
pub struct KafkaGrantDto {
    /// 1 to 249 characters. A topic name uses the characters Kafka accepts for one.
    pub name: String,

    /// At least one operation. `write` does not imply `read`; `describe` is implied by any
    /// other operation on the resource.
    pub operations: Vec<KafkaOperationDto>,

    pub pattern_type: KafkaPatternTypeDto,

    pub resource_type: KafkaResourceTypeDto,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaGrantDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        name: impl Into<String>,
        operations: Vec<KafkaOperationDto>,
        pattern_type: impl Into<KafkaPatternTypeDto>,
        resource_type: impl Into<KafkaResourceTypeDto>,
    ) -> Self {
        Self {
            name: name.into(),
            operations,
            pattern_type: pattern_type.into(),
            resource_type: resource_type.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KafkaGrantDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("name")?;
        let field_1 = fields.required("operations")?;
        let field_2 = fields.required("pattern_type")?;
        let field_3 = fields.required("resource_type")?;
        let rest = fields.rest()?;
        Ok(Self {
            name: field_0,
            operations: field_1,
            pattern_type: field_2,
            resource_type: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaGrantDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("name", &self.name)?;
        out.put("operations", &self.operations)?;
        out.put("pattern_type", &self.pattern_type)?;
        out.put("resource_type", &self.resource_type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaGrantDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaGrantDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
