// this file is @generated
use serde::{Deserialize, Serialize};

#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct UpdateKafkaHfTopicRequest {
    /// Whole-map replace when present (not a deep merge).
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub config: Option<Option<std::collections::HashMap<String, String>>>,

    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub partitions: Option<Option<i32>>,

    /// Distinguish "field absent" (`None` = keep current value) from "field
    /// set to JSON `null`" (`Some(None)` = clear the override, reverting to
    /// inheriting the service's replication factor) — mirrors
    /// `UpdateKafkaHFServiceRequest`'s `cpu_request`/etc double-Option.
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        deserialize_with = "crate::models::codec::nullable"
    )]
    pub replicas: Option<Option<i32>>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateKafkaHfTopicRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            config: None,
            partitions: None,
            replicas: None,
            extra: serde_json::Map::new(),
        }
    }
}
