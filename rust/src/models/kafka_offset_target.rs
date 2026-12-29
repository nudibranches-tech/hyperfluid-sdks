// this file is @generated
use super::kafka_offset_target_kind::KafkaOffsetTargetKind;

/// `timestamp_ms` is required for `timestamp`, `offset` for `offset`; the other kinds take
/// neither.
#[derive(Clone, Debug, PartialEq)]
pub struct KafkaOffsetTarget {
    pub kind: KafkaOffsetTargetKind,

    pub offset: Option<Option<i64>>,

    pub timestamp_ms: Option<Option<i64>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaOffsetTarget {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(kind: impl Into<KafkaOffsetTargetKind>) -> Self {
        Self {
            kind: kind.into(),
            offset: None,
            timestamp_ms: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `offset`.
    #[must_use]
    pub fn offset(mut self, offset: impl Into<i64>) -> Self {
        self.offset = Some(Some(offset.into()));
        self
    }

    /// Sends `offset` as `null`, clearing it.
    #[must_use]
    pub fn clear_offset(mut self) -> Self {
        self.offset = Some(None);
        self
    }

    /// Sets `timestamp_ms`.
    #[must_use]
    pub fn timestamp_ms(mut self, timestamp_ms: impl Into<i64>) -> Self {
        self.timestamp_ms = Some(Some(timestamp_ms.into()));
        self
    }

    /// Sends `timestamp_ms` as `null`, clearing it.
    #[must_use]
    pub fn clear_timestamp_ms(mut self) -> Self {
        self.timestamp_ms = Some(None);
        self
    }
}

impl crate::models::codec::Decode for KafkaOffsetTarget {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("kind")?;
        let field_1 = fields.nullable("offset")?;
        let field_2 = fields.nullable("timestamp_ms")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            offset: field_1,
            timestamp_ms: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaOffsetTarget {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "offset", &self.offset)?;
        crate::models::codec::put_some(out, "timestamp_ms", &self.timestamp_ms)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaOffsetTarget {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaOffsetTarget {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
