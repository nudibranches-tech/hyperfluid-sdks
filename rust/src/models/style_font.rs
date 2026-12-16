// this file is @generated
use std::fmt;

use serde::{Deserialize, Deserializer, Serialize, Serializer};

/// A font of the allow-list (Google Fonts, sans-serif UI faces). Absent means the system stack.
#[derive(Clone, Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
#[non_exhaustive]
pub enum StyleFont {
    Inter,
    SourceSans3,
    Roboto,
    OpenSans,
    Lato,
    NotoSans,
    IbmPlexSans,
    WorkSans,
    NunitoSans,
    PublicSans,
    AtkinsonHyperlegible,
    FiraSans,
    Lexend,
    Montserrat,
    Poppins,
    /// A value this version of the SDK does not know yet.
    Unknown(String),
}

impl StyleFont {
    /// The value as sent on the wire.
    #[must_use]
    pub fn as_str(&self) -> &str {
        match self {
            Self::Inter => "Inter",
            Self::SourceSans3 => "Source Sans 3",
            Self::Roboto => "Roboto",
            Self::OpenSans => "Open Sans",
            Self::Lato => "Lato",
            Self::NotoSans => "Noto Sans",
            Self::IbmPlexSans => "IBM Plex Sans",
            Self::WorkSans => "Work Sans",
            Self::NunitoSans => "Nunito Sans",
            Self::PublicSans => "Public Sans",
            Self::AtkinsonHyperlegible => "Atkinson Hyperlegible",
            Self::FiraSans => "Fira Sans",
            Self::Lexend => "Lexend",
            Self::Montserrat => "Montserrat",
            Self::Poppins => "Poppins",
            Self::Unknown(value) => value,
        }
    }
}

impl From<&str> for StyleFont {
    fn from(value: &str) -> Self {
        match value {
            "Inter" => Self::Inter,
            "Source Sans 3" => Self::SourceSans3,
            "Roboto" => Self::Roboto,
            "Open Sans" => Self::OpenSans,
            "Lato" => Self::Lato,
            "Noto Sans" => Self::NotoSans,
            "IBM Plex Sans" => Self::IbmPlexSans,
            "Work Sans" => Self::WorkSans,
            "Nunito Sans" => Self::NunitoSans,
            "Public Sans" => Self::PublicSans,
            "Atkinson Hyperlegible" => Self::AtkinsonHyperlegible,
            "Fira Sans" => Self::FiraSans,
            "Lexend" => Self::Lexend,
            "Montserrat" => Self::Montserrat,
            "Poppins" => Self::Poppins,
            other => Self::Unknown(other.to_owned()),
        }
    }
}

impl From<String> for StyleFont {
    fn from(value: String) -> Self {
        Self::from(value.as_str())
    }
}

impl std::str::FromStr for StyleFont {
    type Err = std::convert::Infallible;

    fn from_str(value: &str) -> Result<Self, Self::Err> {
        Ok(Self::from(value))
    }
}

impl fmt::Display for StyleFont {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        f.write_str(self.as_str())
    }
}

impl Serialize for StyleFont {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        serializer.serialize_str(self.as_str())
    }
}

impl<'de> Deserialize<'de> for StyleFont {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        String::deserialize(deserializer).map(|value| Self::from(value.as_str()))
    }
}

impl crate::request::QueryParamValue for StyleFont {
    fn encode(&self) -> String {
        self.to_string()
    }
}
