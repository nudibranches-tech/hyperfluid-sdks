// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// How to interpret the free-text `search` term (logs explorer).
///
/// - `Text` (default): a case-insensitive SUBSTRING match. The term is
///   RE2-escaped so every metacharacter is literal — `health` matches
///   `GET /healthz`, `a.b` matches only a literal `a.b`.
/// - `Regex`: the term is a user-authored RE2 pattern, validated to compile
///   before it is embedded. Still forced case-insensitive (a power user can
///   override with an inline `(?-i)`).
///
/// Both modes render to the same `~"(?i)…"` LogsQL regex filter on `_msg`; the
/// only difference is whether the term is escaped (Text) or passed through
/// (Regex). The term is always wrapped in a length-capped, quote/backslash
/// escaped LogsQL string — never raw query syntax.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum SearchMode {
    Text,
    Regex,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl SearchMode {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Text => "text",
            Self::Regex => "regex",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for SearchMode {
    fn from(value: &str) -> Self {
        match value {
            "text" => Self::Text,
            "regex" => Self::Regex,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for SearchMode {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for SearchMode {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for SearchMode {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for SearchMode {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for SearchMode {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for SearchMode {
    fn encode(&self) -> String {
        self.to_string()
    }
}
