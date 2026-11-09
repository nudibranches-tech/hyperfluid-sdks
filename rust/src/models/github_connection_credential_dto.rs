// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    github_connection_credential_dto_github_app_variant::GithubConnectionCredentialDtoGithubAppVariant,
    github_connection_credential_dto_pat_variant::GithubConnectionCredentialDtoPatVariant,
};
use crate::models::codec;

/// Credential payload for a new `GithubConnection`. Stored as an org-scoped
/// user-secret in the platform secret store; never returned by any read
/// endpoint.
///
/// Deliberately **not** `Serialize` (nothing serializes an inbound credential —
/// the stored document is built from the domain type) and its [`fmt::Debug`] is
/// hand-written to redact the secret material: a derived `Debug` puts the raw
/// PAT or App private key one `{:?}` — an axum rejection log, a `dbg!`, a
/// `tracing` field — away from the log pipeline.
///
/// Variants are told apart by `kind`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum GithubConnectionCredentialDto {
    Pat(GithubConnectionCredentialDtoPatVariant),
    GithubApp(GithubConnectionCredentialDtoGithubAppVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl GithubConnectionCredentialDto {
    /// The `kind` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::Pat(_) => Some("pat"),
            Self::GithubApp(_) => Some("github_app"),
            Self::Unknown(value) => value.get("kind")?.as_str(),
        }
    }
}

impl From<GithubConnectionCredentialDtoPatVariant> for GithubConnectionCredentialDto {
    fn from(value: GithubConnectionCredentialDtoPatVariant) -> Self {
        Self::Pat(value)
    }
}

impl From<GithubConnectionCredentialDtoGithubAppVariant> for GithubConnectionCredentialDto {
    fn from(value: GithubConnectionCredentialDtoGithubAppVariant) -> Self {
        Self::GithubApp(value)
    }
}

impl Serialize for GithubConnectionCredentialDto {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::Pat(value) => codec::internally_tagged(serializer, "kind", "pat", value),
            Self::GithubApp(value) => {
                codec::internally_tagged(serializer, "kind", "github_app", value)
            }
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for GithubConnectionCredentialDto {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "kind")?;
        Ok(match tag.as_str() {
            "pat" => Self::Pat(codec::from_value(value)?),
            "github_app" => Self::GithubApp(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
