// this file is @generated
use serde::{Deserialize, Serialize};

use super::signing_keys::SigningKeys;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct DownloadResponse {
    pub arch: String,

    /// Root-relative; Terraform resolves it against the registry host it queried.
    pub download_url: String,

    pub filename: String,

    pub os: String,

    pub protocols: Vec<String>,

    pub shasum: String,

    pub shasums_signature_url: String,

    pub shasums_url: String,

    pub signing_keys: SigningKeys,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DownloadResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        arch: impl Into<String>,
        download_url: impl Into<String>,
        filename: impl Into<String>,
        os: impl Into<String>,
        protocols: Vec<String>,
        shasum: impl Into<String>,
        shasums_signature_url: impl Into<String>,
        shasums_url: impl Into<String>,
        signing_keys: SigningKeys,
    ) -> Self {
        Self {
            arch: arch.into(),
            download_url: download_url.into(),
            filename: filename.into(),
            os: os.into(),
            protocols,
            shasum: shasum.into(),
            shasums_signature_url: shasums_signature_url.into(),
            shasums_url: shasums_url.into(),
            signing_keys,
            extra: serde_json::Map::new(),
        }
    }
}
