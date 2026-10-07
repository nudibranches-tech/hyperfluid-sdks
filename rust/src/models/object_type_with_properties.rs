// this file is @generated
use serde::{Deserialize, Serialize};

use super::{object_type::ObjectType, property_definition::PropertyDefinition};

/// [`ObjectType`] plus its [`PropertyDefinition`]s — what `get_object_type`
/// returns, so a single call gets the whole shape of the type.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct ObjectTypeWithProperties {
    pub object_type: ObjectType,

    pub properties: Vec<PropertyDefinition>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ObjectTypeWithProperties {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(object_type: ObjectType, properties: Vec<PropertyDefinition>) -> Self {
        Self {
            object_type,
            properties,
            extra: serde_json::Map::new(),
        }
    }
}
