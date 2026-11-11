// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// Which external identity provider a broker federates to.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum IdentityProviderKind {
    Github,
    Google,
    Oidc,
    Saml,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl IdentityProviderKind {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Github => "github",
            Self::Google => "google",
            Self::Oidc => "oidc",
            Self::Saml => "saml",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for IdentityProviderKind {
    fn from(value: &str) -> Self {
        match value {
            "github" => Self::Github,
            "google" => Self::Google,
            "oidc" => Self::Oidc,
            "saml" => Self::Saml,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for IdentityProviderKind {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for IdentityProviderKind {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for IdentityProviderKind {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for IdentityProviderKind {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for IdentityProviderKind {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for IdentityProviderKind {
    fn encode(&self) -> String {
        self.to_string()
    }
}
