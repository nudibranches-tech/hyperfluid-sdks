// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// The Yggdrasil UI design tokens a catalog Style may set. Declaration order is the order of
/// `tokens.css`. `--ygg-focus` and `--ygg-shadow` are not editable in S1.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum StyleToken {
    Surface,
    SurfaceMuted,
    Border,
    Text,
    TextMuted,
    Accent,
    AccentStrong,
    OnAccent,
    Success,
    SuccessSurface,
    Warning,
    WarningSurface,
    Danger,
    DangerSurface,
    Info,
    InfoSurface,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl StyleToken {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Surface => "surface",
            Self::SurfaceMuted => "surface-muted",
            Self::Border => "border",
            Self::Text => "text",
            Self::TextMuted => "text-muted",
            Self::Accent => "accent",
            Self::AccentStrong => "accent-strong",
            Self::OnAccent => "on-accent",
            Self::Success => "success",
            Self::SuccessSurface => "success-surface",
            Self::Warning => "warning",
            Self::WarningSurface => "warning-surface",
            Self::Danger => "danger",
            Self::DangerSurface => "danger-surface",
            Self::Info => "info",
            Self::InfoSurface => "info-surface",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for StyleToken {
    fn from(value: &str) -> Self {
        match value {
            "surface" => Self::Surface,
            "surface-muted" => Self::SurfaceMuted,
            "border" => Self::Border,
            "text" => Self::Text,
            "text-muted" => Self::TextMuted,
            "accent" => Self::Accent,
            "accent-strong" => Self::AccentStrong,
            "on-accent" => Self::OnAccent,
            "success" => Self::Success,
            "success-surface" => Self::SuccessSurface,
            "warning" => Self::Warning,
            "warning-surface" => Self::WarningSurface,
            "danger" => Self::Danger,
            "danger-surface" => Self::DangerSurface,
            "info" => Self::Info,
            "info-surface" => Self::InfoSurface,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for StyleToken {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for StyleToken {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for StyleToken {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for StyleToken {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for StyleToken {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for StyleToken {
    fn encode(&self) -> String {
        self.to_string()
    }
}
