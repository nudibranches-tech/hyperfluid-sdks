// this file is @generated
use serde::{Deserialize, Serialize};

use super::internet_exposure_state::InternetExposureState;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct DataDockInternetExposureResponse {
    /// What the operator resolves that to — the REQUESTED state. An unset toggle
    /// resolves to `true`, so every Data Dock created before the toggle existed
    /// stays public. Never render a security claim off this alone: it says what
    /// was asked for, not what exists.
    pub desired_exposed: bool,

    /// `DataDockStatus.exposed_to_internet`: what the operator's last successful
    /// reconcile actually left in place. `null` on a dock that has not
    /// reconciled since the field was introduced.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub enforced_exposed: Option<bool>,

    /// The spec value as written: `null` when the toggle was never set.
    /// Distinguishing "never set" from "set to true" is what lets the operator
    /// keep a resolved default out of the spec.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub expose_to_internet: Option<bool>,

    pub state: InternetExposureState,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DataDockInternetExposureResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(desired_exposed: bool, state: InternetExposureState) -> Self {
        Self {
            desired_exposed,
            enforced_exposed: None,
            expose_to_internet: None,
            state,
            extra: serde_json::Map::new(),
        }
    }
}
