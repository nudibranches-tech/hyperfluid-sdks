// this file is @generated
use serde::{Deserialize, Serialize};

use super::credential_location::CredentialLocation;

/// A credential the row is *about* but must never carry: where it lives,
/// never what it is (#3691, #4002, #4237).
///
/// The row's `value` is empty for this kind — there is deliberately nothing
/// to show — and the console renders the sentence for [`CredentialLocation`]
/// from its own locale file. #4002 put those sentences in `value` as
/// backend-authored English, which an i18next console rendered verbatim; a
/// discriminator is what the console can actually translate, and it does not
/// grow a fourth hardcoded sentence the next time a credential takes this
/// path.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct PipelineFieldReferenceCredentialVariant {
    pub kind: String,

    pub location: CredentialLocation,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PipelineFieldReferenceCredentialVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(location: CredentialLocation) -> Self {
        Self {
            kind: "credential".into(),
            location,
            extra: serde_json::Map::new(),
        }
    }
}
