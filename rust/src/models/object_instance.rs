// this file is @generated
use serde::{Deserialize, Serialize};

/// One resolved row of an object type's backing table, keyed by property
/// `api_name` (not physical column) so the shape matches the semantic model.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ObjectInstance {
    /// Value of the primary-key column for this row — the handle used to fetch
    /// this instance or traverse a link from it.
    pub primary_key: serde_json::Value,

    /// `property api_name -> value` for every source-column-mapped property.
    pub properties: serde_json::Value,

    /// The `is_title` property's value when the object type designates one — a
    /// human label for the instance (e.g. a patient's name).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub title: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ObjectInstance {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(primary_key: serde_json::Value, properties: serde_json::Value) -> Self {
        Self {
            primary_key,
            properties,
            title: None,
            extra: serde_json::Map::new(),
        }
    }
}
