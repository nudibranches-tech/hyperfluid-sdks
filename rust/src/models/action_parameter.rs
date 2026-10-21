// this file is @generated
use serde::{Deserialize, Serialize};

/// One declared parameter of an [`ActionType`] — a named input mapped to a
/// backing column *through* a property of the target object type
/// (`property_api_name`), never a raw column. At execution the property
/// resolves to its `source_column` + `data_type`, and the caller-supplied
/// value is rendered to a typed SQL literal — the only way a value enters DML.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct ActionParameter {
    /// Machine name the caller uses as the key in `ExecuteActionRequest.parameters`.
    pub api_name: String,

    /// Semantic type driving literal rendering (string/integer/double/...),
    /// re-derived from the resolved property at execution time; carried here so
    /// the definition is self-describing.
    pub data_type: String,

    pub display_name: String,

    /// The target object type's property this parameter writes — resolved to a
    /// physical `source_column` at execution time.
    pub property_api_name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub required: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ActionParameter {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        api_name: impl Into<String>,
        data_type: impl Into<String>,
        display_name: impl Into<String>,
        property_api_name: impl Into<String>,
    ) -> Self {
        Self {
            api_name: api_name.into(),
            data_type: data_type.into(),
            display_name: display_name.into(),
            property_api_name: property_api_name.into(),
            required: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `required`.
    #[must_use]
    pub fn required(mut self, required: impl Into<bool>) -> Self {
        self.required = Some(required.into());
        self
    }
}
